package fr.mma.df.codinggame.api.feature.ship;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 [2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001[B\u00b5\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010\'\u001a\u00020(\u0012\u0006\u0010)\u001a\u00020*\u0012\u0006\u0010+\u001a\u00020,\u0012\u0006\u0010-\u001a\u00020.\u0012\u0006\u0010/\u001a\u000200\u00a2\u0006\u0002\u00101J\u001e\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0012J\n\u0010<\u001a\u0004\u0018\u00010\u0004H\u0016J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u0010@\u001a\u00020AH\u0016J%\u0010B\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010C\u001a\u00020;2\b\u0010D\u001a\u0004\u0018\u00010EH\u0012\u00a2\u0006\u0002\u0010FJ\u0018\u0010G\u001a\u00020H2\u0006\u00107\u001a\u0002082\u0006\u0010C\u001a\u00020;H\u0012J\u001a\u0010I\u001a\u00020H2\b\u0010@\u001a\u0004\u0018\u00010J2\u0006\u00107\u001a\u000208H\u0012J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0016J\b\u0010O\u001a\u00020\u0003H\u0016J\b\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J&\u0010S\u001a\u0002062\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020\u0002H\u0012J\u0018\u0010V\u001a\u0002062\u0006\u0010T\u001a\u00020;2\u0006\u00107\u001a\u000208H\u0012J\u0010\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020YH\u0017J\u0018\u0010Z\u001a\u0002062\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020\u0002H\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00102\u001a\n 4*\u0004\u0018\u00010303X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020(X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\\"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "Lfr/mma/df/codinggame/api/feature/ship/ShipDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/ship/ShipMapper;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "shipLevelService", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;", "cellService", "Lfr/mma/df/codinggame/api/feature/cell/CellService;", "positionHistoryService", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryService;", "playerMapper", "Lfr/mma/df/codinggame/api/feature/player/PlayerMapper;", "shipLevelMapper", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelMapper;", "cellMapper", "Lfr/mma/df/codinggame/api/feature/cell/CellMapper;", "islandMapperLite", "Lfr/mma/df/codinggame/api/feature/island/IslandMapperLite;", "cellMapperLite", "Lfr/mma/df/codinggame/api/feature/cell/CellMapperLite;", "shipMapperLite", "Lfr/mma/df/codinggame/api/feature/ship/ShipMapperLite;", "mapService", "Lfr/mma/df/codinggame/api/feature/map/MapService;", "discoveredIslandsService", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsService;", "playerMapperLite", "Lfr/mma/df/codinggame/api/feature/player/PlayerMapperLite;", "cellStateService", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateService;", "riskRepository", "Lfr/mma/df/codinggame/api/feature/risk/RiskRepository;", "riskService", "Lfr/mma/df/codinggame/api/feature/risk/RiskService;", "taxService", "Lfr/mma/df/codinggame/api/feature/tax/TaxService;", "serverParameters", "Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "(Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;Lfr/mma/df/codinggame/api/feature/ship/ShipMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;Lfr/mma/df/codinggame/api/feature/cell/CellService;Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryService;Lfr/mma/df/codinggame/api/feature/player/PlayerMapper;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelMapper;Lfr/mma/df/codinggame/api/feature/cell/CellMapper;Lfr/mma/df/codinggame/api/feature/island/IslandMapperLite;Lfr/mma/df/codinggame/api/feature/cell/CellMapperLite;Lfr/mma/df/codinggame/api/feature/ship/ShipMapperLite;Lfr/mma/df/codinggame/api/feature/map/MapService;Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsService;Lfr/mma/df/codinggame/api/feature/player/PlayerMapperLite;Lfr/mma/df/codinggame/api/feature/cellstate/CellStateService;Lfr/mma/df/codinggame/api/feature/risk/RiskRepository;Lfr/mma/df/codinggame/api/feature/risk/RiskService;Lfr/mma/df/codinggame/api/feature/tax/TaxService;Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;Lfr/mma/df/codinggame/api/feature/message/MessageService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "addDiscoveredIslands", "", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "discoveredCells", "", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "create", "getIslandCoastline", "", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "island", "Lfr/mma/df/codinggame/api/feature/island/Island;", "getNewNeighbors", "cell", "distance", "", "(Lfr/mma/df/codinggame/api/feature/cell/CellDto;Ljava/lang/Integer;)Ljava/util/List;", "isOnorNextToKnowIsland", "", "islandIsKnownByPlayer", "Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "move", "Lfr/mma/df/codinggame/api/feature/ship/MovementResponseDto;", "direction", "Lfr/mma/df/codinggame/api/core/enums/DirectionEnum;", "read", "readNextLevel", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelDto;", "reloadAvailableMove", "updateCellsState", "nextCell", "ship", "updateDiscoveredIslandsAndCellsStateEventually", "upgradeShip", "upgradePayload", "Lfr/mma/df/codinggame/api/feature/ship/UpgradePayload;", "verifierZoneNextCell", "Companion", "3026-backend"})
public class ShipService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.ship.Ship, fr.mma.df.codinggame.api.feature.ship.ShipDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellService cellService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryService positionHistoryService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerMapper playerMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapper shipLevelMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellMapper cellMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandMapperLite islandMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellMapperLite cellMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipMapperLite shipMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.map.MapService mapService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsService discoveredIslandsService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerMapperLite playerMapperLite = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cellstate.CellStateService cellStateService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskRepository riskRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskService riskService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.tax.TaxService taxService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    private static final int DIAGONALS_LEVEL = 4;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<fr.mma.df.codinggame.api.core.enums.DirectionEnum> DIAGONALS = null;
    private final org.slf4j.Logger logger = null;
    @org.jetbrains.annotations.NotNull()
    public static final fr.mma.df.codinggame.api.feature.ship.ShipService.Companion Companion = null;
    
    public ShipService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellService cellService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryService positionHistoryService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerMapper playerMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapper shipLevelMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellMapper cellMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandMapperLite islandMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellMapperLite cellMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipMapperLite shipMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapService mapService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsService discoveredIslandsService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerMapperLite playerMapperLite, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellStateService cellStateService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskRepository riskRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskService riskService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxService taxService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService) {
        super(null, null);
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String create() {
        return null;
    }
    
    /**
     * Retourne les informations du bateau du joueur connecté.
     * Le player n'est pas exposé dans le DTO car c'est le joueur connecté qui fait la requête.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.ShipDto read() {
        return null;
    }
    
    /**
     * Retourne les caractéristiques et coûts du prochain niveau de bateau.
     * Permet au joueur de savoir ce qu'il faut pour upgrader.
     * Lève une exception si le bateau est déjà au niveau maximum.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelDto readNextLevel() {
        return null;
    }
    
    /**
     * Améliore le bateau du joueur au niveau suivant.
     * Vérifie que le niveau suivant existe et que le joueur a les ressources nécessaires.
     * Utilise ResourceBusinessService pour la vérification et le paiement des coûts.
     */
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.ShipDto upgradeShip(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.UpgradePayload upgradePayload) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> getIslandCoastline(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.Island island) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.ship.MovementResponseDto move(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.DirectionEnum direction) {
        return null;
    }
    
    private void verifierZoneNextCell(fr.mma.df.codinggame.api.feature.cell.CellDto nextCell, fr.mma.df.codinggame.api.feature.ship.Ship ship) {
    }
    
    /**
     * Si nextCell est sur une l'île du joueur (home) ou une île découverte dont le statut est KNOWN, toutes les discovered islands DISCOVERED doivent passer au statut KNOWN
     * De plus, les îles dont le statut est SEEN passent au statut KNOWN
     * @param nextCell
     * @param player
     */
    private void updateDiscoveredIslandsAndCellsStateEventually(fr.mma.df.codinggame.api.feature.cell.CellDto nextCell, fr.mma.df.codinggame.api.feature.player.Player player) {
    }
    
    private void addDiscoveredIslands(fr.mma.df.codinggame.api.feature.player.Player player, java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> discoveredCells) {
    }
    
    private void updateCellsState(java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> discoveredCells, fr.mma.df.codinggame.api.feature.cell.CellDto nextCell, fr.mma.df.codinggame.api.feature.ship.Ship ship) {
    }
    
    private java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> getNewNeighbors(fr.mma.df.codinggame.api.feature.cell.CellDto cell, java.lang.Integer distance) {
        return null;
    }
    
    private boolean isOnorNextToKnowIsland(fr.mma.df.codinggame.api.feature.player.Player player, fr.mma.df.codinggame.api.feature.cell.CellDto cell) {
        return false;
    }
    
    private boolean islandIsKnownByPlayer(fr.mma.df.codinggame.api.feature.island.IslandLiteDto island, fr.mma.df.codinggame.api.feature.player.Player player) {
        return false;
    }
    
    public void reloadAvailableMove(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipService$Companion;", "", "()V", "DIAGONALS", "", "Lfr/mma/df/codinggame/api/core/enums/DirectionEnum;", "getDIAGONALS", "()Ljava/util/List;", "DIAGONALS_LEVEL", "", "getDIAGONALS_LEVEL", "()I", "3026-backend"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final int getDIAGONALS_LEVEL() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<fr.mma.df.codinggame.api.core.enums.DirectionEnum> getDIAGONALS() {
            return null;
        }
    }
}