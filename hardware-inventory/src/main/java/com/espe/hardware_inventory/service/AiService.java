package com.espe.hardware_inventory.service;

import com.espe.hardware_inventory.entity.InventarioResult;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AiService {

    public String generarResumen(List<InventarioResult> resultados) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMEN DE INVENTARIO ESPE-Tech ===\n\n");
        sb.append("Se procesaron ").append(resultados.size()).append(" categorías de equipos activos.\n\n");

        for (InventarioResult r : resultados) {
            sb.append("Categoría: ").append(r.getCategoria()).append("\n");
            sb.append("  - Equipos activos: ").append(r.getCantidad()).append("\n");
            sb.append("  - Valor total: $").append(r.getTotalPrecio()).append("\n");
            sb.append("  - Precio promedio: $").append(r.getPromedioPrecio()).append("\n");
            sb.append("  - Equipo más caro: ").append(r.getEquipoMasCaro())
                    .append(" ($").append(r.getPrecioMasCaro()).append(")\n\n");
        }

        sb.append("Reporte generado automáticamente por ESPE-Tech AI Service.");
        return sb.toString();
    }
}