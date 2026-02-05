package com.sistema.crm_backend.repository;

import com.sistema.crm_backend.entity.Telefono;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ITelefonoRepository extends JpaRepository<Telefono, UUID> {
}
