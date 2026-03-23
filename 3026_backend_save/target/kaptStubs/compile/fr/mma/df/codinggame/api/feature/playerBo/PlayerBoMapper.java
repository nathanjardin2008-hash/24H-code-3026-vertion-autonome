package fr.mma.df.codinggame.api.feature.playerBo;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBoMapper;", "Lfr/mma/df/codinggame/api/feature/backoffice/BoMapper;", "Lfr/mma/df/codinggame/api/feature/player/Player;", "Lfr/mma/df/codinggame/api/feature/playerBo/PlayerBO;", "resourceMapper", "Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;", "(Lfr/mma/df/codinggame/api/feature/resource/ResourceMapper;)V", "getMovements", "bo", "movements", "", "Lfr/mma/df/codinggame/api/feature/positionhistory/PositionHistoryDto;", "partialUpdate", "dto", "entity", "toDto", "entities", "toEntity", "dtos", "3026-backend"})
public class PlayerBoMapper extends fr.mma.df.codinggame.api.feature.backoffice.BoMapper<fr.mma.df.codinggame.api.feature.player.Player, fr.mma.df.codinggame.api.feature.playerBo.PlayerBO> {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.resource.ResourceMapper resourceMapper = null;
    
    public PlayerBoMapper(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.resource.ResourceMapper resourceMapper) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.playerBo.PlayerBO toDto(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player entity) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.playerBo.PlayerBO getMovements(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerBo.PlayerBO bo, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryDto> movements) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.Player toEntity(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerBo.PlayerBO dto) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public fr.mma.df.codinggame.api.feature.player.Player partialUpdate(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.playerBo.PlayerBO dto, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.player.Player entity) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.playerBo.PlayerBO> toDto(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.player.Player> entities) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.util.List<fr.mma.df.codinggame.api.feature.player.Player> toEntity(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.playerBo.PlayerBO> dtos) {
        return null;
    }
}