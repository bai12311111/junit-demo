# java-junit-demo

DevOps 原理与实践 课堂演示项目：**Java + JUnit5 单元测试**，配合 GitLab CI/CD 或 Jenkins 使用，熟悉自动化构建与测试流程。

## 一、技术栈

- JDK 11
- Maven 3.9
- JUnit Jupiter 5.10.2
- maven-surefire-plugin 3.2.5（跑测试、出报告）

## 二、目录结构

```
java-junit-demo
├── pom.xml                          # Maven 配置（依赖、编译/测试插件）
├── .gitlab-ci.yml                   # GitLab CI/CD 流水线配置
├── Jenkinsfile                      # Jenkins Pipeline 脚本
└── src
    ├── main/java/com/example/util
    │   ├── Calculator.java          # 被测业务类：加、减、乘、除、偶数判断
    │   └── StringUtils.java         # 被测业务类：反转、判空、统计字母
    └── test/java/com/example/util
        ├── CalculatorTest.java      # Calculator 的 JUnit 测试（含异常断言、参数化）
        └── StringUtilsTest.java     # StringUtils 的 JUnit 测试
```

## 三、本地运行步骤

前置：已安装 JDK 11，并配置好 JAVA_HOME。

1. 进入项目目录：

   ```bash
   cd java-junit-demo
   ```

2. 编译并运行全部单元测试：

   ```bash
   mvn clean test
   ```

3. 查看结果：
   - 控制台输出 `BUILD SUCCESS`，测试用例全部通过；
   - 测试报告在 `target/surefire-reports/` 目录下（`TEST-*.xml` 与 `.txt`）。

> 如果本机未配置全局 `mvn`，可用 IntelliJ IDEA 内置 Maven，或在 IDEA 中直接打开本项目，双击右侧 Maven 面板的 `test` 生命周期。

## 四、CI/CD 说明

### 1. GitLab CI/CD（`.gitlab-ci.yml`）

- 两个阶段：`build`（编译打包）→ `test`（运行 JUnit 测试）；
- 镜像：`maven:3.9-eclipse-temurin-11`；
- 测试结果以 JUnit 报告形式归档，GitLab 流水线页面可直接查看通过率。

### 2. Jenkins（`Jenkinsfile`）

- 阶段：`Checkout`（拉代码）→ `Build`（打包）→ `Test`（跑测试）；
- 用 `junit` 插件归档 `target/surefire-reports/TEST-*.xml`；
- 构建成功 / 失败在 `post` 中分别给出提示。

### 3. GitHub Actions（`.github/workflows/ci.yml`）

- 触发条件：推送到 `main` 分支或发起 Pull Request；
- 运行环境：`ubuntu-latest`，通过 `actions/setup-java` 安装 JDK 11（Temurin），缓存 Maven 依赖；
- 步骤：检出代码 → 设置 JDK 11 → `mvn -B clean test` 编译并运行 JUnit 单元测试 → 归档 `target/surefire-reports/` 测试报告；
- 推送后在仓库 **Actions** 页面查看流水线状态，绿色对勾即表示编译与全部测试通过。

## 五、测试覆盖点

- 正常输入：加法、减法、乘法、除法、反转、判空、统计字母；
- 边界值：0、负数、null、空串；
- 异常场景：除数为 0 抛出 `IllegalArgumentException`；
- 参数化测试：一组 CSV 数据驱动偶数判断。
