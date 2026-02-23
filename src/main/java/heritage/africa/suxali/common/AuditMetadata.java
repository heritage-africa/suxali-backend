package heritage.africa.suxali.common;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.Instant;

@Getter
@Setter
@Embeddable
public class AuditMetadata {
	@CreatedDate
	private Instant createdAt;

	@LastModifiedDate
	private Instant modifiedAt;
}
