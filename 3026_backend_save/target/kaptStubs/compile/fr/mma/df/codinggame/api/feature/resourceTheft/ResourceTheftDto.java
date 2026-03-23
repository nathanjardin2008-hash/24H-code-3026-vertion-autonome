package fr.mma.df.codinggame.api.feature.resourceTheft;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0007H\u00c6\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u00101\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010(J\t\u00102\u001a\u00020\u0007H\u00c6\u0003J\t\u00103\u001a\u00020\rH\u00c6\u0003J\t\u00104\u001a\u00020\rH\u00c6\u0003J\t\u00105\u001a\u00020\u0010H\u00c6\u0003Jx\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001\u00a2\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u00d6\u0003J\t\u0010<\u001a\u00020=H\u00d6\u0001J\t\u0010>\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010+\u001a\u0004\b\'\u0010(\"\u0004\b)\u0010*\u00a8\u0006?"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftDto;", "Ljava/io/Serializable;", "id", "", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "amountAttempted", "", "amountStolen", "successRate", "", "moneySpent", "createdAt", "Ljava/time/LocalDateTime;", "resolveAt", "status", "Lfr/mma/df/codinggame/api/core/enums/TheftStatus;", "chance", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ChanceTheft;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;JLjava/lang/Long;Ljava/lang/Double;JLjava/time/LocalDateTime;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/core/enums/TheftStatus;Lfr/mma/df/codinggame/api/feature/resourceTheft/ChanceTheft;)V", "getAmountAttempted", "()J", "getAmountStolen", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChance", "()Lfr/mma/df/codinggame/api/feature/resourceTheft/ChanceTheft;", "setChance", "(Lfr/mma/df/codinggame/api/feature/resourceTheft/ChanceTheft;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "()Ljava/lang/String;", "getMoneySpent", "getResolveAt", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "getStatus", "()Lfr/mma/df/codinggame/api/core/enums/TheftStatus;", "getSuccessRate", "()Ljava/lang/Double;", "setSuccessRate", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;JLjava/lang/Long;Ljava/lang/Double;JLjava/time/LocalDateTime;Ljava/time/LocalDateTime;Lfr/mma/df/codinggame/api/core/enums/TheftStatus;Lfr/mma/df/codinggame/api/feature/resourceTheft/ChanceTheft;)Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftDto;", "equals", "", "other", "", "hashCode", "", "toString", "3026-backend"})
public final class ResourceTheftDto implements java.io.Serializable {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType = null;
    private final long amountAttempted = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long amountStolen = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Double successRate;
    private final long moneySpent = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime createdAt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime resolveAt = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.core.enums.TheftStatus status = null;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft chance;
    
    public ResourceTheftDto(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long amountAttempted, @org.jetbrains.annotations.Nullable()
    java.lang.Long amountStolen, @org.jetbrains.annotations.Nullable()
    java.lang.Double successRate, long moneySpent, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime createdAt, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime resolveAt, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus status, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft chance) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final long getAmountAttempted() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getAmountStolen() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getSuccessRate() {
        return null;
    }
    
    public final void setSuccessRate(@org.jetbrains.annotations.Nullable()
    java.lang.Double p0) {
    }
    
    public final long getMoneySpent() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getCreatedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getResolveAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TheftStatus getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft getChance() {
        return null;
    }
    
    public final void setChance(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum component2() {
        return null;
    }
    
    public final long component3() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component5() {
        return null;
    }
    
    public final long component6() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TheftStatus component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheftDto copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, long amountAttempted, @org.jetbrains.annotations.Nullable()
    java.lang.Long amountStolen, @org.jetbrains.annotations.Nullable()
    java.lang.Double successRate, long moneySpent, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime createdAt, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime resolveAt, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus status, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.resourceTheft.ChanceTheft chance) {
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