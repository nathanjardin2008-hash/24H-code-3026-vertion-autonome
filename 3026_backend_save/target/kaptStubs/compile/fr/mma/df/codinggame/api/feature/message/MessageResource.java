package fr.mma.df.codinggame.api.feature.message;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.CrossOrigin(origins = {"*"})
@org.springframework.web.bind.annotation.RequestMapping(value = {"/messages"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0017J(\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\b2\b\b\u0001\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0017J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000e0\bH\u0017J.\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u0016\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lfr/mma/df/codinggame/api/feature/message/MessageResource;", "", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "rabbitManagementService", "Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitManagementService;", "(Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitManagementService;)V", "create", "Lorg/springframework/http/ResponseEntity;", "", "", "message", "Lfr/mma/df/codinggame/api/feature/message/Message;", "getQueueMessages", "", "Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitMessageDto;", "queueName", "count", "", "listQueues", "Lfr/mma/df/codinggame/api/feature/rabbitmanagement/RabbitQueueDto;", "sendMessageToQueue", "userUUID", "3026-backend"})
public class MessageResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitManagementService rabbitManagementService = null;
    
    public MessageResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitManagementService rabbitManagementService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.String>> create(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.Message message) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/{userUUID}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.String>> sendMessageToQueue(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String userUUID, @org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.Message message) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/queues"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.List<fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitQueueDto>> listQueues() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/queues/{queueName}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.List<fr.mma.df.codinggame.api.feature.rabbitmanagement.RabbitMessageDto>> getQueueMessages(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String queueName, @org.springframework.web.bind.annotation.RequestParam(defaultValue = "50")
    int count) {
        return null;
    }
}