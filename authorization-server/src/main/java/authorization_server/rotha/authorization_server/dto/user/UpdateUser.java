package authorization_server.rotha.authorization_server.dto.user;


import lombok.Builder;

@Builder
public record UpdateUser(

        String username
) {
}
