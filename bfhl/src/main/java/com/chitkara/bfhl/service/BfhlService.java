package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;

/**
 * Service interface for BFHL business logic
 */
public interface BfhlService {

    /**
     * Processes the input data array and returns categorized response
     *
     * @param request the incoming request containing the data array
     * @return BfhlResponse with categorized numbers, alphabets, special chars, sum, and concat
     */
    BfhlResponse processData(BfhlRequest request);
}
