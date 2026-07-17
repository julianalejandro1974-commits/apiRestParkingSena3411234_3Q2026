package com.sena.parqueadero.dto;

import com.sena.parqueadero.model.TipoVehiculo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TarifaDTO {
	private Long idTarifa;
	@NotNull(message = "El tipo de vehículo es obligatorio")
	private TipoVehiculo tipoVehiculo;
	@NotNull(message = "La tarifa por hora es obligatoria")
	@Positive(message = "La tarifa por hora debe ser mayor a cero (0)")
	private Double tarifaPorHora;
	@NotNull(message = "La tarifa por Dia es obligatoria")
	@Positive(message = "La tarifa por Dia debe ser mayor a cero (0)")
	private Double tarifaPorDia;
}
