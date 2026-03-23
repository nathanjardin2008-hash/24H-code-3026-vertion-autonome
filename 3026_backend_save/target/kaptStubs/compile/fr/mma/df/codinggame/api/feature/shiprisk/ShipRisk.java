package fr.mma.df.codinggame.api.feature.shiprisk;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "ship_risk")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Lfr/mma/df/codinggame/api/feature/shiprisk/ShipRisk;", "", "id", "", "ship", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "risk", "Lfr/mma/df/codinggame/api/feature/risk/Risk;", "immobilizedAt", "Ljava/time/LocalDateTime;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/ship/Ship;Lfr/mma/df/codinggame/api/feature/risk/Risk;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getImmobilizedAt", "()Ljava/time/LocalDateTime;", "getRisk", "()Lfr/mma/df/codinggame/api/feature/risk/Risk;", "getShip", "()Lfr/mma/df/codinggame/api/feature/ship/Ship;", "3026-backend"})
public final class ShipRisk {
    @jakarta.persistence.Id()
    @jakarta.persistence.GeneratedValue()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "ship_id")
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.Ship ship = null;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "risk_id")
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.Risk risk = null;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime immobilizedAt = null;
    
    public ShipRisk(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.Risk risk, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime immobilizedAt) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.ship.Ship getShip() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.risk.Risk getRisk() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getImmobilizedAt() {
        return null;
    }
}