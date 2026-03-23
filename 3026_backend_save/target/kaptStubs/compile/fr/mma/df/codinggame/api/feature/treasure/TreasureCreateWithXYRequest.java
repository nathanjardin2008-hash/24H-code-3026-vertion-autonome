package fr.mma.df.codinggame.api.feature.treasure;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r\u00a8\u0006$"}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/TreasureCreateWithXYRequest;", "", "x", "", "y", "resourceType", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "quantity", "money", "(IILfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;II)V", "getMoney", "()I", "setMoney", "(I)V", "getQuantity", "setQuantity", "getResourceType", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setResourceType", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "getX", "setX", "getY", "setY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "3026-backend"})
public final class TreasureCreateWithXYRequest {
    @jakarta.validation.constraints.NotNull(message = "Coordonn\u00e9e X ne peut pas \u00eatre vide")
    private int x;
    @jakarta.validation.constraints.NotNull(message = "Coordonn\u00e9e X ne peut pas \u00eatre vide")
    private int y;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType;
    private int quantity;
    private int money;
    
    public TreasureCreateWithXYRequest(int x, int y, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, int quantity, int money) {
        super();
    }
    
    public final int getX() {
        return 0;
    }
    
    public final void setX(int p0) {
    }
    
    public final int getY() {
        return 0;
    }
    
    public final void setY(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getResourceType() {
        return null;
    }
    
    public final void setResourceType(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    public final int getQuantity() {
        return 0;
    }
    
    public final void setQuantity(int p0) {
    }
    
    public final int getMoney() {
        return 0;
    }
    
    public final void setMoney(int p0) {
    }
    
    public final int component1() {
        return 0;
    }
    
    public final int component2() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.treasure.TreasureCreateWithXYRequest copy(int x, int y, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum resourceType, int quantity, int money) {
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