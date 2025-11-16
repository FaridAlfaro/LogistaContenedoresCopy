package utn.grupo91.empresaTransporte.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import utn.grupo91.empresaTransporte.models.Camion;
import utn.grupo91.empresaTransporte.models.CamionDTO;
import utn.grupo91.empresaTransporte.repository.CamionRepository;

@Service
@AllArgsConstructor
@Slf4j
public class CamionService {

    @Autowired
    private final CamionRepository repo;

    public List<CamionDTO> getAllCamiones() {
        List<Camion> camiones = repo.findAll();
        return camiones.stream().map(camion -> CamionDTO.builder()
                .id(camion.getId())
                .dominio(camion.getDominio())
                .id_transportista(camion.getId_transportista())
                .capacidad_peso(camion.getCapacidad_peso())
                .capacidad_volumen(camion.getCapacidad_volumen())
                .capacidad_combustible_km(camion.getCapacidad_combustible_km())
                .costo_base_km(camion.getCosto_base_km())
                .disponible(camion.getDisponible())
                .build()).toList();
    }
}