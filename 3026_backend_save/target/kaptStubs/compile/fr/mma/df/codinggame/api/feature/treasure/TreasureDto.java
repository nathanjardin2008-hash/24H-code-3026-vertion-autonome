package fr.mma.df.codinggame.api.feature.treasure;

/**
 * DTO pour les mises à jour (PATCH) et les réponses API.
 * Les champs sont nullables pour permettre les updates partielles.
 *
 * Pour la création (POST), utiliser TreasureCreateRequest qui a des champs obligatoires.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\rJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010&\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0010\u0010\'\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010(\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJV\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u000bH\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u00a8\u0006/"}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/TreasureDto;", "", "id", "", "cell", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;", "claimed", "", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "quantity", "", "money", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;Ljava/lang/Boolean;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCell", "()Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;", "setCell", "(Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;)V", "getClaimed", "()Ljava/lang/Boolean;", "setClaimed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMoney", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuantity", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setResourceType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;Ljava/lang/Boolean;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;Ljava/lang/Integer;Ljava/lang/Integer;)Lfr/mma/df/codinggame/api/feature/treasure/TreasureDto;", "equals", "other", "hashCode", "toString", "3026-backend"})
public final class TreasureDto {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto cell;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Boolean claimed;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType;
    @jakarta.validation.constraints.Min(value = 1L, message = "quantity doit \u00eatre strictement positif si fourni")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer quantity = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer money = null;
    
    public TreasureDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto cell, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean claimed, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, @org.jetbrains.annotations.Nullable()
    java.lang.Integer quantity, @org.jetbrains.annotations.Nullable()
    java.lang.Integer money) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto getCell() {
        return null;
    }
    
    public final void setCell(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean getClaimed() {
        return null;
    }
    
    public final void setClaimed(@org.jetbrains.annotations.Nullable()
    java.lang.Boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final void setResourceType(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getQuantity() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getMoney() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.treasure.TreasureDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto cell, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean claimed, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, @org.jetbrains.annotations.Nullable()
    java.lang.Integer quantity, @org.jetbrains.annotations.Nullable()
    java.lang.Integer money) {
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