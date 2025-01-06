package com.zondy.mapgis.common.core.validation;

import com.zondy.mapgis.common.core.utils.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 日期时间格式验证器
 * Created on 2024/12/31
 *
 * @author Chelsea
 */
public class DateTimePatternValidator implements ConstraintValidator<DateTimePattern, String> {
    private String pattern;

    @Override
    public void initialize(DateTimePattern constraintAnnotation) {
        this.pattern = constraintAnnotation.pattern();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (StringUtils.isBlank(value)) {
            // or false, depending on your requirements
            return true;
        }
        try {
            DateTimeFormatter.ofPattern(pattern).parse(value);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
