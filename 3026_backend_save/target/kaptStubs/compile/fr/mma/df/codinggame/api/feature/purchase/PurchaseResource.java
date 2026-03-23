package fr.mma.df.codinggame.api.feature.purchase;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/marketplace/purchases"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\u0003H\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/purchase/PurchaseResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/purchase/Purchase;", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseDto;", "", "service", "Lfr/mma/df/codinggame/api/feature/purchase/PurchaseService;", "(Lfr/mma/df/codinggame/api/feature/purchase/PurchaseService;)V", "create", "dto", "3026-backend"})
public class PurchaseResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.purchase.Purchase, fr.mma.df.codinggame.api.feature.purchase.PurchaseDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.purchase.PurchaseService service = null;
    
    public PurchaseResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseService service) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.PostMapping()
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.purchase.PurchaseDto create(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.purchase.PurchaseDto dto) {
        return null;
    }
}