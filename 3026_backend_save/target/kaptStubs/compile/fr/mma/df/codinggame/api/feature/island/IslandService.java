package fr.mma.df.codinggame.api.feature.island;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0016\u00a2\u0006\u0002\u0010\u0013R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lfr/mma/df/codinggame/api/feature/island/IslandService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/island/Island;", "Lfr/mma/df/codinggame/api/feature/island/IslandDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/island/IslandRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/island/IslandMapper;", "(Lfr/mma/df/codinggame/api/feature/island/IslandRepository;Lfr/mma/df/codinggame/api/feature/island/IslandMapper;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "delete", "", "id", "getIslandZone", "", "islandId", "(Ljava/lang/String;)Ljava/lang/Integer;", "3026-backend"})
public class IslandService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.island.Island, fr.mma.df.codinggame.api.feature.island.IslandDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandMapper mapper = null;
    private final org.slf4j.Logger logger = null;
    
    public IslandService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandMapper mapper) {
        super(null, null);
    }
    
    @java.lang.Override()
    public void delete(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.Integer getIslandZone(@org.jetbrains.annotations.NotNull()
    java.lang.String islandId) {
        return null;
    }
}