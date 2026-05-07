package com.example.identityverification;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.identityverification.model.VerificationRequest;
import com.example.identityverification.model.VerificationResult;
import com.example.identityverification.service.VerificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class IdentityVerificationApplicationTests {

    @Autowired
    private VerificationService verificationService;

    @Test
    void contextLoads() {
        assertThat(verificationService).isNotNull();
    }

    @Test
    void shouldVerifyDifferentCertificateTypes() {
        VerificationResult idCardResult = verificationService.verify(
                new VerificationRequest("idCard", "张三", "370102200001011234"));
        VerificationResult officerCardResult = verificationService.verify(
                new VerificationRequest("officerCard", "李四", "JG202401"));
        VerificationResult studentCardResult = verificationService.verify(
                new VerificationRequest("studentCard", "王五", "20240001"));
        VerificationResult passportResult = verificationService.verify(
                new VerificationRequest("passport", "赵六", "E12345678"));

        assertThat(idCardResult.isSuccess()).isTrue();
        assertThat(officerCardResult.isSuccess()).isTrue();
        assertThat(studentCardResult.isSuccess()).isTrue();
        assertThat(passportResult.isSuccess()).isTrue();
    }

    @Test
    void shouldRejectUnsupportedCertificateType() {
        VerificationResult result = verificationService.verify(
                new VerificationRequest("bankCard", "测试用户", "123456"));

        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getMessage()).contains("不支持的证件类型");
    }
}
