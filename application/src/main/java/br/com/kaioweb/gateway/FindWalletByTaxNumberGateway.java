package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Wallet;

public interface FindWalletByTaxNumberGateway {
    Wallet findByTaxNumber(String taxNumber) throws Exception;
}
