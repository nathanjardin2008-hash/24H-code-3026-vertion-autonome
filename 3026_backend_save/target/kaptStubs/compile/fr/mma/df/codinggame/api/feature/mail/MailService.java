package fr.mma.df.codinggame.api.feature.mail;

@org.springframework.stereotype.Service()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lfr/mma/df/codinggame/api/feature/mail/MailService;", "", "javaMailSender", "Lorg/springframework/mail/javamail/JavaMailSender;", "(Lorg/springframework/mail/javamail/JavaMailSender;)V", "sendPlayerTokenEmail", "", "mail", "", "token", "sendSignupCodeEmail", "3026-backend"})
public class MailService {
    @org.jetbrains.annotations.NotNull()
    private final org.springframework.mail.javamail.JavaMailSender javaMailSender = null;
    
    public MailService(@org.jetbrains.annotations.NotNull()
    org.springframework.mail.javamail.JavaMailSender javaMailSender) {
        super();
    }
    
    public void sendSignupCodeEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String mail, @org.jetbrains.annotations.NotNull()
    java.lang.String token) {
    }
    
    public void sendPlayerTokenEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String mail, @org.jetbrains.annotations.NotNull()
    java.lang.String token) {
    }
}