package com.example.MiniProjeto.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    @NotBlank
    private String cargo;

    @NotBlank (message = "O e-mail é obrigatório!")
    @Email (message = "E-mail inválido")
    @Column(unique = true)
    private String email;

    @NotNull
    @Positive
    private Double salario;

    public Funcionario(){}

}