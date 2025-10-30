package br.com.kaioweb.infrastructure.config;

import br.com.kaioweb.gateway.CreateUserGateway;
import br.com.kaioweb.gateway.EmailAvailableGateway;
import br.com.kaioweb.gateway.TaxNumberAvailableGateway;
import br.com.kaioweb.usecase.CreateUserUseCase;
import br.com.kaioweb.usecase.EmailAvailableUseCase;
import br.com.kaioweb.usecase.TaxNumberAvailableUseCase;
import br.com.kaioweb.usecaseimpl.CreateUserUseCaseImpl;
import br.com.kaioweb.usecaseimpl.EmailAvailableUseCaseImpl;
import br.com.kaioweb.usecaseimpl.TaxNumberAvailableUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    public TaxNumberAvailableUseCase taxNumberAvailableUseCase(TaxNumberAvailableGateway taxNumberAvailableGateway){
        return new TaxNumberAvailableUseCaseImpl(taxNumberAvailableGateway);
    }

    @Bean
    public EmailAvailableUseCase emailAvailableUseCase(EmailAvailableGateway emailAvailableGateway){
        return new EmailAvailableUseCaseImpl(emailAvailableGateway);
    }

    @Bean
    public CreateUserUseCase createUserUseCase(TaxNumberAvailableUseCase taxNumberAvailableUseCase, EmailAvailableUseCase emailAvailableUseCase, CreateUserGateway createUserGateway){
        return new CreateUserUseCaseImpl(taxNumberAvailableUseCase, emailAvailableUseCase, createUserGateway);
    }
}
