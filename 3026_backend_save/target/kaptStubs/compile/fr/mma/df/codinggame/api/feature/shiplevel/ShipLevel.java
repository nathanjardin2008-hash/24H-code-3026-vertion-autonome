package fr.mma.df.codinggame.api.feature.shiplevel;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "ship_level")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u0010R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001e\u00a8\u0006-"}, d2 = {"Lfr/mma/df/codinggame/api/feature/shiplevel/ShipLevel;", "", "id", "", "name", "", "visibilityRange", "maxMovement", "speed", "", "costResourcePers", "costResourceA", "costResourceB", "ships", "", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "(Ljava/lang/Integer;Ljava/lang/String;IIJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getCostResourceA", "()Ljava/lang/Integer;", "setCostResourceA", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCostResourceB", "setCostResourceB", "getCostResourcePers", "setCostResourcePers", "getId", "getMaxMovement", "()I", "setMaxMovement", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getShips", "()Ljava/util/List;", "setShips", "(Ljava/util/List;)V", "getSpeed", "()J", "setSpeed", "(J)V", "getVisibilityRange", "setVisibilityRange", "3026-backend"})
public final class ShipLevel {
    @jakarta.persistence.Id()
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer id = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String name;
    private int visibilityRange;
    private int maxMovement;
    @jakarta.persistence.Column(name = "speed")
    private long speed;
    @jakarta.persistence.Column(name = "cost_resource_pers")
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer costResourcePers;
    @jakarta.persistence.Column(name = "cost_resource_a")
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer costResourceA;
    @jakarta.persistence.Column(name = "cost_resource_b")
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer costResourceB;
    @jakarta.persistence.OneToMany(mappedBy = "level")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> ships;
    
    public ShipLevel(@org.jetbrains.annotations.Nullable()
    java.lang.Integer id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int visibilityRange, int maxMovement, long speed, @org.jetbrains.annotations.Nullable()
    java.lang.Integer costResourcePers, @org.jetbrains.annotations.Nullable()
    java.lang.Integer costResourceA, @org.jetbrains.annotations.Nullable()
    java.lang.Integer costResourceB, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> ships) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    public final void setName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final int getVisibilityRange() {
        return 0;
    }
    
    public final void setVisibilityRange(int p0) {
    }
    
    public final int getMaxMovement() {
        return 0;
    }
    
    public final void setMaxMovement(int p0) {
    }
    
    public final long getSpeed() {
        return 0L;
    }
    
    public final void setSpeed(long p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getCostResourcePers() {
        return null;
    }
    
    public final void setCostResourcePers(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getCostResourceA() {
        return null;
    }
    
    public final void setCostResourceA(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getCostResourceB() {
        return null;
    }
    
    public final void setCostResourceB(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> getShips() {
        return null;
    }
    
    public final void setShips(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.ship.Ship> p0) {
    }
}