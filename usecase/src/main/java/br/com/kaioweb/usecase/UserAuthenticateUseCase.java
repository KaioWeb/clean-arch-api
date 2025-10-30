package br.com.kaioweb.usecase;

import br.com.kaioweb.core.exception.AuthenticateException;

public interface UserAuthenticateUseCase {
    Boolean authenticate(String username, String password) throws AuthenticateException;

}
