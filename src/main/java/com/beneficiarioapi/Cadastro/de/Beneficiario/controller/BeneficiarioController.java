package com.beneficiarioapi.Cadastro.de.Beneficiario.controller;

import org.springframework.web.bind.annotation.RestController;
import com.beneficiarioapi.Cadastro.de.Beneficiario.business.BeneficiarioService;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Beneficiario;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/beneficiario")
@RequiredArgsConstructor
public class BeneficiarioController {
    private final BeneficiarioService beneficiarioService;

    @PostMapping
    public ResponseEntity<Void> cadastrarBeneficiario(@RequestBody Beneficiario beneficiario) {
        beneficiarioService.cadastrarBeneficiario(beneficiario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Beneficiario> buscarBeneficiarioPorId(@RequestParam Long id) {
        return ResponseEntity.ok( beneficiarioService.buscarBeneficiarioPorId(id));
    }

    @DeleteMapping
     public ResponseEntity<Void> deleterBeneficiario(@RequestParam Long id) {
        beneficiarioService.removerBeneficiario(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarDadosBeneficiario(@RequestParam Long id, @RequestBody Beneficiario beneficiario) {
        beneficiarioService.atualizarBeneficiario(id, beneficiario);
        return ResponseEntity.ok().build();
    }
}
