package fr.mma.df.codinggame.api.feature.tax;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0012J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0012J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0004H\u0016J\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010\'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0016H\u0016R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lfr/mma/df/codinggame/api/feature/tax/TaxService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/tax/Tax;", "Lfr/mma/df/codinggame/api/feature/tax/TaxDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/tax/TaxRepository;", "shipLevelService", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "mapper", "Lfr/mma/df/codinggame/api/feature/tax/TaxMapper;", "shipRepository", "Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;", "(Lfr/mma/df/codinggame/api/feature/tax/TaxRepository;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelService;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/tax/TaxMapper;Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "changeStateTaxToPAIDAndRescuePlayer", "taxe", "playerEntity", "Lfr/mma/df/codinggame/api/feature/player/Player;", "computeRemainingTime", "", "tax", "create", "dto", "getIslandCoastline", "", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "island", "Lfr/mma/df/codinggame/api/feature/island/Island;", "payTax", "", "idTax", "readAll", "state", "Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "rescuePlayer", "player", "3026-backend"})
public class TaxService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.tax.Tax, fr.mma.df.codinggame.api.feature.tax.TaxDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.tax.TaxRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.tax.TaxMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository = null;
    private final org.slf4j.Logger logger = null;
    
    public TaxService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelService shipLevelService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository) {
        super(null, null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.tax.TaxDto> readAll(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum state) {
        return null;
    }
    
    private int computeRemainingTime(fr.mma.df.codinggame.api.feature.tax.Tax tax) {
        return 0;
    }
    
    public void payTax(@org.jetbrains.annotations.NotNull()
    java.lang.String idTax) {
    }
    
    private fr.mma.df.codinggame.api.feature.tax.Tax changeStateTaxToPAIDAndRescuePlayer(fr.mma.df.codinggame.api.feature.tax.Tax taxe, fr.mma.df.codinggame.api.feature.player.Player playerEntity) {
        return null;
    }
    
    public void rescuePlayer(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> getIslandCoastline(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.Island island) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.tax.TaxDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxDto dto) {
        return null;
    }
}