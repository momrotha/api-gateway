package authorization_server.rotha.authorization_server.service;


import authorization_server.rotha.authorization_server.dto.authority.CreateAuthority;
import authorization_server.rotha.authorization_server.dto.authority.ResponseAuthority;

import java.util.List;

public interface AuthorityService {

    ResponseAuthority createAuthority(CreateAuthority request);

    List<ResponseAuthority> getAllAuthorities();

    ResponseAuthority getAuthorityByName(String name);

    void deleteAuthority(Long id);
}
