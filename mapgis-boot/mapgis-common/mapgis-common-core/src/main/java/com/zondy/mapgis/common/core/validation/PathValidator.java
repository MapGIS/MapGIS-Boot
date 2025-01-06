package com.zondy.mapgis.common.core.validation;

import com.zondy.mapgis.common.core.utils.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * 路径参数格式验证器
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
public class PathValidator implements ConstraintValidator<PathConstraint, String> {
    private String[] notContain = {};
    private String[] notStartWith = {};
    private String[] notEndWith = {};
    private boolean ignoreCase = true;

    @Override
    public void initialize(PathConstraint constraintAnnotation) {
        this.notContain = constraintAnnotation.notContain();
        this.notStartWith = constraintAnnotation.notStartWith();
        this.notEndWith = constraintAnnotation.notEndWith();
        this.ignoreCase = constraintAnnotation.ignoreCase();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (StringUtils.isBlank(value)) {
            // or false, depending on your requirements
            return true;
        }
        if (ignoreCase) {
            value = value.toLowerCase();
        }
        if (notContain != null) {
            for (String str : notContain) {
                if (ignoreCase) {
                    str = str.toLowerCase();
                }
                if (value.contains(str)) {
                    return false;
                }
            }
        }
        if (notStartWith != null) {
            for (String str : notStartWith) {
                if (ignoreCase) {
                    str = str.toLowerCase();
                }
                if (value.startsWith(str)) {
                    return false;
                }
            }
        }
        if (notEndWith != null) {
            for (String str : notEndWith) {
                if (ignoreCase) {
                    str = str.toLowerCase();
                }
                if (value.endsWith(str)) {
                    return false;
                }
            }
        }
        return true;
    }
}
