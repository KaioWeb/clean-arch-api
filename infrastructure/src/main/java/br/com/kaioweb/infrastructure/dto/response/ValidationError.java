package br.com.kaioweb.infrastructure.dto.response;

public record ValidationError(String field, String message) {
}
