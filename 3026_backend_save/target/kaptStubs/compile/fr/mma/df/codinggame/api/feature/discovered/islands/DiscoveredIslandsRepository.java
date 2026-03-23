package fr.mma.df.codinggame.api.feature.discovered.islands;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001c\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH&J\u001c\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\bH\'J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\bH\'J\u001c\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\bH\'\u00a8\u0006\u0012"}, d2 = {"Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslands;", "", "countByIsland_IdAndIslandState", "", "id", "islandState", "Lfr/mma/df/codinggame/api/feature/island/IslandStateEnum;", "deleteDiscoveredIslandsNotKnown", "", "state", "findByPlayer_IdAndIslandState", "", "Lfr/mma/df/codinggame/api/feature/island/Island;", "playerId", "updateStatusOnPlayerDiscoveredIslands", "newState", "3026-backend"})
public abstract interface DiscoveredIslandsRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands, java.lang.String> {
    
    @org.springframework.data.jpa.repository.Modifying()
    @org.springframework.data.jpa.repository.Query(value = "UPDATE DiscoveredIslands set islandState = :newState where player.id = :id and islandState != :newState")
    public abstract void updateStatusOnPlayerDiscoveredIslands(@org.springframework.data.repository.query.Param(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.springframework.data.repository.query.Param(value = "newState")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum newState);
    
    @org.springframework.data.jpa.repository.Modifying()
    @org.springframework.data.jpa.repository.Query(value = "DELETE FROM DiscoveredIslands d WHERE d.player.id = :id AND d.islandState = :state")
    public abstract void deleteDiscoveredIslandsNotKnown(@org.springframework.data.repository.query.Param(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.springframework.data.repository.query.Param(value = "state")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum state);
    
    public abstract int countByIsland_IdAndIslandState(@org.springframework.data.repository.query.Param(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.springframework.data.repository.query.Param(value = "islandState")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum islandState);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT d.island FROM DiscoveredIslands d WHERE d.player.id = :playerId AND d.islandState = :state")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.island.Island> findByPlayer_IdAndIslandState(@org.springframework.data.repository.query.Param(value = "playerId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.springframework.data.repository.query.Param(value = "state")
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandStateEnum state);
}