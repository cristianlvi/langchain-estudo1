package com.cristianlvi.estudo.ai.langchain.config;


import com.cristianlvi.estudo.ai.langchain.ai.OrdersTools;
import com.cristianlvi.estudo.ai.langchain.ai.SupportAgent;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiConfig {

    @Value("${openapi.token}")
    private String tokenApi;

    /*
    Para usar o modelo gpt-6.2-sol é necessário ter o OpenAiResponsesChatModel.builder() no return do metodo chatModelConfig
     */
    //private static final String MODEL_NAME = "gpt-6.2-sol";
    private static final String MODEL_NAME = "gpt-4.1-mini";


    // Bean que cria o modelo que conversa com o LLM
    @Bean
    public ChatModel chatModelConfig(){
        return OpenAiChatModel.builder()
                .apiKey(tokenApi)
                .modelName(MODEL_NAME)
                .build();
    }

    // Bean que cria o Agente que sabe qual modelo usar e tem acesso aos metodos anotados com @Tools
    @Bean
    public SupportAgent aiServicesConfig(ChatModel chatModel, OrdersTools ordersTools){
        return AiServices.builder(SupportAgent.class)
                .chatModel(chatModel)
                .tools(ordersTools)
                .build();
    }

}
