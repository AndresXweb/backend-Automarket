package com.auto_market.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "categorias_vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @OneToMany(mappedBy = "categoria")
    private List<Vehiculo> vehiculos;
}