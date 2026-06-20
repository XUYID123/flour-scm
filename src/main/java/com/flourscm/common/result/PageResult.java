package com.flourscm.common.result;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * 统一分页结果结构。
 * <p>
 * 这样设计的目的，是把所有列表接口统一成固定分页契约，
 * 让前端分页组件只需要适配一次，后续商品、客户、订单、库存列表都能复用。
 *
 * @param <T> 分页记录类型
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class PageResult<T> {

    private final long total;
    private final long pageNum;
    private final long pageSize;
    private final List<T> records;

    private PageResult(long total, long pageNum, long pageSize, List<T> records) {
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.records = records == null ? List.of() : List.copyOf(records);
    }

    public long getTotal() {
        return total;
    }

    public long getPageNum() {
        return pageNum;
    }

    public long getPageSize() {
        return pageSize;
    }

    public List<T> getRecords() {
        return records;
    }

    /**
     * 构建标准分页结果。
     */
    public static <T> PageResult<T> of(long total, long pageNum, long pageSize, List<T> records) {
        return new PageResult<>(total, pageNum, pageSize, records);
    }

    /**
     * 构建空分页结果。
     */
    public static <T> PageResult<T> empty(long pageNum, long pageSize) {
        return new PageResult<>(0L, pageNum, pageSize, List.of());
    }
}
