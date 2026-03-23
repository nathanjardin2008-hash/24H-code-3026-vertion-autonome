package fr.mma.df.codinggame.api.feature.playerInsurance;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/players/{playerId}/insurances"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0017J\u001c\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\tH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceResource;", "", "service", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;", "(Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;)V", "list", "", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsurance;", "playerId", "", "subscribe", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceDto;", "insuranceId", "3026-backend"})
public class PlayerInsuranceResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService service = null;
    
    public PlayerInsuranceResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService service) {
        super();
    }
    
    @org.springframework.web.bind.annotation.PostMapping(value = {"/{insuranceId}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceDto subscribe(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String insuranceId) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsurance> list(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String playerId) {
        return null;
    }
}