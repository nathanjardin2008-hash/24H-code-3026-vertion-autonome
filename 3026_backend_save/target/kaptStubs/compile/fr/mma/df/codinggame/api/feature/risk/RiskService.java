package fr.mma.df.codinggame.api.feature.risk;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001BE\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0012J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001dH\u0012J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0002H\u0012J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0016J\u0018\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u001dH\u0012J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020)2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001dH\u0016J\u0018\u0010,\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0012J\u0018\u0010-\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0012J\u0010\u0010.\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0003H\u0012R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lfr/mma/df/codinggame/api/feature/risk/RiskService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/risk/Risk;", "Lfr/mma/df/codinggame/api/feature/risk/RiskDto;", "", "riskRepository", "Lfr/mma/df/codinggame/api/feature/risk/RiskRepository;", "shipRepository", "Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/risk/RiskMapper;", "shipRiskRepository", "Lfr/mma/df/codinggame/api/feature/shiprisk/ShipRiskRepository;", "playerInsuranceRepository", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;", "playerInsuranceService", "Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;", "taxService", "Lfr/mma/df/codinggame/api/feature/tax/TaxService;", "messageService", "Lfr/mma/df/codinggame/api/feature/message/MessageService;", "(Lfr/mma/df/codinggame/api/feature/risk/RiskRepository;Lfr/mma/df/codinggame/api/feature/ship/ShipRepository;Lfr/mma/df/codinggame/api/feature/risk/RiskMapper;Lfr/mma/df/codinggame/api/feature/shiprisk/ShipRiskRepository;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceRepository;Lfr/mma/df/codinggame/api/feature/playerInsurance/PlayerInsuranceService;Lfr/mma/df/codinggame/api/feature/tax/TaxService;Lfr/mma/df/codinggame/api/feature/message/MessageService;)V", "applyInsuranceAndTax", "", "ship", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "risk", "applyRiskToShip", "computeCoveredTax", "", "insurance", "Lfr/mma/df/codinggame/api/feature/insurance/Insurance;", "riskCount", "computeFullTax", "create", "dto", "createTax", "player", "Lfr/mma/df/codinggame/api/feature/player/Player;", "amount", "findRisksAffecting", "", "x", "y", "immobilizeShip", "saveShipRisk", "validateAndSaveRisk", "3026-backend"})
public class RiskService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.risk.Risk, fr.mma.df.codinggame.api.feature.risk.RiskDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskRepository riskRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.risk.RiskMapper mapper = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.shiprisk.ShipRiskRepository shipRiskRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService playerInsuranceService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.tax.TaxService taxService = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.message.MessageService messageService = null;
    
    public RiskService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskRepository riskRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipRepository shipRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskMapper mapper, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.shiprisk.ShipRiskRepository shipRiskRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceRepository playerInsuranceRepository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerInsurance.PlayerInsuranceService playerInsuranceService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxService taxService, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.message.MessageService messageService) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.risk.RiskDto create(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskDto dto) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.risk.Risk> findRisksAffecting(int x, int y) {
        return null;
    }
    
    private fr.mma.df.codinggame.api.feature.risk.Risk validateAndSaveRisk(fr.mma.df.codinggame.api.feature.risk.RiskDto dto) {
        return null;
    }
    
    public void applyRiskToShip(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.Risk risk) {
    }
    
    private void immobilizeShip(fr.mma.df.codinggame.api.feature.ship.Ship ship, fr.mma.df.codinggame.api.feature.risk.Risk risk) {
    }
    
    private void saveShipRisk(fr.mma.df.codinggame.api.feature.ship.Ship ship, fr.mma.df.codinggame.api.feature.risk.Risk risk) {
    }
    
    private void applyInsuranceAndTax(fr.mma.df.codinggame.api.feature.ship.Ship ship, fr.mma.df.codinggame.api.feature.risk.Risk risk) {
    }
    
    private int computeFullTax(fr.mma.df.codinggame.api.feature.risk.Risk risk) {
        return 0;
    }
    
    private int computeCoveredTax(fr.mma.df.codinggame.api.feature.risk.Risk risk, fr.mma.df.codinggame.api.feature.insurance.Insurance insurance, int riskCount) {
        return 0;
    }
    
    private void createTax(fr.mma.df.codinggame.api.feature.player.Player player, int amount) {
    }
}