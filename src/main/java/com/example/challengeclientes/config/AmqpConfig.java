package com.example.challengeclientes.config;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@EnableRabbit
@Configuration
public class AmqpConfig {

    @Value("${app.mensajeria.cola:clientes.alta}")
    private String nombreCola;

    @Bean("colaClientes")
    public Queue colaClientes() {
        return new Queue(nombreCola, false);
    }
}
