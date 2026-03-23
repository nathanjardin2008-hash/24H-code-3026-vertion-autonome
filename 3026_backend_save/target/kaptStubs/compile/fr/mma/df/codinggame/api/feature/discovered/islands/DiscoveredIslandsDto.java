package fr.mma.df.codinggame.api.feature.discovered.islands;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsDto;", "", "id", "", "player", "Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "island", "Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "islandState", "Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getIsland", "()Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "setIsland", "(Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;)V", "getIslandState", "()Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "setIslandState", "(Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;)V", "3026-backend"})
public final class DiscoveredIslandsDto {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.IslandLiteDto island;
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.island.IslandStateEnum islandState;
    
    public DiscoveredIslandsDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto island, @org.jetbrains.annotations.NotNull()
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
    public final fr.mma.df.codinggame.api.feature.player.PlayerLiteDto getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.IslandLiteDto getIsland() {
        return null;
    }
    
    public final void setIsland(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.island.IslandStateEnum getIslandState() {
        return null;
    }
    
    public final void setIslandState(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum p0) {
    }
    
    public DiscoveredIslandsDto() {
        super();
    }
}