package com.lzh.db.dto;

/**
 * @author zhehen.lu
 * @date 2025/8/22 11:03
 */
public class FieldSearchItemDTO <T> {
    private T value;
    private OperateTypeEnum operateType;

    public FieldSearchItemDTO() {
    }

    public static enum OperateTypeEnum {
        EQ,
        NEQ,
        LIKE,
        GT,
        GTE,
        LT,
        LTE;

        private OperateTypeEnum() {
        }
    }
}
