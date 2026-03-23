package fr.mma.df.codinggame.api.feature.island;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\u0002H\'\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/island/IslandMapper;", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "Lfr/mma/df/codinggame/api/feature/island/Island;", "Lfr/mma/df/codinggame/api/feature/island/IslandDto;", "()V", "linkCells", "", "island", "linkPlayer", "partialUpdate", "dto", "entity", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring", uses = {fr.mma.df.codinggame.api.feature.cell.CellMapperLite.class, fr.mma.df.codinggame.api.feature.player.PlayerMapperLite.class, fr.mma.df.codinggame.api.feature.player.PlayerMapperLite.class})
public abstract class IslandMapper extends fr.mma.df.codinggame.api.feature.backoffice.BoMapper<fr.mma.df.codinggame.api.feature.island.Island, fr.mma.df.codinggame.api.feature.island.IslandDto> {
    
    public IslandMapper() {
        super();
    }
    
    @org.mapstruct.AfterMapping()
    public final void linkCells(@org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.Island island) {
    }
    
    @org.mapstruct.AfterMapping()
    public final void linkPlayer(@org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.Island island) {
    }
    
    @java.lang.Override()
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.island.Island partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.IslandDto dto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.island.Island entity);
}