package com.example.challengeclientes.mensajeria;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ClienteProductor {

    private final RabbitTemplate plantilla;
    private final Queue cola;

    public ClienteProductor(RabbitTemplate plantilla, @Qualifier("colaClientes") Queue cola) {
        this.plantilla = plantilla;
        this.cola = cola;
    }

    public void publicarAlta(Long id, String nombre, String apellido) {
        Map<String, Object> mensaje = new HashMap<>();
        mensaje.put("id", id);
        mensaje.put("nombre", nombre);
        mensaje.put("apellido", apellido);
        mensaje.put("evento", "ALTA");

        plantilla.convertAndSend(cola.getName(), mensaje);
    }
}