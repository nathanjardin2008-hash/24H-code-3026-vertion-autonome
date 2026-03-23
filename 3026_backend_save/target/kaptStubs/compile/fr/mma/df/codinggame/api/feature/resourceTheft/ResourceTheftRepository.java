package fr.mma.df.codinggame.api.feature.resourceTheft;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0003H&\u00a8\u0006\u000e"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheftRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/resourceTheft/ResourceTheft;", "", "existsByAttackerIdAndStatus", "", "attackerId", "status", "Lfr/mma/df/codinggame/api/core/enums/TheftStatus;", "findAllByStatusAndResolveAtBefore", "", "time", "Ljava/time/LocalDateTime;", "findByAttackerId", "3026-backend"})
public abstract interface ResourceTheftRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft, java.lang.String> {
    
    public abstract boolean existsByAttackerIdAndStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String attackerId, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus status);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft> findAllByStatusAndResolveAtBefore(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TheftStatus status, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime time);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft> findByAttackerId(@org.jetbrains.annotations.NotNull()
    java.lang.String attackerId);
}