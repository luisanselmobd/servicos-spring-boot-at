package com.infnet.professor.services;


import com.infnet.professor.requests.AuthRequest;
import com.infnet.professor.responses.AuthResponse;
import com.infnet.professor.models.Professor;
import com.infnet.professor.repositories.ProfessorRepository;
import com.infnet.professor.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private TokenService tokenService;

    public AuthResponse login(AuthRequest authRequest) {

        UsernamePasswordAuthenticationToken usernamePassword =
                new UsernamePasswordAuthenticationToken(authRequest.email(), authRequest.password());

        Authentication auth = authenticationManager.authenticate(usernamePassword);

        var userDetails = (UserDetails) auth.getPrincipal();
        String userEmail = userDetails.getUsername();

        Professor professor = professorRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Erro ao buscar dados do professor após login."));

        String token = tokenService.generateToken(professor);


        return new AuthResponse(token);
    }
}
