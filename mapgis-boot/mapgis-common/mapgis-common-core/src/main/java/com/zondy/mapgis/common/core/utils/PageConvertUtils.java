package com.zondy.mapgis.common.core.utils;

import com.github.pagehelper.Page;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 分页数据转换工具类
 *
 * @author xiongbo
 * @since 2024/12/19
 */
public class PageConvertUtils {

    /**
     * 转换PageHelper分页结果
     *
     * @param sourceList 原始分页列表
     * @param converter  转换函数
     * @param <T>        源类型
     * @param <R>        目标类型
     * @return 转换后的分页列表
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static <T, R> List<R> convertPage(List<T> sourceList, Function<T, R> converter) {
        if (sourceList instanceof Page) {
            Page page = (Page) sourceList;
            // 先保存原始数据，再清空（因为sourceList就是page本身）
            List<T> originalData = new java.util.ArrayList<>(sourceList);
            page.clear(); // 清空原内容
            for (T item : originalData) {
                // 添加转换后的内容
                page.add(converter.apply(item));
            }
            // 返回转换后的Page
            return page;
        }

        // 普通列表，直接转换
        return sourceList.stream()
                .map(converter)
                .collect(Collectors.toList());
    }
}
