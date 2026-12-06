package org.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "groupe_sanguin")
@Getter @Setter
public class GroupeSanguin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_groupe_sanguin")
    private Integer idGroupeSanguin;

    @Column(length = 10)
    private String libelle;
}