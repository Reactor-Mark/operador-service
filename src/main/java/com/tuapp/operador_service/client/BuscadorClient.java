package com.tuapp.operador_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "buscador")
public interface BuscadorClient {

    @GetMapping("/buscador/existe")
    boolean existeItem(@RequestParam String itemId);
}