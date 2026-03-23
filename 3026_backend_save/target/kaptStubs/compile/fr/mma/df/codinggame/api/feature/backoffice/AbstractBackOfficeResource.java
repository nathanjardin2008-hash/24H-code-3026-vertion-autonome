package fr.mma.df.codinggame.api.feature.backoffice;

@org.springframework.web.bind.annotation.CrossOrigin(origins = {"*"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\b\b\u0002\u0010\u0003*\u00020\u00042\u00020\u0005B\u001f\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\u00028\u00012\b\b\u0001\u0010\n\u001a\u00028\u0001H\u0017\u00a2\u0006\u0002\u0010\u000bJ\u0017\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00028\u0002H\u0017\u00a2\u0006\u0002\u0010\u000fJ\u0017\u0010\u0010\u001a\u00028\u00012\b\b\u0001\u0010\u000e\u001a\u00028\u0002H\u0017\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0017J!\u0010\u0014\u001a\u00028\u00012\b\b\u0001\u0010\u000e\u001a\u00028\u00022\b\b\u0001\u0010\n\u001a\u00028\u0001H\u0017\u00a2\u0006\u0002\u0010\u0015R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "E", "D", "ID", "Ljava/io/Serializable;", "", "service", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "(Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;)V", "create", "dto", "(Ljava/lang/Object;)Ljava/lang/Object;", "delete", "", "id", "(Ljava/io/Serializable;)V", "read", "(Ljava/io/Serializable;)Ljava/lang/Object;", "readAll", "", "update", "(Ljava/io/Serializable;Ljava/lang/Object;)Ljava/lang/Object;", "3026-backend"})
public abstract class AbstractBackOfficeResource<E extends java.lang.Object, D extends java.lang.Object, ID extends java.io.Serializable> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<E, D, ID> service = null;
    
    public AbstractBackOfficeResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<E, D, ID> service) {
        super();
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @org.jetbrains.annotations.NotNull()
    public java.util.List<D> readAll() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    public D read(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    ID id) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    public D create(@org.springframework.web.bind.annotation.RequestBody()
    D dto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PatchMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    public D update(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    ID id, @org.springframework.web.bind.annotation.RequestBody()
    D dto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.DeleteMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.NO_CONTENT)
    public void delete(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    ID id) {
    }
}