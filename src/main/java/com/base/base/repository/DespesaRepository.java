package com.base.base.repository;

import com.base.base.entity.Despesa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DespesaRepository extends JpaRepository<Despesa, UUID> {
    List<Despesa> findByEmail(String email);

    Page<Despesa> findByEmail(String email, Pageable pageable);
}
