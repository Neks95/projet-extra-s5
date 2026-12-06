package org.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "patient")
@Getter @Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_patient")
    private Integer idPatient;

    @Column(length = 100)
    private String nom;

    @Column(length = 100)
    private String prenom;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(length = 1)
    private String sexe;

    @Column(length = 20)
    private String telephone;

    @Column(length = 25)
    private String email;

    @Column(columnDefinition = "TEXT")
    private String adresse;

    @Column(name = "hasQrcode")
    private Boolean hasQrcode;

    @ManyToOne
    @JoinColumn(name = "id_groupe_sanguin")
    private GroupeSanguin groupeSanguin;

    @Column(name = "qrcode_url", columnDefinition = "TEXT")
    private String qrcodeUrl;
}