package com.bfhl.api.service;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;

/**
 * Service interface for BFHL business logic.
 */
public interface BfhlService {

    /**
     * Processes the input data array and returns classified results.
     *
     * @param request the incoming request containing the data array
     * @return a BfhlResponse with classified numbers, alphabets, special chars, sum, and concat string
     */
    BfhlResponse processData(BfhlRequest request);
}
