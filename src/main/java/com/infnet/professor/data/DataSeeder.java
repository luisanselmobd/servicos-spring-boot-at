package com.infnet.professor.data;


import org.springframework.boot.CommandLineRunner;
import com.infnet.professor.repositories.ProfessorRepository;
import com.infnet.professor.services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private ProfessorService professorService;

    @Override
    public void run(String... args) throws Exception {
        if (professorRepository.count() == 0) {
            System.out.println("Nenhum professor encontrado, criando usuário padrão...");

            professorService.createProfessor("professor@professor.com.br", "professor123");

            System.out.println("Usuário 'professor@professor.com.br' com senha 'professor123' criado com sucesso.");
        }
    }
}
