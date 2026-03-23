package fr.mma.df.codinggame.api.config.websocket;

@org.springframework.context.annotation.Configuration()
@org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/config/websocket/WebSocketConfig;", "Lorg/springframework/web/socket/config/annotation/WebSocketMessageBrokerConfigurer;", "()V", "configureMessageBroker", "", "config", "Lorg/springframework/messaging/simp/config/MessageBrokerRegistry;", "registerStompEndpoints", "registry", "Lorg/springframework/web/socket/config/annotation/StompEndpointRegistry;", "3026-backend"})
public class WebSocketConfig implements org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer {
    
    public WebSocketConfig() {
        super();
    }
    
    @java.lang.Override()
    public void configureMessageBroker(@org.jetbrains.annotations.NotNull()
    org.springframework.messaging.simp.config.MessageBrokerRegistry config) {
    }
    
    @java.lang.Override()
    public void registerStompEndpoints(@org.jetbrains.annotations.NotNull()
    org.springframework.web.socket.config.annotation.StompEndpointRegistry registry) {
    }
}