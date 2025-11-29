package com.retry.Idempotency.service;

import com.retry.Idempotency.model.IdempotencyKey;
import com.retry.Idempotency.repository.IdempotencyKeysRepository;
import com.retry.Idempotency.util.BaseUtil;
import com.retry.Idempotency.util.ValidateUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class IdempotencyKeyServiceImpl implements IdempotencyKeyService {


    private final IdempotencyKeysRepository idempotencyKeyRepository;

    private final ValidateUtil util;

    /**
     * Gets or creates an idempotency key.
     * The key is locked for a period of time after it is created.
     * Throws an exception if the key exists and is locked.
     * @param key - the idempotency key.
     * @param userId - the user id.
     * @return the idempotency key.
     * @throws IllegalStateException if the key exists and is locked.
     */
    @Override
    public IdempotencyKey getOrCreateIdempotencyKeyByKeyAndUserId(String key, String userId) {

        Optional<IdempotencyKey> optionalKey = idempotencyKeyRepository.findByIdempotencyKeyAndUserId(key, userId);

        IdempotencyKey idempotencyKey = new IdempotencyKey();

        if (optionalKey.isPresent()) {
            idempotencyKey = optionalKey.get();
            if (util.checkIfIsLocked(idempotencyKey)) {
                throw new IllegalStateException("Idempotency key is locked");
            }
        } else {
            BaseUtil.buildKeyRequest(idempotencyKey);
        }

        idempotencyKey.setLockedAt(LocalDateTime.now());
        return idempotencyKeyRepository.save(idempotencyKey);
    }
}
