package fr.mma.df.codinggame.api.feature.rabbitmanagement;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0012J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitManagementService;", "", "rabbitManagementRestTemplate", "Lorg/springframework/web/client/RestTemplate;", "rabbitHost", "", "rabbitAdminUsername", "rabbitAdminPassword", "managementPort", "", "scheme", "restTemplate", "(Lorg/springframework/web/client/RestTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lorg/springframework/web/client/RestTemplate;)V", "listType", "Lorg/springframework/core/ParameterizedTypeReference;", "", "Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitQueueDto;", "getMessagesFromQueue", "Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitMessageDto;", "queueName", "count", "headers", "Lorg/springframework/http/HttpHeaders;", "listQueues", "3026-backend"})
public class RabbitManagementService {
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.web.client.RestTemplate rabbitManagementRestTemplate = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitHost = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitAdminUsername = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String rabbitAdminPassword = null;
    private final int managementPort = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String scheme = null;
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.web.client.RestTemplate restTemplate = null;
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.core.ParameterizedTypeReference<java.util.List<fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitQueueDto>> listType = null;
    
    public RabbitManagementService(@org.jetbrains.annotations.NotNull()
    org.springframework.web.client.RestTemplate rabbitManagementRestTemplate, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.host}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitHost, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.username}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitAdminUsername, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.password}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String rabbitAdminPassword, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.management.port:15672}")
    int managementPort, @org.springframework.beans.factory.annotation.Value(value = "${spring.rabbitmq.management.scheme:http}")
    @org.jetbrains.annotations.NotNull()
    java.lang.String scheme, @org.jetbrains.annotations.NotNull()
    org.springframework.web.client.RestTemplate restTemplate) {
        super();
    }
    
    private org.springframework.http.HttpHeaders headers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitQueueDto> listQueues() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitMessageDto> getMessagesFromQueue(@org.jetbrains.annotations.NotNull()
    java.lang.String queueName, int count) {
        return null;
    }
}