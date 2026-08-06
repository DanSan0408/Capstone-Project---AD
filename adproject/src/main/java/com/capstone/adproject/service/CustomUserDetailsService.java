package com.capstone.adproject.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.capstone.adproject.model.Admin;
import com.capstone.adproject.model.IndustrialSupervisor;
import com.capstone.adproject.model.Lecturer;
import com.capstone.adproject.model.Student;
import com.capstone.adproject.repositories.AdminRepository;
import com.capstone.adproject.repositories.IndustrialSupervisorRepository;
import com.capstone.adproject.repositories.LecturerRepository;
import com.capstone.adproject.repositories.StudentRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;
    private final LecturerRepository lecturerRepository;
    private final IndustrialSupervisorRepository industrialSupervisorRepository;
    private final AdminRepository adminRepository;

    public CustomUserDetailsService(
            StudentRepository studentRepository,
            LecturerRepository lecturerRepository,
            IndustrialSupervisorRepository industrialSupervisorRepository,
            AdminRepository adminRepository) {
        this.studentRepository = studentRepository;
        this.lecturerRepository = lecturerRepository;
        this.industrialSupervisorRepository = industrialSupervisorRepository;
        this.adminRepository = adminRepository;
    }

    /**
     * ✅ FIXED: Load user by EMAIL (primary) or USERNAME (fallback) for ALL user types including Admin
     */
    @Override
    public UserDetails loadUserByUsername(String emailOrUsername) throws UsernameNotFoundException {
        List<GrantedAuthority> authorities = new ArrayList<>();
        String password = null;
        String identifier = emailOrUsername;

        // 1. Check Admin
        Optional<Admin> admin = adminRepository.findByEmail(emailOrUsername).or(() -> adminRepository.findByUsername(emailOrUsername));
        if (admin.isPresent()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            if (password == null || password.isEmpty()) password = admin.get().getPassword();
            identifier = admin.get().getEmail() != null ? admin.get().getEmail() : admin.get().getUsername();
        }

        // 2. Check Lecturer
        Optional<Lecturer> lecturer = lecturerRepository.findByEmail(emailOrUsername).or(() -> lecturerRepository.findByUsername(emailOrUsername));
        if (lecturer.isPresent()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_LECTURER"));
            if (password == null || password.isEmpty()) password = lecturer.get().getPassword();
            identifier = lecturer.get().getEmail() != null ? lecturer.get().getEmail() : lecturer.get().getUsername();
        }

        // 3. Check Supervisor
        Optional<IndustrialSupervisor> supervisor = industrialSupervisorRepository.findByEmail(emailOrUsername).or(() -> industrialSupervisorRepository.findByUsername(emailOrUsername));
        if (supervisor.isPresent()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_SUPERVISOR"));
            if (password == null || password.isEmpty()) password = supervisor.get().getPassword();
            identifier = supervisor.get().getEmail() != null ? supervisor.get().getEmail() : supervisor.get().getUsername();
        }

        // 4. Check Student
        Optional<Student> student = studentRepository.findByEmail(emailOrUsername).or(() -> studentRepository.findByUsername(emailOrUsername));
        if (student.isPresent()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_STUDENT"));
            if (password == null || password.isEmpty()) password = student.get().getPassword();
            identifier = student.get().getEmail() != null ? student.get().getEmail() : student.get().getUsername();
        }

        if (authorities.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email/username: " + emailOrUsername);
        }
        
        // Prevent BCrypt crash if password is still null/empty across all matched tables
        if (password == null || password.isEmpty()) {
            password = "{noop}MISSING_PASSWORD";
        }

        return new User(identifier, password, authorities);
    }
}