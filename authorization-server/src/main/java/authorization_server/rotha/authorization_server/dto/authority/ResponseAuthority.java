package authorization_server.rotha.authorization_server.dto.authority;

import lombok.Builder;

@Builder
public record ResponseAuthority(
        String name,
        String description
) {}
