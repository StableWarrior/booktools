package cp.accont_tools.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Role;
import cp.accont_tools.entity.User;
import cp.accont_tools.entity.UserRegistrationDto;
import cp.accont_tools.repo.UserRepository;
import jakarta.transaction.Transactional;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

	private UserRepository userRepository;
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	RoleService roleService;

	public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public User save(UserRegistrationDto registrationDto) {

		var user = new User(registrationDto.getFirstName(), registrationDto.getLastName(), registrationDto.getEmail(),
				passwordEncoder.encode(registrationDto.getPassword()),
				// Arrays.asList(new Role("USER")));
				Arrays.asList(roleService.getRoleById(2)));
		return userRepository.save(user);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		// var user = userRepository.findByEmail(username);
		var user = userRepository.findActive(username);
		if (user == null) {
			throw new UsernameNotFoundException("Invalid username or password.");
		}
		return new org.springframework.security.core.userdetails.User(user.getFirstName(), user.getPassword(),
				mapRolesToAuthorities(user.getRoles()));
	}

	private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {

		return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
	}

	@Override
	public List<User> getAll() {
		return userRepository.findAll();
	}

	public User getByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	public User getById(Long id) {
		return userRepository.getReferenceById(id);
	}

	@Transactional
	public void saveChanged(User changed) {

		if (changed.getLogb()) {
			changed.setRoles(Arrays.asList(roleService.getRoleById(1)));
		} else {
			changed.setRoles(Arrays.asList(roleService.getRoleById(2)));
		}
		userRepository.saveAndFlush(changed);

	}

	@Transactional
	public void delUser(User user) {
		Collection<Role> roles = user.getRoles();
		if (roles != null)
			roles.removeAll(roles);

		userRepository.delete(user);

	}

}
