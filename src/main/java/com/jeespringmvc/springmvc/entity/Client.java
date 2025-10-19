package com.jeespringmvc.springmvc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder // Added Builder annotation for easier object creation, it's a Patern to create objects
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reference;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 30, message = "Le nom doit contenir entre 2 et 30 caractères")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 30, message = "Le prénom doit contenir entre 2 et 30 caractères")
    private String prenom;

    @NotBlank(message = "L'email est obligatoire")
    @Size(min = 5, max = 50, message = "L'email doit contenir entre 5 et 50 caractères")
    @Email(message = "L'email doit être valide")
    private String email;

    @NotBlank(message = "La ville est obligatoire")
    @Size(min = 2, max = 50, message = "La ville doit contenir entre 2 et 50 caractères")
    private String ville;

    public Client(String nom, String prenom, String email, String ville) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.ville = ville;
    }

}
