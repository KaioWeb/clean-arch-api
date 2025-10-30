package br.com.kaioweb.usecase;

import br.com.kaioweb.core.domain.Transaction;
import br.com.kaioweb.core.exception.*;

import java.math.BigDecimal;

public interface TransferUseCase {
    Boolean transfer(String fromTaxNumber, String toTaxNumber, BigDecimal value, String pin) throws InternalServerErrorException, TransferException, NotFoundException, NotificationException, PinException;
}
