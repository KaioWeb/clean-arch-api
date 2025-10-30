package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Transaction;

public interface CreateTransactionGateway {
    Transaction create(Transaction transaction);

}
