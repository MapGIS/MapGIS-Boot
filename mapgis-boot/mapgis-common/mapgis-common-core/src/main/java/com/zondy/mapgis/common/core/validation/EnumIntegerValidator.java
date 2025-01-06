package com.zondy.mapgis.common.core.validation;

import cn.hutool.core.util.ReflectUtil;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;

/**
 * 绑定整型的枚举参数格式验证器
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
public class EnumIntegerValidator implements ConstraintValidator<EnumConstraint, Integer> {
    private boolean allowUnknown;
    private Class<? extends Enum<?>> enumClass;
    private Field valueField;

    @Override
    public void initialize(EnumConstraint constraintAnnotation) {
        this.allowUnknown = constraintAnnotation.allowUnknown();
        this.enumClass = constraintAnnotation.enumClass();
        this.valueField = ReflectUtil.getField(enumClass, constraintAnnotation.valueField());
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }
        for (Object instance : enumClass.getEnumConstants()) {
            if (valueField != null) {
                try {
                    Object v = ReflectUtil.getFieldValue(instance, valueField);
                    if (v != null && value.toString().equalsIgnoreCase(v.toString())) {
                        if (!allowUnknown) {
                            return value > 0;
                        } else {
                            return true;
                        }
                    }
                } catch (Exception ignored) {
                }
            }
        }
        return false;
    }
}
