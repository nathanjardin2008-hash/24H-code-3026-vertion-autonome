package fr.mma.df.codinggame.api.feature.whitelist;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H&\u00a8\u0006\u0006"}, d2 = {"Lfr/mma/df/codinggame/api/feature/whitelist/WhitelistRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lfr/mma/df/codinggame/api/feature/whitelist/Whitelist;", "", "findByMail", "mail", "3026-backend"})
public abstract interface WhitelistRepository extends org.springframework.data.jpa.repository.JpaRepository<fr.mma.df.codinggame.api.feature.whitelist.Whitelist, java.lang.String> {
    
    @org.jetbrains.annotations.Nullable()
    public abstract fr.mma.df.codinggame.api.feature.whitelist.Whitelist findByMail(@org.jetbrains.annotations.NotNull()
    java.lang.String mail);
}