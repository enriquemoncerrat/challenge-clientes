package com.example.challengeclientes.web;


import com.example.challengeclientes.servicio.ClienteServicio;
import com.example.challengeclientes.web.dto.ClienteCrearRequest;
import com.example.challengeclientes.web.dto.ClienteResponse;
import com.example.challengeclientes.web.dto.MetricasResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {
  @Autowired
  private ClienteServicio servicio;

  @PostMapping
  public ResponseEntity<ClienteResponse> crear(@Valid @RequestBody ClienteCrearRequest req) {
    return ResponseEntity.ok(servicio.crear(req));
  }

  @GetMapping
  public ResponseEntity<List<ClienteResponse>> listar() {
    return ResponseEntity.ok(servicio.listar());
  }

  @GetMapping("/metricas")
  public ResponseEntity<MetricasResponse> metricas() {
    return ResponseEntity.ok(servicio.metricas());
  }
}
