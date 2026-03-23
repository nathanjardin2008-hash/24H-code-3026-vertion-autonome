package fr.mma.df.codinggame.api.feature.ship;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.ship.Ship}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rH\u00c6\u0003JV\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001\u00a2\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u00d6\u0003J\t\u00104\u001a\u00020\u0005H\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\'\u00a8\u00066"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipDto;", "Ljava/io/Serializable;", "id", "", "availableMove", "", "lastMoveAt", "Ljava/time/LocalDateTime;", "player", "Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "level", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;", "currentPosition", "Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;)V", "getAvailableMove", "()Ljava/lang/Integer;", "setAvailableMove", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCurrentPosition", "()Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "setCurrentPosition", "(Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getLastMoveAt", "()Ljava/time/LocalDateTime;", "setLastMoveAt", "(Ljava/time/LocalDateTime;)V", "getLevel", "()Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;", "setLevel", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;)Lfr/mma/df/codinggame/api/feature/ship/ShipDto;", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class ShipDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer availableMove;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime lastMoveAt;
    @jakarta.validation.constraints.NotNull(message = "Un ship doit appartenir a un player")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player;
    @jakarta.validation.constraints.NotNull(message = "le ship doit poss\u00e9der un niveau")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level;
    @jakarta.validation.constraints.NotNull(message = "Le ship doit \u00eatre sur une case du plateau")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.cell.CellLiteDto currentPosition;
    
    public ShipDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.Integer availableMove, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastMoveAt, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto currentPosition) {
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
    public final fr.mma.df.codinggame.api.feature.player.PlayerLiteDto getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto getLevel() {
        return null;
    }
    
    public final void setLevel(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.CellLiteDto getCurrentPosition() {
        return null;
    }
    
    public final void setCurrentPosition(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto p0) {
    }
    
    public ShipDto() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.PlayerLiteDto component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.CellLiteDto component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.ship.ShipDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.Integer availableMove, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastMoveAt, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto currentPosition) {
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