package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.User;
import br.com.kaioweb.core.exception.EmailException;
import br.com.kaioweb.core.exception.InternalServerErrorException;
import br.com.kaioweb.core.exception.TaxNumberException;
import br.com.kaioweb.core.exception.TransactionPinException;

public interface CreateUserUseCase {
    void create(User user, String pin) throws TaxNumberException, EmailException, TransactionPinException, InternalServerErrorException;

}
