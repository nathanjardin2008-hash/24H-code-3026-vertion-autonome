package fr.mma.df.codinggame.api.feature.offre;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "offre")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000fR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b\'\u0010\u0013\u00a8\u0006("}, d2 = {"Lfr/mma/df/codinggame/api/feature/offre/Offre;", "", "id", "", "quantityIn", "", "pricePerResource", "", "owner", "Lfr/mma/df/codinggame/api/feature/player/Player;", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "(Ljava/lang/String;IFLfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "setCreatedAt", "(Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getOwner", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setOwner", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getPricePerResource", "()F", "setPricePerResource", "(F)V", "getQuantityIn", "()I", "setQuantityIn", "(I)V", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setResourceType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "getUpdatedAt", "setUpdatedAt", "3026-backend"})
public final class Offre {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    private int quantityIn;
    private float pricePerResource;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "player_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player owner;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime createdAt;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime updatedAt;
    
    public Offre(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int quantityIn, float pricePerResource, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player owner, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime createdAt, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime updatedAt) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final int getQuantityIn() {
        return 0;
    }
    
    public final void setQuantityIn(int p0) {
    }
    
    public final float getPricePerResource() {
        return 0.0F;
    }
    
    public final void setPricePerResource(float p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getOwner() {
        return null;
    }
    
    public final void setOwner(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final void setResourceType(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getCreatedAt() {
        return null;
    }
    
    public final void setCreatedAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getUpdatedAt() {
        return null;
    }
    
    public final void setUpdatedAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
}