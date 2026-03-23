package fr.mma.df.codinggame.api.feature.island;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "island")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u0006&"}, d2 = {"Lfr/mma/df/codinggame/api/feature/island/Island;", "", "id", "", "name", "bonusQuotient", "", "zone", "cells", "", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "discoveredPlayers", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslands;", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/player/Player;Ljava/util/List;)V", "getBonusQuotient", "()I", "setBonusQuotient", "(I)V", "getCells", "()Ljava/util/List;", "getDiscoveredPlayers", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getZone", "()Ljava/lang/Integer;", "setZone", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "3026-backend"})
public final class Island {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String name;
    private int bonusQuotient;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer zone;
    @jakarta.persistence.OneToMany(mappedBy = "island", cascade = {jakarta.persistence.CascadeType.PERSIST})
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> cells = null;
    @jakarta.persistence.OneToOne(mappedBy = "home")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    @jakarta.persistence.OneToMany(mappedBy = "island")
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> discoveredPlayers = null;
    
    public Island(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int bonusQuotient, @org.jetbrains.annotations.Nullable()
    java.lang.Integer zone, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> cells, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> discoveredPlayers) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    public final void setName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final int getBonusQuotient() {
        return 0;
    }
    
    public final void setBonusQuotient(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getZone() {
        return null;
    }
    
    public final void setZone(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> getCells() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> getDiscoveredPlayers() {
        return null;
    }
}