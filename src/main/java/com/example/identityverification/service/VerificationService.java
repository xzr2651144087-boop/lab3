package com.example.identityverification.service;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import com.example.identityverification.verifier.CertificateVerifier;
import com.example.identityverification.verifier.IdCardVerifierAdapter;
import com.example.identityverification.verifier.OfficerCardVerifier;
import com.example.identityverification.verifier.PassportVerifier;
import com.example.identityverification.verifier.StudentCardVerifier;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class VerificationService {

    private final Map<String, CertificateVerifier> verifierRegistry = new HashMap<>();

    public VerificationService(IdCardVerifierAdapter idCardVerifierAdapter,
                               OfficerCardVerifier officerCardVerifier,
                               StudentCardVerifier studentCardVerifier,
                               PassportVerifier passportVerifier) {
        verifierRegistry.put("idcard", idCardVerifierAdapter);
        verifierRegistry.put("officercard", officerCardVerifier);
        verifierRegistry.put("studentcard", studentCardVerifier);
        verifierRegistry.put("passport", passportVerifier);
    }

    public VerificationResult verify(VerificationRequest request) {
        if (request == null) {
            return new VerificationResult(false, "未指定", "请求数据不能为空。", LocalDateTime.now());
        }

        String typeKey = normalizeType(request.getCertificateType());
        CertificateVerifier verifier = verifierRegistry.get(typeKey);

        if (verifier == null) {
            String rawType = StringUtils.hasText(request.getCertificateType())
                    ? request.getCertificateType().trim()
                    : "未指定";
            return new VerificationResult(
                    false,
                    rawType,
                    "不支持的证件类型，请选择身份证、军官证、学生证或护照。",
                    LocalDateTime.now()
            );
        }

        return verifier.verify(request);
    }

    private String normalizeType(String certificateType) {
        if (!StringUtils.hasText(certificateType)) {
            return "";
        }
        return certificateType.trim().toLowerCase(Locale.ROOT);
    }
}
