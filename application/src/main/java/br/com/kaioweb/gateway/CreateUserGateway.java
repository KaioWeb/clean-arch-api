package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.TransactionPin;
import br.com.kaioweb.core.domain.User;
import br.com.kaioweb.core.domain.Wallet;

public interface CreateUserGateway {
    Boolean create(User user, Wallet wallet);
}
