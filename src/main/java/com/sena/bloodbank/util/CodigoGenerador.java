package com.sena.bloodbank.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class CodigoGenerador {

    private final AtomicInteger secuencia = new AtomicInteger(0);
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public String generarCodigo() {
        String timestamp = LocalDateTime.now().format(formatter);
        int seq = secuencia.incrementAndGet() % 10000;
        return "DON-" + timestamp + String.format("%04d", seq);
    }
}