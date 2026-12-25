package com.cristianlvi.estudo.ai.langchain.ai;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class OrdersTools {

    @Tool("Retorna o status da entrega de um pedido pelo seu identificador")
    public String getOrderStatus(String orderId) {
        return "Order " + orderId + ": enviado, chega amanhã!";
    }

    @Tool("Cancela pedidos que ainda não saíram para entrega")
    public String cancelOrder(String orderId) {
        return "Order " + orderId + ": não pode ser cancelado, pois está para ser entregue.";
    }
}
