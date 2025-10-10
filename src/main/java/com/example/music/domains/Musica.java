package com.example.music.domains;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "musica")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Musica {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String titulo;
    private String artista;
    private String genero;

    @ManyToOne
    private Avaliacao avaliacao;
}
