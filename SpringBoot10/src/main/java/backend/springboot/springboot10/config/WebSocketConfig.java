package backend.springboot.springboot10.config;

import backend.springboot.springboot10.webflux.ChatHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;
import org.springframework.web.reactive.socket.server.support.WebSocketHandlerAdapter;

import java.util.Map;

@Configuration
public class WebSocketConfig {

    @Bean
    public HandlerMapping handlerMapping(ChatHandler chatHandler){
        // uri 와 handler를 mapping
        // -1 : order (낮은 숫자가 높은 우선순위)
        return new SimpleUrlHandlerMapping(Map.of("/chat", chatHandler), -1);
    }

    @Bean
    public WebSocketHandlerAdapter handlerAdapter() {
        return new WebSocketHandlerAdapter();
    }
}
