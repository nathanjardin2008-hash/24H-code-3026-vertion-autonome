package fr.mma.df.codinggame.api.feature.player;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "player")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0007\u0018\u00002\u00020\u0001B\u00e3\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\'R&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\'\"\u0004\b*\u0010+R \u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010!\"\u0004\b1\u0010#R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#R&\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\'\"\u0004\b=\u0010+R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\'\"\u0004\bC\u0010+R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u0010!\"\u0004\bI\u0010#R \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u0010!\"\u0004\bO\u0010#\u00a8\u0006P"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/Player;", "", "id", "", "signUpCode", "name", "color", "discordKey", "quotient", "", "money", "", "token", "mainResource", "Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "friends", "", "ship", "Lfr/mma/df/codinggame/api/feature/ship/Ship;", "storage", "Lfr/mma/df/codinggame/api/feature/storage/Storage;", "offers", "Lfr/mma/df/codinggame/api/feature/offre/Offre;", "resources", "Lfr/mma/df/codinggame/api/feature/resource/Resource;", "home", "Lfr/mma/df/codinggame/api/feature/island/Island;", "discoveredIslands", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslands;", "errors", "Lfr/mma/df/codinggame/api/feature/error/Error;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IFLjava/lang/String;Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/ship/Ship;Lfr/mma/df/codinggame/api/feature/storage/Storage;Ljava/util/List;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/island/Island;Ljava/util/List;Ljava/util/List;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getDiscordKey", "setDiscordKey", "getDiscoveredIslands", "()Ljava/util/List;", "getErrors", "getFriends", "setFriends", "(Ljava/util/List;)V", "getHome", "()Lfr/mma/df/codinggame/api/feature/island/Island;", "setHome", "(Lfr/mma/df/codinggame/api/feature/island/Island;)V", "getId", "setId", "getMainResource", "()Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;", "setMainResource", "(Lfr/mma/df/codinggame/api/core/enums/ResourceTypeEnum;)V", "getMoney", "()F", "setMoney", "(F)V", "getName", "setName", "getOffers", "setOffers", "getQuotient", "()I", "setQuotient", "(I)V", "getResources", "setResources", "getShip", "()Lfr/mma/df/codinggame/api/feature/ship/Ship;", "setShip", "(Lfr/mma/df/codinggame/api/feature/ship/Ship;)V", "getSignUpCode", "setSignUpCode", "getStorage", "()Lfr/mma/df/codinggame/api/feature/storage/Storage;", "setStorage", "(Lfr/mma/df/codinggame/api/feature/storage/Storage;)V", "getToken", "setToken", "3026-backend"})
public final class Player {
    @jakarta.persistence.Id()
    @org.hibernate.annotations.UuidGenerator()
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String signUpCode;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.lang.String name;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String color;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String discordKey;
    private int quotient;
    private float money;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String token;
    @jakarta.persistence.Enumerated(value = jakarta.persistence.EnumType.STRING)
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum mainResource;
    @jakarta.persistence.ManyToMany()
    @jakarta.persistence.JoinTable(name = "player_friends", joinColumns = {@jakarta.persistence.JoinColumn(name = "player_id", referencedColumnName = "id")}, inverseJoinColumns = {@jakarta.persistence.JoinColumn(name = "friend_id", referencedColumnName = "id")})
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.player.Player> friends;
    @jakarta.persistence.OneToOne()
    @jakarta.persistence.JoinColumn(name = "ship_id", referencedColumnName = "id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.ship.Ship ship;
    @jakarta.persistence.OneToOne()
    @jakarta.persistence.JoinColumn(name = "storage_id", referencedColumnName = "id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.storage.Storage storage;
    @jakarta.persistence.OneToMany(mappedBy = "owner")
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.offre.Offre> offers;
    @jakarta.persistence.OneToMany(cascade = {jakarta.persistence.CascadeType.ALL}, mappedBy = "player", orphanRemoval = true)
    @org.jetbrains.annotations.Nullable()
    private java.util.List<fr.mma.df.codinggame.api.feature.resource.Resource> resources;
    @jakarta.persistence.OneToOne(cascade = {jakarta.persistence.CascadeType.PERSIST})
    @jakarta.persistence.JoinColumn(name = "island_id", referencedColumnName = "id")
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.Island home;
    @jakarta.persistence.OneToMany(mappedBy = "player")
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> discoveredIslands = null;
    @jakarta.persistence.OneToMany(mappedBy = "player")
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<fr.mma.df.codinggame.api.feature.error.Error> errors = null;
    
    public Player(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.String signUpCode, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String color, @org.jetbrains.annotations.Nullable()
    java.lang.String discordKey, int quotient, float money, @org.jetbrains.annotations.Nullable()
    java.lang.String token, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum mainResource, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.player.Player> friends, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.Ship ship, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storage.Storage storage, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.offre.Offre> offers, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.Resource> resources, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island home, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> discoveredIslands, @org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.error.Error> errors) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSignUpCode() {
        return null;
    }
    
    public final void setSignUpCode(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    public final void setName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getColor() {
        return null;
    }
    
    public final void setColor(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDiscordKey() {
        return null;
    }
    
    public final void setDiscordKey(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final int getQuotient() {
        return 0;
    }
    
    public final void setQuotient(int p0) {
    }
    
    public final float getMoney() {
        return 0.0F;
    }
    
    public final void setMoney(float p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getToken() {
        return null;
    }
    
    public final void setToken(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum getMainResource() {
        return null;
    }
    
    public final void setMainResource(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.player.Player> getFriends() {
        return null;
    }
    
    public final void setFriends(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.player.Player> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.Ship getShip() {
        return null;
    }
    
    public final void setShip(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.Ship p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.storage.Storage getStorage() {
        return null;
    }
    
    public final void setStorage(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storage.Storage p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.offre.Offre> getOffers() {
        return null;
    }
    
    public final void setOffers(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.offre.Offre> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.resource.Resource> getResources() {
        return null;
    }
    
    public final void setResources(@org.jetbrains.annotations.Nullable()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.Resource> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.Island getHome() {
        return null;
    }
    
    public final void setHome(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.Island p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands> getDiscoveredIslands() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<fr.mma.df.codinggame.api.feature.error.Error> getErrors() {
        return null;
    }
}