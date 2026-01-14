package authorization_server.rotha.authorization_server.service;


import authorization_server.rotha.authorization_server.domain.User;

public interface EmailVerificationService {

    void sendVerificationEmail(User user);

    void verifyEmail(String token);

    void resendVerificationEmail(String email);
}
