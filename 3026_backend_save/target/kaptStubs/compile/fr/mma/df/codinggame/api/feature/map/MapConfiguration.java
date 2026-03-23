package fr.mma.df.codinggame.api.feature.map;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e\u00a2\u0006\u0002\u0010\u0010R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00120\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014\u00a8\u0006\""}, d2 = {"Lfr/mma/df/codinggame/api/feature/map/MapConfiguration;", "", "width", "", "height", "seed", "", "scaleFactor", "", "saving", "", "minIslandSize", "maxIslandSize", "zones", "", "types", "(IIJDZIILjava/util/List;Ljava/util/List;)V", "directions", "Lkotlin/Pair;", "getDirections", "()Ljava/util/List;", "getHeight", "()I", "getMaxIslandSize", "getMinIslandSize", "getSaving", "()Z", "getScaleFactor", "()D", "getSeed", "()J", "getTypes", "getWidth", "getZones", "3026-backend"})
public final class MapConfiguration {
    private final int width = 0;
    private final int height = 0;
    private final long seed = 0L;
    private final double scaleFactor = 0.0;
    private final boolean saving = false;
    private final int minIslandSize = 0;
    private final int maxIslandSize = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Integer> zones = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.Double> types = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> directions = null;
    
    public MapConfiguration(int width, int height, long seed, double scaleFactor, boolean saving, int minIslandSize, int maxIslandSize, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> zones, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Double> types) {
        super();
    }
    
    public final int getWidth() {
        return 0;
    }
    
    public final int getHeight() {
        return 0;
    }
    
    public final long getSeed() {
        return 0L;
    }
    
    public final double getScaleFactor() {
        return 0.0;
    }
    
    public final boolean getSaving() {
        return false;
    }
    
    public final int getMinIslandSize() {
        return 0;
    }
    
    public final int getMaxIslandSize() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Integer> getZones() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Double> getTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getDirections() {
        return null;
    }
    
    public MapConfiguration() {
        super();
    }
}