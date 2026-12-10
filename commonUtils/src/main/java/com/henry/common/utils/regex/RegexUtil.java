package com.henry.common.utils.regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * 正则匹配。
 * 已发布的 1.0.5 没有这个类。不使用 Android API。
 */
public class RegexUtil {

    private RegexUtil() {
    }

    /**
     * 判断文本是否完整匹配正则。
     * text 或 regex 为 null 时返回 false，不编译正则。
     * 空正则是合法模式：只匹配空串。
     * 正则语法错误时抛出 {@link PatternSyntaxException}，它是 {@link IllegalArgumentException} 的子类。
     *
     * @param text  待匹配文本，允许为 null
     * @param regex 正则，允许为 null
     * @return 整个文本匹配时返回 true
     */
    public static boolean matches(String text, String regex) {
        if (text == null || regex == null) {
            return false;
        }
        return Pattern.compile(regex).matcher(text).matches();
    }

    /**
     * 返回第一处匹配到的文本。
     * text 或 regex 为 null，或没有匹配时返回 null。
     * 匹配结果本身可以是空串，例如空正则匹配到的空串；这和“没有匹配”不同。
     * 正则语法错误时抛出 {@link PatternSyntaxException}。
     *
     * @param text  待查找文本，允许为 null
     * @param regex 正则，允许为 null
     * @return 第一处匹配；没有匹配时返回 null
     */
    public static String findFirst(String text, String regex) {
        if (text == null || regex == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(regex).matcher(text);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group();
    }

    /**
     * 替换第一处匹配。
     * text、regex 或 replacement 为 null 时返回 null，不编译正则。
     * 没有匹配时返回原 text。replacement 中的 {@code $} 和 {@code \} 按 {@link Matcher#replaceFirst(String)} 的替换语法处理，不是字面量。
     * 替换语法不合法时抛出 {@link IllegalArgumentException}。正则语法错误时抛出 {@link PatternSyntaxException}。
     * 不修改 {@link #findFirst(String, String)}。
     *
     * @param text        原文，允许为 null
     * @param regex       正则，允许为 null
     * @param replacement 替换文本，允许为 null
     * @return 替换后的文本；任一参数为 null 时返回 null
     */
    public static String replaceFirst(String text, String regex, String replacement) {
        if (text == null || regex == null || replacement == null) {
            return null;
        }
        return Pattern.compile(regex).matcher(text).replaceFirst(replacement);
    }

    /**
     * 替换全部匹配。
     * 规则与 {@link #replaceFirst(String, String, String)} 相同：任一参数为 null 时返回 null，不编译正则。
     * 没有匹配时返回原 text。replacement 中的 {@code $} 和 {@code \} 按 {@link Matcher#replaceAll(String)} 的替换语法处理，不是字面量。
     * 替换语法不合法时抛出 {@link IllegalArgumentException}。正则语法错误时抛出 {@link PatternSyntaxException}。
     * 不修改 {@link #replaceFirst(String, String, String)}。
     *
     * @param text        原文，允许为 null
     * @param regex       正则，允许为 null
     * @param replacement 替换文本，允许为 null
     * @return 替换后的文本；任一参数为 null 时返回 null
     */
    public static String replaceAll(String text, String regex, String replacement) {
        if (text == null || regex == null || replacement == null) {
            return null;
        }
        return Pattern.compile(regex).matcher(text).replaceAll(replacement);
    }

    /**
     * 按正则拆分文本，保留尾部空段。语义与 {@code String.split(regex, -1)} 相同。
     * text 或 regex 为 null 时返回 null，不编译正则。这与 {@link #findFirst(String, String)}、
     * {@link #replaceAll(String, String, String)} 对 null 的处理一致。
     * 空正则是合法模式，与 {@link #matches(String, String)} 一样交给 {@link Pattern} 处理。
     * 正则语法错误时抛出 {@link PatternSyntaxException}。
     * {@code String.split(String)} 默认会丢掉尾部空段；本方法使用 limit 为 -1，因此 {@code "a,"} 按逗号拆开会得到 {@code "a"} 和空串。
     * 不修改已有的正则方法。
     *
     * @param text  待拆分文本，允许为 null
     * @param regex 正则，允许为 null
     * @return 拆分结果，包含尾部空段；任一参数为 null 时返回 null
     */
    public static String[] split(String text, String regex) {
        if (text == null || regex == null) {
            return null;
        }
        return Pattern.compile(regex).split(text, -1);
    }

    /**
     * 统计非重叠匹配的次数。
     * text 或 regex 为 null 时返回 0，不编译正则。这与 {@link #matches(String, String)} 把 null 当成不匹配一致。
     * 计数使用 {@link Matcher#find()}：从左到右，下一次搜索从上一处匹配的结尾开始，不统计重叠匹配。
     * 因此 {@code "aaa"} 对 {@code "aa"} 计数为 1，对 {@code "a"} 计数为 3。
     * 零长度匹配也计数。{@link Matcher} 遇到零长度匹配后会向前推进一位，不会死循环。
     * 空正则是合法模式：长度为 n 的文本计数为 n + 1，空串配空正则计数为 1。
     * {@code "aa"} 对 {@code "a*"} 计数为 2，因为贪婪匹配先吃掉两个 a，末尾还有一处空匹配。
     * 正则语法错误时抛出 {@link PatternSyntaxException}。
     * 匹配次数超过 {@link Integer#MAX_VALUE} 时抛出 {@link ArithmeticException}。普通文本的非空匹配不会到这个上限。
     * 不修改 {@link #findFirst(String, String)}、{@link #matches(String, String)} 和 {@link #split(String, String)}。
     *
     * @param text  待查找文本，允许为 null
     * @param regex 正则，允许为 null
     * @return 非重叠匹配次数；任一参数为 null 时返回 0
     */
    public static int countMatches(String text, String regex) {
        if (text == null || regex == null) {
            return 0;
        }
        Matcher matcher = Pattern.compile(regex).matcher(text);
        int count = 0;
        while (matcher.find()) {
            if (count == Integer.MAX_VALUE) {
                throw new ArithmeticException("match count overflow");
            }
            count++;
        }
        return count;
    }

    /**
     * 收集全部非重叠匹配的文本。
     * 匹配方式与 {@link #countMatches(String, String)} 相同，使用 {@link Matcher#find()}。
     * 下一次搜索从上一处匹配的结尾开始，不收集重叠匹配。
     * 零长度匹配也收集。{@link Matcher} 遇到零长度匹配后会把下一次搜索起点向前推进一位，因此不会死循环。
     * 空正则是合法模式：长度为 n 的文本得到 n + 1 个空串，空串配空正则得到一个空串。
     * 返回新数组，元素是每次匹配的 {@link Matcher#group()}，也就是整段匹配文本，不是某个捕获组。
     * text 或 regex 为 null 时返回长度为 0 的新数组，并且不编译正则。没有匹配时同样返回长度为 0 的新数组。
     * 正则语法错误时抛出 {@link PatternSyntaxException}。
     * 不修改 {@link #countMatches(String, String)}、{@link #findFirst(String, String)} 和 {@link #split(String, String)}。
     *
     * @param text  待查找文本，允许为 null
     * @param regex 正则，允许为 null
     * @return 全部非重叠匹配；没有匹配或任一参数为 null 时返回长度为 0 的新数组
     */
    public static String[] findAll(String text, String regex) {
        if (text == null || regex == null) {
            return new String[0];
        }
        Matcher matcher = Pattern.compile(regex).matcher(text);
        List<String> matches = new ArrayList<String>();
        while (matcher.find()) {
            matches.add(matcher.group());
        }
        return matches.toArray(new String[matches.size()]);
    }

    /**
     * 把文本转成匹配其字面内容的正则。
     * literal 为 null 时返回 null，不调用 {@link Pattern#quote(String)}。
     * 其余情况返回 {@link Pattern#quote(String)} 的结果。空串得到 {@code \\Q\\E}。
     * 点、星号和反斜杠都按字面处理。不修改 {@link #matches(String, String)} 和 {@link #findAll(String, String)}。
     *
     * @param literal 字面文本，允许为 null
     * @return 引用后的正则；literal 为 null 时返回 null
     */
    public static String quote(String literal) {
        if (literal == null) {
            return null;
        }
        return Pattern.quote(literal);
    }
}
