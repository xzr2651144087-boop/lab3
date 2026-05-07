# 身份信息验证系统

一个基于 Java 17、Spring Boot、Maven 与 Thymeleaf 构建的实验项目，用于完成“身份信息验证”设计模式实验。项目围绕“适配器模式”展开，演示如何将官方已存在的身份证验证接口适配为系统统一的验证入口，并与军官证、学生证、护照等自定义验证方式共同工作。

## 1. 实验目的

1. 理解并掌握适配器模式的设计思想与典型应用场景。
2. 学会在 Spring Boot 项目中组织接口、适配器、服务层与控制层结构。
3. 通过模拟多证件验证业务，体会“统一接口 + 兼容旧接口”的软件设计价值。
4. 训练前后端分离式页面交互能力，完成实验报告可展示的系统界面。

## 2. 实验内容

系统提供四类证件的模拟验证：

1. 身份证
2. 军官证
3. 学生证
4. 护照

其中：

1. 身份证验证通过“官方已存在接口”完成，系统不能直接改写其内部逻辑。
2. 军官证、学生证、护照验证由系统内部自行实现。
3. 所有验证均为规则模拟，不涉及真实联网查询。
4. 系统通过统一接口 `CertificateVerifier` 对外提供一致的调用方式。

## 3. 采用的设计模式

### 适配器模式

本项目的核心目标是将不兼容的“官方身份证验证接口”转换为系统可统一调用的接口形式，从而让身份证验证与其他证件验证方式保持一致。

### 角色说明

1. `Target`：`CertificateVerifier`
2. `Adaptee`：`OfficialIdCardApi`
3. `Adapter`：`IdCardVerifierAdapter`
4. `ConcreteTarget`：`OfficerCardVerifier`、`StudentCardVerifier`、`PassportVerifier`
5. `Client`：`VerificationController` / `VerificationService`

### 设计模式说明

系统内部所有证件验证逻辑都面向 `CertificateVerifier` 接口编程。对于军官证、学生证、护照，直接实现该接口即可；对于身份证，由于官方接口的方法名为 `officialVerify(String name, String idNumber)`，与系统统一接口不兼容，因此通过 `IdCardVerifierAdapter` 在内部调用 `OfficialIdCardApi`，并把返回结果封装成统一的 `VerificationResult`。这样，业务层与控制层不需要关心身份证验证的特殊实现细节，体现了适配器模式“兼容旧接口、统一新调用方式”的优势。

## 4. 项目结构说明

```text
identity-verification/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/identityverification/
│   │   │       ├── IdentityVerificationApplication.java
│   │   │       ├── controller/
│   │   │       │   └── VerificationController.java
│   │   │       ├── model/
│   │   │       │   ├── VerificationRequest.java
│   │   │       │   └── VerificationResult.java
│   │   │       ├── official/
│   │   │       │   └── OfficialIdCardApi.java
│   │   │       ├── service/
│   │   │       │   └── VerificationService.java
│   │   │       └── verifier/
│   │   │           ├── CertificateVerifier.java
│   │   │           ├── IdCardVerifierAdapter.java
│   │   │           ├── OfficerCardVerifier.java
│   │   │           ├── PassportVerifier.java
│   │   │           └── StudentCardVerifier.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── identity-verification-uml.puml
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       └── app.js
│   │       └── templates/
│   │           └── index.html
│   └── test/
│       └── java/
│           └── com/example/identityverification/
│               └── IdentityVerificationApplicationTests.java
```

## 5. 运行环境

1. JDK 17
2. Maven 3.9+（推荐）
3. Spring Boot 3.x
4. 现代浏览器（Chrome、Edge、Firefox 等）
5. 操作系统不限

## 6. 启动方式

在项目根目录 `identity-verification` 下执行：

```bash
mvn clean package
mvn spring-boot:run
```

启动成功后，浏览器访问：

```text
http://localhost:8080
```

## 7. 功能说明

### 页面功能

1. 选择证件类型。
2. 输入姓名。
3. 输入证件号码。
4. 点击“开始验证”按钮后，前端使用 `fetch` 以 JSON 方式调用 `/api/verify`。
5. 页面下方实时展示验证结果，包括：
   - 验证状态
   - 证件类型
   - 验证信息
   - 验证时间

### 验证规则

1. 身份证：
   - 姓名非空
   - 身份证号长度为 18
   - 返回“官方身份证接口验证通过”或“官方身份证接口验证失败”
2. 军官证：
   - 证件号非空且长度不少于 6 位
3. 学生证：
   - 学号非空且长度不少于 8 位
4. 护照：
   - 护照号非空且长度不少于 7 位

## 8. 核心类职责说明

1. `CertificateVerifier`
   - 系统统一的验证目标接口。
2. `OfficialIdCardApi`
   - 模拟官方已存在的身份证验证接口。
3. `IdCardVerifierAdapter`
   - 适配器类，将官方接口转换为系统统一接口。
4. `OfficerCardVerifier`
   - 军官证验证器。
5. `StudentCardVerifier`
   - 学生证验证器。
6. `PassportVerifier`
   - 护照验证器。
7. `VerificationService`
   - 根据前端传入的证件类型选择对应的验证器。
8. `VerificationController`
   - 提供首页访问与验证 API。
9. `VerificationRequest`
   - 封装前端请求数据。
10. `VerificationResult`
   - 统一封装验证结果。

## 9. 测试样例

可使用如下测试数据在页面中进行演示：

1. 身份证：张三，`370102200001011234`
2. 军官证：李四，`JG202401`
3. 学生证：王五，`20240001`
4. 护照：赵六，`E12345678`

也可以输入不满足规则的数据，以查看失败提示效果。

## 10. UML 静态结构图

PlantUML 文件位置：

```text
src/main/resources/identity-verification-uml.puml
```

该文件展示了适配器模式下的主要静态结构关系，包括：

1. `IdCardVerifierAdapter` 实现 `CertificateVerifier`
2. `OfficerCardVerifier` / `StudentCardVerifier` / `PassportVerifier` 实现 `CertificateVerifier`
3. `IdCardVerifierAdapter` 依赖 `OfficialIdCardApi`
4. `VerificationService` 依赖 `CertificateVerifier`
5. `VerificationController` 依赖 `VerificationService`

## 11. 实验总结

本项目通过适配器模式解决了“官方身份证验证接口”和“系统统一验证接口”之间的方法不兼容问题。系统内部统一面向 `CertificateVerifier` 接口编程，既能平滑接入已有官方接口，又能方便扩展新的证件验证方式。相比直接在业务层分支处理各种不同接口，适配器模式降低了耦合度，增强了系统的可维护性与可扩展性，也很好地体现了面向对象设计中“对扩展开放、对修改关闭”的思想。

## 12. 实验报告参考内容

### 12.1 实验题目

基于适配器模式的身份信息验证系统设计与实现

### 12.2 实验内容

设计并实现一个身份信息验证系统，支持身份证、军官证、学生证、护照四类证件的模拟验证。系统要求统一验证入口，并将官方身份证接口通过适配器模式接入业务流程。前端提供表单页面用于提交证件信息，后端返回统一格式的验证结果。

### 12.3 设计模式选择理由

适配器模式适用于“已有类接口不符合当前系统需求，但又希望复用其功能”的场景。本实验中，身份证验证逻辑被视为官方已存在接口，其方法名与系统统一验证接口不同，因此非常适合使用适配器模式进行封装。通过增加适配器类，可以避免修改原官方接口代码，同时保持业务层调用方式统一。

### 12.4 静态结构说明

系统以 `CertificateVerifier` 作为统一目标接口，`OfficialIdCardApi` 作为被适配者，`IdCardVerifierAdapter` 负责转换接口。军官证、学生证、护照验证类直接实现统一接口。`VerificationService` 根据证件类型分发到不同验证器，`VerificationController` 负责处理用户请求并返回结果。`VerificationRequest` 与 `VerificationResult` 分别作为输入输出模型，形成清晰的分层结构。

### 12.5 核心代码说明

1. `CertificateVerifier` 定义统一方法 `verify(VerificationRequest request)`。
2. `OfficialIdCardApi` 提供 `officialVerify(String name, String idNumber)`，模拟官方接口。
3. `IdCardVerifierAdapter` 在 `verify` 方法中调用 `officialVerify`，并将返回值转换为 `VerificationResult`。
4. `VerificationService` 根据证件类型选择合适的验证器，实现业务分发。
5. `VerificationController` 提供 `GET /` 和 `POST /api/verify` 接口，连接前后端交互。

### 12.6 运行结果说明

项目启动后访问 `http://localhost:8080`，页面展示“身份信息验证系统”单页界面。用户可选择证件类型并输入姓名、证件号码，点击“开始验证”后，页面通过异步请求获取结果，并以绿色或红色卡片展示验证状态、提示信息和验证时间，便于实验报告截图展示。

### 12.7 实验总结

本实验通过 Spring Boot 构建了一个结构完整、界面简洁的身份验证示例系统。适配器模式在本项目中起到了关键作用，使原本与系统接口不兼容的官方身份证验证逻辑顺利融入统一验证流程。通过本次实验，可以更直观地理解适配器模式在旧系统兼容、第三方接口接入与系统扩展中的实际价值。
