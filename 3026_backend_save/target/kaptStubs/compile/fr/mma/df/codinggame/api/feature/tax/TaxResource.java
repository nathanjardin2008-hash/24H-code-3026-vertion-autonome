package fr.mma.df.codinggame.api.feature.tax;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/taxes"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0004H\u0017J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0017J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/tax/TaxResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/tax/Tax;", "Lfr/mma/df/codinggame/api/feature/tax/TaxDto;", "", "service", "Lfr/mma/df/codinggame/api/feature/tax/TaxService;", "(Lfr/mma/df/codinggame/api/feature/tax/TaxService;)V", "payTax", "", "id", "readAll", "", "status", "Lfr/mma/df/codinggame/api/core/enums/TaxStateEnum;", "3026-backend"})
public class TaxResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.tax.Tax, fr.mma.df.codinggame.api.feature.tax.TaxDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.tax.TaxService service = null;
    
    public TaxResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.tax.TaxService service) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.GetMapping(params = {"!status"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.tax.TaxDto> readAll() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.GetMapping(params = {"status"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.tax.TaxDto> readAll(@org.springframework.web.bind.annotation.RequestParam()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.enums.TaxStateEnum status) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    public void payTax(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}