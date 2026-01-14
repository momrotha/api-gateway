package authorization_server.rotha.authorization_server.service;



import authorization_server.rotha.authorization_server.dto.authority.AssignAuthoritiesRequest;
import authorization_server.rotha.authorization_server.dto.authority.ResponseAuthority;
import authorization_server.rotha.authorization_server.dto.role.CreateRole;
import authorization_server.rotha.authorization_server.dto.role.ResponseRole;

import java.util.List;

public interface RoleService {

    void createRole(CreateRole createRole);

    List<ResponseRole> getAllRoles();

    ResponseRole getRoleByName(String name);

    List<ResponseAuthority> assignAuthoritiesToRole(Long roleId, AssignAuthoritiesRequest request);

    void removeAuthorityFromRole(Long roleId, Long authorityId);

    List<ResponseAuthority> getAuthoritiesByRole(Long roleId);
}
