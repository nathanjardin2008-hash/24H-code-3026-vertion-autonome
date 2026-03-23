package fr.mma.df.codinggame.api.feature.discovered.islands;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "discovered_islands")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u00a8\u0006!"}, d2 = {"Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslands;", "", "id", "", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "island", "Lfr/mma/df/codinggame/api/feature/island/Island;", "discoveredAt", "Ljava/time/LocalDateTime;", "islandState", "Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/feature/island/Island;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;)V", "getDiscoveredAt", "()Ljava/time/LocalDateTime;", "setDiscoveredAt", "(Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getIsland", "()Lfr/mma/df/codinggame/api/feature/island/Island;", "setIsland", "(Lfr/mma/df/codinggame/api/feature/island/Island;)V", "getIslandState", "()Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "setIslandState", "(Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "3026-backend"})
public final class DiscoveredIslands {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "player_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "island_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.Island island;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime discoveredAt;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.island.IslandStateEnum islandState;
    
    public DiscoveredIslands(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island island, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime discoveredAt, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum islandState) {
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
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.Island getIsland() {
        return null;
    }
    
    public final void setIsland(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getDiscoveredAt() {
        return null;
    }
    
    public final void setDiscoveredAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.island.IslandStateEnum getIslandState() {
        return null;
    }
    
    public final void setIslandState(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum p0) {
    }
    
    public DiscoveredIslands() {
        super();
    }
}