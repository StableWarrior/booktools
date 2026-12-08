package cp.accont_tools.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Role;
import cp.accont_tools.repo.RoleRepository;


@Service
public class RoleService {
	
	@Autowired
	RoleRepository roleRepository;

	public List<Role> getAll(){
		return roleRepository.findAll();
	}
	
	public Role getRoleById(Integer id) {
		return roleRepository.getReferenceById(id);
	}
	
	
	public boolean checkUserRole() {
		
		boolean hasRole = false;
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		if(authentication !=null) {
			UserDetails userDetails = (UserDetails) authentication.getPrincipal();
			
			System.out.println("user "+userDetails.getUsername()+" roles "+userDetails.getAuthorities().toString());
			
			hasRole = authentication.getAuthorities().stream()
					.anyMatch(grantedAuthority->grantedAuthority.getAuthority().equals("ROLE_ADMIN"));

		}
		
		return hasRole;
		
	}	
}
