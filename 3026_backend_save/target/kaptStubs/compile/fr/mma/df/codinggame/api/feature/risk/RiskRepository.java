package fr.mma.df.codinggame.api.feature.risk;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H&J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\'\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/risk/RiskRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/risk/Risk;", "", "findAll", "", "findRiskByCellCoordinates", "cellX", "", "cellY", "3026-backend"})
public abstract interface RiskRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.risk.Risk, java.lang.String> {
    
    @org.springframework.data.jpa.repository.Query(value = "\n        SELECT r FROM Risk r \n        WHERE :cellX >= r.xOrigin - r.xRange \n        AND   :cellX <= r.xOrigin + r.xRange\n        AND   :cellY >= r.yOrigin - r.yRange \n        AND   :cellY <= r.yOrigin + r.yRange\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract fr.mma.df.codinggame.api.feature.risk.Risk findRiskByCellCoordinates(int cellX, int cellY);
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.risk.Risk> findAll();
}