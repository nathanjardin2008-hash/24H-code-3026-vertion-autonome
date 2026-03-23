package fr.mma.df.codinggame.api.feature.positionhistory;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryRepository;", "shipRepository", "Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;", "cellRepository", "Lfr/mma/df/codinggame/api/feature/cell/CellRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryMapper;", "(Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryRepository;Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;Lfr/mma/df/codinggame/api/feature/cell/CellRepository;Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryMapper;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "create", "cellId", "shipId", "3026-backend"})
public class PositionHistoryService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory, fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellRepository cellRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryMapper mapper = null;
    private final org.slf4j.Logger logger = null;
    
    public PositionHistoryService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellRepository cellRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryMapper mapper) {
        super(null, null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto create(@org.jetbrains.annotations.NotNull()
    java.lang.String cellId, @org.jetbrains.annotations.NotNull()
    java.lang.String shipId) {
        return null;
    }
}