package com.casa.User.caseuserls.service;

import com.casa.User.caseuserls.exception.DuplicateResourceException;
import com.casa.User.caseuserls.exception.ResouceNotFaundException;
import com.casa.User.caseuserls.model.CasaTerreaModel;
import com.casa.User.caseuserls.repository.CasaTerreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasaTerreaService {

    @Autowired
    private CasaTerreaRepository casaTerreaRepository;

    public List<CasaTerreaModel> listarTodosOsUsuarios() {
        return casaTerreaRepository.findAll();
    }

    public CasaTerreaModel criarUmNovoUsuario(CasaTerreaModel casaTerreaModel) {
        if(casaTerreaRepository.existsByEmail(casaTerreaModel.getEmail())) {
            throw new DuplicateResourceException("Este Usuária já está cadastrado");
        }
        return casaTerreaRepository.save(casaTerreaModel);
    }

    public CasaTerreaModel AtualizarUsuario(Long id, CasaTerreaModel casaTerreaModel) {
        return casaTerreaRepository.findById(id)
                .map(user -> {
                    casaTerreaModel.setNome(user.getNome());
                    casaTerreaModel.setEmail(user.getEmail());
                    casaTerreaModel.setGenero(user.getGenero());
                    return casaTerreaRepository.save(user);
                })

                .orElseThrow(() -> new ResouceNotFaundException("Atualização não foi executada"));
    }

    public Optional<CasaTerreaModel> buscarUsuarioPeloId(Long id) {
        if(!casaTerreaRepository.existsById(id)) {
            throw new ResouceNotFaundException("Usuário não encontrado");
        }
        return casaTerreaRepository.findById(id);
    }

    public void deletarUsuarioPeloId(Long id) {
        casaTerreaRepository.deleteById(id);
    }
}
