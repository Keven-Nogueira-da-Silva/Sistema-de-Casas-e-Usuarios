package com.casa.User.caseuserls.controller;

import com.casa.User.caseuserls.model.CasaConteinerModel;
import com.casa.User.caseuserls.service.CasaConteinerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("Casa/Conteiner")
public class CasaConteinerController {


    @Autowired
    private CasaConteinerService casaConteinerService;

    @GetMapping
    public List<CasaConteinerModel> listarTodosOsUsuarios() {
        return casaConteinerService.listarTodosOsUsuarios();
    }

    @PostMapping("/Criar")
    public CasaConteinerModel criarUmNovoUsuario(@Valid @RequestBody
                                                 CasaConteinerModel casaConteinerModel) {
        return casaConteinerService.criarUmNovoUsuario(casaConteinerModel);
    }

    @PutMapping
    public CasaConteinerModel AtualizarUsuario(@PathVariable Long id,
                                               @Valid @RequestBody CasaConteinerModel casaConteinerModel ) {
        return casaConteinerService.AtualizarUsuario(id, casaConteinerModel);
    }

    @GetMapping("/{id}")
    public Optional<CasaConteinerModel> buscarUsuarioPeloId(@ PathVariable Long id) {
        return casaConteinerService.buscarUsuarioPeloId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuarioPeloId(@PathVariable Long id) {
        casaConteinerService.deletarUsuarioPeloId(id);
    }
}