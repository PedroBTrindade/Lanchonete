package com.papois.lanchonete.repository;

import com.papois.lanchonete.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository - acesso a dados de CLIENTE.
 * O Spring Data JPA já implementa automaticamente save, findById,
 * findAll, deleteById, etc.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByEmail(String email);

    boolean existsByEmail(String email);
}
