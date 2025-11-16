package utn.grupo91.empresaTransporte.repository;
import java.math.BigInteger;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import utn.grupo91.empresaTransporte.models.Camion;

@Repository
public interface CamionRepository  extends JpaRepository<Camion, BigInteger>{
}

