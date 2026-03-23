package fr.mma.df.codinggame.api.feature.player;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001Be\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\u0002\u0010\u001dJ\u001f\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010%H\u0016\u00a2\u0006\u0002\u0010&J \u0010\'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020%H\u0016J\b\u0010,\u001a\u00020\"H\u0016J \u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0016J\u0018\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u00042\u0006\u0010$\u001a\u000205H\u0016J\u0018\u00106\u001a\u00020\u00022\u0006\u00107\u001a\u0002002\u0006\u0010.\u001a\u00020\u0004H\u0012J\b\u00108\u001a\u00020\u0003H\u0016J\b\u00109\u001a\u00020\u0002H\u0016J\b\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020\u0004H\u0012J\b\u0010>\u001a\u00020\"H\u0017J\u001f\u0010?\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010%H\u0016\u00a2\u0006\u0002\u0010&R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n  *\u0004\u0018\u00010\u001f0\u001fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006@"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/player/Player;", "Lfr/mma/df/codinggame/api/feature/player/PlayerDto;", "", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/player/PlayerMapper;", "mapService", "Lfr/mma/df/codinggame/api/feature/map/MapService;", "playerMapperLite", "Lfr/mma/df/codinggame/api/feature/player/PlayerMapperLite;", "discoveredIslandsService", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsService;", "islandMapperLite", "Lfr/mma/df/codinggame/api/feature/island/IslandMapperLite;", "signUpCodeService", "Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "serverParameters", "Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "transactionTemplate", "Lorg/springframework/transaction/support/TransactionTemplate;", "storageRepository", "Lfr/mma/df/codinggame/api/feature/storage/StorageRepository;", "storageLevelRepository", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;", "(Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/player/PlayerMapper;Lfr/mma/df/codinggame/api/feature/map/MapService;Lfr/mma/df/codinggame/api/feature/player/PlayerMapperLite;Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsService;Lfr/mma/df/codinggame/api/feature/island/IslandMapperLite;Lfr/mma/df/codinggame/api/feature/signupCode/SignUpCodeService;Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;Lorg/springframework/transaction/support/TransactionTemplate;Lfr/mma/df/codinggame/api/feature/storage/StorageRepository;Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "addMoney", "", "player", "amount", "", "(Lfr/mma/df/codinggame/api/feature/player/Player;Ljava/lang/Integer;)V", "addShipToPlayer", "id", "ship", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "quantity", "computePlayerQuotient", "create", "signUpCode", "playerSignUpInfo", "Lfr/mma/df/codinggame/api/feature/player/PlayerRegistrationDTO;", "isAdminAccount", "", "creditMoney", "idPlayer", "", "fromRegistrationDTO", "dto", "getAuthenticatedPlayer", "getAuthenticatedPlayerEntity", "getLeastRepresentedResource", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "isUsernameTaken", "name", "migrateMainResource", "spendMoney", "3026-backend"})
public class PlayerService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.player.Player, fr.mma.df.codinggame.api.feature.player.PlayerDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.map.MapService mapService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerMapperLite playerMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsService discoveredIslandsService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandMapperLite islandMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signUpCodeService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters = null;
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.transaction.support.TransactionTemplate transactionTemplate = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storage.StorageRepository storageRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository storageLevelRepository = null;
    private final org.slf4j.Logger logger = null;
    
    public PlayerService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapService mapService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerMapperLite playerMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsService discoveredIslandsService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandMapperLite islandMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.signupCode.SignUpCodeService signUpCodeService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters, @org.jetbrains.annotations.NotNull()
    org.springframework.transaction.support.TransactionTemplate transactionTemplate, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageRepository storageRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository storageLevelRepository) {
        super(null, null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String create(@org.jetbrains.annotations.NotNull()
    java.lang.String signUpCode, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRegistrationDTO playerSignUpInfo, boolean isAdminAccount) {
        return null;
    }
    
    private fr.mma.df.codinggame.api.feature.player.Player fromRegistrationDTO(fr.mma.df.codinggame.api.feature.player.PlayerRegistrationDTO dto, java.lang.String signUpCode) {
        return null;
    }
    
    private boolean isUsernameTaken(java.lang.String name) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.PlayerDto getAuthenticatedPlayer() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.Player getAuthenticatedPlayerEntity() {
        return null;
    }
    
    public void addShipToPlayer(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship, int quantity) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getLeastRepresentedResource() {
        return null;
    }
    
    public void computePlayerQuotient() {
    }
    
    /**
     * Crédite de l'argent au joueur
     */
    public void addMoney(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    java.lang.Integer amount) {
    }
    
    public void creditMoney(@org.jetbrains.annotations.NotNull()
    java.lang.String idPlayer, float amount) {
    }
    
    /**
     * Débite de l'argent au joueur, sans jamais descendre en dessous de 0.
     */
    public void spendMoney(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    java.lang.Integer amount) {
    }
    
    /**
     * Migration pour les anciens joueurs qui n'ont pas de mainResource définie et/ou qui n'ont pas toutes les ressources initialisées.
     */
    @jakarta.annotation.PostConstruct()
    public void migrateMainResource() {
    }
}