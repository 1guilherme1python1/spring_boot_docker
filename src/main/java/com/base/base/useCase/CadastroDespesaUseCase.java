package com.base.base.useCase;

import com.base.base.entity.Despesa;
import com.base.base.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CadastroDespesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public Despesa execute(Despesa despesa){
        if(despesa.getCategoria() == null || despesa.getData() == null ||
        despesa.getDescricao() == null || despesa.getEmail() == null){
            throw new IllegalArgumentException("Preencher todos os campos");
        }
        return despesaRepository.save(despesa);
    }
}
