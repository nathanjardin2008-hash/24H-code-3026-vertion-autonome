package fr.mma.df.codinggame.api.feature.storage;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\u0010H\u0017J\b\u0010\u0011\u001a\u00020\u0012H\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J4\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0012J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 H\u0016J\b\u0010%\u001a\u00020 H\u0017R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lfr/mma/df/codinggame/api/feature/storage/StorageService;", "", "storageRepository", "Lfr/mma/df/codinggame/api/feature/storage/StorageRepository;", "storageLevelService", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelService;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "(Lfr/mma/df/codinggame/api/feature/storage/StorageRepository;Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelService;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;)V", "canUpgrade", "", "create", "Ljava/util/UUID;", "getCurrentPlayer", "Lfr/mma/df/codinggame/api/feature/player/Player;", "read", "Lfr/mma/df/codinggame/api/feature/storage/StorageDto;", "readNextLevel", "Lfr/mma/df/codinggame/api/feature/storageLevel/StorageLevelDto;", "resolveResourceMap", "", "", "", "player", "pers", "a", "b", "toStorageLiteDto", "Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "storage", "Lfr/mma/df/codinggame/api/feature/storage/Storage;", "toStorageLiteDtoUserFormat", "storageLiteDto", "upgrade", "3026-backend"})
public class StorageService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storage.StorageRepository storageRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelService storageLevelService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    
    public StorageService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageRepository storageRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelService storageLevelService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService) {
        super();
    }
    
    private fr.mma.df.codinggame.api.feature.player.Player getCurrentPlayer() {
        return null;
    }
    
    /**
     * Retourne les caractéristiques du niveau de stockage actuel du joueur.
     * Lève une exception si le joueur n'a pas encore d'entrepôt.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storage.StorageDto read() {
        return null;
    }
    
    /**
     * Retourne les caractéristiques du prochain niveau de stockage disponible.
     * Permet aux joueurs de savoir ce qu'il faudra payer pour upgrader leur entrepôt.
     * Lève une exception si le joueur n'a pas d'entrepôt ou est déjà au niveau maximum.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storageLevel.StorageLevelDto readNextLevel() {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public java.util.UUID create() {
        return null;
    }
    
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public boolean canUpgrade() {
        return false;
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storage.StorageLiteDto upgrade() {
        return null;
    }
    
    /**
     * Résout les capacités/coûts Pers/A/B en noms de ressources réels selon le joueur
     */
    private java.util.Map<java.lang.String, java.lang.Integer> resolveResourceMap(fr.mma.df.codinggame.api.feature.player.Player player, int pers, int a, int b) {
        return null;
    }
    
    /**
     * Mapping simplifié pour les listes qui ne nécessite pas les coûts d'upgrade, uniquement les capacités actuelles.
     */
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storage.StorageLiteDto toStorageLiteDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.Storage storage, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.storage.StorageLiteDto toStorageLiteDtoUserFormat(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storageLiteDto) {
        return null;
    }
}