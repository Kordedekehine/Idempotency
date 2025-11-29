package com.retry.Idempotency.repository;

import com.retry.Idempotency.model.IdempotencyKey;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IdempotencyKeysRepository extends JpaRepository<IdempotencyKey, Long> {

    /**
     * Firstly, the Lock annotation set to Pessimistic write mode means the database will acquire the pessimistic
     * lock right on the selected row during the transaction.

     *The QueryHint is meant to set a timeout for the time the database will wait to acquire time lock before
     * timing out.This prevents other transactions from reading or modifying the locked row until the current
     * transaction completes.
     *
     * In the context of idempotency key handling, this lock ensures that concurrent requests trying to process
     * the same key cannot simultaneously read and modify the record, thus preventing race conditions that could
     * lead to duplicate processing
     *
     * @param idempotencyKey
     * @param userId
     * @return
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints({@QueryHint(name = "jakarta.persistence.lock.timeout", value = "3000")})
    Optional<IdempotencyKey> findByIdempotencyKeyAndUserId(String idempotencyKey, String userId);

}
