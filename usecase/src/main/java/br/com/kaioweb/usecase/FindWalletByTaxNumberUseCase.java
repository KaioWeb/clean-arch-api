package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.User;
import br.com.kaioweb.core.domain.Wallet;
import br.com.kaioweb.core.exception.NotFoundException;

public interface FindWalletByTaxNumberUseCase {
    Wallet findByTaxNumber(String taxNumber) throws NotFoundException;
}
