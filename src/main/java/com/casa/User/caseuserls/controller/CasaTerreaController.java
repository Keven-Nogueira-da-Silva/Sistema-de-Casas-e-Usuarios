package com.casa.User.caseuserls.controller;

import com.casa.User.caseuserls.model.CasaTerreaModel;
import com.casa.User.caseuserls.service.CasaTerreaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("Casa/Terrea")
public class CasaTerreaController {


        @Autowired
        private CasaTerreaService casaTerreaService;

        @GetMapping
        public List<CasaTerreaModel> listarTodosOsUsuarios() {
            return casaTerreaService.listarTodosOsUsuarios();
        }

        @PostMapping
        public CasaTerreaModel criarUmNovoUsuario(@Valid @RequestBody
                                                    CasaTerreaModel casaTerreaModel) {
            return casaTerreaService.criarUmNovoUsuario(casaTerreaModel);
        }

        @PutMapping
        public CasaTerreaModel AtualizarUsuario(@PathVariable Long id,
                                                  @Valid @RequestBody CasaTerreaModel casaTerreaModel ) {
            return casaTerreaService.AtualizarUsuario(id, casaTerreaModel);
        }

        @GetMapping("/{id}")
        public Optional<CasaTerreaModel> buscarUsuarioPeloId(@ PathVariable Long id) {
            return casaTerreaService.buscarUsuarioPeloId(id);
        }

        @DeleteMapping("/{id}")
        public void deletarUsuarioPeloId(@PathVariable Long id) {
            casaTerreaService.deletarUsuarioPeloId(id);
        }
}
