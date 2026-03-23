package fr.mma.df.codinggame.api.feature.treasure;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\'J\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\u001a\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0002H\'J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\'\u00a8\u0006\u0014"}, d2 = {"Lfr/mma/df/codinggame/api/feature/treasure/TreasureMapper;", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "Lfr/mma/df/codinggame/api/feature/treasure/Treasure;", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureDto;", "()V", "cellToDto", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureCellDto;", "cell", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "createRequestToEntity", "request", "Lfr/mma/df/codinggame/api/feature/treasure/TreasureCreateRequest;", "createRequestsToEntities", "", "requests", "partialUpdate", "dto", "entity", "toDto", "treasure", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring")
public abstract class TreasureMapper extends fr.mma.df.codinggame.api.feature.backoffice.BoMapper<fr.mma.df.codinggame.api.feature.treasure.Treasure, fr.mma.df.codinggame.api.feature.treasure.TreasureDto> {
    
    public TreasureMapper() {
        super();
    }
    
    /**
     * Convertit un TreasureCreateRequest vers l'entité Treasure.
     * La Cell doit être chargée en service, le mapper ignore ce champ.
     */
    @org.mapstruct.Mapping(target = "cell", ignore = true)
    @org.mapstruct.Mapping(target = "id", ignore = true)
    @org.mapstruct.Mapping(target = "claimed", constant = "false")
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.treasure.Treasure createRequestToEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.TreasureCreateRequest request);
    
    /**
     * Convertit une liste de TreasureCreateRequest vers une liste d'entités Treasure.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.treasure.Treasure> createRequestsToEntities(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.treasure.TreasureCreateRequest> requests) {
        return null;
    }
    
    @java.lang.Override()
    @org.mapstruct.Mapping(target = "cell", expression = "java(cellToDto(treasure.getCell()))")
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.treasure.TreasureDto toDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.Treasure treasure);
    
    /**
     * Mise à jour partielle (PATCH) d'une entité Treasure à partir d'un DTO.
     * Les champs null dans le DTO sont ignorés.
     */
    @java.lang.Override()
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.mapstruct.Mapping(target = "cell", ignore = true)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.treasure.Treasure partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.TreasureDto dto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.Treasure entity);
    
    @org.jetbrains.annotations.Nullable()
    protected final fr.mma.df.codinggame.api.feature.treasure.TreasureCellDto cellToDto(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.cell.Cell cell) {
        return null;
    }
}