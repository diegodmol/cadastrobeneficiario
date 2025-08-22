package com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Documento;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {

    List<Documento> findByBeneficiarioId(Long beneficiarioId);
}