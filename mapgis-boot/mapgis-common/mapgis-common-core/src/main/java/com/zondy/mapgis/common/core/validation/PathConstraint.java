package com.zondy.mapgis.common.core.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 路径约束，防止path参数中出现危险字符，导致安全攻击
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
@Documented
@Constraint(validatedBy = {PathValidator.class})
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PathConstraint {
    String message() default "Invalid path format";

    /**
     * path中不允许出现的危险字符串列表
     */
    String[] notContain() default {"../", "..\\", "./", ".\\"};

    /**
     * path中不允许出现的前缀列表
     */
    String[] notStartWith() default {};

    /**
     * path中不允许出现的后缀列表
     */
    String[] notEndWith() default {};

    /**
     * 是否忽略大小写
     */
    boolean ignoreCase() default true;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
