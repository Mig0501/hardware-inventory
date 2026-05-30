package com.espe.hardware_inventory.service;

import com.espe.hardware_inventory.entity.HardwareEntity;
import com.espe.hardware_inventory.entity.InventarioResult;
import com.espe.hardware_inventory.repository.HardwareRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HardwareService {

    private final HardwareRepository repository;

    public HardwareService(HardwareRepository repository) {
        this.repository = repository;
    }

    // =============================================
    // PARADIGMA IMPERATIVO
    // =============================================
    public List<InventarioResult> procesarImperativo() {
        List<HardwareEntity> todos = repository.findAll();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        // Filtrar manualmente
        List<HardwareEntity> filtrados = new ArrayList<>();
        for (HardwareEntity h : todos) {
            if (h.getFechaCompra().isAfter(fechaLimite) && h.getEstado().equals("ACTIVO")) {
                filtrados.add(h);
            }
        }

        // Agrupar por categoría manualmente
        Map<String, List<HardwareEntity>> agrupados = new HashMap<>();
        for (HardwareEntity h : filtrados) {
            String cat = h.getCategoria();
            if (!agrupados.containsKey(cat)) {
                agrupados.put(cat, new ArrayList<>());
            }
            agrupados.get(cat).add(h);
        }

        // Calcular resultados por categoría
        List<InventarioResult> resultados = new ArrayList<>();
        for (Map.Entry<String, List<HardwareEntity>> entry : agrupados.entrySet()) {
            String categoria = entry.getKey();
            List<HardwareEntity> equipos = entry.getValue();

            BigDecimal total = BigDecimal.ZERO;
            HardwareEntity masCaro = equipos.get(0);

            for (HardwareEntity h : equipos) {
                total = total.add(h.getPrecio());
                if (h.getPrecio().compareTo(masCaro.getPrecio()) > 0) {
                    masCaro = h;
                }
            }

            BigDecimal promedio = total.divide(
                    BigDecimal.valueOf(equipos.size()), 2, RoundingMode.HALF_UP
            );

            resultados.add(new InventarioResult(
                    categoria,
                    equipos.size(),
                    total,
                    promedio,
                    masCaro.getModelo(),
                    masCaro.getPrecio()
            ));
        }

        return resultados;
    }

    // =============================================
    // PARADIGMA FUNCIONAL
    // =============================================
    public List<InventarioResult> procesarFuncional() {
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        return repository.findAll().stream()
                .filter(h -> h.getFechaCompra().isAfter(fechaLimite))
                .filter(h -> h.getEstado().equals("ACTIVO"))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria))
                .entrySet().stream()
                .map(entry -> {
                    String categoria = entry.getKey();
                    List<HardwareEntity> equipos = entry.getValue();

                    BigDecimal total = equipos.stream()
                            .map(HardwareEntity::getPrecio)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal promedio = total.divide(
                            BigDecimal.valueOf(equipos.size()), 2, RoundingMode.HALF_UP
                    );

                    HardwareEntity masCaro = equipos.stream()
                            .max(Comparator.comparing(HardwareEntity::getPrecio))
                            .orElseThrow();

                    return new InventarioResult(
                            categoria,
                            equipos.size(),
                            total,
                            promedio,
                            masCaro.getModelo(),
                            masCaro.getPrecio()
                    );
                })
                .collect(Collectors.toList());
    }
}