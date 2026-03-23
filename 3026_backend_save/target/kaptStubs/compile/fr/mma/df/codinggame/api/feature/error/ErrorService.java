package fr.mma.df.codinggame.api.feature.error;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lfr/mma/df/codinggame/api/feature/error/ErrorService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/error/Error;", "Lfr/mma/df/codinggame/api/feature/error/ErrorDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/error/ErrorRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/error/ErrorMapper;", "playerService", "Lfr/mma/df/codinggame/api/feature/player/PlayerService;", "(Lfr/mma/df/codinggame/api/feature/error/ErrorRepository;Lfr/mma/df/codinggame/api/feature/error/ErrorMapper;Lfr/mma/df/codinggame/api/feature/player/PlayerService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "create", "dto", "3026-backend"})
public class ErrorService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.error.Error, fr.mma.df.codinggame.api.feature.error.ErrorDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.error.ErrorRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.error.ErrorMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerService playerService = null;
    private final org.slf4j.Logger logger = null;
    
    public ErrorService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.error.ErrorRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.error.ErrorMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerService playerService) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.error.ErrorDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.error.ErrorDto dto) {
        return null;
    }
}