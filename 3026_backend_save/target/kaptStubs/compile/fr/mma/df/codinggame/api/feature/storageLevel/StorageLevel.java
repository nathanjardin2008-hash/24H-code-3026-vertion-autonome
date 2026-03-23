package fr.mma.df.codinggame.api.feature.storageLevel;

/**
 * Les StorageLevel sont constitués par .ini ou par la BDD
 */
@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "storage_level")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u0006 "}, d2 = {"Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevel;", "", "id", "", "name", "", "maxResourcePers", "maxResourceA", "maxResourceB", "costResourcePers", "costResourceA", "costResourceB", "(ILjava/lang/String;IIIIII)V", "getCostResourceA", "()I", "setCostResourceA", "(I)V", "getCostResourceB", "setCostResourceB", "getCostResourcePers", "setCostResourcePers", "getId", "getMaxResourceA", "setMaxResourceA", "getMaxResourceB", "setMaxResourceB", "getMaxResourcePers", "setMaxResourcePers", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "3026-backend"})
public final class StorageLevel {
    @jakarta.persistence.Id()
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String name;
    private int maxResourcePers;
    private int maxResourceA;
    private int maxResourceB;
    private int costResourcePers;
    private int costResourceA;
    private int costResourceB;
    
    public StorageLevel(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, int maxResourcePers, int maxResourceA, int maxResourceB, int costResourcePers, int costResourceA, int costResourceB) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    public final void setName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final int getMaxResourcePers() {
        return 0;
    }
    
    public final void setMaxResourcePers(int p0) {
    }
    
    public final int getMaxResourceA() {
        return 0;
    }
    
    public final void setMaxResourceA(int p0) {
    }
    
    public final int getMaxResourceB() {
        return 0;
    }
    
    public final void setMaxResourceB(int p0) {
    }
    
    public final int getCostResourcePers() {
        return 0;
    }
    
    public final void setCostResourcePers(int p0) {
    }
    
    public final int getCostResourceA() {
        return 0;
    }
    
    public final void setCostResourceA(int p0) {
    }
    
    public final int getCostResourceB() {
        return 0;
    }
    
    public final void setCostResourceB(int p0) {
    }
}