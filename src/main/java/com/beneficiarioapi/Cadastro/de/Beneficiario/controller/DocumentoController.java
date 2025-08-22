package com.beneficiarioapi.Cadastro.de.Beneficiario.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.beneficiarioapi.Cadastro.de.Beneficiario.business.DocumentoService;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Documento;

@RestController
@RequestMapping("/documento")
public class DocumentoController {

    private final DocumentoService documentoService;

    public DocumentoController(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @GetMapping()
    public ResponseEntity<List<Documento>> listarPorBeneficiario(@RequestParam Long id) {
        List<Documento> documentos = documentoService.listarDocumentosPorBeneficiario(id);
        return ResponseEntity.ok(documentos);
    }
}