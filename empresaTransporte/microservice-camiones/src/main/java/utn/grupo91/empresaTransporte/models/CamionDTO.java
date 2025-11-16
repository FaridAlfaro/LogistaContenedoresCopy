package utn.grupo91.empresaTransporte.models;

import lombok.Builder;
import lombok.Data;
import java.math.BigInteger;

@Builder
@Data
public class CamionDTO {
    private BigInteger id;
    private String dominio;
    private String id_transportista;
    private Double capacidad_peso;
    private Double capacidad_volumen;
    private Double capacidad_combustible_km;
    private Double costo_base_km;
    private Boolean disponible;
}
