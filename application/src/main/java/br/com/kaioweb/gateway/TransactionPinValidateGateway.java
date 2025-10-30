package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.TransactionPin;


public interface TransactionPinValidateGateway {
    Boolean validate(TransactionPin transactionPin);
}
