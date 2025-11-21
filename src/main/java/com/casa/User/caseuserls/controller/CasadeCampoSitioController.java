package com.casa.User.caseuserls.controller;

import com.casa.User.caseuserls.model.CasaDeCampoSitioModel;
import com.casa.User.caseuserls.service.CasaDeCampoSitioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("Casa/CampoSitio")
public class CasadeCampoSitioController {


    @Autowired
    private CasaDeCampoSitioService casaDeCampoSitioService;

    @GetMapping
    public List<CasaDeCampoSitioModel> listarTodosOsUsuarios() {
        return casaDeCampoSitioService.listarTodosOsUsuarios();
    }

    @PostMapping("/Criar")
    public CasaDeCampoSitioModel criarUmNovoUsuario(@Valid @RequestBody
                                                 CasaDeCampoSitioModel casaDeCampoSitioModel) {
        return casaDeCampoSitioService.criarUmNovoUsuario(casaDeCampoSitioModel);
    }

    @PutMapping
    public CasaDeCampoSitioModel AtualizarUsuario(@PathVariable Long id,
                                               @Valid @RequestBody CasaDeCampoSitioModel casaDeCampoSitioModel ) {
        return casaDeCampoSitioService.AtualizarUsuario(id, casaDeCampoSitioModel);
    }

    @GetMapping("/{id}")
    public Optional<CasaDeCampoSitioModel> buscarUsuarioPeloId(@ PathVariable Long id) {
        return casaDeCampoSitioService.buscarUsuarioPeloId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuarioPeloId(@PathVariable Long id) {
        casaDeCampoSitioService.deletarUsuarioPeloId(id);
    }
}