package br.com.kaioweb.infrastructure.service;

import br.com.kaioweb.core.domain.TransactionPin;
import br.com.kaioweb.gateway.TransactionPinValidateGateway;
import br.com.kaioweb.infrastructure.repository.TransactionPinEntityRepository;

public class TransactionPinValidateGatewayImpl implements TransactionPinValidateGateway {

    private TransactionPinEntityRepository transactionPinEntityRepository;

    public TransactionPinValidateGatewayImpl(TransactionPinEntityRepository transactionPinEntityRepository) {
        this.transactionPinEntityRepository = transactionPinEntityRepository;
    }

    @Override
    public Boolean validate(TransactionPin transactionPin) {
        var transactionPinSaved = transactionPinEntityRepository.findById(transactionPin.getId());
        if (transactionPinSaved.isEmpty()) {
            return false;
        }
        if (transactionPinSaved.get().getPin() != transactionPin.getPin()) {
            return false;
        }
        return true;
    }
}