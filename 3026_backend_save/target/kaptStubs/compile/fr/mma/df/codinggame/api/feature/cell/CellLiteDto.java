package fr.mma.df.codinggame.api.feature.cell;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.cell.Cell}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012\u00a8\u0006!"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "Ljava/io/Serializable;", "id", "", "x", "", "y", "type", "Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "zone", "(Ljava/lang/String;IILfr/mma/df/codinggame/api/core/enums/CellTypeEnum;I)V", "getId", "()Ljava/lang/String;", "getType", "()Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;", "setType", "(Lfr/mma/df/codinggame/api/core/enums/CellTypeEnum;)V", "getX", "()I", "getY", "getZone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "3026-backend"})
public final class CellLiteDto implements java.io.Serializable {
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @jakarta.validation.constraints.NotNull()
    private final int x = 0;
    @jakarta.validation.constraints.NotNull()
    private final int y = 0;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.NotNull()
    private fr.mma.df.codinggame.api.core.enums.CellTypeEnum type;
    @jakarta.validation.constraints.NotNull()
    private final int zone = 0;
    
    public CellLiteDto(@org.jetbrains.annotations.NotNull()
    java.lang.String id, int x, int y, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum type, int zone) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    public final int getX() {
        return 0;
    }
    
    public final int getY() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.CellTypeEnum getType() {
        return null;
    }
    
    public final void setType(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum p0) {
    }
    
    public final int getZone() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    public final int component2() {
        return 0;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.core.enums.CellTypeEnum component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.cell.CellLiteDto copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, int x, int y, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.CellTypeEnum type, int zone) {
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