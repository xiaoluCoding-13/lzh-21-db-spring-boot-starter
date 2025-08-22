package com.lzh.db.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author zhehen.lu
 * @date 2025/8/22 11:05
 */
@ConfigurationProperties(
        prefix = "mybatis-plus.auto-fill"
)
@Data
public class MybatisPlusAutoFillProperties {
    private Boolean enabled = true;
    private Boolean enableInsertFill = true;
    private Boolean enableUpdateFill = true;
    private String createTimeField = "createTime";
    private String updateTimeField = "updateTime";
    private String createUidField = "createUid";
    private String updateUidField = "updateUid";
}
