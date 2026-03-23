package fr.mma.df.codinggame.api.feature.ship;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.ship.Ship}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JJ\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\'2\b\u0010(\u001a\u0004\u0018\u00010)H\u00d6\u0003J\t\u0010*\u001a\u00020\u0005H\u00d6\u0001J\t\u0010+\u001a\u00020\u0003H\u00d6\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014\u00a8\u0006,"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "Ljava/io/Serializable;", "id", "", "availableMove", "", "lastMoveAt", "Ljava/time/LocalDateTime;", "level", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;", "playerName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;Ljava/lang/String;)V", "getAvailableMove", "()Ljava/lang/Integer;", "setAvailableMove", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getLastMoveAt", "()Ljava/time/LocalDateTime;", "setLastMoveAt", "(Ljava/time/LocalDateTime;)V", "getLevel", "()Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;", "setLevel", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;)V", "getPlayerName", "setPlayerName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelLiteDto;Ljava/lang/String;)Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class ShipLiteDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer availableMove;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime lastMoveAt;
    @jakarta.validation.constraints.NotNull(message = "le ship doit poss\u00e9der un niveau")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String playerName;
    
    public ShipLiteDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.Integer availableMove, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastMoveAt, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level, @org.jetbrains.annotations.Nullable()
    java.lang.String playerName) {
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
    public final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto getLevel() {
        return null;
    }
    
    public final void setLevel(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPlayerName() {
        return null;
    }
    
    public final void setPlayerName(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public ShipLiteDto() {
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
    public final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.ship.ShipLiteDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.Integer availableMove, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime lastMoveAt, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto level, @org.jetbrains.annotations.Nullable()
    java.lang.String playerName) {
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