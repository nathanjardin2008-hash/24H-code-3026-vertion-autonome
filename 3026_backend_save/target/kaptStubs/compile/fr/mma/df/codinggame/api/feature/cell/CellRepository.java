package fr.mma.df.codinggame.api.feature.cell;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u0006H\'J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/CellRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "", "findByXAndY", "x", "", "y", "findCellsWithinDistance", "", "distance", "getCellByXAndY", "3026-backend"})
public abstract interface CellRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.cell.Cell, java.lang.String> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cell.Cell getCellByXAndY(int x, int y);
    
    @org.jetbrains.annotations.Nullable()
    public abstract fr.mma.df.codinggame.api.feature.cell.Cell findByXAndY(int x, int y);
    
    @org.springframework.data.jpa.repository.Query(value = "\n        SELECT *\n        FROM cell\n        WHERE x BETWEEN :x - :distance AND :x + :distance\n          AND y BETWEEN :y - :distance AND :y + :distance\n          AND ABS(x - :x) + ABS(y - :y) <= :distance\n    ", nativeQuery = true)
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.cell.Cell> findCellsWithinDistance(@org.springframework.data.repository.query.Param(value = "x")
    int x, @org.springframework.data.repository.query.Param(value = "y")
    int y, @org.springframework.data.repository.query.Param(value = "distance")
    int distance);
}