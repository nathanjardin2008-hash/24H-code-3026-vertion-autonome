package fr.mma.df.codinggame.api.feature.resource;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.resource.Resource}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/resource/ResourceLiteDto;", "Ljava/io/Serializable;", "id", "", "quantity", "", "type", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "(Ljava/lang/String;ILfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getQuantity", "()I", "setQuantity", "(I)V", "getType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class ResourceLiteDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    private int quantity;
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum type;
    
    public ResourceLiteDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int quantity, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum type) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final int getQuantity() {
        return 0;
    }
    
    public final void setQuantity(int p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getType() {
        return null;
    }
    
    public final void setType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    public final int component2() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, int quantity, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum type) {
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