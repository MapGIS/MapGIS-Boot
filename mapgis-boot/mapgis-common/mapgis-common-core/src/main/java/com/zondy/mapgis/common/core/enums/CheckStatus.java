package com.zondy.mapgis.common.core.enums;

import lombok.Getter;

import java.util.Arrays;

/**
 * 审核状态
 *
 * @author xiongbo
 * @since 2025/1/8 14:15
 */
@Getter
public enum CheckStatus {
    CHECKING(0, "审核中"),

    APPROVED(1, "审核通过"),

    REJECTED(1, "审核不通过");

    private final int value;
    private final String remark;

    CheckStatus(int value, String remark) {
        this.value = value;
        this.remark = remark;
    }

    public static CheckStatus fromValue(final int value) {
        return Arrays.stream(CheckStatus.values()).filter(v -> v.value == value).findFirst().orElse(CHECKING);
    }
}
