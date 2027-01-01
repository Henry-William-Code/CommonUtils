package com.henry.common.utils.page;

/**
 * 从 0 开始的分页。页大小必须是正数。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class PageUtil {

    private PageUtil() {
    }

    /**
     * 返回总页数。
     * {@code pageCount(0, 10)} 是 0，{@code pageCount(10, 10)} 是 1，{@code pageCount(11, 10)} 是 2。
     * total 小于 0，或 pageSize 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 用 long 做除法，结果一定落在 int 内。
     *
     * @param total    条目总数，不能为负
     * @param pageSize 每页条数，必须为正
     * @return 页数；没有条目时返回 0
     */
    public static int pageCount(int total, int pageSize) {
        if (total < 0) {
            throw new IllegalArgumentException("total is negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("page size is invalid");
        }
        if (total == 0) {
            return 0;
        }
        return (int) (((long) total + pageSize - 1L) / pageSize);
    }

    /**
     * 返回这一页第一条的下标。页号从 0 开始。
     * {@code offset(0, 10)} 是 0，{@code offset(2, 10)} 是 20。
     * page 小于 0，或 pageSize 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 乘积超出 int 时同样抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #pageCount(int, int)}。
     *
     * @param page     页号，从 0 开始
     * @param pageSize 每页条数，必须为正
     * @return 第一条的下标
     */
    public static int offset(int page, int pageSize) {
        if (page < 0) {
            throw new IllegalArgumentException("page is negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("page size is invalid");
        }
        long product = (long) page * (long) pageSize;
        if (product > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("offset is out of range");
        }
        return (int) product;
    }

    /**
     * 返回下标所在的页号。页号从 0 开始。
     * {@code pageOf(0, 10)} 和 {@code pageOf(9, 10)} 是 0，{@code pageOf(10, 10)} 是 1。
     * index 小于 0，或 pageSize 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #offset(int, int)} 和 {@link #pageCount(int, int)}。
     *
     * @param index    条目下标，不能为负
     * @param pageSize 每页条数，必须为正
     * @return 页号
     */
    public static int pageOf(int index, int pageSize) {
        if (index < 0) {
            throw new IllegalArgumentException("index is negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("page size is invalid");
        }
        return index / pageSize;
    }

    /**
     * 返回这一页实际有多少条。页号从 0 开始。
     * {@code itemCount(25, 0, 10)} 是 10，{@code itemCount(25, 2, 10)} 是 5。
     * 页号超出最后一页时返回 0。{@code itemCount(0, 0, 10)} 是 0。
     * total 或 page 小于 0，或 pageSize 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #pageCount(int, int)} 和 {@link #pageOf(int, int)}。
     *
     * @param total    条目总数，不能为负
     * @param page     页号，从 0 开始
     * @param pageSize 每页条数，必须为正
     * @return 这一页的条数
     */
    public static int itemCount(int total, int page, int pageSize) {
        if (total < 0) {
            throw new IllegalArgumentException("total is negative");
        }
        if (page < 0) {
            throw new IllegalArgumentException("page is negative");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("page size is invalid");
        }
        int pages = pageCount(total, pageSize);
        if (page >= pages) {
            return 0;
        }
        int start = offset(page, pageSize);
        int remaining = total - start;
        return remaining < pageSize ? remaining : pageSize;
    }

    /**
     * 返回最后一页的页号。页号从 0 开始。
     * 没有条目时返回 -1。{@code lastPage(10, 10)} 是 0，{@code lastPage(11, 10)} 是 1。
     * total 小于 0，或 pageSize 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #pageCount(int, int)} 和 {@link #itemCount(int, int, int)}。
     *
     * @param total    条目总数，不能为负
     * @param pageSize 每页条数，必须为正
     * @return 最后一页的页号；没有条目时返回 -1
     */
    public static int lastPage(int total, int pageSize) {
        int pages = pageCount(total, pageSize);
        if (pages == 0) {
            return -1;
        }
        return pages - 1;
    }
}
