package com.henry.common.utils.idn;

import java.net.IDN;

/**
 * 点分隔域名标签的 IDNA 转换。
 * 使用 JDK {@link IDN#toASCII(String)} 和 {@link IDN#toUnicode(String)}，不附加 flag，
 * 因此没有 {@code ALLOW_UNASSIGNED}，也没有 {@code USE_STD3_ASCII_RULES}。
 * 不解析 URL、scheme 或路径，整段文本都交给 IDN。不加新依赖，不使用 Android API。
 * 类不能实例化。
 */
public class IdnUtil {

    private IdnUtil() {
    }

    /**
     * 把 Unicode 域名转成 ASCII / Punycode。
     * null 或空串返回空串。非法输入抛出 {@link IllegalArgumentException}，不截断、不返回残缺结果。
     * 不附加 flag。纯 ASCII 标签保留原大小写，{@code Example.COM} 仍是 {@code Example.COM}。
     * 含非 ASCII 的标签按 Nameprep 折叠大小写，同名域名里的纯 ASCII 标签仍保留大小写：
     * {@code Bücher.Example} 得到 {@code xn--bcher-kva.Example}。
     * 已经是 Punycode 的 ASCII 标签原样返回，包括 {@code xn--} 前缀的大小写：
     * {@code XN--FIQS8S} 仍是 {@code XN--FIQS8S}，不会先解码再编码成小写。
     * 尾随点保留，{@code 中国.cn.} 得到 {@code xn--fiqs8s.cn.}。根标签 {@code .} 得到 {@code .}。
     * 前导点或连续点是空标签，抛出 {@link IllegalArgumentException}。
     * 单个标签最长 63；更长时抛出 {@link IllegalArgumentException}。
     * {@code U+002E}、{@code U+3002}、{@code U+FF0E}、{@code U+FF61} 都当作分隔点，输出统一成 {@code .}。
     * {@code ß} 会按 Nameprep 映射成 {@code ss}：{@code straße.de} 得到 {@code strasse.de}。
     * 未启用 STD3，空格、下划线和标签首尾的连字符不会仅因此被拒绝。
     * 不拆 URL：{@code http://中国.cn} 会把 {@code http://中国} 整段当成一个标签。
     *
     * @param domain 点分隔域名，允许为 null
     * @return ASCII 域名；null 或空串时返回空串
     */
    public static String toAscii(String domain) {
        if (domain == null || domain.length() == 0) {
            return "";
        }
        return IDN.toASCII(domain);
    }

    /**
     * 把 ASCII / Punycode 域名转回 Unicode。这是 {@link #toAscii(String)} 的反向转换，
     * 但 Nameprep 有映射时，{@code toUnicode(toAscii(text))} 不一定等于原文。
     * null 或空串返回空串。
     * {@link IDN#toUnicode(String)} 本身失败时会原样返回；本方法先用同样的
     * {@link IDN#toASCII(String)} 规则检查，非法输入抛出 {@link IllegalArgumentException}，不静默留下原文。
     * ACE 前缀大小写不敏感：{@code XN--FIQS8S.CN} 得到 {@code 中国.CN}，ASCII 标签 {@code CN} 保留大写。
     * 纯 ASCII 且不是有效 Punycode 的文本原样返回，大小写不变。
     * 已经是 Unicode、且不是 ACE 的标签也原样返回：{@code toUnicode("straße.de")} 仍是 {@code straße.de}，
     * 而 {@code toUnicode(toAscii("straße.de"))} 是 {@code strasse.de}。
     * 尾随点保留。分隔点 {@code U+3002}、{@code U+FF0E}、{@code U+FF61} 会变成 {@code .}。
     * 空标签、超长标签和 {@link #toAscii(String)} 拒绝的其他输入抛出 {@link IllegalArgumentException}。
     * 畸形但全为 ASCII 的 {@code xn--} 文本（如 {@code xn--}、{@code xn--zzzz}）按普通标签原样返回，不抛异常。
     *
     * @param domain 点分隔域名，允许为 null
     * @return Unicode 域名；null 或空串时返回空串
     */
    public static String toUnicode(String domain) {
        if (domain == null || domain.length() == 0) {
            return "";
        }
        IDN.toASCII(domain);
        return IDN.toUnicode(domain);
    }
}
