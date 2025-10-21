package com.example.multibancos.mapper;

import com.example.multibancos.controllers.response.ClienteResponse;
import com.example.multibancos.domain.Cliente;

public class ClienteMapper {

    public static ClienteResponse toResponse(Cliente cliente) {
        return ClienteResponse.builder()
                .id(cliente.getId())
                .nomeCompleto(cliente.getNomeCompleto())
                .email(cliente.getEmail())
                .cpf(cliente.getCpf())
                .dataNascimento(cliente.getDataNascimento())
                .status(cliente.getStatus())
                .build();
    }
}
