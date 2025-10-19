package com.jeespringmvc.springmvc;

import com.jeespringmvc.springmvc.entity.Client;
import com.jeespringmvc.springmvc.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringmvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringmvcApplication.class, args);
    }



    @Bean
    public CommandLineRunner testJpa(ClientRepository clientRepository) {
        return args -> {
            Client c1 = Client.builder()
                    .prenom("John")
                    .nom("Doe")
                    .email("john.doe@example.com")
                    .ville("New York")
                    .reference(null) // sera générée par la DB si @GeneratedValue est utilisé
                    .build();


            Client c2 = Client.builder()
                    .prenom("salah")
                    .nom("Doe")
                    .email("salah.doe@example.com")
                    .ville("okey")
                    .reference(null) // sera générée par la DB si @GeneratedValue est utilisé
                    .build();

            Client c3 = Client.builder()
                    .prenom("naim")
                    .nom("okey")
                    .email("naim.doe@example.com")
                    .ville("casa")
                    .reference(null) // sera générée par la DB si @GeneratedValue est utilisé
                    .build();



            clientRepository.save(c1);
            clientRepository.save(c2);
            clientRepository.save(c3);

            clientRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }


}
