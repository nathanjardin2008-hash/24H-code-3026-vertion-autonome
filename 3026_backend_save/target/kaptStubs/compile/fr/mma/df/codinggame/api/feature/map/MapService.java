package fr.mma.df.codinggame.api.feature.map;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017H\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\u0006\u0010\u001f\u001a\u00020\u001cH\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0012J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lfr/mma/df/codinggame/api/feature/map/MapService;", "", "islandRepository", "Lfr/mma/df/codinggame/api/feature/island/IslandRepository;", "cellRepository", "Lfr/mma/df/codinggame/api/feature/cell/CellRepository;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "mapRepository", "Lfr/mma/df/codinggame/api/feature/map/MapRepository;", "mapGenerator", "Lfr/mma/df/codinggame/api/feature/map/MapGenerator;", "cellMapper", "Lfr/mma/df/codinggame/api/feature/cell/CellMapper;", "islandMapper", "Lfr/mma/df/codinggame/api/feature/island/IslandMapper;", "(Lfr/mma/df/codinggame/api/feature/island/IslandRepository;Lfr/mma/df/codinggame/api/feature/cell/CellRepository;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/map/MapRepository;Lfr/mma/df/codinggame/api/feature/map/MapGenerator;Lfr/mma/df/codinggame/api/feature/cell/CellMapper;Lfr/mma/df/codinggame/api/feature/island/IslandMapper;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "applyFixedIslands", "", "cells", "", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "attributeIslandToPlayer", "Lfr/mma/df/codinggame/api/feature/island/Island;", "createIsland", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "cellsDto", "deleteIsland", "cell", "generate", "mapConfig", "Lfr/mma/df/codinggame/api/feature/map/MapConfiguration;", "generateRandomName", "", "getMapConfigEntity", "Lfr/mma/df/codinggame/api/feature/map/Map;", "3026-backend"})
public class MapService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandRepository islandRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellRepository cellRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.map.MapRepository mapRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.map.MapGenerator mapGenerator = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellMapper cellMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.island.IslandMapper islandMapper = null;
    private final org.slf4j.Logger logger = null;
    
    public MapService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandRepository islandRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellRepository cellRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapRepository mapRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapGenerator mapGenerator, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellMapper cellMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandMapper islandMapper) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> generate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapConfiguration mapConfig) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> createIsland(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> cellsDto) {
        return null;
    }
    
    public void applyFixedIslands(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> cells) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> deleteIsland(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellDto cell) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.island.Island attributeIslandToPlayer() {
        return null;
    }
    
    private java.lang.String generateRandomName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.map.Map getMapConfigEntity() {
        return null;
    }
}