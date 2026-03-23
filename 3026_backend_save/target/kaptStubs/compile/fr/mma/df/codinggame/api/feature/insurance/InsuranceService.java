package fr.mma.df.codinggame.api.feature.insurance;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/insurance/InsuranceService;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeService;", "Lfr/mma/df/codinggame/api/feature/insurance/Insurance;", "Lfr/mma/df/codinggame/api/feature/insurance/InsuranceDto;", "", "repository", "Lfr/mma/df/codinggame/api/feature/insurance/InsuranceRepository;", "mapper", "Lfr/mma/df/codinggame/api/feature/insurance/InsuranceMapper;", "(Lfr/mma/df/codinggame/api/feature/insurance/InsuranceRepository;Lfr/mma/df/codinggame/api/feature/insurance/InsuranceMapper;)V", "3026-backend"})
public class InsuranceService extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeService<fr.mma.df.codinggame.api.feature.insurance.Insurance, fr.mma.df.codinggame.api.feature.insurance.InsuranceDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.insurance.InsuranceRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.insurance.InsuranceMapper mapper = null;
    
    public InsuranceService(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.insurance.InsuranceRepository repository, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.insurance.InsuranceMapper mapper) {
        super(null, null);
    }
}