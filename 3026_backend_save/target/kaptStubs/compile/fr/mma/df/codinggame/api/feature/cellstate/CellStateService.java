package fr.mma.df.codinggame.api.feature.cellstate;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0017J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J \u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0017R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cellstate/CellStateService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/cellstate/CellState;", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateMapper;", "(Lfr/mma/df/codinggame/api/feature/cellstate/CellStateRepository;Lfr/mma/df/codinggame/api/feature/cellstate/CellStateMapper;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "deleteUnkwonCellState", "", "shipId", "updateCellState", "cellState", "state", "Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;", "updateStatusOnTargetCells", "targetState", "oldState", "3026-backend"})
public class CellStateService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.cellstate.CellState, fr.mma.df.codinggame.api.feature.cellstate.CellStateDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cellstate.CellStateRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cellstate.CellStateMapper mapper = null;
    private final org.slf4j.Logger logger = null;
    
    public CellStateService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellStateRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellStateMapper mapper) {
        super(null, null);
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void updateCellState(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellState cellState, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum state) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void updateStatusOnTargetCells(@org.jetbrains.annotations.NotNull()
    java.lang.String shipId, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum targetState, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum oldState) {
    }
    
    @org.springframework.transaction.annotation.Transactional()
    public void deleteUnkwonCellState(@org.jetbrains.annotations.NotNull()
    java.lang.String shipId) {
    }
}