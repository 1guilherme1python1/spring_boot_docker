package com.base.base.useCase;

import com.base.base.entity.Despesa;
import com.base.base.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuscarDespesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public List<Despesa> buscarPorEmail(String email) throws Exception {
        var result = despesaRepository.findByEmail(email);
        if(result.isEmpty()){
            throw new Exception("Despesas vazia");
        }
        return result;
    }
}
