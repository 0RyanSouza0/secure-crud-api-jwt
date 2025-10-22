package com.br.mercado.rocha.familia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.br.mercado.rocha.familia.model.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {

    UserDetails findByEmail(String email);
}
