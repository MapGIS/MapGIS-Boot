package com.zondy.mapgis.common.core.validation;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ReflectUtil;
import com.zondy.mapgis.common.core.utils.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;

/**
 * 绑定字符串的枚举参数格式验证器
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
public class EnumValidator implements ConstraintValidator<EnumConstraint, String> {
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
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        return isValid(enumClass, allowUnknown, valueField, value, constraintValidatorContext);
    }

    public static boolean isValid(Class<? extends Enum<?>> enumClass, boolean allowUnknown, Field valueField, String value,
                                  ConstraintValidatorContext constraintValidatorContext) {
        if (StringUtils.isBlank(value)) {
            // or false, depending on your requirements
            return true;
        }
        for (Object instance : enumClass.getEnumConstants()) {
            if (value.equalsIgnoreCase(instance.toString())) {
                if (!allowUnknown && valueField != null) {
                    try {
                        Object v = ReflectUtil.getFieldValue(instance, valueField);
                        if (v != null) {
                            return NumberUtil.parseInt(v.toString()) > 0;
                        }
                    } catch (Exception ignored) {
                    }
                }
                return true;
            }
            if (valueField != null) {
                try {
                    Object v = ReflectUtil.getFieldValue(instance, valueField);
                    if (v != null && value.equalsIgnoreCase(v.toString())) {
                        if (!allowUnknown) {
                            return NumberUtil.parseInt(v.toString()) > 0;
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
