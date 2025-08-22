package com.beneficiarioapi.Cadastro.de.Beneficiario.business;

import java.util.List;
import org.springframework.stereotype.Service;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Documento;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.repository.DocumentoRepository;

@Service
public class DocumentoService {
    private final DocumentoRepository documentoRepository;
    public DocumentoService(DocumentoRepository documentoRepository) {
        this.documentoRepository = documentoRepository;
    }

    public List<Documento> listarDocumentosPorBeneficiario(Long beneficiarioId) {
        List<Documento> documentos = documentoRepository.findByBeneficiarioId(beneficiarioId);
        if (documentos.isEmpty()) {
            throw new RuntimeException("Nenhum documento encontrado para o beneficiário com ID " + beneficiarioId);
        }
        return documentos;
    }
}
