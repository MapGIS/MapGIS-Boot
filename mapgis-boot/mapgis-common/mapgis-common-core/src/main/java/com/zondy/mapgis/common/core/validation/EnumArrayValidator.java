package com.zondy.mapgis.common.core.validation;

import cn.hutool.core.util.ReflectUtil;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;

/**
 * 绑定在数组的枚举参数格式验证器
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
public class EnumArrayValidator implements ConstraintValidator<EnumConstraint, String[]> {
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
    public boolean isValid(String[] value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }
        for (String v : value) {
            if (!EnumValidator.isValid(enumClass, allowUnknown, valueField, v, constraintValidatorContext)) {
                return false;
            }
        }
        return true;
    }
}
