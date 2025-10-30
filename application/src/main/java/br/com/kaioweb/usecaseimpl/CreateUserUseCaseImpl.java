package br.com.kaioweb.usecaseimpl;

import br.com.kaioweb.core.domain.TransactionPin;
import br.com.kaioweb.core.domain.User;
import br.com.kaioweb.core.domain.Wallet;
import br.com.kaioweb.core.exception.EmailException;
import br.com.kaioweb.core.exception.InternalServerErrorException;
import br.com.kaioweb.core.exception.TaxNumberException;
import br.com.kaioweb.core.exception.TransactionPinException;
import br.com.kaioweb.core.exception.enums.ErrorCodeEnum;
import br.com.kaioweb.gateway.CreateUserGateway;
import br.com.kaioweb.usecase.*;

import java.math.BigDecimal;

public class CreateUserUseCaseImpl implements CreateUserUseCase {
    private TaxNumberAvailableUseCase taxNumberAvailableUseCase;
    private EmailAvailableUseCase emailAvailableUseCase;
    private CreateUserGateway createUserGateway;


    public CreateUserUseCaseImpl(TaxNumberAvailableUseCase taxNumberAvailableUseCase, EmailAvailableUseCase emailAvailableUseCase, CreateUserGateway createUserGateway) {
        this.taxNumberAvailableUseCase = taxNumberAvailableUseCase;
        this.emailAvailableUseCase = emailAvailableUseCase;
        this.createUserGateway = createUserGateway;

    }


    @Override
    public void create(User user, String pin) throws TaxNumberException, EmailException, TransactionPinException, InternalServerErrorException {
        if(!taxNumberAvailableUseCase.taxNumberAvailable(user.getTaxNumber().getValue())){
            throw new TaxNumberException(ErrorCodeEnum.ON0002.getMessage(), ErrorCodeEnum.ON0002.getCode());
        }

        if(!emailAvailableUseCase.emailAvailableEmail(user.getEmail())){
            throw new EmailException(ErrorCodeEnum.ON0003.getMessage(), ErrorCodeEnum.ON0003.getCode());
        }

        if(!createUserGateway.create(user, new Wallet(new TransactionPin(pin), BigDecimal.ZERO, user))){
            throw new InternalServerErrorException(ErrorCodeEnum.ON0004.getMessage(), ErrorCodeEnum.ON0004.getCode());
        }
//        createWalletUseCase.create(new Wallet(BigDecimal.ZERO, userSaved));
//        createTransactionPinUseCase.create(new TransactionPin(userSaved, pin));

    }
}

