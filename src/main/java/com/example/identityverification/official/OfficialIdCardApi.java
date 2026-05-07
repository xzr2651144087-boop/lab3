package com.example.identityverification.official;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class OfficialIdCardApi {

    /**
     * 模拟官方已存在的身份证验证接口。
     * 注意：该方法名与系统统一接口不同，需要通过适配器接入。
     */
    public String officialVerify(String name, String idNumber) {
        boolean success = StringUtils.hasText(name)
                && StringUtils.hasText(idNumber)
                && idNumber.trim().length() == 18;

        return success ? "官方身份证接口验证通过" : "官方身份证接口验证失败";
    }
}
