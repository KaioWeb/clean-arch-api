package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.Transaction;

public interface UserNotificationUseCase {
    Boolean notificate(Transaction transaction, String email);


}
