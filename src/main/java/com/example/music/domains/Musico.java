package com.example.music.domains;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "musico")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class Musico {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String nome;
    private String email;
    private String senha;

}
