package fr.mma.df.codinggame.api.feature.cellstate;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.cellstate.CellState}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u00c6\u0003J9\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006\'"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cellstate/CellStateDto;", "Ljava/io/Serializable;", "id", "", "cell", "Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "ship", "Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "stateEnum", "Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;)V", "getCell", "()Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "setCell", "(Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getShip", "()Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "setShip", "(Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;)V", "getStateEnum", "()Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;", "setStateEnum", "(Lfr/mma/df/codinggame/api/core/enums/CellStateEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "3026-backend"})
public final class CellStateDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.cell.CellLiteDto cell;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.CellStateEnum stateEnum;
    
    public CellStateDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto cell, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum stateEnum) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.CellLiteDto getCell() {
        return null;
    }
    
    public final void setCell(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.ShipLiteDto getShip() {
        return null;
    }
    
    public final void setShip(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.CellStateEnum getStateEnum() {
        return null;
    }
    
    public final void setStateEnum(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum p0) {
    }
    
    public CellStateDto() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.CellLiteDto component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.ShipLiteDto component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.CellStateEnum component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.cellstate.CellStateDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto cell, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.CellStateEnum stateEnum) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}