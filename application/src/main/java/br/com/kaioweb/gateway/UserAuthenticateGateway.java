package br.com.kaioweb.gateway;

public interface UserAuthenticateGateway  {
    Boolean authenticate(String username, String password);
}
