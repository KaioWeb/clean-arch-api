package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.TransactionPin;
import br.com.kaioweb.core.exception.PinException;
import br.com.kaioweb.core.exception.TransferException;

public interface TransactionPinValidateUseCase {
    Boolean validate(TransactionPin transactionPin) throws TransferException, PinException;
}
