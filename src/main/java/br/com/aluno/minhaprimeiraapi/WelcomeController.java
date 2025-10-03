package br.com.aluno.minhaprimeiraapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/boas-vindas")
    public String exibirMensagemDeBoasVindas() {
        return "Minha primeira aplicação Spring!";
    }

    @GetMapping("/aluno/{nome}")
    public String boasVindasPersonalizado(@PathVariable String nome){
        return "Olá, " + nome + "! Seja bem-vindo(a)!";
    }
}