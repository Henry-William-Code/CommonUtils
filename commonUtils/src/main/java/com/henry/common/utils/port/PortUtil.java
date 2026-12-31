package com.henry.common.utils.port;

/**
 * TCP 和 UDP 端口号。合法范围是 0 到 65535。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class PortUtil {

    private PortUtil() {
    }

    /**
     * 判断 port 是否落在 0 到 65535。
     * 端点都合法。超出范围返回 false，不抛异常。
     *
     * @param port 端口号
     * @return 合法时返回 true
     */
    public static boolean isValid(int port) {
        return port >= 0 && port <= 65535;
    }

    /**
     * 判断 port 是否是 0 到 1023 的知名端口。
     * 必须先通过 {@link #isValid(int)}。非法端口返回 false，不抛异常。
     * {@code isWellKnown(80)} 返回 true。{@code isWellKnown(1024)} 返回 false。
     * 不修改 {@link #isValid(int)}。
     *
     * @param port 端口号
     * @return 知名端口时返回 true
     */
    public static boolean isWellKnown(int port) {
        return port >= 0 && port <= 1023;
    }

    /**
     * 判断 port 是否是 1024 到 49151 的注册端口。
     * 非法端口返回 false，不抛异常。
     * {@code isRegistered(1024)} 和 {@code isRegistered(49151)} 返回 true。
     * {@code isRegistered(1023)} 和 {@code isRegistered(49152)} 返回 false。
     * 不修改 {@link #isValid(int)} 和 {@link #isWellKnown(int)}。
     *
     * @param port 端口号
     * @return 注册端口时返回 true
     */
    public static boolean isRegistered(int port) {
        return port >= 1024 && port <= 49151;
    }

    /**
     * 判断 port 是否是 49152 到 65535 的动态端口。
     * 非法端口返回 false，不抛异常。
     * {@code isDynamic(49152)} 和 {@code isDynamic(65535)} 返回 true。
     * {@code isDynamic(49151)} 和 {@code isDynamic(65536)} 返回 false。
     * 不修改 {@link #isRegistered(int)} 和 {@link #isValid(int)}。
     *
     * @param port 端口号
     * @return 动态端口时返回 true
     */
    public static boolean isDynamic(int port) {
        return port >= 49152 && port <= 65535;
    }
}
