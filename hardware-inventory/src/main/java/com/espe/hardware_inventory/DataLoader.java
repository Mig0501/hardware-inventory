package com.espe.hardware_inventory;

import com.espe.hardware_inventory.entity.HardwareEntity;
import com.espe.hardware_inventory.repository.HardwareRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    private final HardwareRepository repository;

    public DataLoader(HardwareRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        String[] categorias = {"Laptop", "PC", "Servidor"};
        String[] estados = {"ACTIVO", "DEBAJA"};
        Random random = new Random();
        List<HardwareEntity> equipos = new ArrayList<>();

        for (int i = 1; i <= 10000; i++) {
            HardwareEntity h = new HardwareEntity();
            h.setModelo("Modelo-" + i);
            h.setCategoria(categorias[random.nextInt(categorias.length)]);
            h.setPrecio(BigDecimal.valueOf(200 + random.nextInt(4800)));
            // Fechas entre 1 y 8 años atrás para que haya mezcla
            int diasAtras = 30 + random.nextInt(2920);
            h.setFechaCompra(LocalDate.now().minusDays(diasAtras));
            h.setEstado(estados[random.nextInt(estados.length)]);
            equipos.add(h);
        }

        repository.saveAll(equipos);
        System.out.println("✅ 10,000 registros de hardware cargados correctamente.");
    }
}