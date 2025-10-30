package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.core.exception.TransferException;

public interface TransactionValidateUseCase {
    Boolean validate(Transaction transaction) throws TransferException;
}
