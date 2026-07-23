package com.zk.jiugu.common.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 统一分页返回类型
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23 16:01
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    /* 总数 */
    private long total;
    /* 页数 */
    private long pageNum;
    /* 大小 */
    private long pageSize;
    /* 返回对象 */
    private List<T> records;

    /**
     * 返回调用方法
     *
     * @param records 返回数组对象
     * @param total  返回总数
     * @param pageNum  页码数
     * @param pageSize 每页大小
     * @return 构建分页返回对象
     * */
    public static <T> PageResult<T> of(List<T> records, long total, long pageNum, long pageSize) {
        return new PageResult<>(total, pageNum, pageSize, records);
    }
}
