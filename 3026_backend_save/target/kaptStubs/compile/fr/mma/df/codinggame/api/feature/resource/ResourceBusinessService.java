package fr.mma.df.codinggame.api.feature.resource;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J4\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\tH\u0016J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0016J$\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\tH\u0016J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\n0\t0\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "(Lfr/mma/df/codinggame/api/feature/message/MessageService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "mapResourceIdentifier", "", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeIdentifierEnum;", "addQty", "", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "type", "amount", "", "buildCosts", "costPers", "costA", "costB", "canAfford", "", "costs", "getQty", "payCost", "resolveResourceType", "playerResource", "identifier", "3026-backend"})
public class ResourceBusinessService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    private final org.slf4j.Logger logger = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum, java.util.Map<fr.mma.df.codinggame.api.core.enums.ResourceTypeIdentifierEnum, fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum>> mapResourceIdentifier = null;
    
    public ResourceBusinessService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resolveResourceType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum playerResource, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeIdentifierEnum identifier) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.Map<fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum, java.lang.Integer> buildCosts(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, int costPers, int costA, int costB) {
        return null;
    }
    
    public int getQty(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum type) {
        return 0;
    }
    
    /**
     * Ajoute une quantité à la ressource du type demandé pour le joueur, en respectant les limites de stockage
     */
    public void addQty(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum type, int amount) {
    }
    
    public boolean canAfford(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    java.util.Map<fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum, java.lang.Integer> costs) {
        return false;
    }
    
    public void payCost(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    java.util.Map<fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum, java.lang.Integer> costs) {
    }
}