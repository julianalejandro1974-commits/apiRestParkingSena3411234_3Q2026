package com.sena.parqueadero.respository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.parqueadero.model.Vehiculo;

public interface ITarifaRepository extends JpaRepository<Vehiculo, Long> {
	Optional<Vehiculo> findByPlaca(String placa);

}
