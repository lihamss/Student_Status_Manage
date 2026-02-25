USE student_db;

CREATE TABLE IF NOT EXISTS student (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_no  VARCHAR(20)  NOT NULL UNIQUE COMMENT '学号',
    name        VARCHAR(50)  NOT NULL COMMENT '姓名',
    gender      VARCHAR(10)  DEFAULT NULL COMMENT '性别',
    birth_date  DATE         DEFAULT NULL COMMENT '出生日期',
    class_name  VARCHAR(50)  DEFAULT NULL COMMENT '班级',
    major       VARCHAR(100) DEFAULT NULL COMMENT '专业',
    enroll_date DATE         DEFAULT NULL COMMENT '入学日期',
    status      VARCHAR(20)  NOT NULL DEFAULT '在读' COMMENT '学籍状态：在读/休学/退学/毕业',
    created_at  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学籍信息表';

CREATE INDEX idx_student_no ON student(student_no);
CREATE INDEX idx_name ON student(name);
CREATE INDEX idx_status ON student(status);
