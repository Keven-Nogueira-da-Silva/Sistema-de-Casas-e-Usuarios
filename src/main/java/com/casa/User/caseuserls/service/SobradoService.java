package com.casa.User.caseuserls.service;

import com.casa.User.caseuserls.exception.DuplicateResourceException;
import com.casa.User.caseuserls.exception.ResouceNotFaundException;
import com.casa.User.caseuserls.model.SobradoModel;
import com.casa.User.caseuserls.repository.SobradoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SobradoService {

    @Autowired
    private SobradoRepository sobradoRepository;

    public List<SobradoModel> listarTodosOsUsuarios() {
        return sobradoRepository.findAll();
    }

    public SobradoModel criarUmNovoUsuario(SobradoModel sobradoModel) {
        if(sobradoRepository.existsByEmail(sobradoModel.getEmail())) {
            throw new DuplicateResourceException("Este Usuária já está cadastrado");
        }
        return sobradoRepository.save(sobradoModel);
    }

    public SobradoModel AtualizarUsuario(Long id, SobradoModel sobradoModel) {
        return sobradoRepository.findById(id)
                .map(user -> {
                    sobradoModel.setNome(user.getNome());
                    sobradoModel.setEmail(user.getEmail());
                    sobradoModel.setGenero(user.getGenero());
                    return sobradoRepository.save(user);
                })

                .orElseThrow(() -> new ResouceNotFaundException("Atualização não foi executada"));
    }

    public Optional<SobradoModel> buscarUsuarioPeloId(Long id) {
        if(!sobradoRepository.existsById(id)) {
            throw new ResouceNotFaundException("Usuário não encontrado");
        }
        return sobradoRepository .findById(id);
    }

    public void deletarUsuarioPeloId(Long id) {
        sobradoRepository.deleteById(id);
    }
}

