package com.sena.parqueadero.respository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.parqueadero.model.Registro;
import com.sena.parqueadero.model.TipoVehiculo;


public interface IRegistroRepository extends JpaRepository<Registro, Long> {
	Optional<Registro> findByVehiculoplacaAndActivoTrue(String placa);
	List<Registro> findByActivoTrue();
	boolean existsByVehiculoIdVehiculo(Long vehiculo);
	boolean existsByVehivuloTipo(TipoVehiculo tipoVehiculo);
}
