package fr.mma.df.codinggame.api.config.parameters;

/**
 * DTO représentant les paramètres d'un niveau de bateau,
 * chargé depuis parameters.ini au démarrage via ParametersService
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010&\u001a\u00020\'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001J\t\u0010*\u001a\u00020\u0005H\u00d6\u0001R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000f\u00a8\u0006+"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "", "id", "", "name", "", "visibilityRange", "maxMovement", "speed", "", "costResourcePers", "costResourceA", "costResourceB", "(ILjava/lang/String;IIJIII)V", "getCostResourceA", "()I", "setCostResourceA", "(I)V", "getCostResourceB", "setCostResourceB", "getCostResourcePers", "setCostResourcePers", "getId", "getMaxMovement", "getName", "()Ljava/lang/String;", "getSpeed", "()J", "getVisibilityRange", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "3026-backend"})
public final class ShipLevelParameterDto {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;
    private final int visibilityRange = 0;
    private final int maxMovement = 0;
    private final long speed = 0L;
    
    /**
     * Coût en ressource personnelle du joueur
     */
    private int costResourcePers;
    
    /**
     * Coût en ressource A du joueur
     */
    private int costResourceA;
    
    /**
     * Coût en ressource B du joueur
     */
    private int costResourceB;
    
    public ShipLevelParameterDto(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int visibilityRange, int maxMovement, long speed, int costResourcePers, int costResourceA, int costResourceB) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    public final int getVisibilityRange() {
        return 0;
    }
    
    public final int getMaxMovement() {
        return 0;
    }
    
    public final long getSpeed() {
        return 0L;
    }
    
    /**
     * Coût en ressource personnelle du joueur
     */
    public final int getCostResourcePers() {
        return 0;
    }
    
    /**
     * Coût en ressource personnelle du joueur
     */
    public final void setCostResourcePers(int p0) {
    }
    
    /**
     * Coût en ressource A du joueur
     */
    public final int getCostResourceA() {
        return 0;
    }
    
    /**
     * Coût en ressource A du joueur
     */
    public final void setCostResourceA(int p0) {
    }
    
    /**
     * Coût en ressource B du joueur
     */
    public final int getCostResourceB() {
        return 0;
    }
    
    /**
     * Coût en ressource B du joueur
     */
    public final void setCostResourceB(int p0) {
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final long component5() {
        return 0L;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int visibilityRange, int maxMovement, long speed, int costResourcePers, int costResourceA, int costResourceB) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}