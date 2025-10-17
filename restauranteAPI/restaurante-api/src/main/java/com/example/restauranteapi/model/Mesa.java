package com.example.restauranteapi.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String numero;

    private int capacidad;

    @OneToMany(mappedBy="mesa", cascade=CascadeType.ALL)
    private List<Reserva> reservas;
}
