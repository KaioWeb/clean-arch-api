package br.com.kaioweb.infrastructure.repository;

import br.com.kaioweb.infrastructure.entity.WalletEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletEntityRepository extends JpaRepository<WalletEntity, Long> {

    WalletEntity findByUserEntityTaxNumber(String taxNumber);
}
