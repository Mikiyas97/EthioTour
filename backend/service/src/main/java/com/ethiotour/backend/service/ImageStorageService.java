package com.ethiotour.backend.service;

/**
 * Abstraction for storing uploaded tourism images in remote object storage.
 */
public interface ImageStorageService {

    /**
     * Stores an image object and returns its publicly accessible URL.
     */
    String uploadImage(byte[] content, String objectPath, String contentType);
}
