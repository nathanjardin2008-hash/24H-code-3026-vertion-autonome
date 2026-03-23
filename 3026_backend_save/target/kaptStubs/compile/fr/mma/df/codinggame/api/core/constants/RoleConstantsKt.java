package fr.mma.df.codinggame.api.core.constants;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"CHECK_ADMIN_ROLE", "", "CHECK_USER_ROLE", "ROLE_ADMIN", "ROLE_USER", "3026-backend"})
public final class RoleConstantsKt {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_ADMIN = "ADMIN";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_USER = "USER";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHECK_ADMIN_ROLE = "hasRole(\'ADMIN\')";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHECK_USER_ROLE = "hasRole(\'USER\')";
}