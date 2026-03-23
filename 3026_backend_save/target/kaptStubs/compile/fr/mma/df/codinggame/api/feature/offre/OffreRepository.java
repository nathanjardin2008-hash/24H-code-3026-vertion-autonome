package fr.mma.df.codinggame.api.feature.offre;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/offre/OffreRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/offre/Offre;", "", "existsByIdAndOwnerId", "", "id", "owner", "existsByOwnerAndResourceType", "Lfr/mma/df/codinggame/api/feature/player/Player;", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "3026-backend"})
public abstract interface OffreRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.offre.Offre, java.lang.String> {
    
    public abstract boolean existsByOwnerAndResourceType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player owner, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType);
    
    public abstract boolean existsByIdAndOwnerId(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String owner);
}