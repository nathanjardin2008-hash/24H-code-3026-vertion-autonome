package fr.mma.df.codinggame.api.feature.map;

@org.springframework.web.bind.annotation.RestController()
@io.swagger.v3.oas.annotations.tags.Tag(name = "Map Controller", description = "Op\u00e9rations li\u00e9es \u00e0 la carte")
@org.springframework.web.bind.annotation.RequestMapping(value = {"/maps"}, produces = {"application/json"})
@org.springframework.web.bind.annotation.CrossOrigin(origins = {"*"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0017J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\f\u001a\u00020\rH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lfr/mma/df/codinggame/api/feature/map/MapResource;", "", "mapService", "Lfr/mma/df/codinggame/api/feature/map/MapService;", "(Lfr/mma/df/codinggame/api/feature/map/MapService;)V", "createIsland", "", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "cells", "deleteIsland", "cell", "generateMap", "mapConfig", "Lfr/mma/df/codinggame/api/feature/map/MapConfiguration;", "3026-backend"})
public class MapResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.map.MapService mapService = null;
    
    public MapResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapService mapService) {
        super();
    }
    
    @io.swagger.v3.oas.annotations.Operation(summary = "G\u00e9n\u00e9rer la carte", description = "Retourne une liste de cellules repr\u00e9sentant la carte")
    @org.springframework.web.bind.annotation.PostMapping()
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> generateMap(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.map.MapConfiguration mapConfig) {
        return null;
    }
    
    @io.swagger.v3.oas.annotations.Operation(summary = "Ajouter une ile sur la carte", description = "Retourne une liste de cellules repr\u00e9sentant l\'ile")
    @org.springframework.web.bind.annotation.PostMapping(value = {"/island"})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> createIsland(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> cells) {
        return null;
    }
    
    @io.swagger.v3.oas.annotations.Operation(summary = "Supprimer une ile", description = "Retourne une liste de cellules mise \u00e0 jour")
    @org.springframework.web.bind.annotation.DeleteMapping(value = {"/island"})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.CREATED)
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.cell.CellDto> deleteIsland(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellDto cell) {
        return null;
    }
}