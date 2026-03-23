package fr.mma.df.codinggame.api.feature.ship;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/MovementResponseDto;", "", "discoveredCells", "", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "position", "energy", "", "(Ljava/util/List;Lfr/mma/df/codinggame/api/feature/cell/CellDto;I)V", "getDiscoveredCells", "()Ljava/util/List;", "getEnergy", "()I", "getPosition", "()Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "3026-backend"})
public final class MovementResponseDto {
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> discoveredCells = null;
    @org.jetbrains.annotations.Nullable()
    private final fr.mma.df.codinggame.api.feature.cell.CellDto position = null;
    private final int energy = 0;
    
    public MovementResponseDto(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> discoveredCells, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.CellDto position, int energy) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> getDiscoveredCells() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.cell.CellDto getPosition() {
        return null;
    }
    
    public final int getEnergy() {
        return 0;
    }
}