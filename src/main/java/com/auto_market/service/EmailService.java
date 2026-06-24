package com.auto_market.service;

public interface EmailService {
    void enviarCorreo(String destinatario, String asunto, String mensaje);
}