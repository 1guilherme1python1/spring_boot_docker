package com.base.base.performance;

import com.base.base.entity.Despesa;
import com.base.base.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class GestaoDeDespesaSeeder implements CommandLineRunner {

    @Autowired
    DespesaRepository despesaRepository;

    @Override
    public void run(String... args) throws Exception {

        List<Despesa> despesas = new ArrayList<>();
        System.out.println("iniciando geracao de seed");

        for(int i = 0; i <= 15000; i++){
            var despesa = new Despesa();
            despesa.setDescricao("descricao qualquer");
            despesa.setEmail("guilherme@gmail.com");
            despesa.setCategoria("lanche");
            despesa.setValor(BigDecimal.valueOf(10 + (i % 50)));
            despesa.setData(LocalDate.now().minusDays(i % 30));

            despesas.add(despesa);
        }

        despesaRepository.saveAll(despesas);
        System.out.println("finalizando geracao de seed");
    }
}
