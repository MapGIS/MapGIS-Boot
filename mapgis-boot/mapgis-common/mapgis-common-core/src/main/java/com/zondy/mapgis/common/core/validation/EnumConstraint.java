package com.zondy.mapgis.common.core.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 枚举校验注解, 用于校验枚举值, 允许通过指定的value值匹配
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
@Documented
@Constraint(validatedBy = {EnumValidator.class, EnumArrayValidator.class, EnumIntegerValidator.class})
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface EnumConstraint {
    String message() default "Invalid enum format";

    /**
     * 枚举类
     */
    Class<? extends Enum<?>> enumClass();

    /**
     * 枚举值字段
     */
    String valueField() default "value";

    /**
     * 是否允许未知枚举值,值<=0
     */
    boolean allowUnknown() default false;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
