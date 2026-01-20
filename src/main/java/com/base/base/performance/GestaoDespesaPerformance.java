package com.base.base.performance;

import com.base.base.entity.Despesa;
import com.base.base.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/gestao/performance")
@EnableCaching
public class GestaoDespesaPerformance {

    @Autowired
    DespesaRepository despesaRepository;

    @GetMapping("/sem-paginacao")
    public ResponseEntity<List<Despesa>> listaSemPaginacao(){
        long inicio = System.currentTimeMillis();
        var result = despesaRepository.findAll();
        long fim  = System.currentTimeMillis();

        System.out.println("Tempo (sem paginacao): "+(fim-inicio)+" ms");
        return ResponseEntity.ok(result);
    }

    @GetMapping("/com-paginacao")
    public ResponseEntity<Page<Despesa>> listaComPaginacao(String email, Pageable pageable){
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        var result = despesaRepository.findByEmail(email, pageable);
        stopWatch.stop();

        System.out.println("Tempo (com paginacao): "+(stopWatch.getTotalTimeMillis())+" ms");
        return ResponseEntity.ok(result);
    }

    @Cacheable(value = "gastosPorEmailCache", key = "#email + '-' + #pageable.pageNumber + '-' + #pageable.pageSize + '-'")
    @GetMapping("/com-cache/{email}")
    public ResponseEntity<Page<Despesa>> listaComCache(@PathVariable String email, Pageable pageable){
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        var result = despesaRepository.findByEmail(email, pageable);
        stopWatch.stop();

        System.out.println("Tempo (com paginacao): "+(stopWatch.getTotalTimeMillis())+" ms");
        return ResponseEntity.ok(result);
    }
}
