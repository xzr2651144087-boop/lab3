package com.example.identityverification.verifier;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;

public interface CertificateVerifier {

    VerificationResult verify(VerificationRequest request);
}
