package br.com.kaioweb.infrastructure.controller;

import br.com.kaioweb.core.exception.TransactionPinException;
import br.com.kaioweb.infrastructure.dto.request.CreateUserRequest;
import br.com.kaioweb.infrastructure.dto.response.BaseResponse;
import br.com.kaioweb.infrastructure.mapper.UserMapper;
import br.com.kaioweb.usecase.CreateUserUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import static br.com.kaioweb.infrastructure.utils.Utilities.log;

@RestController
@RequestMapping("api/v1/user")
public class UserController {

    private CreateUserUseCase createUserUseCase;
    private UserMapper userMapper;

    public UserController(CreateUserUseCase createUserUseCase, UserMapper userMapper) {
        this.createUserUseCase = createUserUseCase;
        this.userMapper = userMapper;
    }

    @PostMapping("/createUser")
    public BaseResponse<String> createUser(@RequestBody CreateUserRequest createUserRequest) throws Exception, TransactionPinException {
        log.info("Inicio da criação do usuário::UserController");
        createUserUseCase.create(userMapper.toUser(createUserRequest), createUserRequest.pin());
        return BaseResponse.<String>builder().success(true).message("Usuário Criado com Sucesso").build();
    }
}
