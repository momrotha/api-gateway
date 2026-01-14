package authorization_server.rotha.authorization_server.service;

public interface EmailService {

    void sendVerificationEmail(String to, String username, String token);

    void sendPasswordResetEmail(String to, String username, String token);
}
