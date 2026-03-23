package fr.mma.df.codinggame.api.feature.message;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001BS\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u000eJ\'\u0010\u0013\u001a\u00020\u0014\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u0002H\u0015H\u0016\u00a2\u0006\u0002\u0010\u0019J/\u0010\u0013\u001a\u00020\u0014\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u0002H\u0015H\u0016\u00a2\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010\'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010\'\u001a\u00020(H\u0016J\u0018\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u000b8\u0012X\u0093D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lfr/mma/df/codinggame/api/feature/message/MessageService;", "", "rabbitTemplate", "Lorg/springframework/amqp/rabbit/core/RabbitTemplate;", "rabbitAdmin", "Lorg/springframework/amqp/rabbit/core/RabbitAdmin;", "fanoutExchange", "Lorg/springframework/amqp/core/FanoutExchange;", "restTemplate", "Lorg/springframework/web/client/RestTemplate;", "rabbitHost", "", "rabbitAdminUsername", "rabbitAdminPassword", "(Lorg/springframework/amqp/rabbit/core/RabbitTemplate;Lorg/springframework/amqp/rabbit/core/RabbitAdmin;Lorg/springframework/amqp/core/FanoutExchange;Lorg/springframework/web/client/RestTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "mainExchangeName", "publishMessage", "", "T", "messageType", "Lfr/mma/df/codinggame/api/feature/message/MessageType;", "content", "(Lfr/mma/df/codinggame/api/feature/message/MessageType;Ljava/lang/Object;)V", "playerId", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/message/MessageType;Ljava/lang/Object;)V", "publishOfferMessage", "offre", "Lfr/mma/df/codinggame/api/feature/offre/OffreDto;", "publishPurchaseMessage", "purchase", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseDto;", "publishRemoveOfferMessage", "publishTheftMessage", "theft", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheft;", "sendMessageToExchange", "message", "Lfr/mma/df/codinggame/api/feature/message/Message;", "sendMessageToQueue", "userUUID", "setupRabbitMQUser", "playerName", "3026-backend"})
public class MessageService {
    @org.jetbrains.annotations.Nullable()
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate = null;
    @org.jetbrains.annotations.Nullable()
    private final org.springframework.amqp.rabbit.core.RabbitAdmin rabbitAdmin = null;
    @org.jetbrains.annotations.Nullable()
    private final org.springframework.amqp.core.FanoutExchange fanoutExchange = null;
    @org.jetbrains.annotations.Nullable()
    private final org.springframework.web.client.RestTemplate restTemplate = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitHost = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitAdminUsername = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitAdminPassword = null;
    @org.springframework.beans.factory.annotation.Value(value = "${exchange.main.name:test}")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String mainExchangeName = "";
    private final org.slf4j.Logger logger = null;
    
    public MessageService(@org.springframework.beans.factory.annotation.Autowired(required = false)
    @org.jetbrains.annotations.Nullable()
    org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate, @org.springframework.beans.factory.annotation.Autowired(required = false)
    @org.jetbrains.annotations.Nullable()
    org.springframework.amqp.rabbit.core.RabbitAdmin rabbitAdmin, @org.springframework.beans.factory.annotation.Autowired(required = false)
    @org.jetbrains.annotations.Nullable()
    org.springframework.amqp.core.FanoutExchange fanoutExchange, @org.springframework.beans.factory.annotation.Autowired(required = false)
    @org.jetbrains.annotations.Nullable()
    org.springframework.web.client.RestTemplate restTemplate, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.host:localhost}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitHost, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.username:guest}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitAdminUsername, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.password:guest}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitAdminPassword) {
        super();
    }
    
    public void sendMessageToExchange(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.Message message) {
    }
    
    public void sendMessageToQueue(@org.jetbrains.annotations.NotNull()
    java.lang.String userUUID, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.Message message) {
    }
    
    public void publishOfferMessage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreDto offre) {
    }
    
    public void publishRemoveOfferMessage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreDto offre) {
    }
    
    public void publishPurchaseMessage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseDto purchase) {
    }
    
    public void publishTheftMessage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft theft) {
    }
    
    public <T extends java.lang.Object>void publishMessage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageType messageType, @org.jetbrains.annotations.NotNull()
    T content) {
    }
    
    public <T extends java.lang.Object>void publishMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageType messageType, @org.jetbrains.annotations.NotNull()
    T content) {
    }
    
    public void setupRabbitMQUser(@org.jetbrains.annotations.NotNull()
    java.lang.String playerName, @org.jetbrains.annotations.NotNull()
    java.lang.String playerId) {
    }
}