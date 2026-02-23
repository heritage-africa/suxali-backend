package heritage.africa.suxali.user;

import heritage.africa.suxali.common.AuditMetadata;
import heritage.africa.suxali.utils.enums.Role;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@Entity
@MappedSuperclass
@EntityListeners(UserListener.class)
public abstract class User implements UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String firstname;

	@Column(nullable = false)
	private String lastname;

	@Column(nullable = false, unique = true)
	private String email;

	@Column(nullable = false, unique = true)
	private String phoneNumber;

	@Column(nullable = false)
	private String password;

	private String address;
	private String avatar;

	@Column(nullable = false)
	@JdbcTypeCode(SqlTypes.JSON)
	private List<String> roles = new ArrayList<>(List.of(Role.CUSTOMER.toString()));

	private boolean isVerified = false;

	@Embedded
	private AuditMetadata auditMetadata;

	@Override
	@Nonnull
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return roles.stream().map(SimpleGrantedAuthority::new).toList();
	}

	@Override
	@Nonnull
	public String getUsername() {
		return email;
	}
}