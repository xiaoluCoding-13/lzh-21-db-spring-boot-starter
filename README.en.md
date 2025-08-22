# lzh-21-db-spring-boot-starter

## Introduction
`lzh-21-db-spring-boot-starter` is a Spring Boot-based starter module designed to simplify database configuration and operations. This module provides the following features:

- Auto-fill functionality: supports automatic filling of time fields during insert and update operations.
- Dynamic data source configuration: supports switching and configuring multiple data sources.
- ID generator: generates unique IDs based on millisecond timestamps.
- Transaction template: supports dynamic transaction management.

## Features
- **Auto-fill**: Configure auto-fill functionality through `MybatisPlusAutoConfig`, using `DateMetaObjectHandler` and `PrimaryMetaObjectHandler` to implement the auto-fill logic.
- **Dynamic Data Source**: `LzhDynamicDataSourceAutoConfiguration` provides dynamic data source configuration and supports excluding specific auto-configuration classes.
- **Unique ID Generator**: `MillisecondIdGenerator` provides a unique ID generation strategy based on millisecond timestamps.
- **Transaction Template**: `DynamicTransactionTemplate` provides dynamic transaction execution methods, allowing transactions to be executed on different data sources.
- **Timestamp and Sequence Generation**: `TimeUniqueIdUtil` provides methods for generating timestamps and sequence numbers, supporting concurrency-safe time-based unique IDs.

## Installation and Configuration

### Maven Dependency
Ensure you include the following dependency in your `pom.xml` file:

```xml
<dependency>
    <groupId>com.lzh</groupId>
    <artifactId>lzh-21-db-spring-boot-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Configuration Instructions
Configure the following properties in the `application.yml` or `application.properties` file:

#### Dynamic Data Source Configuration
```yaml
spring:
  datasource:
    dynamic:
      enabled: true
```

#### Auto-fill Configuration
```yaml
mybatis-plus:
  auto-fill:
    enable: true
    enableInsertFill: true
    enableUpdateFill: true
    createTimeField: createTime
    updateTimeField: updateTime
    createUidField: createUid
    updateUidField: updateUid
```

## Usage Examples

### Auto-fill Fields
Use auto-fill fields in your entity classes, for example:
```java
public class ExampleEntity {
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
```

### Using Dynamic Data Sources
Use the `@DS` annotation to switch data sources:
```java
@DS("slave")
public List<ExampleEntity> queryFromSlave() {
    return exampleEntityMapper.selectList(null);
}
```

### Generating Unique IDs
Use `MillisecondIdGenerator` to generate unique IDs where needed:
```java
MillisecondIdGenerator idGenerator = new MillisecondIdGenerator();
Long id = idGenerator.nextId(null);
```

### Dynamic Transaction Management
Use `DynamicTransactionTemplate` to execute transaction operations:
```java
dynamicTransactionTemplate.execute(status -> {
    // Execute database operations
    return null;
}, "dataSourceName");
```

## Contributing
Contributions and improvement suggestions are welcome. Please fork the repository and submit a Pull Request.

## Open Source License
This project is released under the [MIT License](https://opensource.org/licenses/MIT).