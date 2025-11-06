package br.com.kaioweb.infrastructure.mapper;

import br.com.kaioweb.core.domain.TaxNumber;
import br.com.kaioweb.core.domain.User;
import br.com.kaioweb.infrastructure.dto.request.CreateUserRequest;
import br.com.kaioweb.infrastructure.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity toUserEntity(User user){
        return new UserEntity(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getTaxNumber().getValue(),
                user.getFullName(),
                user.getType(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public User toUser(CreateUserRequest createUserRequest) throws Exception {
        return new User(
            createUserRequest.email(),
                createUserRequest.password(),
                new TaxNumber(createUserRequest.taxNumber()),
                createUserRequest.fullName(),
                createUserRequest.type()

        );
    }

    public User toUser(UserEntity userEntity) throws Exception {
        return new User(
                userEntity.getId(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                new TaxNumber(userEntity.getTaxNumber()),
                userEntity.getFullName(),
                userEntity.getType(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()

        );
    }
}
