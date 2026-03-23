package fr.mma.df.codinggame.api.feature.storageLevel;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J/\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0016\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelService;", "", "repository", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;", "(Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelRepository;)V", "getCostResourceA", "", "level", "getCostResourceB", "getCostResourcePers", "getEntity", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "getMaxResourceA", "getMaxResourceB", "getMaxResourcePers", "getName", "", "getPerLevel", "T", "accessor", "Lkotlin/Function1;", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "3026-backend"})
public class StorageLevelService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository repository = null;
    
    public StorageLevelService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelRepository repository) {
        super();
    }
    
    /**
     * Charge un niveau d'entrepôt ou rejette une exception métier.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel getEntity(int level) {
        return null;
    }
    
    /**
     * Méthode générique pour accéder à une propriété d'un StorageLevel.
     */
    public <T extends java.lang.Object>T getPerLevel(int level, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel, ? extends T> accessor) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getName(int level) {
        return null;
    }
    
    public int getMaxResourcePers(int level) {
        return 0;
    }
    
    public int getMaxResourceA(int level) {
        return 0;
    }
    
    public int getMaxResourceB(int level) {
        return 0;
    }
    
    public int getCostResourcePers(int level) {
        return 0;
    }
    
    public int getCostResourceA(int level) {
        return 0;
    }
    
    public int getCostResourceB(int level) {
        return 0;
    }
}