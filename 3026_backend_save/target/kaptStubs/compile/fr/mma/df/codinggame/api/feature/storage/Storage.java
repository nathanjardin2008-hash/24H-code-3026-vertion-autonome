package fr.mma.df.codinggame.api.feature.storage;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "storage")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"Lfr/mma/df/codinggame/api/feature/storage/Storage;", "", "id", "Ljava/util/UUID;", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "level", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "(Ljava/util/UUID;Lfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;)V", "getId", "()Ljava/util/UUID;", "setId", "(Ljava/util/UUID;)V", "getLevel", "()Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "setLevel", "(Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "3026-backend"})
public final class Storage {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.util.UUID id;
    @jakarta.persistence.OneToOne(mappedBy = "storage")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "storage_level_id")
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel level;
    
    public Storage(@org.jetbrains.annotations.Nullable()
    java.util.UUID id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel level) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.UUID getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.util.UUID p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel getLevel() {
        return null;
    }
    
    public final void setLevel(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel p0) {
    }
}