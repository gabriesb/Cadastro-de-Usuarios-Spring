package com.example.sistemabancario.repository;

import com.example.sistemabancario.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
