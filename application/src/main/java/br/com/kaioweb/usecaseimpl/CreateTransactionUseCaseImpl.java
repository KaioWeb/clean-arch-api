package br.com.kaioweb.usecaseimpl;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.core.exception.TransferException;
import br.com.kaioweb.core.exception.enums.ErrorCodeEnum;
import br.com.kaioweb.gateway.CreateTransactionGateway;
import br.com.kaioweb.usecase.CreateTransactionUseCase;

public class CreateTransactionUseCaseImpl implements CreateTransactionUseCase {
    private CreateTransactionGateway createTransactionGateway;
    @Override
    public Transaction create(Transaction transaction) throws TransferException {
        var transactionSaved = createTransactionGateway.create(transaction);
        if(transactionSaved == null){
            throw new TransferException(ErrorCodeEnum.TR0003.getMessage(), ErrorCodeEnum.TR0003.getCode());
        }
        return transactionSaved;
    }
}
