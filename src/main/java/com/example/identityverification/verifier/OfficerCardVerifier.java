package com.example.identityverification.verifier;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class OfficerCardVerifier implements CertificateVerifier {

    @Override
    public VerificationResult verify(VerificationRequest request) {
        String number = request == null ? null : request.getCertificateNumber();
        boolean success = StringUtils.hasText(number) && number.trim().length() >= 6;
        String name = resolveName(request);
        String message = success
                ? "军官证验证通过：" + name + " 的军官证号码格式符合实验规则。"
                : "军官证验证失败：证件号不能为空且长度不能少于 6 位。";

        return new VerificationResult(success, "军官证", message, LocalDateTime.now());
    }

    private String resolveName(VerificationRequest request) {
        if (request != null && StringUtils.hasText(request.getName())) {
            return request.getName().trim();
        }
        return "该用户";
    }
}
