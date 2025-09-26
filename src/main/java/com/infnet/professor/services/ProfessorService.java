package com.infnet.professor.services;

import com.infnet.professor.models.Professor;
import com.infnet.professor.repositories.ProfessorRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProfessorService implements UserDetailsService {

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Professor createProfessor(String email, String rawPassword) {
        if (professorRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Já existe um professor cadastrado com o e-mail: " + email);
        }

        Professor professor = new Professor();
        professor.setEmail(email);
        professor.setPassword(passwordEncoder.encode(rawPassword));

        return professorRepository.save(professor);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Professor professor = professorRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário encontrado com o e-mail: " + email));

        return new User(professor.getEmail(), professor.getPassword(), new ArrayList<>());
    }
}
