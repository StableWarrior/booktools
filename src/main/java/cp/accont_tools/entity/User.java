package cp.accont_tools.entity;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(name = "users" /*, uniqueConstraints = @UniqueConstraint(columnNames = "email")*/)
@NamedQueries({
	@NamedQuery(name = "User.findAll", query = "SELECT u FROM User u"),
	@NamedQuery(name = "User.findActive", query = "SELECT u FROM User u WHERE u.loga=true AND u.email=:email"),
	@NamedQuery(name = "User.findByEmail", query = "SELECT u FROM User u WHERE u.email=:email")
})

public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "first_name")
	private String firstName;

	@Column(name = "last_name")
	private String lastName;

	@Column(name = "email")
	private String email;

	@Column(name = "password")
	private String password;

	@Column(name = "loga")
	private Boolean loga;

	@Column(name = "logb")
	private Boolean logb;

	@Column(name = "logc")
	private Boolean logc;

	@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinTable(name = "users_roles", joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"), inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"))
	private Collection<Role> roles;

	public User() {

	}

	public User(String firstName, String lastName, String email, String password, Collection<Role> roles) {
		
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.roles = roles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Collection<Role> getRoles() {
		return roles;
	}

	public void setRoles(Collection<Role> roles) {
		this.roles = roles;
	}

	public Boolean getLoga() {
		return loga;
	}

	public void setLoga(Boolean loga) {
		this.loga = loga;
	}

	public Boolean getLogb() {
		return logb;
	}

	public void setLogb(Boolean logb) {
		this.logb = logb;
	}

	public Boolean getLogc() {
		return logc;
	}

	public void setLogc(Boolean logc) {
		this.logc = logc;
	}

}