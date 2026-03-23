package fr.mma.df.codinggame.api.feature.tax;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.tax.Tax}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\t\u0010*\u001a\u00020\tH\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u000b\u0010,\u001a\u0004\u0018\u00010\fH\u00c6\u0003JP\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u00d6\u0003J\t\u00103\u001a\u00020\tH\u00d6\u0001J\t\u00104\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u00065"}, d2 = {"Lfr/mma/df/codinggame/api/feature/tax/TaxDto;", "Ljava/io/Serializable;", "id", "", "type", "Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;", "state", "Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "amount", "", "remainingTime", "player", "Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;ILjava/lang/Integer;Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;)V", "getAmount", "()I", "setAmount", "(I)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getPlayer", "()Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "setPlayer", "(Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;)V", "getRemainingTime", "()Ljava/lang/Integer;", "setRemainingTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getState", "()Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "setState", "(Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;)V", "getType", "()Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/core/enums/TaxTypeEnum;Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;ILjava/lang/Integer;Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;)Lfr/mma/df/codinggame/api/feature/tax/TaxDto;", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class TaxDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TaxTypeEnum type;
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.TaxStateEnum state;
    private int amount;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer remainingTime;
    @jakarta.validation.constraints.NotNull(message = "Une tax doit appartenir a un player")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player;
    
    public TaxDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxTypeEnum type, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum state, int amount, @org.jetbrains.annotations.Nullable()
    java.lang.Integer remainingTime, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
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
    public final java.lang.Integer getRemainingTime() {
        return null;
    }
    
    public final void setRemainingTime(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.PlayerLiteDto getPlayer() {
        return null;
    }
    
    public final void setPlayer(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TaxTypeEnum component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.TaxStateEnum component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.player.PlayerLiteDto component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.tax.TaxDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxTypeEnum type, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum state, int amount, @org.jetbrains.annotations.Nullable()
    java.lang.Integer remainingTime, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto player) {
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