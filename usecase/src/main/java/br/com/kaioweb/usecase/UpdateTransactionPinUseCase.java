package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.TransactionPin;

public interface UpdateTransactionPinUseCase {
    TransactionPin update(TransactionPin transactionPin);
}
