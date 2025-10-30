package br.com.kaioweb.infrastructure.service;

import br.com.kaioweb.gateway.TaxNumberAvailableGateway;
import br.com.kaioweb.infrastructure.repository.UserEntityRepository;
import org.springframework.stereotype.Service;

import static br.com.kaioweb.infrastructure.utils.Utilities.log;

@Service
public class TaxNumberAvailableGatewayImpl implements TaxNumberAvailableGateway {

    private UserEntityRepository userEntityRepository;

    public TaxNumberAvailableGatewayImpl(UserEntityRepository userEntityRepository) {
        this.userEntityRepository = userEntityRepository;
    }

    @Override
    public Boolean taxNumberAvailable(String taxnumber) {
        log.info("Inicio da verificação se o taxnumber ta disponivel");
        return !userEntityRepository.existsByTaxNumber(taxnumber);
    }
}
