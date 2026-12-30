package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.UserDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.User;

import java.util.Collections;
import java.util.List;

@Component
public class UserMapper {
    public UserDTO mapToDto(User user) {
        return UserDTO.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .uuid(user.getUuid())
                .passwordHash(user.getPasswordHash())
                .build();
    }

    public User mapToEntity(UserDTO userDTO) {
        User user = new User();
        user.setPasswordHash(userDTO.getPassword());
        user.setAuthorities(Collections.emptyList());
        user.setEmail(userDTO.getEmail());
        user.setEnabled(true);
        user.setUuid(userDTO.getUuid());
        user.setUsername(userDTO.getUsername());
        return user;
    }
}
