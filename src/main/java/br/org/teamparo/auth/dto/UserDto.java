package br.org.teamparo.auth.dto;

import java.util.List;

public record UserDto(String username, List<String> roles) { }
