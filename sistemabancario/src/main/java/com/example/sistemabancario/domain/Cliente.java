package com.example.sistemabancario.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "clientes", uniqueConstraints = {
    @UniqueConstraint(name = "uk_cliente_cpf", columnNames = "cpf"),
    @UniqueConstraint(name = "uk_cliente_email", columnNames = "email")
})
public class Cliente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 2, max = 120)
    private String nome;

    @NotBlank
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
    private String cpf;

    @NotBlank @Email @Size(max = 150)
    private String email;

    @Past
    private LocalDate dataNascimento;

    @NotBlank @Size(max = 255)
    private String endereco;

    @NotBlank @Size(min = 8, max = 20)
    private String telefone;

    @NotBlank @Size(min = 6, max = 100)
    private String senha;

    // getters e setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; } public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; } public void setCpf(String cpf) { this.cpf = cpf; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public LocalDate getDataNascimento() { return dataNascimento; } public void setDataNascimento(LocalDate d) { this.dataNascimento = d; }
    public String getEndereco() { return endereco; } public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getTelefone() { return telefone; } public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getSenha() { return senha; } public void setSenha(String senha) { this.senha = senha; }
}
