package com.jrojas.clientes_api.repository;

import com.jrojas.clientes_api.model.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);

    // Método para validar email duplicado
    boolean existsByEmail(String email);

}
