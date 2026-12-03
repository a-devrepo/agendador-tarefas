package com.nca.agendadortarefas.infrastructure.client.config;


import com.nca.agendadortarefas.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {

    private final ErrorDecoder defaultDecoder = new ErrorDecoder.Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        return switch (response.status()) {
            case 401 -> throw new UnauthorizedException("Acesso não autorizado");
            default -> defaultDecoder.decode(methodKey, response);
        };
    }
}