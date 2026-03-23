package fr.mma.df.codinggame.api.feature.backoffice;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&J\u0015\u0010\r\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H&\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH&\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "E", "D", "", "()V", "partialUpdate", "dto", "entity", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "toDto", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "entities", "toEntity", "dtos", "3026-backend"})
public abstract class BoMapper<E extends java.lang.Object, D extends java.lang.Object> {
    
    public BoMapper() {
        super();
    }
    
    public abstract D toDto(E entity);
    
    public abstract E toEntity(D dto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<D> toDto(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends E> entities);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<E> toEntity(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends D> dtos);
    
    public abstract E partialUpdate(D dto, E entity);
}