package br.com.kaioweb.usecaseimpl;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.gateway.UserNotificationGateway;
import br.com.kaioweb.usecase.UserNotificationUseCase;

public class UserNotificationUseCaseImpl implements UserNotificationUseCase {

    private UserNotificationGateway userNotificationGateway;

    @Override
    public Boolean notificate(Transaction transaction, String email) {
        return userNotificationGateway.notificate(transaction, email);
    }
}
