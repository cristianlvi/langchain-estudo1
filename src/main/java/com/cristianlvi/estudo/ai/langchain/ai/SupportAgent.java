package com.cristianlvi.estudo.ai.langchain.ai;


import dev.langchain4j.service.SystemMessage;

public interface SupportAgent {

    @SystemMessage("Você é um agente de suporte de uma loja Online. Use as Tools para consultar e/ou cancelar os pedidos")
    String chat(String message);
}
