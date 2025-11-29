package com.retry.Idempotency.service;

import com.retry.Idempotency.model.IdempotencyKey;

public interface IdempotencyKeyService {

    IdempotencyKey getOrCreateIdempotencyKeyByKeyAndUserId(String key, String userId);
}
