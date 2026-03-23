package fr.mma.df.codinggame.api.feature.map;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0012J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/map/MapGenerator;", "", "()V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "determineZone", "", "coordx", "coordy", "mapConfig", "Lfr/mma/df/codinggame/api/feature/map/MapConfiguration;", "generateMap", "", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "3026-backend"})
public class MapGenerator {
    private final org.slf4j.Logger logger = null;
    
    public MapGenerator() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> generateMap(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapConfiguration mapConfig) {
        return null;
    }
    
    private int determineZone(int coordx, int coordy, fr.mma.df.codinggame.api.feature.map.MapConfiguration mapConfig) {
        return 0;
    }
}