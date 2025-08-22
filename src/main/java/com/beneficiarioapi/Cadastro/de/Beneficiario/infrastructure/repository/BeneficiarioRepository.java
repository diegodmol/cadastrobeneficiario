package com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Beneficiario;


public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {}
