package fr.mma.df.codinggame.api.config.broker;

@org.springframework.context.annotation.Configuration()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0017J\b\u0010\n\u001a\u00020\u000bH\u0017J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\b\u0010\u0010\u001a\u00020\u0011H\u0017R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0012X\u0093\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lfr/mma/df/codinggame/api/config/broker/RabbitMqConfig;", "", "()V", "EXCHANGE_NAME", "", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "jacksonMessageConverter", "Lorg/springframework/amqp/support/converter/MessageConverter;", "mainExchange", "Lorg/springframework/amqp/core/FanoutExchange;", "rabbitAdmin", "Lorg/springframework/amqp/rabbit/core/RabbitAdmin;", "connectionFactory", "Lorg/springframework/amqp/rabbit/connection/ConnectionFactory;", "restTemplate", "Lorg/springframework/web/client/RestTemplate;", "3026-backend"})
public class RabbitMqConfig {
    @org.springframework.beans.factory.annotation.Value(value = "${exchange.main.name:test}")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String EXCHANGE_NAME = null;
    private final org.slf4j.Logger logger = null;
    
    public RabbitMqConfig() {
        super();
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.amqp.core.FanoutExchange mainExchange() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.amqp.support.converter.MessageConverter jacksonMessageConverter() {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.springframework.boot.autoconfigure.condition.ConditionalOnBean(value = {org.springframework.amqp.rabbit.connection.ConnectionFactory.class})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.amqp.rabbit.core.RabbitAdmin rabbitAdmin(@org.jetbrains.annotations.NotNull()
    org.springframework.amqp.rabbit.connection.ConnectionFactory connectionFactory) {
        return null;
    }
    
    @org.springframework.context.annotation.Bean()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.web.client.RestTemplate restTemplate() {
        return null;
    }
}