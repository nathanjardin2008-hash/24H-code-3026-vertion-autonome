package fr.mma.df.codinggame.api.feature.purchase;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001BM\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lfr/mma/df/codinggame/api/feature/purchase/PurchaseService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/purchase/Purchase;", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseDto;", "", "offreRepository", "Lfr/mma/df/codinggame/api/feature/offre/OffreRepository;", "offreService", "Lfr/mma/df/codinggame/api/feature/offre/OffreService;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "purchaseRepository", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseRepository;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "purchaseMapper", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseMapper;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "storageService", "Lfr/mma/df/codinggame/api/feature/storage/StorageService;", "(Lfr/mma/df/codinggame/api/feature/offre/OffreRepository;Lfr/mma/df/codinggame/api/feature/offre/OffreService;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;Lfr/mma/df/codinggame/api/feature/purchase/PurchaseRepository;Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/feature/purchase/PurchaseMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/storage/StorageService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "create", "dto", "3026-backend"})
public class PurchaseService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.purchase.Purchase, fr.mma.df.codinggame.api.feature.purchase.PurchaseDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.offre.OffreRepository offreRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.offre.OffreService offreService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.purchase.PurchaseRepository purchaseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.purchase.PurchaseMapper purchaseMapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.storage.StorageService storageService = null;
    private final org.slf4j.Logger logger = null;
    
    public PurchaseService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreRepository offreRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreService offreService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseRepository purchaseRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseMapper purchaseMapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageService storageService) {
        super(null, null);
    }
    
    @java.lang.Override()
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public synchronized fr.mma.df.codinggame.api.feature.purchase.PurchaseDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseDto dto) {
        return null;
    }
}