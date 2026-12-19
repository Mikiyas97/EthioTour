package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.User;

/**
 * Port for issuing stateless access tokens without coupling services to web security internals.
 */
public interface AccessTokenService {

    String generateAccessToken(User user);

    long getAccessTokenExpirationSeconds();
}
