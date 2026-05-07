document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("verificationForm");
    const submitButton = document.getElementById("submitButton");
    const resultCard = document.getElementById("resultCard");
    const statusBadge = document.getElementById("statusBadge");
    const resultType = document.getElementById("resultType");
    const resultStatus = document.getElementById("resultStatus");
    const resultCertificate = document.getElementById("resultCertificate");
    const resultMessage = document.getElementById("resultMessage");
    const resultTime = document.getElementById("resultTime");

    const typeLabels = {
        idCard: "身份证",
        officerCard: "军官证",
        studentCard: "学生证",
        passport: "护照"
    };

    form.addEventListener("submit", async (event) => {
        event.preventDefault();

        const formData = new FormData(form);
        const payload = {
            certificateType: formData.get("certificateType"),
            name: formData.get("name").trim(),
            certificateNumber: formData.get("certificateNumber").trim()
        };

        submitButton.disabled = true;
        submitButton.textContent = "验证中...";

        try {
            const response = await fetch("/api/verify", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                throw new Error("请求失败，状态码：" + response.status);
            }

            const data = await response.json();
            renderResult(data, typeLabels[payload.certificateType] || payload.certificateType);
        } catch (error) {
            renderResult({
                success: false,
                certificateType: typeLabels[payload.certificateType] || payload.certificateType,
                message: "调用验证接口失败：" + error.message,
                verifyTime: new Date().toLocaleString("zh-CN", { hour12: false })
            });
        } finally {
            submitButton.disabled = false;
            submitButton.textContent = "开始验证";
        }
    });

    function renderResult(data, fallbackType) {
        const success = Boolean(data.success);
        const certificateType = data.certificateType || fallbackType || "-";

        resultCard.classList.remove("result-empty", "result-success", "result-failure");
        statusBadge.classList.remove("neutral", "success", "failure");

        if (success) {
            resultCard.classList.add("result-success");
            statusBadge.classList.add("success");
        } else {
            resultCard.classList.add("result-failure");
            statusBadge.classList.add("failure");
        }

        statusBadge.textContent = success ? "验证通过" : "验证失败";
        resultType.textContent = certificateType + " 验证结果";
        resultStatus.textContent = success ? "通过" : "未通过";
        resultCertificate.textContent = certificateType;
        resultMessage.textContent = data.message || "未返回验证信息。";
        resultTime.textContent = data.verifyTime || "-";
    }
});
