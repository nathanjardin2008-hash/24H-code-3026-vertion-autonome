package fr.mma.df.codinggame.api.config.parameters;

@org.springframework.web.bind.annotation.RestController()
@org.springframework.web.bind.annotation.RequestMapping(value = {"/parameters"})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\t\u001a\u00020\nH\u0017J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0017J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lfr/mma/df/codinggame/api/config/parameters/ParametersResource;", "", "parametersService", "Lfr/mma/df/codinggame/api/config/parameters/ParametersService;", "(Lfr/mma/df/codinggame/api/config/parameters/ParametersService;)V", "getParameters", "Lorg/springframework/http/ResponseEntity;", "Lfr/mma/df/codinggame/api/config/parameters/ParametersDto;", "updateGameplay", "dto", "Lfr/mma/df/codinggame/api/config/parameters/GameplayParametersDto;", "updateShipLevels", "shipLevels", "", "Lfr/mma/df/codinggame/api/config/parameters/ShipLevelParameterDto;", "updateStorageLevels", "storageLevels", "Lfr/mma/df/codinggame/api/config/parameters/StorageLevelParameterDto;", "3026-backend"})
public class ParametersResource {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.config.parameters.ParametersService parametersService = null;
    
    public ParametersResource(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.ParametersService parametersService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.GetMapping()
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.config.parameters.ParametersDto> getParameters() {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/gameplay"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.config.parameters.ParametersDto> updateGameplay(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.config.parameters.GameplayParametersDto dto) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/ship-levels"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.config.parameters.ParametersDto> updateShipLevels(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.ShipLevelParameterDto> shipLevels) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.PutMapping(value = {"/storage-levels"})
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.config.parameters.ParametersDto> updateStorageLevels(@org.springframework.web.bind.annotation.RequestBody()
    @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.config.parameters.StorageLevelParameterDto> storageLevels) {
        return null;
    }
}