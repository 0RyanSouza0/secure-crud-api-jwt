package com.br.mercado.rocha.familia.record;

import com.br.mercado.rocha.familia.enums.RoleUsers;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record UsersDto(@NotEmpty(message = "O nome é obrigatorio")
        String name, @NotEmpty(message = "O email é obrigatorio")
        String email, @NotEmpty(message = "A senha é obrigatorio")
        String password, @NotNull(message = "Role é obrigatório")

        RoleUsers roleUsers) {

}
