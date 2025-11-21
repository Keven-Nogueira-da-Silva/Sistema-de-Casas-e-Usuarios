package com.casa.User.caseuserls.controller;

import com.casa.User.caseuserls.model.SobradoModel;
import com.casa.User.caseuserls.service.SobradoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("Casa/Sobrado")
public class SobradoController {


    @Autowired
    private SobradoService sobradoService;

    @GetMapping
    public List<SobradoModel> listarTodosOsUsuarios() {
        return sobradoService.listarTodosOsUsuarios();
    }

    @PostMapping
    public SobradoModel criarUmNovoUsuario(@Valid @RequestBody
                                             SobradoModel sobradoModel) {
        return sobradoService.criarUmNovoUsuario(sobradoModel);
    }

    @PutMapping
    public SobradoModel AtualizarUsuario(@PathVariable Long id,
                                            @Valid @RequestBody SobradoModel sobradoModel ) {
        return sobradoService.AtualizarUsuario(id, sobradoModel);
    }

    @GetMapping("/{id}")
    public Optional<SobradoModel> buscarUsuarioPeloId(@ PathVariable Long id) {
        return sobradoService.buscarUsuarioPeloId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuarioPeloId(@PathVariable Long id) {
        sobradoService.deletarUsuarioPeloId(id);
    }
}
