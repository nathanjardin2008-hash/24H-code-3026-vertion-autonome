package fr.mma.df.codinggame.api.feature.cell;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\bH\'J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH&\u00a8\u0006\r"}, d2 = {"Lfr/mma/df/codinggame/api/feature/cell/CellMapperLite;", "", "()V", "dtoTOLiteDto", "Lfr/mma/df/codinggame/api/feature/cell/CellLiteDto;", "cellDto", "Lfr/mma/df/codinggame/api/feature/cell/CellDto;", "partialUpdate", "Lfr/mma/df/codinggame/api/feature/cell/Cell;", "cellLiteDto", "cell", "toEntity", "toLiteDto", "3026-backend"})
@org.mapstruct.Mapper(unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring")
public abstract class CellMapperLite {
    
    public CellMapperLite() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cell.Cell toEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto cellLiteDto);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cell.CellLiteDto toLiteDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.Cell cell);
    
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cell.CellLiteDto dtoTOLiteDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellDto cellDto);
    
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.cell.Cell partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.CellLiteDto cellLiteDto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.cell.Cell cell);
}