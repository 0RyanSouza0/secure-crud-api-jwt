package com.br.mercado.rocha.familia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.br.mercado.rocha.familia.model.Users;
import com.br.mercado.rocha.familia.record.UsersDto;
import com.br.mercado.rocha.familia.repository.UsersRepository;

@Service
public class UsersService implements UserDetailsService {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usersRepository.findByEmail(username);

    }

    public List<Users> listAll() {
        try {
            return usersRepository.findAll();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }

    }

    public Users listUser(Long id) {
        return usersRepository.findById(id).orElseThrow(() -> new RuntimeException("User nao encontrado"));

    }

    public String updateUser(Long id, UsersDto data) {
        Optional<Users> userEntity = usersRepository.findById(id);
        if (userEntity.isPresent()) {

            Users userExistente = userEntity.get();
            userExistente.setEmail(data.email() != null ? data.email() : userExistente.getEmail());
            userExistente.setName(data.name() != null ? data.name() : userExistente.getName());

            if (data.password() != null && !data.password().isEmpty()) {

                var passwordEncode = passwordEncoder.encode(data.password());
                userExistente.setPassword(passwordEncode);
            }
            userExistente.setRole(data.roleUsers() != null ? data.roleUsers() : userExistente.getRole());
            usersRepository.save(userExistente);

            return "User updated";
        } else {
            return "User not found or not updated";
        }
    }

    public String deleteUser(Long id) {
        try {
            usersRepository.deleteById(id);
            return "User Deleted";
        } catch (Exception e) {
            return "User not found";
        }

    }

}
