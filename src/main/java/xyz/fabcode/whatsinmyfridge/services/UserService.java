package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.ModifyPasswordRequest;
import xyz.fabcode.whatsinmyfridge.data.dtos.UserDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.UserMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.User;
import xyz.fabcode.whatsinmyfridge.data.repositories.UserRepository;

import java.util.Objects;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findFirstByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return userMapper.mapToDto(user);
    }

    public boolean modifyPassword(ModifyPasswordRequest request) {
        User actualUser = userRepository.findFirstByUsername(request.username());
        if (actualUser == null || !actualUser.isEnabled()) return false;
        if (!passwordEncoder.matches(request.currentPassword(), actualUser.getPasswordHash())) return false;
        if (!Objects.equals(request.newPassword(), request.newPasswordConfirm())) return false;
        actualUser.setPasswordHash(passwordEncoder.encode(request.newPassword()));
        userRepository.save(actualUser);
        return true;
    }
}
