package fr.mma.df.codinggame.api.feature.player;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\'J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\tH\'J\u001a\u0010\b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\rH\'J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH&J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000fH&\u00a8\u0006\u0018"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/PlayerMapperLite;", "", "()V", "partialUpdate", "Lfr/mma/df/codinggame/api/feature/player/Player;", "playerLiteDto", "Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "player", "partialUpdate1", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "shipLiteDto", "Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "ship", "Lfr/mma/df/codinggame/api/feature/storage/Storage;", "storageLiteDtp", "Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "storage", "toDto", "toDto1", "toDto2", "toEntity", "toEntity1", "toEntity2", "storageLiteDto", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring")
public abstract class PlayerMapperLite {
    
    public PlayerMapperLite() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.player.Player toEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto playerLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.player.PlayerLiteDto toDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.player.Player partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.PlayerLiteDto playerLiteDto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player player);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.Ship toEntity1(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto shipLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.ShipLiteDto toDto1(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.storage.Storage toEntity2(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storageLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.storage.StorageLiteDto toDto2(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.Storage storage);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.ship.Ship partialUpdate1(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto shipLiteDto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.ship.Ship ship);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.storage.Storage partialUpdate1(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storageLiteDtp, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.storage.Storage storage);
}