package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Transaction;

public interface TransactionValidateGateway {

    Boolean validate(Transaction transaction);
}
