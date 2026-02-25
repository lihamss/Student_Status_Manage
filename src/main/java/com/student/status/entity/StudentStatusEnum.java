package com.student.status.entity;

public enum StudentStatusEnum {
    ENROLLED("在读"),
    SUSPENDED("休学"),
    WITHDRAWN("退学"),
    GRADUATED("毕业");

    private final String label;

    StudentStatusEnum(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static StudentStatusEnum fromLabel(String label) {
        if (label == null || label.trim().isEmpty()) return null;
        for (StudentStatusEnum e : values()) {
            if (e.label.equals(label.trim())) return e;
        }
        return null;
    }
}
