package fr.mma.df.codinggame.api.config.parameters;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u001cX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\'R \u0010(\u001a\b\u0012\u0004\u0012\u00020)0\"X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010%\"\u0004\b+\u0010\'R\u001a\u0010,\u001a\u00020\u0004X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\bR\u001a\u0010/\u001a\u00020\u001cX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 \u00a8\u00062"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "", "()V", "defaultMoney", "", "getDefaultMoney", "()D", "setDefaultMoney", "(D)V", "defaultResourceQuotient", "", "getDefaultResourceQuotient", "()I", "setDefaultResourceQuotient", "(I)V", "islandReward1", "getIslandReward1", "setIslandReward1", "islandReward2", "getIslandReward2", "setIslandReward2", "islandReward3", "getIslandReward3", "setIslandReward3", "islandRewardDefault", "getIslandRewardDefault", "setIslandRewardDefault", "scheduledResourceIntervalMs", "", "getScheduledResourceIntervalMs", "()J", "setScheduledResourceIntervalMs", "(J)V", "shipLevels", "", "Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "getShipLevels", "()Ljava/util/List;", "setShipLevels", "(Ljava/util/List;)V", "storageLevels", "Lfr/mma/df/codinggame/api/config/parameters/StorageLevelParameterDto;", "getStorageLevels", "setStorageLevels", "theftMaxSuccessRate", "getTheftMaxSuccessRate", "setTheftMaxSuccessRate", "theftResolveDelayMinutes", "getTheftResolveDelayMinutes", "setTheftResolveDelayMinutes", "3026-backend"})
public class ServerParameters {
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels;
    private long scheduledResourceIntervalMs = 0L;
    private int defaultResourceQuotient = 0;
    private double defaultMoney = 0.0;
    private double theftMaxSuccessRate = 0.5;
    private long theftResolveDelayMinutes = 20L;
    private int islandReward1 = 100;
    private int islandReward2 = 75;
    private int islandReward3 = 50;
    private int islandRewardDefault = 25;
    
    public ServerParameters() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> getShipLevels() {
        return null;
    }
    
    public void setShipLevels(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> getStorageLevels() {
        return null;
    }
    
    public void setStorageLevels(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> p0) {
    }
    
    public long getScheduledResourceIntervalMs() {
        return 0L;
    }
    
    public void setScheduledResourceIntervalMs(long p0) {
    }
    
    public int getDefaultResourceQuotient() {
        return 0;
    }
    
    public void setDefaultResourceQuotient(int p0) {
    }
    
    public double getDefaultMoney() {
        return 0.0;
    }
    
    public void setDefaultMoney(double p0) {
    }
    
    public double getTheftMaxSuccessRate() {
        return 0.0;
    }
    
    public void setTheftMaxSuccessRate(double p0) {
    }
    
    public long getTheftResolveDelayMinutes() {
        return 0L;
    }
    
    public void setTheftResolveDelayMinutes(long p0) {
    }
    
    public int getIslandReward1() {
        return 0;
    }
    
    public void setIslandReward1(int p0) {
    }
    
    public int getIslandReward2() {
        return 0;
    }
    
    public void setIslandReward2(int p0) {
    }
    
    public int getIslandReward3() {
        return 0;
    }
    
    public void setIslandReward3(int p0) {
    }
    
    public int getIslandRewardDefault() {
        return 0;
    }
    
    public void setIslandRewardDefault(int p0) {
    }
}