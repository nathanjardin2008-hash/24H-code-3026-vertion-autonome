package fr.mma.df.codinggame.api.feature.positionhistory;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "position_history")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "", "id", "", "cell", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "ship", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "createdAt", "Ljava/time/LocalDateTime;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/cell/Cell;Lfr/mma/df/codinggame/api/feature/ship/Ship;Ljava/time/LocalDateTime;)V", "getCell", "()Lfr/mma/df/codinggame/api/feature/cell/Cell;", "setCell", "(Lfr/mma/df/codinggame/api/feature/cell/Cell;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "setCreatedAt", "(Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getShip", "()Lfr/mma/df/codinggame/api/feature/ship/Ship;", "setShip", "(Lfr/mma/df/codinggame/api/feature/ship/Ship;)V", "3026-backend"})
public final class PositionHistory {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "cell_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.cell.Cell cell;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "ship_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.ship.Ship ship;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime createdAt;
    
    public PositionHistory(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.Cell cell, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.Ship ship, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime createdAt) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.Cell getCell() {
        return null;
    }
    
    public final void setCell(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.Cell p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.Ship getShip() {
        return null;
    }
    
    public final void setShip(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.Ship p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getCreatedAt() {
        return null;
    }
    
    public final void setCreatedAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
}