package fr.mma.df.codinggame.api.feature.playerInsurance;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;", "", "playerRepository", "Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;", "insuranceRepository", "Lfr/mma/df/codinggame/api/feature/insurance/InsuranceRepository;", "playerInsuranceRepository", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;", "playerInsuranceMapper", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceMapper;", "(Lfr/mma/df/codinggame/api/feature/player/PlayerRepository;Lfr/mma/df/codinggame/api/feature/insurance/InsuranceRepository;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceMapper;)V", "computeCoverage", "", "playerInsurance", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsurance;", "listForPlayer", "", "playerId", "", "subscribe", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceDto;", "insuranceId", "3026-backend"})
public class PlayerInsuranceService {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.insurance.InsuranceRepository insuranceRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceMapper playerInsuranceMapper = null;
    
    public PlayerInsuranceService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerRepository playerRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.insurance.InsuranceRepository insuranceRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceMapper playerInsuranceMapper) {
        super();
    }
    
    @org.springframework.transaction.annotation.Transactional()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceDto subscribe(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId, @org.jetbrains.annotations.NotNull()
    java.lang.String insuranceId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsurance> listForPlayer(@org.jetbrains.annotations.NotNull()
    java.lang.String playerId) {
        return null;
    }
    
    public int computeCoverage(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsurance playerInsurance) {
        return 0;
    }
}