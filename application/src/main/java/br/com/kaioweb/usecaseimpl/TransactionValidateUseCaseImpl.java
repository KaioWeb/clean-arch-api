package br.com.kaioweb.usecaseimpl;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.core.exception.TransferException;
import br.com.kaioweb.core.exception.enums.ErrorCodeEnum;
import br.com.kaioweb.gateway.TransactionValidateGateway;
import br.com.kaioweb.usecase.TransactionValidateUseCase;

public class TransactionValidateUseCaseImpl implements TransactionValidateUseCase {
    private TransactionValidateGateway transactionValidateGateway;

    public TransactionValidateUseCaseImpl(TransactionValidateGateway transactionValidateGateway) {
        this.transactionValidateGateway = transactionValidateGateway;
    }

    @Override
    public Boolean validate(Transaction transaction) throws TransferException {
        if(!transactionValidateGateway.validate(transaction)){
            throw new TransferException(ErrorCodeEnum.TR0004.getMessage(), ErrorCodeEnum.TR0004.getCode());
        }
        return true;
    }
}
