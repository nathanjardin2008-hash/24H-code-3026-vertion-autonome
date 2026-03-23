package fr.mma.df.codinggame.api.feature.ship;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "ship")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\'\b\u0007\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b\'\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b9\u00102\"\u0004\b:\u00104\u00a8\u0006;"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/Ship;", "", "id", "", "availableMove", "", "lastMoveAt", "Ljava/time/LocalDateTime;", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "level", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "positionHistory", "", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "currentPosition", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "map", "Lfr/mma/df/codinggame/api/feature/cellstate/CellState;", "immobilized", "", "distressCause", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/cell/Cell;Ljava/util/List;ZLjava/lang/String;)V", "getAvailableMove", "()Ljava/lang/Integer;", "setAvailableMove", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCurrentPosition", "()Lfr/mma/df/codinggame/api/feature/cell/Cell;", "setCurrentPosition", "(Lfr/mma/df/codinggame/api/feature/cell/Cell;)V", "getDistressCause", "()Ljava/lang/String;", "setDistressCause", "(Ljava/lang/String;)V", "getId", "getImmobilized", "()Z", "setImmobilized", "(Z)V", "getLastMoveAt", "()Ljava/time/LocalDateTime;", "setLastMoveAt", "(Ljava/time/LocalDateTime;)V", "getLevel", "()Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "setLevel", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;)V", "getMap", "()Ljava/util/List;", "setMap", "(Ljava/util/List;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getPositionHistory", "setPositionHistory", "3026-backend"})
public final class Ship {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer availableMove;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime lastMoveAt;
    @jakarta.persistence.OneToOne(mappedBy = "ship")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "ship_level_id")
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel level;
    @jakarta.persistence.OneToMany(mappedBy = "ship")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> positionHistory;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "cell_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.cell.Cell currentPosition;
    @jakarta.persistence.OneToMany(mappedBy = "ship")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> map;
    private boolean immobilized;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String distressCause;
    
    public Ship(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.Integer availableMove, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastMoveAt, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel level, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> positionHistory, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.Cell currentPosition, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> map, boolean immobilized, @org.jetbrains.annotations.Nullable()
    java.lang.String distressCause) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getAvailableMove() {
        return null;
    }
    
    public final void setAvailableMove(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getLastMoveAt() {
        return null;
    }
    
    public final void setLastMoveAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel getLevel() {
        return null;
    }
    
    public final void setLevel(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> getPositionHistory() {
        return null;
    }
    
    public final void setPositionHistory(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.Cell getCurrentPosition() {
        return null;
    }
    
    public final void setCurrentPosition(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.Cell p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> getMap() {
        return null;
    }
    
    public final void setMap(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellState> p0) {
    }
    
    public final boolean getImmobilized() {
        return false;
    }
    
    public final void setImmobilized(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDistressCause() {
        return null;
    }
    
    public final void setDistressCause(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
}