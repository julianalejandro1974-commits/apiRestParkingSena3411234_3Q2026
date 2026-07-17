package com.sena.parqueadero.respository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.parqueadero.model.Tarifa;
import com.sena.parqueadero.model.TipoVehiculo;

public interface ITarifaRepository extends JpaRepository<Tarifa, Long>{
Optional<Tarifa> findByTipoVehiculo(TipoVehiculo tipoVehiculo);

}
