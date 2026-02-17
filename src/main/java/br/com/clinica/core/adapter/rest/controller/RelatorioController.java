package br.com.clinica.core.adapter.rest.controller;

import br.com.clinica.core.adapters.in.rest.RelatorioApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RelatorioController implements RelatorioApi {

    @Override
    public ResponseEntity<Void> relatoriosAtendimentosGet() {
        return ResponseEntity.ok().build();
    }
}
