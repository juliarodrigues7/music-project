package com.example.music.domains;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "avaliacao")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @NotNull
    private int note;
    @ManyToOne
    private Musica musica;
    @OneToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
