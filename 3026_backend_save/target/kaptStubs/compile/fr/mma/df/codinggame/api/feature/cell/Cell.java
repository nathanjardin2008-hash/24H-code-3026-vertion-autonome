package fr.mma.df.codinggame.api.feature.cell;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "cell", indexes = {@jakarta.persistence.Index(name = "idx_cell_xy", columnList = "x,y"), @jakarta.persistence.Index(name = "idx_cell_zone", columnList = "zone"), @jakarta.persistence.Index(name = "idx_cell_island_id", columnList = "island_id"), @jakarta.persistence.Index(name = "idx_cell_risk_id", columnList = "risk_id")})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\'\"\u0004\b(\u0010)R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/\u00a8\u00064"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/Cell;", "", "id", "", "x", "", "y", "type", "Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "zone", "ships", "", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "visibilityState", "Lfr/mma/df/codinggame/api/feature/cellstate/CellState;", "positionHistory", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "island", "Lfr/mma/df/codinggame/api/feature/island/Island;", "risk", "Lfr/mma/df/codinggame/api/feature/risk/Risk;", "(Ljava/lang/String;IILfr/mma/df/codinggame/api/core/enums/CellTypeEnum;ILjava/util/List;Ljava/util/List;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/island/Island;Lfr/mma/df/codinggame/api/feature/risk/Risk;)V", "getId", "()Ljava/lang/String;", "getIsland", "()Lfr/mma/df/codinggame/api/feature/island/Island;", "setIsland", "(Lfr/mma/df/codinggame/api/feature/island/Island;)V", "getPositionHistory", "()Ljava/util/List;", "setPositionHistory", "(Ljava/util/List;)V", "getRisk", "()Lfr/mma/df/codinggame/api/feature/risk/Risk;", "setRisk", "(Lfr/mma/df/codinggame/api/feature/risk/Risk;)V", "getShips", "setShips", "getType", "()Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;)V", "getVisibilityState", "setVisibilityState", "getX", "()I", "setX", "(I)V", "getY", "setY", "getZone", "setZone", "3026-backend"})
public final class Cell {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    private int x;
    private int y;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.CellTypeEnum type;
    private int zone;
    @jakarta.persistence.OneToMany(mappedBy = "currentPosition")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> ships;
    @jakarta.persistence.OneToMany(mappedBy = "cell")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> visibilityState;
    @jakarta.persistence.OneToMany(mappedBy = "cell")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> positionHistory;
    @jakarta.persistence.ManyToOne(cascade = {jakarta.persistence.CascadeType.PERSIST})
    @jakarta.persistence.JoinColumn(name = "island_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.Island island;
    @jakarta.persistence.ManyToOne(cascade = {jakarta.persistence.CascadeType.PERSIST})
    @jakarta.persistence.JoinColumn(name = "risk_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.risk.Risk risk;
    
    public Cell(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int x, int y, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum type, int zone, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> ships, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> visibilityState, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> positionHistory, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island island, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.risk.Risk risk) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final int getX() {
        return 0;
    }
    
    public final void setX(int p0) {
    }
    
    public final int getY() {
        return 0;
    }
    
    public final void setY(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.CellTypeEnum getType() {
        return null;
    }
    
    public final void setType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum p0) {
    }
    
    public final int getZone() {
        return 0;
    }
    
    public final void setZone(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> getShips() {
        return null;
    }
    
    public final void setShips(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> getVisibilityState() {
        return null;
    }
    
    public final void setVisibilityState(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> getPositionHistory() {
        return null;
    }
    
    public final void setPositionHistory(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.Island getIsland() {
        return null;
    }
    
    public final void setIsland(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.risk.Risk getRisk() {
        return null;
    }
    
    public final void setRisk(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.risk.Risk p0) {
    }
}