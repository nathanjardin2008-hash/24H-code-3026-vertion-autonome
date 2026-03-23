package fr.mma.df.codinggame.api.config.parameters;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0017J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0012J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u001aH\u0012J\b\u0010\u001b\u001a\u00020\u001cH\u0012J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0017H\u0012J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001aH\u0012J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\"H\u0017J\u0016\u0010#\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170%H\u0017J\u0016\u0010&\u001a\u00020\u000f2\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u001a0%H\u0017R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/ParametersService;", "", "shipLevelRepository", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelRepository;", "storageLevelRepository", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;", "parametersRepository", "Lfr/mma/df/codinggame/api/config/parameters/ParametersRepository;", "serverParameters", "Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;", "(Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelRepository;Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;Lfr/mma/df/codinggame/api/config/parameters/ParametersRepository;Lfr/mma/df/codinggame/api/config/parameters/ServerParameters;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "getParameters", "Lfr/mma/df/codinggame/api/config/parameters/ParametersDto;", "init", "", "isDifferentShip", "", "entity", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "dto", "Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "isDifferentStorage", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "Lfr/mma/df/codinggame/api/config/parameters/StorageLevelParameterDto;", "parseIni", "Lfr/mma/df/codinggame/api/config/parameters/ParametersService$ParsedIni;", "reloadFromDatabase", "syncShipLevel", "parsed", "syncStorageLevel", "updateGameplay", "Lfr/mma/df/codinggame/api/config/parameters/GameplayParametersDto;", "updateShipLevels", "shipLevels", "", "updateStorageLevels", "storageLevels", "ParsedIni", "3026-backend"})
public class ParametersService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelRepository shipLevelRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository storageLevelRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ParametersRepository parametersRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters = null;
    private final org.slf4j.Logger logger = null;
    
    public ParametersService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelRepository shipLevelRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository storageLevelRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ParametersRepository parametersRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ServerParameters serverParameters) {
        super();
    }
    
    @jakarta.transaction.Transactional()
    public void init() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.config.parameters.ParametersDto getParameters() {
        return null;
    }
    
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.config.parameters.ParametersDto updateGameplay(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.GameplayParametersDto dto) {
        return null;
    }
    
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.config.parameters.ParametersDto updateShipLevels(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels) {
        return null;
    }
    
    @jakarta.transaction.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.config.parameters.ParametersDto updateStorageLevels(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels) {
        return null;
    }
    
    /**
     * Synchronise un ShipLevel parsé depuis le .ini avec la BDD.
     * Insère si absent, met à jour si différent.
     */
    private void syncShipLevel(fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto parsed) {
    }
    
    /**
     * Synchronise un StorageLevel parsé depuis le .ini avec la BDD.
     * Insère si absent, met à jour si différent.
     */
    private void syncStorageLevel(fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto parsed) {
    }
    
    private fr.mma.df.codinggame.api.config.parameters.ParametersService.ParsedIni parseIni() {
        return null;
    }
    
    /**
     * Recharge les données depuis la base de données.
     */
    public void reloadFromDatabase() {
    }
    
    /**
     * Compare un ShipLevel BDD avec un ShipLevelParameterDto parsé depuis le .ini.
     * Retourne true si une différence est détectée.
     */
    private boolean isDifferentShip(fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel entity, fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto dto) {
        return false;
    }
    
    /**
     * Compare un StorageLevel BDD avec un StorageLevelParameterDto parsé depuis le .ini.
     * Retourne true si une différence est détectée.
     */
    private boolean isDifferentStorage(fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel entity, fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto dto) {
        return false;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\n\u00a2\u0006\u0002\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003J\t\u0010%\u001a\u00020\nH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\bH\u00c6\u0003J\t\u0010(\u001a\u00020\nH\u00c6\u0003J\t\u0010)\u001a\u00020\fH\u00c6\u0003J\t\u0010*\u001a\u00020\fH\u00c6\u0003J\t\u0010+\u001a\u00020\bH\u00c6\u0003J\t\u0010,\u001a\u00020\nH\u00c6\u0003J\t\u0010-\u001a\u00020\nH\u00c6\u0003J\u0083\u0001\u0010.\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\nH\u00c6\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u00020\nH\u00d6\u0001J\t\u00103\u001a\u000204H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001d\u00a8\u00065"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/ParametersService$ParsedIni;", "", "shipLevels", "", "Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "storageLevels", "Lfr/mma/df/codinggame/api/config/parameters/StorageLevelParameterDto;", "scheduledResourceIntervalMs", "", "defaultResourceQuotient", "", "defaultMoney", "", "theftMaxSuccessRate", "theftResolveDelayMinutes", "islandReward1", "islandReward2", "islandReward3", "islandRewardDefault", "(Ljava/util/List;Ljava/util/List;JIDDJIIII)V", "getDefaultMoney", "()D", "getDefaultResourceQuotient", "()I", "getIslandReward1", "getIslandReward2", "getIslandReward3", "getIslandRewardDefault", "getScheduledResourceIntervalMs", "()J", "getShipLevels", "()Ljava/util/List;", "getStorageLevels", "getTheftMaxSuccessRate", "getTheftResolveDelayMinutes", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "3026-backend"})
    static final class ParsedIni {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels = null;
        private final long scheduledResourceIntervalMs = 0L;
        private final int defaultResourceQuotient = 0;
        private final double defaultMoney = 0.0;
        private final double theftMaxSuccessRate = 0.0;
        private final long theftResolveDelayMinutes = 0L;
        private final int islandReward1 = 0;
        private final int islandReward2 = 0;
        private final int islandReward3 = 0;
        private final int islandRewardDefault = 0;
        
        public ParsedIni(@org.jetbrains.annotations.NotNull()
        java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels, @org.jetbrains.annotations.NotNull()
        java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels, long scheduledResourceIntervalMs, int defaultResourceQuotient, double defaultMoney, double theftMaxSuccessRate, long theftResolveDelayMinutes, int islandReward1, int islandReward2, int islandReward3, int islandRewardDefault) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> getShipLevels() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> getStorageLevels() {
            return null;
        }
        
        public final long getScheduledResourceIntervalMs() {
            return 0L;
        }
        
        public final int getDefaultResourceQuotient() {
            return 0;
        }
        
        public final double getDefaultMoney() {
            return 0.0;
        }
        
        public final double getTheftMaxSuccessRate() {
            return 0.0;
        }
        
        public final long getTheftResolveDelayMinutes() {
            return 0L;
        }
        
        public final int getIslandReward1() {
            return 0;
        }
        
        public final int getIslandReward2() {
            return 0;
        }
        
        public final int getIslandReward3() {
            return 0;
        }
        
        public final int getIslandRewardDefault() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> component1() {
            return null;
        }
        
        public final int component10() {
            return 0;
        }
        
        public final int component11() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> component2() {
            return null;
        }
        
        public final long component3() {
            return 0L;
        }
        
        public final int component4() {
            return 0;
        }
        
        public final double component5() {
            return 0.0;
        }
        
        public final double component6() {
            return 0.0;
        }
        
        public final long component7() {
            return 0L;
        }
        
        public final int component8() {
            return 0;
        }
        
        public final int component9() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final fr.mma.df.codinggame.api.config.parameters.ParametersService.ParsedIni copy(@org.jetbrains.annotations.NotNull()
        java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels, @org.jetbrains.annotations.NotNull()
        java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels, long scheduledResourceIntervalMs, int defaultResourceQuotient, double defaultMoney, double theftMaxSuccessRate, long theftResolveDelayMinutes, int islandReward1, int islandReward2, int islandReward3, int islandRewardDefault) {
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
}