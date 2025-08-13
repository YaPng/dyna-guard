# Dyna-Guard - 动态校验框架

Dyna-Guard 是一个基于 Java 的动态校验框架，支持多种脚本语言和规则引擎。它提供了一套灵活的校验链机制，允许开发者通过配置化的方式定义和执行复杂的业务校验逻辑。

## 项目结构

```
dyna-guard/
├── dyna-guard-core/           # 核心模块，包含校验引擎、规则解析等核心功能
└── dyna-guard-spring-boot-starter/  # Spring Boot Starter，提供自动配置和集成支持
```

## 功能特性

- **多规则引擎支持**：支持 Groovy、JavaScript、Python、QLExpress 和 Spring Expression Language (SpEL)
- **灵活的校验链机制**：通过配置定义校验节点，支持多种数据源（JSON、XML、SQL）
- **Spring Boot 集成**：提供 Starter 模块，开箱即用
- **动态规则加载**：支持从本地文件、数据库等多种来源加载校验规则
- **熔断机制**：内置计数器熔断器，防止系统过载
- **AOP 拦截**：基于注解的方法级校验拦截

## 核心组件

### 校验引擎 (Validation Engine)

- [GroovyValidator](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\engine\groovy\GroovyValidator.java#L15-L55)
  - Groovy 脚本校验器
- [JavaScriptValidator](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\engine\JavaScriptValidator.java#L17-L63)
  - JavaScript 脚本校验器
- [PythonValidator](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\engine\PythonValidator.java#L17-L63)
  - Python 脚本校验器
- [GuardScriptValidator](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\engine\qle\GuardScriptValidator.java#L12-L40)
  - QLExpress 脚本校验器
- [SpelValidator](file://F:\workspeace\dyna-guard\dyna-guard-spring-boot-starter\src\main\java\com\dg\engine\SpelValidator.java#L21-L71)
  - Spring Expression Language 校验器

### 校验链管理 (Validation Chain)

- [ValidationChain](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\chain\ValidationChain.java#L24-L211)
  - 校验链定义
- [ValidationChainManager](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\chain\ValidationChainManager.java#L30-L279)
  - 校验链管理器
- [ValidationChainListener](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\listener\ValidationChainListener.java#L10-L23)
  - 校验链监听器

### 解析器 (Parser)

- [ChainJsonParser](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\parser\local\ChainJsonParser.java#L30-L110)
  - JSON 格式校验链解析器
- [ChainXmlParser](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\parser\local\ChainXmlParser.java#L30-L102)
  - XML 格式校验链解析器
- [ChainSqlParser](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\parser\sql\ChainSqlParser.java#L32-L151)
  - SQL 数据库校验链解析器

### 熔断器 (Guard)

- [CounterGuard](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\guard\CounterGuard.java#L10-L57)
  - 计数器熔断器接口
- [LocalCounterGuard](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\guard\LocalCounterGuard.java#L16-L113)
  - 本地计数器熔断器实现

## 安装使用

### Maven 依赖

```xml

<dependency>
    <groupId>com.dg</groupId>
    <artifactId>dyna-guard-spring-boot-starter</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

### 基本配置

在 `application.yml` 中添加配置：

```yaml
validation:
  chain:
    # 配置校验链文件路径
    file-path: classpath:validation-chains/*.json
    # 配置需要校验的Bean名称列表
    validation-method-list:
      - userService
      - orderService
```

### 使用示例

1.
在需要校验的方法上添加 [@DynamicGuard](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\annotation\DynamicGuard.java#L10-L28)
注解：

```java

@Service("userService")
public class UserService {

    @DynamicGuard(chainId = "user.create")
    public User createUser(CreateUserRequest request) {
        // 方法实现
        return user;
    }
}
```

2. 定义校验链配置（JSON格式）：

```json
{
  "chain": [
    {
      "id": "user.create",
      "nodes": [
        {
          "name": "参数非空校验",
          "script": "request != null && request.name != null",
          "language": "spel",
          "error": "参数不能为空"
        },
        {
          "name": "手机号格式校验",
          "script": "request.phone matches '^1[3-9]\\d{9}$'",
          "language": "spel",
          "error": "手机号格式不正确"
        }
      ]
    }
  ]
}
```

## 扩展开发

### 自定义校验器

实现 [Validator](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\engine\Validator.java#L11-L28)
接口并注册到 SPI：

```java
public class CustomValidator extends BaseValidator {
    @Override
    public Boolean validate(String script, ValidationContext context) {
        // 实现校验逻辑
        return true;
    }

    @Override
    public String getLanguage() {
        return "custom";
    }
}
```

在 `META-INF/services/com.dg.core.engine.Validator` 文件中添加实现类：

```
com.example.CustomValidator
```

### 自定义文件路径解析器

实现 [ChainFilePathParser](file://F:\workspeace\dyna-guard\dyna-guard-core\src\main\java\com\dg\core\path\ChainFilePathParser.java#L10-L26)
接口以支持自定义文件路径解析：

```java
public class CustomFilePathParser implements ChainFilePathParser {
    @Override
    public List<String> parse(List<String> pathList) {
        // 实现路径解析逻辑
        return paths;
    }

    @Override
    public String getParserName() {
        return "custom";
    }
}
```

## 技术架构

Dyna-Guard 采用模块化设计，核心模块与 Spring Boot Starter 分离，便于在不同环境中使用：

1. **核心模块** (`dyna-guard-core`) 提供基础的校验能力
2. **Spring Boot 集成模块** (`dyna-guard-spring-boot-starter`) 提供自动配置和 Spring 集成

框架通过 SPI (Service Provider Interface) 机制实现插件化扩展，支持动态加载不同的校验器、解析器等组件。

## 贡献指南

欢迎提交 Issue 和 Pull Request 来改进 Dyna-Guard。

## 许可证

[待补充具体许可证信息]

## 联系方式

[待补充联系方式]