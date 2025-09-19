package com.example.sistemabancario.service;

import com.example.sistemabancario.domain.Cliente;
import com.example.sistemabancario.dto.ClienteDTO;
import com.example.sistemabancario.infra.ResourceNotFoundException;
import com.example.sistemabancario.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    private ClienteDTO toDTO(Cliente c) {
        return new ClienteDTO(
                c.getId(), c.getNome(), c.getCpf(), c.getEmail(),
                c.getDataNascimento(), c.getEndereco(), c.getTelefone()
        );
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> listarClientes() {
        return repo.findAll().stream().map(this::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ClienteDTO buscarPorId(Long id) {
        var cliente = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente " + id + " não encontrado"));
        return toDTO(cliente);
    }

    @Transactional
    public ClienteDTO criarCliente(Cliente cliente) {
        var salvo = repo.save(cliente);
        return toDTO(salvo);
    }

    @Transactional
    public ClienteDTO atualizarCliente(Long id, Cliente dados) {
        var c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente " + id + " não encontrado"));
        c.setNome(dados.getNome());
        c.setCpf(dados.getCpf());
        c.setEmail(dados.getEmail());
        c.setDataNascimento(dados.getDataNascimento());
        c.setEndereco(dados.getEndereco());
        c.setTelefone(dados.getTelefone());
        c.setSenha(dados.getSenha());
        return toDTO(c);
    }

    @Transactional
    public void excluirCliente(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Cliente " + id + " não encontrado");
        repo.deleteById(id);
    }
}
