package heritage.africa.suxali.user;

import jakarta.persistence.PrePersist;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserListener {
	@PrePersist
	void onPrepersist(User user) {
		user.setPassword(encodePassword(user.getPassword()));
	}

	String encodePassword(String password) {
		if (password == null) return null;
		PasswordEncoder encoder = new BCryptPasswordEncoder();
		return encoder.encode(password);
	}
}
