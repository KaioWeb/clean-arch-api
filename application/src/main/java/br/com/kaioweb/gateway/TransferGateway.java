package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Transaction;

public interface TransferGateway {
    Boolean transfer(Transaction transaction);
}
