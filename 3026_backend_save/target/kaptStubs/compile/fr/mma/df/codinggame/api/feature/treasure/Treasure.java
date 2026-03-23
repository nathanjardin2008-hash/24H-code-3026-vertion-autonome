package fr.mma.df.codinggame.api.feature.treasure;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "treasure", uniqueConstraints = {@jakarta.persistence.UniqueConstraint(name = "uk_treasure_cell_id", columnNames = {"cell_id"})})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\'\u00a8\u0006("}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/Treasure;", "", "id", "", "cell", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "claimed", "", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "money", "", "quantity", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/cell/Cell;ZLfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;IILfr/mma/df/codinggame/api/feature/player/Player;)V", "getCell", "()Lfr/mma/df/codinggame/api/feature/cell/Cell;", "setCell", "(Lfr/mma/df/codinggame/api/feature/cell/Cell;)V", "getClaimed", "()Z", "setClaimed", "(Z)V", "getId", "()Ljava/lang/String;", "getMoney", "()I", "setMoney", "(I)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getQuantity", "setQuantity", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setResourceType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "3026-backend"})
public final class Treasure {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY, optional = false)
    @jakarta.persistence.JoinColumn(name = "cell_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.cell.Cell cell;
    private boolean claimed;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @jakarta.persistence.Column(name = "resource_type")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType;
    @jakarta.persistence.Column(name = "money", nullable = false)
    private int money;
    @jakarta.persistence.Column(name = "quantity", nullable = false)
    private int quantity;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "player_id", nullable = true)
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    
    public Treasure(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.Cell cell, boolean claimed, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, int money, int quantity, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.cell.Cell getCell() {
        return null;
    }
    
    public final void setCell(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.Cell p0) {
    }
    
    public final boolean getClaimed() {
        return false;
    }
    
    public final void setClaimed(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final void setResourceType(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    public final int getMoney() {
        return 0;
    }
    
    public final void setMoney(int p0) {
    }
    
    public final int getQuantity() {
        return 0;
    }
    
    public final void setQuantity(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
}