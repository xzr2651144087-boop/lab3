package com.example.identityverification.verifier;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import com.example.identityverification.official.OfficialIdCardApi;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class IdCardVerifierAdapter implements CertificateVerifier {

    private final OfficialIdCardApi officialIdCardApi;

    public IdCardVerifierAdapter(OfficialIdCardApi officialIdCardApi) {
        this.officialIdCardApi = officialIdCardApi;
    }

    @Override
    public VerificationResult verify(VerificationRequest request) {
        // 适配器模式核心：把官方接口转换为系统统一的 verify 调用方式
        String officialMessage = officialIdCardApi.officialVerify(request.getName(), request.getCertificateNumber());
        boolean success = "官方身份证接口验证通过".equals(officialMessage);
        String message = success
                ? officialMessage + "，适配器已完成统一结果封装。"
                : officialMessage + "，请检查姓名是否为空以及身份证号是否为 18 位。";

        return new VerificationResult(success, "身份证", message, LocalDateTime.now());
    }
}
