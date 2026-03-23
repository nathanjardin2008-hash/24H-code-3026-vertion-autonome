package fr.mma.df.codinggame.api.config.parameters;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "parameters")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u000fJ\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0006H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0006H\u00c6\u0003J\t\u0010-\u001a\u00020\bH\u00c6\u0003J\t\u0010.\u001a\u00020\bH\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0006H\u00c6\u0003J\t\u00101\u001a\u00020\u0006H\u00c6\u0003J\t\u00102\u001a\u00020\u0006H\u00c6\u0003Jm\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u00c6\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00107\u001a\u00020\u0006H\u00d6\u0001J\t\u00108\u001a\u000209H\u00d6\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001e\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010$R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\'\u0010\u0019\"\u0004\b(\u0010$\u00a8\u0006:"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/Parameters;", "", "id", "", "scheduledResourceIntervalMs", "defaultResourceQuotient", "", "defaultMoney", "", "theftMaxSuccessRate", "theftResolveDelayMinutes", "islandReward1", "islandReward2", "islandReward3", "islandRewardDefault", "(JJIDDJIIII)V", "getDefaultMoney", "()D", "setDefaultMoney", "(D)V", "getDefaultResourceQuotient", "()I", "setDefaultResourceQuotient", "(I)V", "getId", "()J", "getIslandReward1", "setIslandReward1", "getIslandReward2", "setIslandReward2", "getIslandReward3", "setIslandReward3", "getIslandRewardDefault", "setIslandRewardDefault", "getScheduledResourceIntervalMs", "setScheduledResourceIntervalMs", "(J)V", "getTheftMaxSuccessRate", "setTheftMaxSuccessRate", "getTheftResolveDelayMinutes", "setTheftResolveDelayMinutes", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "3026-backend"})
public final class Parameters {
    @jakarta.persistence.Id()
    private final long id = 0L;
    private long scheduledResourceIntervalMs;
    private int defaultResourceQuotient;
    private double defaultMoney;
    @jakarta.persistence.Column(columnDefinition = "double precision default 0.5")
    private double theftMaxSuccessRate;
    @jakarta.persistence.Column(columnDefinition = "bigint default 20")
    private long theftResolveDelayMinutes;
    @jakarta.persistence.Column(columnDefinition = "integer default 100")
    private int islandReward1;
    @jakarta.persistence.Column(columnDefinition = "integer default 75")
    private int islandReward2;
    @jakarta.persistence.Column(columnDefinition = "integer default 50")
    private int islandReward3;
    @jakarta.persistence.Column(columnDefinition = "integer default 25")
    private int islandRewardDefault;
    
    public Parameters(long id, long scheduledResourceIntervalMs, int defaultResourceQuotient, double defaultMoney, double theftMaxSuccessRate, long theftResolveDelayMinutes, int islandReward1, int islandReward2, int islandReward3, int islandRewardDefault) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    public final long getScheduledResourceIntervalMs() {
        return 0L;
    }
    
    public final void setScheduledResourceIntervalMs(long p0) {
    }
    
    public final int getDefaultResourceQuotient() {
        return 0;
    }
    
    public final void setDefaultResourceQuotient(int p0) {
    }
    
    public final double getDefaultMoney() {
        return 0.0;
    }
    
    public final void setDefaultMoney(double p0) {
    }
    
    public final double getTheftMaxSuccessRate() {
        return 0.0;
    }
    
    public final void setTheftMaxSuccessRate(double p0) {
    }
    
    public final long getTheftResolveDelayMinutes() {
        return 0L;
    }
    
    public final void setTheftResolveDelayMinutes(long p0) {
    }
    
    public final int getIslandReward1() {
        return 0;
    }
    
    public final void setIslandReward1(int p0) {
    }
    
    public final int getIslandReward2() {
        return 0;
    }
    
    public final void setIslandReward2(int p0) {
    }
    
    public final int getIslandReward3() {
        return 0;
    }
    
    public final void setIslandReward3(int p0) {
    }
    
    public final int getIslandRewardDefault() {
        return 0;
    }
    
    public final void setIslandRewardDefault(int p0) {
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final int component10() {
        return 0;
    }
    
    public final long component2() {
        return 0L;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final long component6() {
        return 0L;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.config.parameters.Parameters copy(long id, long scheduledResourceIntervalMs, int defaultResourceQuotient, double defaultMoney, double theftMaxSuccessRate, long theftResolveDelayMinutes, int islandReward1, int islandReward2, int islandReward3, int islandRewardDefault) {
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