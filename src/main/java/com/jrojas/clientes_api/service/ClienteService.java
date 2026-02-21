package com.jrojas.clientes_api.service;

import com.jrojas.clientes_api.contracts.request.ReqCrearCliente;
import com.jrojas.clientes_api.exception.BusinessException;
import com.jrojas.clientes_api.model.entity.Cliente;
import com.jrojas.clientes_api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public void crear(ReqCrearCliente req) {

        // Validar si ya existe email
        if (clienteRepository.existsByEmail(req.email())) {
            throw new BusinessException("Ya existe un cliente con ese email");
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(req.nombre());
        cliente.setEmail(req.email());
        cliente.setActivo(req.activo() != null ? req.activo() : true);

        clienteRepository.save(cliente);
    }
}