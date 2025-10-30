package br.com.kaioweb.infrastructure.dto.request;

import br.com.kaioweb.core.domain.enums.UserTypeEnum;

public record CreateUserRequest(String email, String password, String taxNumber, String fullName, UserTypeEnum type, String pin) {
}
