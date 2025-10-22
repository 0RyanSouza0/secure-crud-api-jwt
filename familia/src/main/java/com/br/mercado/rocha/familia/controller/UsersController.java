package com.br.mercado.rocha.familia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.mercado.rocha.familia.model.Users;
import com.br.mercado.rocha.familia.record.AuthenticationDto;
import com.br.mercado.rocha.familia.record.UsersDto;
import com.br.mercado.rocha.familia.repository.UsersRepository;
import com.br.mercado.rocha.familia.service.TokenService;
import com.br.mercado.rocha.familia.service.UsersService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
public class UsersController {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private UsersService usersService;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<Users> registerUser(@RequestBody @Valid UsersDto data) {

        if (usersRepository.findByEmail(data.email()) != null) {
            return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
        }

        var passwordEncode = new BCryptPasswordEncoder().encode(data.password());

        Users user = new Users(
                data.name(),
                data.email(),
                passwordEncode,
                data.roleUsers()
        );

        return new ResponseEntity<>(usersRepository.save(user), HttpStatus.CREATED);
    }

    @Operation(description = "Logue como ADMIN ou USER")
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody @Valid AuthenticationDto data) {
        try {
            var userPassword = new UsernamePasswordAuthenticationToken(data.email(), data.password());
            var authentication = authenticationManager.authenticate(userPassword);
            var token = tokenService.generateToken((Users) authentication.getPrincipal());
            return new ResponseEntity<>(token, HttpStatus.OK);
        } catch (AuthenticationException ex) {
            return new ResponseEntity<>("Falha na autenticação: " + ex.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    @Operation(description = "Logue como ADMIN ")
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@RequestBody @Valid UsersDto data, @PathVariable Long id) {

        try {

            return new ResponseEntity<>(usersService.updateUser(id, data), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
        }

    }

    @Operation(description = "Logue como ADMIN ")
    @GetMapping("/list-all")
    public ResponseEntity<List<Users>> listUsers() {

        try {
            List<Users> userses = usersService.listAll();
            return new ResponseEntity<>(userses, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(description = "Logue como ADMIN ")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {

        try {

            return new ResponseEntity<>(usersService.deleteUser(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
