package com.example.challengeclientes.servicio;


import com.example.challengeclientes.web.dto.ClienteCrearRequest;
import com.example.challengeclientes.web.dto.ClienteResponse;
import com.example.challengeclientes.web.dto.MetricasResponse;

import java.util.List;

public interface ClienteServicio {

  ClienteResponse crear(ClienteCrearRequest req);

  List<ClienteResponse> listar();

  MetricasResponse metricas();
}
