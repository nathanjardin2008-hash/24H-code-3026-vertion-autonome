package fr.mma.df.codinggame.api.feature.cellstate;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001c\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH\'J&\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\bH\'\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cellstate/CellStateRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/cellstate/CellState;", "", "deleteStatesNotEqualForShip", "", "shipId", "excludedState", "Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;", "replaceStatusOnTargetCells", "newState", "oldState", "3026-backend"})
public abstract interface CellStateRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.cellstate.CellState, java.lang.String> {
    
    @org.springframework.data.jpa.repository.Modifying()
    @org.springframework.data.jpa.repository.Query(value = "UPDATE CellState set stateEnum = :newState where ship.id = :shipId and stateEnum = :oldState")
    public abstract void replaceStatusOnTargetCells(@org.springframework.data.repository.query.Param(value = "shipId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String shipId, @org.springframework.data.repository.query.Param(value = "newState")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum newState, @org.springframework.data.repository.query.Param(value = "oldState")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum oldState);
    
    @org.springframework.data.jpa.repository.Modifying()
    @org.springframework.data.jpa.repository.Query(value = "DELETE CellState where ship.id = :shipId and stateEnum <> :excludedState")
    public abstract void deleteStatesNotEqualForShip(@org.springframework.data.repository.query.Param(value = "shipId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String shipId, @org.springframework.data.repository.query.Param(value = "excludedState")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum excludedState);
}