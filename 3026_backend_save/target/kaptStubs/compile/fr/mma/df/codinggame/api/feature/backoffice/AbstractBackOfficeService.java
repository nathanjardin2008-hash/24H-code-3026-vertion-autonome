package fr.mma.df.codinggame.api.feature.backoffice;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\b\b\u0002\u0010\u0003*\u00020\u00042\u00020\u0005B-\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u00a2\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0002H\u0016\u00a2\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0002H\u0016\u00a2\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00028\u0002H\u0016\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0016J\u001d\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "E", "D", "ID", "Ljava/io/Serializable;", "", "repository", "Lorg/springframework/data/jpa/repository/JpaRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "(Lorg/springframework/data/jpa/repository/JpaRepository;Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;)V", "create", "dto", "(Ljava/lang/Object;)Ljava/lang/Object;", "delete", "", "id", "(Ljava/io/Serializable;)V", "getEntity", "(Ljava/io/Serializable;)Ljava/lang/Object;", "read", "readAll", "", "update", "(Ljava/io/Serializable;Ljava/lang/Object;)Ljava/lang/Object;", "3026-backend"})
public abstract class AbstractBackOfficeService<E extends java.lang.Object, D extends java.lang.Object, ID extends java.io.Serializable> {
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.data.jpa.repository.JpaRepository<E, ID> repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.backoffice.BoMapper<E, D> mapper = null;
    
    public AbstractBackOfficeService(@org.jetbrains.annotations.NotNull()
    org.springframework.data.jpa.repository.JpaRepository<E, ID> repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.backoffice.BoMapper<E, D> mapper) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<D> readAll() {
        return null;
    }
    
    public D read(@org.jetbrains.annotations.NotNull()
    ID id) {
        return null;
    }
    
    public D create(D dto) {
        return null;
    }
    
    public D update(@org.jetbrains.annotations.NotNull()
    ID id, D dto) {
        return null;
    }
    
    public void delete(@org.jetbrains.annotations.NotNull()
    ID id) {
    }
    
    public E getEntity(@org.jetbrains.annotations.NotNull()
    ID id) {
        return null;
    }
}