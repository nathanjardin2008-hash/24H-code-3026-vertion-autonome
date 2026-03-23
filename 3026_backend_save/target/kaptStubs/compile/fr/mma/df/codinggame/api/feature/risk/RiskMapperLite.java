package fr.mma.df.codinggame.api.feature.risk;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H&\u00a8\u0006\t"}, d2 = {"Lfr/mma/df/codinggame/api/feature/risk/RiskMapperLite;", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "Lfr/mma/df/codinggame/api/feature/risk/Risk;", "Lfr/mma/df/codinggame/api/feature/risk/RiskLiteDto;", "()V", "partialUpdate", "dto", "entity", "toDto", "3026-backend"})
@org.mapstruct.Mapper(unmappedSourcePolicy = org.mapstruct.ReportingPolicy.IGNORE, componentModel = "spring")
public abstract class RiskMapperLite extends fr.mma.df.codinggame.api.feature.backoffice.BoMapper<fr.mma.df.codinggame.api.feature.risk.Risk, fr.mma.df.codinggame.api.feature.risk.RiskLiteDto> {
    
    public RiskMapperLite() {
        super();
    }
    
    @java.lang.Override()
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.risk.Risk partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.RiskLiteDto dto, @org.mapstruct.MappingTarget()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.Risk entity);
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public abstract fr.mma.df.codinggame.api.feature.risk.RiskLiteDto toDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.risk.Risk entity);
}