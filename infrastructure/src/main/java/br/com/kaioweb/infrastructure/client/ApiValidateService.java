package br.com.kaioweb.infrastructure.client;

import br.com.kaioweb.infrastructure.client.dto.response.ApiValidateResponse;
import org.springframework.stereotype.Service;

@Service
public class ApiValidateService {
    private ApiValidationClient apiValidationClient;

    public ApiValidateService(ApiValidationClient apiValidationClient) {
        this.apiValidationClient = apiValidationClient;
    }

    public ApiValidateResponse validate(){
        try{
            return apiValidationClient.validate();
        }catch (Exception e){
            return null;
        }

    }
}
