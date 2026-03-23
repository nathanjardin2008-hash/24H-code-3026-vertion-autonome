package fr.mma.df.codinggame.api.feature.whitelist;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/whitelist/Whitelist;", "Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistDto;", "", "whitelistRepository", "Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistRepository;", "whitelistMapper", "Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistMapper;", "(Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistRepository;Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistMapper;)V", "isMailWhiteListed", "", "mail", "3026-backend"})
public class WhitelistService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.whitelist.Whitelist, fr.mma.df.codinggame.api.feature.whitelist.WhitelistDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.whitelist.WhitelistRepository whitelistRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.whitelist.WhitelistMapper whitelistMapper = null;
    
    public WhitelistService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.whitelist.WhitelistRepository whitelistRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.whitelist.WhitelistMapper whitelistMapper) {
        super(null, null);
    }
    
    public boolean isMailWhiteListed(@org.jetbrains.annotations.NotNull()
    java.lang.String mail) {
        return false;
    }
}