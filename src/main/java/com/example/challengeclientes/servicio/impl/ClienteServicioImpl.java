package com.example.challengeclientes.servicio.impl;

import com.example.challengeclientes.dominio.Cliente;
import com.example.challengeclientes.mensajeria.ClienteProductor;
import com.example.challengeclientes.repository.ClienteRepositorio;
import com.example.challengeclientes.servicio.ClienteServicio;
import com.example.challengeclientes.web.dto.ClienteCrearRequest;
import com.example.challengeclientes.web.dto.ClienteResponse;
import com.example.challengeclientes.web.dto.MetricasResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServicioImpl implements ClienteServicio {

  private static final Logger logger = LoggerFactory.getLogger(ClienteServicioImpl.class);


  @Autowired
  private ClienteRepositorio repositorio;
  @Autowired
  private ClienteProductor productor;

  @Transactional
  public ClienteResponse crear(ClienteCrearRequest req) {
    logger.info("Iniciando creación de cliente: {}", req);
    try {
    Cliente c = new Cliente();
    c.setNombre(req.getNombre());
    c.setApellido(req.getApellido());
    c.setEdad(req.getEdad());
    c.setFechaNacimiento(req.getFechaNacimiento());
    Cliente guardado = repositorio.save(c);
    productor.publicarAlta(guardado.getId(), guardado.getNombre(), guardado.getApellido());
    logger.info("Cliente creado exitosamente: {}", guardado);

    return aRespuesta(guardado);
    } catch (Exception e) {
      logger.error("Error al crear cliente", e);
      throw e;
    }
  }

  @Transactional(readOnly = true)
  public List<ClienteResponse> listar() {
    logger.info("Listando clientes");
    try {

        return repositorio.findAll().stream().map(this::aRespuesta).collect(Collectors.toList());
    } catch (Exception e) {
      logger.error("Error al listar clientes", e);
      throw e;
    }
    }

  @Transactional(readOnly = true)
  public MetricasResponse metricas() {
    logger.info("Obteniendo métricas de clientes");
    try {
    List<Integer> edades = repositorio.findAll().stream()
            .map(Cliente::getEdad)
            .filter(e -> e != null)
            .collect(Collectors.toList());

    DoubleSummaryStatistics s = edades.stream().mapToDouble(Integer::doubleValue).summaryStatistics();
    double promedio = edades.isEmpty() ? 0.0 : s.getAverage();
    double var = edades.isEmpty() ? 0.0 : edades.stream()
            .mapToDouble(e -> Math.pow(e - promedio, 2))
            .sum() / edades.size();
    double desviacion = Math.sqrt(var);

    MetricasResponse r = new MetricasResponse();
    r.setPromedioEdad(promedio);
    r.setDesviacionEstandarEdad(desviacion);
    r.setTotal((long) edades.size());
     return r;
    } catch (Exception e) {
      logger.error("Error al obtener métricas", e);
      throw e;
    }
  }

  private ClienteResponse aRespuesta(Cliente c) {
    ClienteResponse r = new ClienteResponse();
    r.setId(c.getId());
    r.setNombre(c.getNombre());
    r.setApellido(c.getApellido());
    r.setEdad(c.getEdad());
    r.setFechaNacimiento(c.getFechaNacimiento());
    r.setFechaEstimadaEvento(c.getFechaNacimiento() == null ? null : c.getFechaNacimiento().plusYears(78));
    r.setCreadoEn(c.getCreadoEn());
    r.setActualizadoEn(c.getActualizadoEn());
    r.setCreadoPor(c.getCreadoPor());
    r.setActualizadoPor(c.getActualizadoPor());
    return r;
  }
}
