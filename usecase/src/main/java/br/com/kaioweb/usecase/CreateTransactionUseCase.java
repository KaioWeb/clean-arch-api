package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.core.exception.TransferException;

public interface CreateTransactionUseCase {
    Transaction create(Transaction transaction) throws TransferException;
}
