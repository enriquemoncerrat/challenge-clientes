package com.example.challengeclientes.repository;

import com.example.challengeclientes.dominio.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

  Optional<Cliente> findById(Long id);

  List<Cliente> findByApellidoContainingIgnoreCase(String texto);

  boolean existsByNombreAndApellidoAndFechaNacimiento(String nombre, String apellido, LocalDate fechaNacimiento);

  Page<Cliente> findAll(Pageable pageable);

  @Query("select avg(c.edad) from Cliente c where c.edad is not null")
  Double promedioEdad();
}
