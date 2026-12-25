package com.cristianlvi.estudo.ai.langchain.ai;

import com.cristianlvi.estudo.ai.langchain.PedidosService;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrdersTools {

    private final PedidosService pedidosService;

    public OrdersTools(PedidosService pedidosService) {
        this.pedidosService = pedidosService;
    }

    @Tool("Retorna o status da entrega de um pedido pelo seu identificador e apresente seus detalhes")
    public Object getOrderStatus(String orderId) {
        var pedido = pedidosService.getPedidoById(Long.valueOf(orderId));

        return pedido;
    }

    @Tool("Cancela pedidos que ainda não saíram para entrega")
    public String cancelOrder(String orderId) {
        return "Order " + orderId + ": não pode ser cancelado, pois está para ser entregue.";
    }

    @Tool("Consulta todos os pedidos da base e mostra todas as informações da lista e apresente seus detalhes")
    public Object findByAllPedidos(){
        return pedidosService.getPedidos();
    }

    @Tool("Atualiza um pedido especifico por meio do ID e do Status que vai ser alterado")
    public String updateStatusPedido(Long id, String status) {
        pedidosService.updateStatusPedido(id, status);
        return "Pedido atualizado com sucesso!";
    }


}
