package com.casa.User.caseuserls.controller;

import com.casa.User.caseuserls.model.CasaGeminadaModel;
import com.casa.User.caseuserls.service.CasaGeminadaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("Casa/Geminada")
public class CasaGeminadaController {


        @Autowired
        private CasaGeminadaService casaGeminadaService;

        @GetMapping
        public List<CasaGeminadaModel> listarTodosOsUsuarios() {
            return casaGeminadaService.listarTodosOsUsuarios();
        }

        @PostMapping
        public CasaGeminadaModel criarUmNovoUsuario(@Valid @RequestBody
                                                        CasaGeminadaModel casaGeminadaModel) {
            return casaGeminadaService.criarUmNovoUsuario(casaGeminadaModel);
        }

        @PutMapping
        public CasaGeminadaModel AtualizarUsuario(@PathVariable Long id,
                                                      @Valid @RequestBody CasaGeminadaModel casaGeminadaModel ) {
            return casaGeminadaService.AtualizarUsuario(id, casaGeminadaModel);
        }

        @GetMapping("/{id}")
        public Optional<CasaGeminadaModel> buscarUsuarioPeloId(@ PathVariable Long id) {
            return casaGeminadaService.buscarUsuarioPeloId(id);
        }

        @DeleteMapping("/{id}")
        public void deletarUsuarioPeloId(@PathVariable Long id) {
            casaGeminadaService.deletarUsuarioPeloId(id);
        }
    }

