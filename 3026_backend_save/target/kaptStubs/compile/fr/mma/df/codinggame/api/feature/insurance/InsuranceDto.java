package fr.mma.df.codinggame.api.feature.insurance;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003JG\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\bH\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\r\u00a8\u0006&"}, d2 = {"Lfr/mma/df/codinggame/api/feature/insurance/InsuranceDto;", "", "id", "", "insuranceName", "coveredRisk", "Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "coveredLevel", "", "contribution", "penaltyPerRisk", "(Ljava/lang/String;Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;III)V", "getContribution", "()I", "getCoveredLevel", "getCoveredRisk", "()Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;", "setCoveredRisk", "(Lfr/mma/df/codinggame/api/feature/risk/RiskTypeEnum;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getInsuranceName", "setInsuranceName", "getPenaltyPerRisk", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "3026-backend"})
public final class InsuranceDto {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @jakarta.validation.constraints.NotNull(message = "insuranceName est obligatoire")
    @org.jetbrains.annotations.NotNull()
    private java.lang.String insuranceName;
    @jakarta.validation.constraints.NotNull(message = "coveredRisk est obligatoire")
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum coveredRisk;
    @jakarta.validation.constraints.Positive(message = "coveredLevel doit \u00eatre > 0")
    private final int coveredLevel = 0;
    @jakarta.validation.constraints.Positive(message = "contribution doit \u00eatre > 0")
    private final int contribution = 0;
    @jakarta.validation.constraints.Positive(message = "penaltyPerRisk doit \u00eatre > 0")
    private final int penaltyPerRisk = 0;
    
    public InsuranceDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String insuranceName, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum coveredRisk, int coveredLevel, int contribution, int penaltyPerRisk) {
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
    public final java.lang.String getInsuranceName() {
        return null;
    }
    
    public final void setInsuranceName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum getCoveredRisk() {
        return null;
    }
    
    public final void setCoveredRisk(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum p0) {
    }
    
    public final int getCoveredLevel() {
        return 0;
    }
    
    public final int getContribution() {
        return 0;
    }
    
    public final int getPenaltyPerRisk() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.insurance.InsuranceDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String insuranceName, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum coveredRisk, int coveredLevel, int contribution, int penaltyPerRisk) {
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