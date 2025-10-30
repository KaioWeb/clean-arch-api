package br.com.kaioweb.usecaseimpl;

import br.com.kaioweb.core.domain.Wallet;
import br.com.kaioweb.usecase.ConsultBalanceUseCase;

import java.math.BigDecimal;

public class ConsultBalanceUseCaseImpl implements ConsultBalanceUseCase {
    private ConsultBalanceUseCase consultBalanceUseCase;

    public ConsultBalanceUseCaseImpl(ConsultBalanceUseCase consultBalanceUseCase) {
        this.consultBalanceUseCase = consultBalanceUseCase;
    }

    @Override
    public BigDecimal consult(Wallet wallet) {
        return consultBalanceUseCase.consult(wallet);
    }
}
