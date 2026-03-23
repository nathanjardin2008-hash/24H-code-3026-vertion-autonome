package fr.mma.df.codinggame.api.feature.positionhistory;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/position-histories"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryDto;", "", "service", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryService;", "(Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryService;)V", "3026-backend"})
public class PositionHistoryResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory, fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryService service = null;
    
    public PositionHistoryResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryService service) {
        super(null);
    }
}