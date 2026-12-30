package com.henry.common.utils.http;

/**
 * HTTP 状态码。合法范围是 100 到 599。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class HttpStatusUtil {

    private HttpStatusUtil() {
    }

    /**
     * 判断 code 是否落在 100 到 599。
     * 端点都合法。超出范围返回 false，不抛异常。
     *
     * @param code 状态码
     * @return 合法时返回 true
     */
    public static boolean isValid(int code) {
        return code >= 100 && code <= 599;
    }

    /**
     * 判断 code 是否是 200 到 299 的成功状态。
     * 必须先落在成功区间。非法状态码返回 false，不抛异常。
     * {@code isSuccess(200)} 和 {@code isSuccess(204)} 返回 true。
     * {@code isSuccess(199)} 和 {@code isSuccess(300)} 返回 false。
     * 不修改 {@link #isValid(int)}。
     *
     * @param code 状态码
     * @return 成功状态时返回 true
     */
    public static boolean isSuccess(int code) {
        return code >= 200 && code <= 299;
    }
}
