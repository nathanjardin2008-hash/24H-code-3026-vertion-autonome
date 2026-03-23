package fr.mma.df.codinggame.api.feature.resourceTheft;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "resource_theft")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010.R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#\u00a8\u0006B"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheft;", "", "id", "", "attacker", "Lfr/mma/df/codinggame/api/feature/player/Player;", "victim", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "amountAttempted", "", "amountStolen", "createdAt", "Ljava/time/LocalDateTime;", "resolveAt", "moneySpent", "successRate", "", "targetType", "Lfr/mma/df/codinggame/api/core/enums/TheftTargetType;", "status", "Lfr/mma/df/codinggame/api/core/enums/TheftStatus;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/feature/player/Player;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;JLjava/lang/Long;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;JLjava/lang/Double;Lfr/mma/df/codinggame/api/core/enums/TheftTargetType;Lfr/mma/df/codinggame/api/core/enums/TheftStatus;)V", "getAmountAttempted", "()J", "setAmountAttempted", "(J)V", "getAmountStolen", "()Ljava/lang/Long;", "setAmountStolen", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getAttacker", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setAttacker", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMoneySpent", "setMoneySpent", "getResolveAt", "setResolveAt", "(Ljava/time/LocalDateTime;)V", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setResourceType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "getStatus", "()Lfr/mma/df/codinggame/api/core/enums/TheftStatus;", "setStatus", "(Lfr/mma/df/codinggame/api/core/enums/TheftStatus;)V", "getSuccessRate", "()Ljava/lang/Double;", "setSuccessRate", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTargetType", "()Lfr/mma/df/codinggame/api/core/enums/TheftTargetType;", "setTargetType", "(Lfr/mma/df/codinggame/api/core/enums/TheftTargetType;)V", "getVictim", "setVictim", "3026-backend"})
public final class ResourceTheft {
    @jakarta.persistence.Id()
    @jakarta.persistence.GeneratedValue()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "attacker_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player attacker;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "victim_id", nullable = true)
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player victim;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType;
    private long amountAttempted;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long amountStolen;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime createdAt = null;
    @org.jetbrains.annotations.Nullable()
    private java.time.LocalDateTime resolveAt;
    private long moneySpent;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Double successRate;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TheftTargetType targetType;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TheftStatus status;
    
    public ResourceTheft(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player attacker, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player victim, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long amountAttempted, @org.jetbrains.annotations.Nullable()
    java.lang.Long amountStolen, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime createdAt, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime resolveAt, long moneySpent, @org.jetbrains.annotations.Nullable()
    java.lang.Double successRate, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftTargetType targetType, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus status) {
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
    public final fr.mma.df.codinggame.api.feature.player.Player getAttacker() {
        return null;
    }
    
    public final void setAttacker(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getVictim() {
        return null;
    }
    
    public final void setVictim(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final void setResourceType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    public final long getAmountAttempted() {
        return 0L;
    }
    
    public final void setAmountAttempted(long p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getAmountStolen() {
        return null;
    }
    
    public final void setAmountStolen(@org.jetbrains.annotations.Nullable()
    java.lang.Long p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getCreatedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getResolveAt() {
        return null;
    }
    
    public final void setResolveAt(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime p0) {
    }
    
    public final long getMoneySpent() {
        return 0L;
    }
    
    public final void setMoneySpent(long p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getSuccessRate() {
        return null;
    }
    
    public final void setSuccessRate(@org.jetbrains.annotations.Nullable()
    java.lang.Double p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TheftTargetType getTargetType() {
        return null;
    }
    
    public final void setTargetType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftTargetType p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TheftStatus getStatus() {
        return null;
    }
    
    public final void setStatus(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus p0) {
    }
}