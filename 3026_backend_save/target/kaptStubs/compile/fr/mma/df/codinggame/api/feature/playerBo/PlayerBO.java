package fr.mma.df.codinggame.api.feature.playerBo;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r\u00a2\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\tH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\t\u0010(\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u00c6\u0003Js\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u00c6\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\u0007H\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u00060"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBO;", "", "id", "", "name", "color", "quotient", "", "money", "", "ship", "Lfr/mma/df/codinggame/api/feature/playerBo/ShipBO;", "resources", "", "Lfr/mma/df/codinggame/api/feature/resource/ResourceDto;", "discoveredIslandsCount", "lastMovements", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryDto;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IFLfr/mma/df/codinggame/api/feature/playerBo/ShipBO;Ljava/util/List;ILjava/util/List;)V", "getColor", "()Ljava/lang/String;", "getDiscoveredIslandsCount", "()I", "getId", "getLastMovements", "()Ljava/util/List;", "getMoney", "()F", "getName", "getQuotient", "getResources", "getShip", "()Lfr/mma/df/codinggame/api/feature/playerBo/ShipBO;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "3026-backend"})
public final class PlayerBO {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String color = null;
    private final int quotient = 0;
    private final float money = 0.0F;
    @org.jetbrains.annotations.Nullable()
    private final fr.mma.df.codinggame.api.feature.playerBo.ShipBO ship = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> resources = null;
    private final int discoveredIslandsCount = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> lastMovements = null;
    
    public PlayerBO(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String color, int quotient, float money, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.playerBo.ShipBO ship, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> resources, int discoveredIslandsCount, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> lastMovements) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getColor() {
        return null;
    }
    
    public final int getQuotient() {
        return 0;
    }
    
    public final float getMoney() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.playerBo.ShipBO getShip() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> getResources() {
        return null;
    }
    
    public final int getDiscoveredIslandsCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> getLastMovements() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final float component5() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.playerBo.ShipBO component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> component7() {
        return null;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.playerBo.PlayerBO copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String color, int quotient, float money, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.playerBo.ShipBO ship, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceDto> resources, int discoveredIslandsCount, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> lastMovements) {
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