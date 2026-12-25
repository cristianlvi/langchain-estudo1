package com.cristianlvi.estudo.ai.langchain;

import com.cristianlvi.estudo.ai.langchain.ai.OrdersTools;
import com.cristianlvi.estudo.ai.langchain.ai.SupportAgent;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiTesteController {

    private final OrdersTools ordersTools;
    private final SupportAgent supportAgent;

    public ApiTesteController(OrdersTools ordersTools, SupportAgent supportAgent) {
        this.ordersTools = ordersTools;
        this.supportAgent = supportAgent;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<String> getOrderStatus(@PathVariable String orderId){
        return ResponseEntity.ok(ordersTools.getOrderStatus(orderId));
    }


    @GetMapping(value = "/pergunta", consumes = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> getPergunta(@RequestBody String message){
        return ResponseEntity.ok(supportAgent.chat(message));
    }


}
