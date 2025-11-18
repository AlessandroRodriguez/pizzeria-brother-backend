package com.pizzeria.backend.dto;

public class LoginResponse {

    private boolean success;
    private String message;
    private Object usuario;

    public LoginResponse(boolean success, String message, Object usuario) {
        this.success = success;
        this.message = message;
        this.usuario = usuario;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Object getUsuario() {
        return usuario;
    }
}
