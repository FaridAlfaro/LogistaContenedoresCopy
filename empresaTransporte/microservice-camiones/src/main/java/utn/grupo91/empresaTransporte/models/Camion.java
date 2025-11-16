package utn.grupo91.empresaTransporte.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "CAMIONES")
public class Camion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;

    private String dominio;
    // solo se guarda el id del transportista, porque la referencia estara en el servicio de transportistas
    @Column(name = "id_transportista")
    private String id_transportista;

    private Double capacidad_peso;
    private Double capacidad_volumen;
    private Double capacidad_combustible_km;
    private Double costo_base_km;
    private Boolean disponible;
}