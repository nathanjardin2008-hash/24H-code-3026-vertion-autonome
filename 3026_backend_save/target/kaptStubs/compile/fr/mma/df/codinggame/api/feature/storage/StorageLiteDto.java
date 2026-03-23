package fr.mma.df.codinggame.api.feature.storage;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u00c6\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001J\t\u0010#\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006$"}, d2 = {"Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "", "level", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "levelId", "", "name", "", "maxResources", "", "(Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;Lfr/mma/df/codinggame/api/feature/player/Player;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)V", "getLevel", "()Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "getLevelId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxResources", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;Lfr/mma/df/codinggame/api/feature/player/Player;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;)Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "equals", "", "other", "hashCode", "toString", "3026-backend"})
public final class StorageLiteDto {
    @org.jetbrains.annotations.Nullable()
    private final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel level = null;
    @org.jetbrains.annotations.Nullable()
    private final fr.mma.df.codinggame.api.feature.player.Player player = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer levelId = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String name = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.Map<java.lang.String, java.lang.Integer> maxResources = null;
    
    public StorageLiteDto(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel level, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    java.lang.Integer levelId, @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.util.Map<java.lang.String, java.lang.Integer> maxResources) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel getLevel() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getLevelId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.Map<java.lang.String, java.lang.Integer> getMaxResources() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.Map<java.lang.String, java.lang.Integer> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.storage.StorageLiteDto copy(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel level, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.Nullable()
    java.lang.Integer levelId, @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.util.Map<java.lang.String, java.lang.Integer> maxResources) {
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