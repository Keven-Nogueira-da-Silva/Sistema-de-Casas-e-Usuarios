package com.casa.User.caseuserls.service;

import com.casa.User.caseuserls.exception.DuplicateResourceException;
import com.casa.User.caseuserls.exception.ResouceNotFaundException;
import com.casa.User.caseuserls.model.CasaConteinerModel;
import com.casa.User.caseuserls.repository.CasaConteinerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasaConteinerService {

    @Autowired
    private CasaConteinerRepository casaConteinerRepository;

    public List<CasaConteinerModel> listarTodosOsUsuarios() {
        return casaConteinerRepository.findAll();
    }

    public CasaConteinerModel criarUmNovoUsuario(CasaConteinerModel casaConteinerModel) {
        if(casaConteinerRepository.existsByEmail(casaConteinerModel.getEmail())) {
            throw new DuplicateResourceException("Este Usuária já está cadastrado");
        }
        return casaConteinerRepository.save(casaConteinerModel);
    }

    public CasaConteinerModel AtualizarUsuario(Long id, CasaConteinerModel casaConteinerModel) {
        return casaConteinerRepository.findById(id)
                .map(user -> {
                    casaConteinerModel.setNome(user.getNome());
                    casaConteinerModel.setEmail(user.getEmail());
                    casaConteinerModel.setGenero(user.getGenero());
                    return casaConteinerRepository.save(user);
                })

                .orElseThrow(() -> new ResouceNotFaundException("Atualização não foi executada"));
    }

    public Optional<CasaConteinerModel> buscarUsuarioPeloId(Long id) {
        if(!casaConteinerRepository.existsById(id)) {
            throw new ResouceNotFaundException("Usuário não encontrado");
        }
        return casaConteinerRepository.findById(id);
    }

    public void deletarUsuarioPeloId(Long id) {
        casaConteinerRepository.deleteById(id);
    }
}
