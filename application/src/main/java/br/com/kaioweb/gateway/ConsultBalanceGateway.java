package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Wallet;

import java.math.BigDecimal;

public interface ConsultBalanceGateway {
    BigDecimal consult(Wallet wallet);
}
