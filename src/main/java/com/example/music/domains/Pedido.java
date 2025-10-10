package com.example.music.domains;

import jakarta.persistence.*;
import lombok.*;

@With
@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    @OneToOne
    @JoinColumn(name = "musica_id")
    private Musica musica;
}
