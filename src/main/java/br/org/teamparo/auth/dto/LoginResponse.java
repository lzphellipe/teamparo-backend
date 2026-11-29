package br.org.teamparo.auth.dto;

public record LoginResponse(String token, UserDto user) { }
