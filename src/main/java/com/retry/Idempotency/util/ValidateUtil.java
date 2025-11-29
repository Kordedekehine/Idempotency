package com.retry.Idempotency.util;

import com.retry.Idempotency.model.IdempotencyKey;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.retry.Idempotency.config.Constant.IDEMPOTENCY_KEY_LOCK_TIMEOUT_IN_SECONDS;

@Service
public class ValidateUtil {

    /**
     * Checks if the idempotency key is still locked based on lock timeout.
     * @param idempotencyKey the key to check.
     * @return true if locked, false otherwise.
     */
    public boolean checkIfIsLocked(IdempotencyKey idempotencyKey) {
        return idempotencyKey.getLockedAt()
                .plusSeconds(IDEMPOTENCY_KEY_LOCK_TIMEOUT_IN_SECONDS)
                .isAfter(LocalDateTime.now());
    }
}
