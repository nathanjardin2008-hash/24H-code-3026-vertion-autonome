package fr.mma.df.codinggame.api.core.scheduled;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0017J\b\u0010\u0012\u001a\u00020\u0011H\u0017J\b\u0010\u0013\u001a\u00020\u0011H\u0017R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lfr/mma/df/codinggame/api/core/scheduled/ScheduledTasks;", "", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "resourceTheftService", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftService;", "resourceBusinessResource", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "parametersService", "Lfr/mma/df/codinggame/api/config/parameters/ParametersService;", "(Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftService;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/config/parameters/ParametersService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "attributeResources", "", "reloadParameters", "resolveTheftsAutomatically", "3026-backend"})
public class ScheduledTasks {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftService resourceTheftService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessResource = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ParametersService parametersService = null;
    private final org.slf4j.Logger logger = null;
    
    public ScheduledTasks(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftService resourceTheftService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessResource, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ParametersService parametersService) {
        super();
    }
    
    @org.springframework.scheduling.annotation.Scheduled(fixedRateString = "${codinggame.scheduled.resource}")
    @org.springframework.transaction.annotation.Transactional()
    public void attributeResources() {
    }
    
    @org.springframework.scheduling.annotation.Scheduled(fixedRate = 60000L)
    @org.springframework.transaction.annotation.Transactional()
    public void resolveTheftsAutomatically() {
    }
    
    /**
     * Recharge les paramètres du serveur toutes les minutes depuis la base de données
     */
    @org.springframework.scheduling.annotation.Scheduled(fixedRate = 60000L)
    public void reloadParameters() {
    }
}