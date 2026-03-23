package fr.mma.df.codinggame.api.feature.resourceTheft;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0012J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!H\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eH\u0016J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0017J1\u0010\'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001c2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+H\u0017\u00a2\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001cH\u0017R\u000e\u0010\u0012\u001a\u00020\u0013X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftService;", "", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "resourceTheftRepository", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftRepository;", "theftConfigService", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftConfigService;", "playerInsuranceRepository", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;", "playerInsuranceService", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "resourceTheftMapper", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftMapper;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "(Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftRepository;Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftConfigService;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftMapper;Lfr/mma/df/codinggame/api/feature/message/MessageService;)V", "applyInsuranceRefund", "", "victim", "Lfr/mma/df/codinggame/api/feature/player/Player;", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "amount", "", "findPendingTheftsToResolve", "", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheft;", "now", "Ljava/time/LocalDateTime;", "getPlayerThiefs", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftDto;", "resolveTheft", "theftId", "", "triggerAdminTheft", "victimId", "resolveDelayMinutes", "amountRatio", "", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;JLjava/lang/Double;)Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheft;", "triggerPlayerTheft", "moneySpent", "3026-backend"})
public class ResourceTheftService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftRepository resourceTheftRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftConfigService theftConfigService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService playerInsuranceService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftMapper resourceTheftMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    
    public ResourceTheftService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftRepository resourceTheftRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftConfigService theftConfigService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService playerInsuranceService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftMapper resourceTheftMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService) {
        super();
    }
    
    /**
     * Applique le remboursement de l'assurance à la victime si elle en possède une
     * couvrant le risque RESOURCE_THEFT.
     * Le remboursement est proportionnel au taux de couverture de l'assurance.
     */
    private void applyInsuranceRefund(fr.mma.df.codinggame.api.feature.player.Player victim, fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long amount) {
    }
    
    /**
     * Déclenche un vol de ressources initié par un administrateur.
     * Permet de tester le système ou de créer des événements de jeu.
     * Le ratio de vol peut être forcé ou calculé automatiquement.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft triggerAdminTheft(@org.jetbrains.annotations.NotNull()
    java.lang.String victimId, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long resolveDelayMinutes, @org.jetbrains.annotations.Nullable()
    java.lang.Double amountRatio) {
        return null;
    }
    
    /**
     * Déclenche un vol de ressources initié par un joueur contre un autre.
     * Le joueur attaquant dépense de l'argent pour augmenter son taux de succès.
     * La victime est automatiquement le joueur ayant le plus de ressources du type ciblé.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft triggerPlayerTheft(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long moneySpent) {
        return null;
    }
    
    /**
     * Résout un vol en attente une fois le délai écoulé.
     * Si le vol réussit : les ressources sont retirées à la victime et ajoutées à l'attaquant.
     * Si le vol échoue : rien ne se passe.
     * Dans tous les cas, l'assurance de la victime est vérifiée pour un éventuel remboursement.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft resolveTheft(@org.jetbrains.annotations.NotNull()
    java.lang.String theftId) {
        return null;
    }
    
    /**
     * Retourne la liste des vols en attente dont le délai de résolution est écoulé.
     * Utilisé par le scheduler pour résoudre automatiquement les vols.
     */
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft> findPendingTheftsToResolve(@org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime now) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftDto> getPlayerThiefs() {
        return null;
    }
}