package com.zondy.mapgis.common.core.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 时间格式校验注解
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
@Documented
@Constraint(validatedBy = {DateTimePatternValidator.class})
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface DateTimePattern {
    String message() default "Invalid date time format";

    String pattern() default "yyyy-MM-dd HH:mm:ss";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
