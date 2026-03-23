package fr.mma.df.codinggame.api.feature.tax;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "tax")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\f\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\'\u0010(\"\u0004\b)\u0010*\u00a8\u0006+"}, d2 = {"Lfr/mma/df/codinggame/api/feature/tax/Tax;", "", "id", "", "type", "Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;", "state", "Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "amount", "", "createdAt", "Ljava/time/Instant;", "duration", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;ILjava/time/Instant;Ljava/lang/Integer;Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getAmount", "()I", "setAmount", "(I)V", "getCreatedAt", "()Ljava/time/Instant;", "setCreatedAt", "(Ljava/time/Instant;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getId", "()Ljava/lang/String;", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/Player;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/Player;)V", "getState", "()Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "setState", "(Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;)V", "getType", "()Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;)V", "3026-backend"})
public final class Tax {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TaxTypeEnum type;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TaxStateEnum state;
    private int amount;
    @org.jetbrains.annotations.Nullable()
    private java.time.Instant createdAt;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer duration;
    @jakarta.persistence.ManyToOne()
    @jakarta.persistence.JoinColumn(name = "player_id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.Player player;
    
    public Tax(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxTypeEnum type, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum state, int amount, @org.jetbrains.annotations.Nullable()
    java.time.Instant createdAt, @org.jetbrains.annotations.Nullable()
    java.lang.Integer duration, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player player) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TaxTypeEnum getType() {
        return null;
    }
    
    public final void setType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxTypeEnum p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TaxStateEnum getState() {
        return null;
    }
    
    public final void setState(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum p0) {
    }
    
    public final int getAmount() {
        return 0;
    }
    
    public final void setAmount(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.Instant getCreatedAt() {
        return null;
    }
    
    public final void setCreatedAt(@org.jetbrains.annotations.Nullable()
    java.time.Instant p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getDuration() {
        return null;
    }
    
    public final void setDuration(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.Player getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.Player p0) {
    }
}