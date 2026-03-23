package fr.mma.df.codinggame.api.feature.cell;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.cell.Cell}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\bH\u00c6\u0003J\t\u0010;\u001a\u00020\u0005H\u00c6\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u00c6\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bH\u00c6\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u0010\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0003J\u008b\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00c6\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u00d6\u0003J\t\u0010H\u001a\u00020\u0005H\u00d6\u0001J\t\u0010I\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b\'\u0010!R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010/\"\u0004\b5\u00101\u00a8\u0006J"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "Ljava/io/Serializable;", "id", "", "x", "", "y", "type", "Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "zone", "ships", "", "Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "visibilityState", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateLiteDto;", "positionHistory", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryLiteDto;", "island", "Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "risk", "Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;", "(Ljava/lang/String;IILfr/mma/df/codinggame/api/core/enums/CellTypeEnum;ILjava/util/List;Ljava/util/List;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getIsland", "()Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "setIsland", "(Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;)V", "getPositionHistory", "()Ljava/util/List;", "setPositionHistory", "(Ljava/util/List;)V", "getRisk", "()Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;", "setRisk", "(Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;)V", "getShips", "setShips", "getType", "()Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;)V", "getVisibilityState", "setVisibilityState", "getX", "()I", "setX", "(I)V", "getY", "setY", "getZone", "setZone", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "convertToUserFormat", "", "shipId", "copy", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class CellDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    private int x;
    private int y;
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.CellTypeEnum type;
    private int zone;
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> ships;
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> visibilityState;
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> positionHistory;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.IslandLiteDto island;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.risk.RiskLiteDto risk;
    
    public CellDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int x, int y, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum type, int zone, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> ships, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> visibilityState, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> positionHistory, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto island, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.risk.RiskLiteDto risk) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final int getX() {
        return 0;
    }
    
    public final void setX(int p0) {
    }
    
    public final int getY() {
        return 0;
    }
    
    public final void setY(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.CellTypeEnum getType() {
        return null;
    }
    
    public final void setType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum p0) {
    }
    
    public final int getZone() {
        return 0;
    }
    
    public final void setZone(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> getShips() {
        return null;
    }
    
    public final void setShips(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> getVisibilityState() {
        return null;
    }
    
    public final void setVisibilityState(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> getPositionHistory() {
        return null;
    }
    
    public final void setPositionHistory(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.IslandLiteDto getIsland() {
        return null;
    }
    
    public final void setIsland(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.risk.RiskLiteDto getRisk() {
        return null;
    }
    
    public final void setRisk(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.risk.RiskLiteDto p0) {
    }
    
    public final void convertToUserFormat(@org.jetbrains.annotations.Nullable()
    java.lang.String shipId) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.risk.RiskLiteDto component10() {
        return null;
    }
    
    public final int component2() {
        return 0;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.CellTypeEnum component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.IslandLiteDto component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.cell.CellDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int x, int y, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum type, int zone, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.ShipLiteDto> ships, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto> visibilityState, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto> positionHistory, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto island, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.risk.RiskLiteDto risk) {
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