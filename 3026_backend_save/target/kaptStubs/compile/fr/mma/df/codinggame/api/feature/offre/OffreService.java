package fr.mma.df.codinggame.api.feature.offre;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B=\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/offre/OffreService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/offre/Offre;", "Lfr/mma/df/codinggame/api/feature/offre/OffreDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/offre/OffreRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/offre/OffreMapper;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "resourceService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceService;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "resourceBusinessService", "Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "(Lfr/mma/df/codinggame/api/feature/offre/OffreRepository;Lfr/mma/df/codinggame/api/feature/offre/OffreMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerService;Lfr/mma/df/codinggame/api/feature/resource/ResourceService;Lfr/mma/df/codinggame/api/feature/message/MessageService;Lfr/mma/df/codinggame/api/feature/resource/ResourceBusinessService;Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "create", "dto", "createAdminOffer", "offreDto", "delete", "", "id", "update", "3026-backend"})
public class OffreService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.offre.Offre, fr.mma.df.codinggame.api.feature.offre.OffreDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.offre.OffreRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.offre.OffreMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceService resourceService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    private final org.slf4j.Logger logger = null;
    
    public OffreService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceService resourceService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceBusinessService resourceBusinessService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.offre.OffreDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreDto dto) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.offre.OffreDto createAdminOffer(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreDto offreDto) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.offre.OffreDto update(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.offre.OffreDto dto) {
        return null;
    }
    
    @java.lang.Override()
    public void delete(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}