package com.espe.hardware_inventory.controller;

import com.espe.hardware_inventory.entity.InventarioResult;
import com.espe.hardware_inventory.service.AiService;
import com.espe.hardware_inventory.service.HardwareService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    private final HardwareService hardwareService;
    private final AiService aiService;

    public HardwareController(HardwareService hardwareService, AiService aiService) {
        this.hardwareService = hardwareService;
        this.aiService = aiService;
    }

    @GetMapping("/imperativo")
    public ResponseEntity<Map<String, Object>> getImperativo() {
        List<InventarioResult> resultados = hardwareService.procesarImperativo();
        Map<String, Object> response = new HashMap<>();
        response.put("paradigma", "Imperativo");
        response.put("resultados", resultados);
        response.put("resumenAI", aiService.generarResumen(resultados));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/funcional")
    public ResponseEntity<Map<String, Object>> getFuncional() {
        List<InventarioResult> resultados = hardwareService.procesarFuncional();
        Map<String, Object> response = new HashMap<>();
        response.put("paradigma", "Funcional");
        response.put("resultados", resultados);
        response.put("resumenAI", aiService.generarResumen(resultados));
        return ResponseEntity.ok(response);
    }
}