package com.example.identityverification.verifier;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class PassportVerifier implements CertificateVerifier {

    @Override
    public VerificationResult verify(VerificationRequest request) {
        String number = request == null ? null : request.getCertificateNumber();
        boolean success = StringUtils.hasText(number) && number.trim().length() >= 7;
        String name = resolveName(request);
        String message = success
                ? "护照验证通过：" + name + " 的护照号码格式符合实验规则。"
                : "护照验证失败：护照号不能为空且长度不能少于 7 位。";

        return new VerificationResult(success, "护照", message, LocalDateTime.now());
    }

    private String resolveName(VerificationRequest request) {
        if (request != null && StringUtils.hasText(request.getName())) {
            return request.getName().trim();
        }
        return "该用户";
    }
}
