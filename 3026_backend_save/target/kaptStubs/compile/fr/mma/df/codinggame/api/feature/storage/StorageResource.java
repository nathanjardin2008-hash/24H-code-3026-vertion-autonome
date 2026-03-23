package fr.mma.df.codinggame.api.feature.storage;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/storage"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0017J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0017J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0017J\b\u0010\u000e\u001a\u00020\u000fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lfr/mma/df/codinggame/api/feature/storage/StorageResource;", "", "storageService", "Lfr/mma/df/codinggame/api/feature/storage/StorageService;", "(Lfr/mma/df/codinggame/api/feature/storage/StorageService;)V", "canUpgrade", "Lorg/springframework/http/ResponseEntity;", "", "create", "Ljava/util/UUID;", "read", "Lfr/mma/df/codinggame/api/feature/storage/StorageDto;", "readNextLevel", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelDto;", "upgrade", "Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "3026-backend"})
public class StorageResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storage.StorageService storageService = null;
    
    public StorageResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageService storageService) {
        super();
    }
    
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.GetMapping()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.feature.storage.StorageDto> read() {
        return null;
    }
    
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.GetMapping(value = {"/next-level"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelDto> readNextLevel() {
        return null;
    }
    
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'ADMIN\')")
    @org.springframework.web.bind.annotation.PostMapping()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.util.UUID> create() {
        return null;
    }
    
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.GetMapping(value = {"/can-upgrade"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<java.lang.Boolean> canUpgrade() {
        return null;
    }
    
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.PutMapping(value = {"/upgrade"})
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storage.StorageLiteDto upgrade() {
        return null;
    }
}