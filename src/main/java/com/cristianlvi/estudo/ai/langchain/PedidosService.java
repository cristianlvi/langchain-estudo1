package com.cristianlvi.estudo.ai.langchain;

import com.cristianlvi.estudo.ai.langchain.domain.Pedido;
import com.cristianlvi.estudo.ai.langchain.exception.NotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidosService {

    private static final List<Pedido> PEDIDOS = List.of(new Pedido(1l, "Celular", "EM_PREPARACAO"),
            new Pedido(2l, "Televisao", "ROTA_DE_ENTREGA"),
            new Pedido(3l, "MONITOR", "ENTREGUE"));


    public List<Pedido> getPedidos(){
        return PEDIDOS;
    }

    public Pedido getPedidoById(Long id) {
        return PEDIDOS.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado para o ID " + id));
    }

    public void updateStatusPedido(Long id, String status) {
        Pedido pedido = getPedidoById(id);
        pedido.setStatusEntrega(status);
    }
}
