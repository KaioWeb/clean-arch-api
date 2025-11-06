package br.com.kaioweb.infrastructure.service;

import br.com.kaioweb.core.domain.Wallet;
import br.com.kaioweb.gateway.FindWalletByTaxNumberGateway;
import br.com.kaioweb.infrastructure.mapper.WalletMapper;
import br.com.kaioweb.infrastructure.repository.WalletEntityRepository;

public class FindWalletByTaxNumberGatewayImpl implements FindWalletByTaxNumberGateway {

    private WalletEntityRepository walletEntityRepository;
    private WalletMapper walletMapper;

    public FindWalletByTaxNumberGatewayImpl(WalletEntityRepository walletEntityRepository, WalletMapper walletMapper) {
        this.walletEntityRepository = walletEntityRepository;
        this.walletMapper = walletMapper;
    }

    @Override
    public Wallet findByTaxNumber(String taxNumber) throws Exception {
        return walletMapper.toWallet(walletEntityRepository.findByUserEntityTaxNumber(taxNumber));
    }
}
