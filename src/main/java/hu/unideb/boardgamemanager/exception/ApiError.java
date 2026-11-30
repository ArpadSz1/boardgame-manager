package hu.unideb.boardgamemanager.exception;

import java.time.Instant;

/**
 * Data transfer object for API errors.
 *
 * @param timestamp the time when the error occurred
 * @param status the HTTP status code
 * @param error the HTTP status reason phrase
 * @param message the detailed error message
 * @param path the request URI where the error occurred
 */
public record ApiError(Instant timestamp, int status, String error, String message, String path) {}
