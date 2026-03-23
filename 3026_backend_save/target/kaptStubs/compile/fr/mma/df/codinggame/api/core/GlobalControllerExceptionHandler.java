package fr.mma.df.codinggame.api.core;

@io.swagger.v3.oas.annotations.Hidden()
@org.springframework.web.bind.annotation.ControllerAdvice()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0017J\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\u0010\u000b\u001a\u00060\u000ej\u0002`\u000fH\u0017J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0011H\u0017J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0013H\u0017J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0015H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lfr/mma/df/codinggame/api/core/GlobalControllerExceptionHandler;", "", "errorService", "Lfr/mma/df/codinggame/api/feature/error/ErrorService;", "(Lfr/mma/df/codinggame/api/feature/error/ErrorService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "handleBusinessException", "Lorg/springframework/http/ResponseEntity;", "Lfr/mma/df/codinggame/api/core/exception/GlobalExceptionHandlerMessage;", "exception", "Lfr/mma/df/codinggame/api/core/exception/BusinessException;", "handleIllegalArgumentException", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "handleNameAlreadyUsedException", "Lfr/mma/df/codinggame/api/core/exception/NameAlreadyUsedException;", "handleTechnicalException", "Lfr/mma/df/codinggame/api/core/exception/TechnicalException;", "handleUnknownAdminCodeException", "Lfr/mma/df/codinggame/api/core/exception/UnknownAdminCodeException;", "3026-backend"})
public class GlobalControllerExceptionHandler {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.error.ErrorService errorService = null;
    private final org.slf4j.Logger logger = null;
    
    public GlobalControllerExceptionHandler(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.error.ErrorService errorService) {
        super();
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {fr.mma.df.codinggame.api.core.exception.TechnicalException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleTechnicalException(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.TechnicalException exception) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {fr.mma.df.codinggame.api.core.exception.BusinessException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.BAD_REQUEST)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleBusinessException(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.BusinessException exception) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {fr.mma.df.codinggame.api.core.exception.NameAlreadyUsedException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.BAD_REQUEST)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleNameAlreadyUsedException(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.NameAlreadyUsedException exception) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {java.lang.IllegalArgumentException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleIllegalArgumentException(@org.jetbrains.annotations.NotNull()
    java.lang.IllegalArgumentException exception) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {fr.mma.df.codinggame.api.core.exception.UnknownAdminCodeException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.FORBIDDEN)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleUnknownAdminCodeException(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.UnknownAdminCodeException exception) {
        return null;
    }
    
    @org.springframework.web.bind.annotation.ExceptionHandler(value = {fr.mma.df.codinggame.api.core.exception.MailNotWhiteListedException.class})
    @org.springframework.web.bind.annotation.ResponseStatus(value = org.springframework.http.HttpStatus.FORBIDDEN)
    @org.jetbrains.annotations.NotNull()
    public org.springframework.http.ResponseEntity<fr.mma.df.codinggame.api.core.exception.GlobalExceptionHandlerMessage> handleIllegalArgumentException() {
        return null;
    }
}