package com.example.identityverification.model;

public class VerificationRequest {

    private String certificateType;
    private String name;
    private String certificateNumber;

    public VerificationRequest() {
    }

    public VerificationRequest(String certificateType, String name, String certificateNumber) {
        this.certificateType = certificateType;
        this.name = name;
        this.certificateNumber = certificateNumber;
    }

    public String getCertificateType() {
        return certificateType;
    }

    public void setCertificateType(String certificateType) {
        this.certificateType = certificateType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCertificateNumber() {
        return certificateNumber;
    }

    public void setCertificateNumber(String certificateNumber) {
        this.certificateNumber = certificateNumber;
    }
}
