package com.grupo91.empresaTransporte.rutas.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rutas")

public class Rutas {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cantidad_tramos;
    private Long cantidad_depositos;
    private Double distancia_total;
    private Double costo_estimado;
    private Long tiempo_estimado;
    private String origen_direccion;
    private Double origen_latitud;
    private Double origen_longitud;
    private String destino_direccion;
    private Double destino_latitud;
    private Double destino_longitud;
}
