package br.com.kaioweb.gateway;

import br.com.kaioweb.core.domain.Transaction;

public interface UserNotificationGateway {
    Boolean notificate(Transaction transaction, String email);
}
