package fr.mma.df.codinggame.api.feature.island;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0001\u0010\t\u001a\u00020\u0003H\'\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/island/IslandRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/island/Island;", "", "findByZone", "", "zone", "", "getIslandZones", "islandId", "3026-backend"})
public abstract interface IslandRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.island.Island, java.lang.String> {
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT c.zone FROM Cell c WHERE c.island.id = :islandId GROUP BY c.zone ORDER BY COUNT(c.zone) DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<java.lang.Integer> getIslandZones(@org.springframework.data.repository.query.Param(value = "islandId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String islandId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.island.Island> findByZone(int zone);
}