package com.jrojas.clientes_api.controller;

import com.jrojas.clientes_api.contracts.request.ReqCrearCliente;
import com.jrojas.clientes_api.contracts.response.ResBase;
import com.jrojas.clientes_api.model.entity.Cliente;
import com.jrojas.clientes_api.service.ClienteService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }



    // ===============================
    // Crear Cliente
    // ===============================
    @PostMapping
    public ResBase<Void> crear(@Valid @RequestBody ReqCrearCliente request) {
        clienteService.crear(request);
        return ResBase.ok("Cliente creado correctamente", null);
    }






}