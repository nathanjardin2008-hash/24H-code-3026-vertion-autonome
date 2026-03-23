package fr.mma.df.codinggame.api.feature.risk;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.risk.Risk
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"}, d2 = {"Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;", "Ljava/io/Serializable;", "id", "", "type", "Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "severity", "", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;I)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getSeverity", "()I", "getType", "()Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "3026-backend"})
public final class RiskLiteDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum type = null;
    private final int severity = 0;
    
    public RiskLiteDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum type, int severity) {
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
    public final fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum getType() {
        return null;
    }
    
    public final int getSeverity() {
        return 0;
    }
}