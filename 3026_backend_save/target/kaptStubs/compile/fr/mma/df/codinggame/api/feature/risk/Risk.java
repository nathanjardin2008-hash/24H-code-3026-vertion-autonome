package fr.mma.df.codinggame.api.feature.risk;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "risk")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017\u00a8\u0006$"}, d2 = {"Lfr/mma/df/codinggame/api/feature/risk/Risk;", "", "id", "", "type", "Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "severity", "", "xOrigin", "yOrigin", "xRange", "yRange", "ships", "", "Lfr/mma/df/codinggame/api/feature/shiprisk/ShipRisk;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;IIIIILjava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getSeverity", "()I", "setSeverity", "(I)V", "getShips", "()Ljava/util/List;", "getType", "()Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "getXOrigin", "setXOrigin", "getXRange", "setXRange", "getYOrigin", "setYOrigin", "getYRange", "setYRange", "3026-backend"})
public final class Risk {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum type = null;
    private int severity;
    private int xOrigin;
    private int yOrigin;
    private int xRange;
    private int yRange;
    @jakarta.persistence.OneToMany(mappedBy = "risk", cascade = {jakarta.persistence.CascadeType.ALL}, orphanRemoval = true)
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.shiprisk.ShipRisk> ships = null;
    
    public Risk(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum type, int severity, int xOrigin, int yOrigin, int xRange, int yRange, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.shiprisk.ShipRisk> ships) {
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
    
    public final void setSeverity(int p0) {
    }
    
    public final int getXOrigin() {
        return 0;
    }
    
    public final void setXOrigin(int p0) {
    }
    
    public final int getYOrigin() {
        return 0;
    }
    
    public final void setYOrigin(int p0) {
    }
    
    public final int getXRange() {
        return 0;
    }
    
    public final void setXRange(int p0) {
    }
    
    public final int getYRange() {
        return 0;
    }
    
    public final void setYRange(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.shiprisk.ShipRisk> getShips() {
        return null;
    }
}