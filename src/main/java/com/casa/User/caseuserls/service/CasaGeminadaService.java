package com.casa.User.caseuserls.service;

import com.casa.User.caseuserls.exception.DuplicateResourceException;
import com.casa.User.caseuserls.exception.ResouceNotFaundException;
import com.casa.User.caseuserls.model.CasaGeminadaModel;
import com.casa.User.caseuserls.repository.CasaGeminadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CasaGeminadaService {

    @Autowired
    private CasaGeminadaRepository casaGeminadaRepository;

    public List<CasaGeminadaModel> listarTodosOsUsuarios() {
        return casaGeminadaRepository.findAll();
    }

    public CasaGeminadaModel criarUmNovoUsuario(CasaGeminadaModel casaGeminadaModel) {
        if(casaGeminadaRepository.existsByEmail(casaGeminadaModel.getEmail())) {
            throw new DuplicateResourceException("Este Usuária já está cadastrado");
        }
        return casaGeminadaRepository.save(casaGeminadaModel);
    }

    public CasaGeminadaModel AtualizarUsuario(Long id, CasaGeminadaModel casaGeminadaModel) {
        return casaGeminadaRepository.findById(id)
                .map(user -> {
                    casaGeminadaModel.setNome(user.getNome());
                    casaGeminadaModel.setEmail(user.getEmail());
                    casaGeminadaModel.setGenero(user.getGenero());
                    return casaGeminadaRepository.save(user);
                })

                .orElseThrow(() -> new ResouceNotFaundException("Atualização não foi executada"));
    }

    public Optional<CasaGeminadaModel> buscarUsuarioPeloId(Long id) {
        if(!casaGeminadaRepository.existsById(id)) {
            throw new ResouceNotFaundException("Usuário não encontrado");
        }
        return casaGeminadaRepository.findById(id);
    }

    public void deletarUsuarioPeloId(Long id) {
        casaGeminadaRepository.deleteById(id);
    }
}
