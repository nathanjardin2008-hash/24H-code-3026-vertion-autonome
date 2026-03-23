package fr.mma.df.codinggame.api.feature.cell;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/cells"})
@io.swagger.v3.oas.annotations.tags.Tag(name = "Resource Cells")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/CellResource;", "Lfr/mma/df/codinggame/api/feature/backoffice/AbstractBackOfficeResource;", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "", "service", "Lfr/mma/df/codinggame/api/feature/cell/CellService;", "(Lfr/mma/df/codinggame/api/feature/cell/CellService;)V", "read", "id", "3026-backend"})
public class CellResource extends fr.mma.df.codinggame.api.feature.backoffice.AbstractBackOfficeResource<fr.mma.df.codinggame.api.feature.cell.Cell, fr.mma.df.codinggame.api.feature.cell.CellDto, java.lang.String> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.cell.CellService service = null;
    
    public CellResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellService service) {
        super(null);
    }
    
    @org.springframework.web.bind.annotation.GetMapping(value = {"/{id}"})
    @org.springframework.security.access.prepost.PreAuthorize(value = "hasRole(\'USER\')")
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.OK)
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.cell.CellDto read(@org.springframework.web.bind.annotation.PathVariable()
    @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
}