package com.beneficiarioapi.Cadastro.de.Beneficiario.business;

import org.springframework.stereotype.Service;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Beneficiario;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.entitys.Documento;
import com.beneficiarioapi.Cadastro.de.Beneficiario.infrastructure.repository.BeneficiarioRepository;

@Service
public class BeneficiarioService {
    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioService(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public void cadastrarBeneficiario(Beneficiario beneficiario) {
        for (Documento doc : beneficiario.getDocumentosBeneficiario()) {
            doc.setBeneficiario(beneficiario);
        }
        beneficiario.setDataInclusao(new java.sql.Date(System.currentTimeMillis()));
        beneficiarioRepository.saveAndFlush(beneficiario);
    }

    // criar uma exceção personalizada
    public Beneficiario buscarBeneficiarioPorId(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiário não encontrado"));
    }

    public void removerBeneficiario(Long id) {
        if (!beneficiarioRepository.existsById(id)) {
            throw new RuntimeException("Beneficiário com ID " + id + " não encontrado.");
        }
        beneficiarioRepository.deleteById(id);
    }

    public void atualizarBeneficiario(Long id, Beneficiario novosDados) {
        Beneficiario beneficiarioExistente = buscarBeneficiarioPorId(id);
        Beneficiario beneficiarioAtualizado = Beneficiario.builder()
                .id(beneficiarioExistente.getId())
                .nome(novosDados.getNome() != null ? novosDados.getNome() : beneficiarioExistente.getNome())
                .telefone(novosDados.getTelefone() != null ? novosDados.getTelefone()
                        : beneficiarioExistente.getTelefone())
                .dataInclusao(novosDados.getDataInclusao() != null ? novosDados.getDataInclusao()
                        : beneficiarioExistente.getDataInclusao())
                .dataNascimento(novosDados.getDataNascimento() != null ? novosDados.getDataNascimento()
                        : beneficiarioExistente.getDataNascimento())
                .dataAtualizacao(new java.sql.Date(System.currentTimeMillis()))
                .documentosBeneficiario(novosDados.getDocumentosBeneficiario() != null ? novosDados.getDocumentosBeneficiario()
                        : beneficiarioExistente.getDocumentosBeneficiario())
                .build();
        beneficiarioRepository.save(beneficiarioAtualizado);
    }
}
