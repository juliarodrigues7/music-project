package com.example.music.domains;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@With
@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Pedido extends Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

}
