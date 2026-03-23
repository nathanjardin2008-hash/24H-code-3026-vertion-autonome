package fr.mma.df.codinggame.api.feature.treasure;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\'\u00a8\u0006\b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/TreasureRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/treasure/Treasure;", "", "existsByCell_Id", "", "cellId", "findByCellId", "3026-backend"})
public abstract interface TreasureRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.treasure.Treasure, java.lang.String> {
    
    /**
     * Cherche un Treasure sur une Cell donnée avec son Island (LEFT JOIN FETCH).
     * Utilisé lors de l'exploration d'une cellule pour récupérer le trésor s'il existe.
     * Évite les N+1 queries en chargeant l'island en même temps.
     */
    @org.springframework.data.jpa.repository.Query(value = "SELECT t FROM Treasure t WHERE t.cell.id = :cellId")
    @org.jetbrains.annotations.Nullable()
    public abstract fr.mma.df.codinggame.api.feature.treasure.Treasure findByCellId(@org.jetbrains.annotations.NotNull()
    java.lang.String cellId);
    
    /**
     * Vérifie si un Treasure existe sur une Cell donnée.
     * Requête optimisée (COUNT) pour la validation métier lors de la création.
     */
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(t) > 0 FROM Treasure t WHERE t.cell.id = :cellId")
    public abstract boolean existsByCell_Id(@org.jetbrains.annotations.NotNull()
    java.lang.String cellId);
}