package com.espe.hardware_inventory.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventarioResult {
    private String categoria;
    private long cantidad;
    private BigDecimal totalPrecio;
    private BigDecimal promedioPrecio;
    private String equipoMasCaro;
    private BigDecimal precioMasCaro;
}