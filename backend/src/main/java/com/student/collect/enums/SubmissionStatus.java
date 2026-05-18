package com.student.collect.enums;

/**
 * 提交记录状态枚举
 */
public enum SubmissionStatus {

    PENDING(0, "待审核"),
    APPROVED(1, "已通过"),
    REJECTED(2, "已退回");

    private final Integer code;
    private final String desc;

    SubmissionStatus(Integer code, String desc) {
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
        for (SubmissionStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status.getDesc();
            }
        }
        return "未知";
    }

    public static SubmissionStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (SubmissionStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public boolean canReview() {
        return this == PENDING;
    }

    public StudentStatus toStudentStatus() {
        if (this == APPROVED) {
            return StudentStatus.APPROVED;
        }
        if (this == REJECTED) {
            return StudentStatus.REJECTED;
        }
        return StudentStatus.PENDING;
    }
}
