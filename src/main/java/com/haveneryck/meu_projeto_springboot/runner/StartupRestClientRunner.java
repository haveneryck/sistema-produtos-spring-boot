package com.haveneryck.meu_projeto_springboot.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.haveneryck.meu_projeto_springboot.model.Produto;

import java.util.Arrays;
import java.util.List;

@Component
@Profile("!test") // Não executa durante os testes automáticos
public class StartupRestClientRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("RestClient sendo executado");

        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:8080/produtos"; //URL da sua API

        Produto[] produtosArray = restTemplate.getForObject(url, Produto[].class);
        List<Produto> produtos = Arrays.asList(produtosArray);

        produtos.forEach(produto -> System.out.println("ID:" + produto.getId() + produto.getNome() + ": " + produto.getPreco()));
    }
}
