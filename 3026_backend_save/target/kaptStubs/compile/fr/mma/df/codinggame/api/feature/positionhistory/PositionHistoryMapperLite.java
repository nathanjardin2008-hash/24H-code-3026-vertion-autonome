package fr.mma.df.codinggame.api.feature.positionhistory;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\'J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\n"}, d2 = {"Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryMapperLite;", "", "()V", "partialUpdate", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistory;", "positionHistoryLiteDto", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryLiteDto;", "positionHistory", "toDto", "toEntity", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring")
public abstract class PositionHistoryMapperLite {
    
    public PositionHistoryMapperLite() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory toEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto positionHistoryLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto toDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory positionHistory);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto positionHistoryLiteDto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory positionHistory);
}