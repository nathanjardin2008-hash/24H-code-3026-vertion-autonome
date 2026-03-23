package fr.mma.df.codinggame.api.core;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a;\u0010\t\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b*\u0004\u0018\u0001H\n2\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"assertBusinessRule", "", "condition", "Lkotlin/Function0;", "", "code", "Lfr/mma/df/codinggame/api/core/exception/ExceptionCodeEnum;", "message", "", "orThrowIfNull", "T", "", "fieldName", "(Ljava/lang/Object;Lfr/mma/df/codinggame/api/core/exception/ExceptionCodeEnum;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "3026-backend"})
public final class UtilsKt {
    
    /**
     * Generate a Business Exception if the property is null.
     * You can use a generic message for the exception with [fieldName] or you can customize/override it with [message].
     */
    @org.jetbrains.annotations.NotNull()
    public static final <T extends java.lang.Object>T orThrowIfNull(@org.jetbrains.annotations.Nullable()
    T $this$orThrowIfNull, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.ExceptionCodeEnum code, @org.jetbrains.annotations.Nullable()
    java.lang.String message, @org.jetbrains.annotations.Nullable()
    java.lang.String fieldName) {
        return null;
    }
    
    /**
     * If the [condition] is false a BusinessException is thrown with [code] and [message].
     */
    public static final void assertBusinessRule(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Boolean> condition, @org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.core.exception.ExceptionCodeEnum code, @org.jetbrains.annotations.Nullable()
    java.lang.String message) {
    }
}