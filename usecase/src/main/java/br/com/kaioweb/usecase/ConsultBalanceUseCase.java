package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.Wallet;

import java.math.BigDecimal;

public interface ConsultBalanceUseCase {
    BigDecimal consult(Wallet wallet);

}
