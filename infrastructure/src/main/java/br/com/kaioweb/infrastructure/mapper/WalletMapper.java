package br.com.kaioweb.infrastructure.mapper;

import br.com.kaioweb.core.domain.Wallet;
import br.com.kaioweb.infrastructure.entity.TransactionPinEntity;
import br.com.kaioweb.infrastructure.entity.UserEntity;
import br.com.kaioweb.infrastructure.entity.WalletEntity;
import org.springframework.stereotype.Component;

@Component
public class WalletMapper {
    public WalletEntity toWalletEntity(Wallet wallet, UserEntity userEntity, TransactionPinEntity transactionPinEntity){
        return new WalletEntity(
                wallet.getBalance(),
                userEntity,
                transactionPinEntity,
                wallet.getCreatedAt(),
                wallet.getUpdatedAt()
        );
    }
}
