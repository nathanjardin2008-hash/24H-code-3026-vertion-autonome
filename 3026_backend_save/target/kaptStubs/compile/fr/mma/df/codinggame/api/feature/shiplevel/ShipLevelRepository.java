package fr.mma.df.codinggame.api.feature.shiplevel;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\'\u00a8\u0006\u0007"}, d2 = {"Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevelRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "", "findAllNames", "", "", "3026-backend"})
public abstract interface ShipLevelRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel, java.lang.Integer> {
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT s.name FROM ShipLevel s")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<java.lang.String> findAllNames();
}