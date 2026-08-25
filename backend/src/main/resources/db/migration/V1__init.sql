-- ====================================================================
-- SMS schema baseline (Flyway V1)
-- MySQL 8.x / compatible. Baseline-on-migrate is enabled so existing
-- non-empty databases are baselined rather than re-applied.
-- ====================================================================

CREATE TABLE `role` (
    id   BIGINT       NOT NULL AUTO_INCREMENT,
    name VARCHAR(255) NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE `User` (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    acc_blockstatus TINYINT(1)   NOT NULL DEFAULT 0,
    userid          VARCHAR(255) NULL,
    username        VARCHAR(255) NULL,
    password        VARCHAR(255) NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE `users_roles` (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_users_roles_user FOREIGN KEY (user_id) REFERENCES `User` (id),
    CONSTRAINT fk_users_roles_role FOREIGN KEY (role_id) REFERENCES `role` (id)
) ENGINE=InnoDB;

CREATE TABLE `studentpersonal` (
    student_id            VARCHAR(255) NOT NULL,
    student_level         VARCHAR(255) NULL,
    student_name          VARCHAR(255) NULL,
    student_fathername    VARCHAR(255) NULL,
    student_mothername    VARCHAR(255) NULL,
    student_parentphone   BIGINT       NULL,
    student_parentemail   VARCHAR(255) NULL,
    student_emergencycontact BIGINT    NULL,
    student_streetname    VARCHAR(255) NULL,
    student_city          VARCHAR(255) NULL,
    student_zipcode       INT          NULL,
    student_bloodgroup    VARCHAR(255) NULL,
    student_dob           DATETIME(6)  NULL,
    PRIMARY KEY (student_id)
) ENGINE=InnoDB;

CREATE TABLE `teacherdb` (
    teacher_id                BIGINT       NOT NULL,
    teacher_name              VARCHAR(255) NULL,
    teacher_dob               VARCHAR(255) NULL,
    teacher_gender            VARCHAR(255) NULL,
    teacher_streetname        VARCHAR(255) NULL,
    teacher_city              VARCHAR(255) NULL,
    teacher_marital_status    VARCHAR(255) NULL,
    teacher_phone_num         BIGINT       NULL,
    teacher_email             VARCHAR(255) NULL,
    teacher_education         VARCHAR(255) NULL,
    teacher_course            VARCHAR(255) NULL,
    teacher_aadhar_num        BIGINT       NULL,
    teacher_date_of_hire      VARCHAR(255) NULL,
    teacher_previous_employment VARCHAR(255) NULL,
    teacher_experience        INT          NULL,
    teacher_salary            INT          NULL,
    teacher_background_check  TINYINT(1)   NULL,
    teacher_subject           VARCHAR(255) NULL,
    PRIMARY KEY (teacher_id)
) ENGINE=InnoDB;

CREATE TABLE `annual` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_annual_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `examhub` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    student_grade VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_examhub_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `halfyearly` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_halfyearly_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `quarterly` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_quarterly_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;
CREATE TABLE `midterm_1` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_midterm1_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `midterm_2` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_midterm2_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `midterm_3` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade VARCHAR(255) NULL,
    tamil         VARCHAR(255) NULL,
    english       VARCHAR(255) NULL,
    maths         VARCHAR(255) NULL,
    science       VARCHAR(255) NULL,
    socialscience VARCHAR(255) NULL,
    student_id    VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_midterm3_student FOREIGN KEY (student_id) REFERENCES `studentpersonal` (student_id)
) ENGINE=InnoDB;

CREATE TABLE `assessmentdb` (
    assessmentId         VARCHAR(255) NOT NULL,
    teacher_id           BIGINT       NULL,
    teacher_name         VARCHAR(255) NULL,
    student_level        VARCHAR(255) NULL,
    finishBeforeDateTime DATETIME(6)  NULL,
    assessmentNote       VARCHAR(255) NULL,
    PRIMARY KEY (assessmentId)
) ENGINE=InnoDB;

CREATE TABLE `assessmentresultdb` (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    student_grade  VARCHAR(255) NULL,
    assessmentMark DOUBLE       NULL,
    assessmentId   VARCHAR(255) NULL,
    teacher_id     BIGINT       NULL,
    student_id     VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_assres_assessment FOREIGN KEY (assessmentId) REFERENCES `assessmentdb` (assessmentId),
    CONSTRAINT fk_assres_teacher FOREIGN KEY (teacher_id) REFERENCES `teacherdb` (teacher_id)
) ENGINE=InnoDB;

CREATE TABLE `attendancedb` (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    student_id    VARCHAR(255) NULL,
    student_name  VARCHAR(255) NULL,
    teacher_id    BIGINT       NULL,
    student_level VARCHAR(255) NULL,
    absent_date   DATETIME(6)  NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE `examscheduledb` (
    exam_id         VARCHAR(255) NOT NULL,
    exam_subjectcode VARCHAR(255) NULL,
    exam_subjectname VARCHAR(255) NULL,
    exam_date       DATETIME(6)  NULL,
    exam_grade      VARCHAR(255) NULL,
    exam_time       VARCHAR(255) NULL,
    exam_type       VARCHAR(255) NULL,
    PRIMARY KEY (exam_id)
) ENGINE=InnoDB;

CREATE TABLE `leavemanagementdb` (
    leave_id    VARCHAR(255) NOT NULL,
    leave_date  DATETIME(6)  NULL,
    leave_reason VARCHAR(255) NULL,
    PRIMARY KEY (leave_id)
) ENGINE=InnoDB;

CREATE TABLE `medicaldb` (
    id                BIGINT       NOT NULL AUTO_INCREMENT,
    student_id        VARCHAR(255) NULL,
    Medical_Issue1    VARCHAR(255) NULL,
    Medical_Issue2    VARCHAR(255) NULL,
    Medical_Issue3    VARCHAR(255) NULL,
    Medical_Symptom1  VARCHAR(255) NULL,
    Medical_Symptom2  VARCHAR(255) NULL,
    Medical_Symptom3  VARCHAR(255) NULL,
    Medical_Medicine1 VARCHAR(255) NULL,
    Medical_Medicine2 VARCHAR(255) NULL,
    Medical_Medicine3 VARCHAR(255) NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;