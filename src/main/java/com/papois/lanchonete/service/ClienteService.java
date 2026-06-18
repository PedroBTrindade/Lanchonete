package com.papois.lanchonete.service;

import com.papois.lanchonete.exception.RecursoNaoEncontradoException;
import com.papois.lanchonete.model.Cliente;
import com.papois.lanchonete.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service - regras de negócio relacionadas ao Cliente.
 * Atende RF01 - Cadastrar clientes.
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrarCliente(Cliente cliente) {
        if (!cliente.dadosValidos()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório.");
        }
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Integer idCliente) {
        return clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Cliente não encontrado. id=" + idCliente));
    }

    public Cliente atualizarCliente(Integer idCliente, Cliente dadosAtualizados) {
        Cliente existente = buscarPorId(idCliente);
        existente.setNome(dadosAtualizados.getNome());
        existente.setTelefone(dadosAtualizados.getTelefone());
        existente.setEmail(dadosAtualizados.getEmail());
        return clienteRepository.save(existente);
    }

    public void removerCliente(Integer idCliente) {
        Cliente existente = buscarPorId(idCliente);
        clienteRepository.delete(existente);
    }
}
