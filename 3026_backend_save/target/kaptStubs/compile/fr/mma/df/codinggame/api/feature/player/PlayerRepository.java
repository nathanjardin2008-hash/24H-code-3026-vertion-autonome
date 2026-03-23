package fr.mma.df.codinggame.api.feature.player;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&\u00a8\u0006\u000e"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/player/Player;", "", "countByResource", "", "", "", "existsByName", "", "name", "findTop2ByResourcesTypeOrderByResourcesQuantityDesc", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "3026-backend"})
public abstract interface PlayerRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.player.Player, java.lang.String> {
    
    public abstract boolean existsByName(@org.jetbrains.annotations.NotNull()
    java.lang.String name);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.player.Player> findTop2ByResourcesTypeOrderByResourcesQuantityDesc(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT p.mainResource, COUNT(p) FROM Player p WHERE p.mainResource IS NOT NULL GROUP BY p.mainResource")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<java.lang.Object[]> countByResource();
}