package fr.mma.df.codinggame.api.feature.ship;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\u0007H\'J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&\u00a8\u0006\f"}, d2 = {"Lfr/mma/df/codinggame/api/feature/ship/ShipMapperLite;", "", "dtoToLiteDto", "Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "shipDto", "Lfr/mma/df/codinggame/api/feature/ship/ShipDto;", "partialUpdate", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "shipLiteDto", "ship", "toEntity", "toLiteDto", "3026-backend"})
@org.mapstruct.Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, uses = {fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapperLite.class})
public abstract interface ShipMapperLite {
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.Ship toEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto shipLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.ShipLiteDto toLiteDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.ShipLiteDto dtoToLiteDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipDto shipDto);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.Ship partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto shipLiteDto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship);
}