package fr.mma.df.codinggame.api.feature.cellstate;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\'\u00a8\u0006\b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cellstate/CellStateMapper;", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "Lfr/mma/df/codinggame/api/feature/cellstate/CellState;", "Lfr/mma/df/codinggame/api/feature/cellstate/CellStateDto;", "()V", "partialUpdate", "dto", "entity", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring", uses = {fr.mma.df.codinggame.api.feature.cell.CellMapperLite.class, fr.mma.df.codinggame.api.feature.ship.ShipMapperLite.class})
public abstract class CellStateMapper extends fr.mma.df.codinggame.api.feature.backoffice.BoMapper<fr.mma.df.codinggame.api.feature.cellstate.CellState, fr.mma.df.codinggame.api.feature.cellstate.CellStateDto> {
    
    public CellStateMapper() {
        super();
    }
    
    @java.lang.Override()
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cellstate.CellState partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellStateDto dto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cellstate.CellState entity);
}