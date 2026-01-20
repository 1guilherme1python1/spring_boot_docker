package com.base.base.controller;

import com.base.base.custom_message.ErrorMessage;
import com.base.base.entity.Despesa;
import com.base.base.useCase.BuscarDespesaUseCase;
import com.base.base.useCase.CadastroDespesaUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/gestao")
@RestController
public class GestaoDespesaController {

    @Autowired
    CadastroDespesaUseCase cadastroDespesaUseCase;

    @Autowired
    BuscarDespesaUseCase buscarDespesaUseCase;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Despesa despesa){
        try{
            var result = cadastroDespesaUseCase.execute(despesa);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(new ErrorMessage(e.getMessage(), "Error"));
        }
    }

    @GetMapping("/getByEmail")
    public ResponseEntity<?> findByEmailAndDate(@RequestParam String email){
        try{
            var result = buscarDespesaUseCase.buscarPorEmail(email);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
