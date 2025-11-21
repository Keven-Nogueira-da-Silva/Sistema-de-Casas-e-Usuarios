package com.casa.User.caseuserls.service;
import com.casa.User.caseuserls.exception.DuplicateResourceException;
import com.casa.User.caseuserls.exception.ResouceNotFaundException;
import com.casa.User.caseuserls.model.CasaDeCampoSitioModel;
import com.casa.User.caseuserls.repository.CasaDeCampoSitioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasaDeCampoSitioService {

    @Autowired
    private CasaDeCampoSitioRepository casaDeCampoSitioRepository;

    public List<CasaDeCampoSitioModel> listarTodosOsUsuarios() {
        return casaDeCampoSitioRepository.findAll();
    }

    public CasaDeCampoSitioModel criarUmNovoUsuario(CasaDeCampoSitioModel casaDeCampoSitioModel) {
        if(casaDeCampoSitioRepository.existsByEmail(casaDeCampoSitioModel.getEmail())) {
            throw new DuplicateResourceException("Este Usuária já está cadastrado");
        }
        return casaDeCampoSitioRepository.save(casaDeCampoSitioModel);
    }

    public CasaDeCampoSitioModel AtualizarUsuario(Long id, CasaDeCampoSitioModel casaDeCampoSitioModel) {
        return  casaDeCampoSitioRepository.findById(id)
                .map(user -> {
                    casaDeCampoSitioModel.setNome(user.getNome());
                    casaDeCampoSitioModel.setEmail(user.getEmail());
                    casaDeCampoSitioModel.setGenero(user.getGenero());
                    return casaDeCampoSitioRepository.save(user);
                })
                .orElseThrow(() -> new ResouceNotFaundException("Atualização não foi executada"));
    }

    public Optional<CasaDeCampoSitioModel> buscarUsuarioPeloId(Long id) {
        if(!casaDeCampoSitioRepository.existsById(id)) {
            throw new ResouceNotFaundException("Usuário não encontrado");
        }
        return casaDeCampoSitioRepository.findById(id);
    }

    public void deletarUsuarioPeloId(Long id) {
        casaDeCampoSitioRepository.deleteById(id);
    }
}
