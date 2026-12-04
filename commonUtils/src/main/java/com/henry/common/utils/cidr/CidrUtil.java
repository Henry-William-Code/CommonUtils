package com.henry.common.utils.cidr;

import com.henry.common.utils.ip.IpUtil;

/**
 * IPv4 CIDR 的语法校验和网段包含判断。
 * 只支持 IPv4，不支持 IPv6。地址规则复用 {@link IpUtil#isIpv4(String)} 和 {@link IpUtil#toLong(String)}，不修改 {@code IpUtil}。
 * 不加新依赖，不使用 Android API。类不能实例化。
 */
public class CidrUtil {

    private CidrUtil() {
    }

    /**
     * 判断文本是不是语法合法的 IPv4 CIDR。
     * 不 trim。合法形式严格是 {@code address/prefix}，有且只有一个 {@code /}。
     * address 必须能通过 {@link IpUtil#isIpv4(String)}，因此前导零、前后空格、IPv6 都不合法。
     * prefix 是十进制整数，范围 0 到 32。只允许数字，不允许正负号、空格或小数。
     * {@code 0} 合法；{@code 00}、{@code 01}、{@code 032} 因前导零非法。
     * 主机位可以不为 0，例如 {@code 192.168.1.10/24} 仍然语法合法。
     * null、空串、缺少 {@code /}、多个 {@code /}、非法地址或非法前缀返回 false，不抛异常。
     *
     * @param cidr 待校验的 CIDR，允许为 null
     * @return 语法合法时返回 true
     */
    public static boolean isValid(String cidr) {
        return parse(cidr) != null;
    }

    /**
     * 判断 IPv4 地址是否落在 CIDR 网段内。
     * 仅当 cidr 能通过 {@link #isValid(String)}，且 ipv4 能通过 {@link IpUtil#isIpv4(String)} 时才比较。
     * 比较按前缀掩码进行，不要求 CIDR 的主机位已经清零。
     * 因此 {@code 192.168.1.10/24} 包含 {@code 192.168.1.0} 到 {@code 192.168.1.255}。
     * {@code /0} 包含全部合法 IPv4，{@code /32} 只包含这一个地址。
     * {@code 0.0.0.0/0} 包含 {@code 0.0.0.0} 和 {@code 255.255.255.255}。
     * cidr 或 ipv4 任一非法时返回 false，不抛异常。
     * 不修改 {@link IpUtil#isIpv4(String)} 和 {@link IpUtil#toLong(String)}。
     *
     * @param cidr 网段，允许为 null
     * @param ipv4 点分十进制 IPv4，允许为 null
     * @return 地址落在网段内时返回 true
     */
    public static boolean contains(String cidr, String ipv4) {
        long[] parsed = parse(cidr);
        if (parsed == null || !IpUtil.isIpv4(ipv4)) {
            return false;
        }
        long mask = prefixMask((int) parsed[1]);
        long address = parsed[0] & mask;
        long ip = IpUtil.toLong(ipv4) & mask;
        return address == ip;
    }

    private static long[] parse(String cidr) {
        if (cidr == null || cidr.length() == 0) {
            return null;
        }
        int slash = -1;
        for (int i = 0; i < cidr.length(); i++) {
            if (cidr.charAt(i) == '/') {
                if (slash >= 0) {
                    return null;
                }
                slash = i;
            }
        }
        if (slash < 0) {
            return null;
        }
        String address = cidr.substring(0, slash);
        if (!IpUtil.isIpv4(address)) {
            return null;
        }
        int prefix = parsePrefix(cidr.substring(slash + 1));
        if (prefix < 0) {
            return null;
        }
        return new long[] {IpUtil.toLong(address), prefix};
    }

    /**
     * 前缀只接受 0 到 32 的十进制，且除单个 0 外不允许前导零。非法时返回 -1。
     */
    private static int parsePrefix(String text) {
        if (text == null || text.length() == 0) {
            return -1;
        }
        if (text.charAt(0) == '0') {
            return text.length() == 1 ? 0 : -1;
        }
        int value = 0;
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current < '0' || current > '9') {
                return -1;
            }
            int digit = current - '0';
            if (value > 3 || (value == 3 && digit > 2)) {
                return -1;
            }
            value = value * 10 + digit;
        }
        return value;
    }

    /**
     * 返回低 32 位的前缀掩码。{@code /0} 是 0，{@code /32} 是 0xffffffff。
     */
    private static long prefixMask(int prefix) {
        if (prefix == 0) {
            return 0L;
        }
        return (0xffffffffL << (32 - prefix)) & 0xffffffffL;
    }
}
