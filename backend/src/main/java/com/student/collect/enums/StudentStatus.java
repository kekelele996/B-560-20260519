package com.student.collect.enums;

/**
 * 学生状态枚举
 */
public enum StudentStatus {

    NOT_SUBMITTED(0, "未提交"),
    PENDING(1, "待审核"),
    APPROVED(2, "已通过"),
    REJECTED(3, "已退回");

    private final Integer code;
    private final String desc;

    StudentStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static String getDescByCode(Integer code) {
        if (code == null) {
            return "未知";
        }
        for (StudentStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status.getDesc();
            }
        }
        return "未知";
    }

    public static StudentStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (StudentStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public boolean canSubmit() {
        return this == NOT_SUBMITTED || this == REJECTED;
    }
}
