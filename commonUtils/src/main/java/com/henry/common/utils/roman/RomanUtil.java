package com.henry.common.utils.roman;

/**
 * 标准罗马数字。范围是 1 到 3999，只用加法和规定的减法组合。
 * 减法组合只有 IV、IX、XL、XC、CD、CM。不接受 IIII、VV、IL、IC、IM 这类非标准写法。
 * 只接受大写 ASCII 字母，不 trim。不加新依赖，不使用 Android API。类不能实例化。
 */
public class RomanUtil {

    private RomanUtil() {
    }

    /**
     * 把 1 到 3999 的整数写成标准大写罗马数字。
     * 按 M、CM、D、CD、C、XC、L、XL、X、IX、V、IV、I 从大到小贪心，因此结果是唯一的标准形式。
     * {@code 4} 是 {@code IV}，不是 {@code IIII}。{@code 1994} 是 {@code MCMXCIV}。
     * 小于 1、大于 3999，以及 {@link Integer#MIN_VALUE}、{@link Integer#MAX_VALUE}，都抛出 {@link IllegalArgumentException}。
     * 对 1 到 3999 的每个整数 n，{@code parse(toRoman(n))} 等于 n。
     *
     * @param value 1 到 3999
     * @return 大写标准罗马数字
     */
    public static String toRoman(int value) {
        if (value < 1 || value > 3999) {
            throw new IllegalArgumentException("roman is out of range");
        }
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder out = new StringBuilder();
        int rest = value;
        for (int i = 0; i < values.length; i++) {
            while (rest >= values[i]) {
                out.append(symbols[i]);
                rest -= values[i];
            }
        }
        return out.toString();
    }

    /**
     * 把标准大写罗马数字解析成整数。
     * 只接受 {@link #toRoman(int)} 会生成的形式：千位最多 3 个 M；百位是 CM、CD、可选的一个 D 再加最多 3 个 C；
     * 十位是 XC、XL、可选的一个 L 再加最多 3 个 X；个位是 IX、IV、可选的一个 V 再加最多 3 个 I。
     * 因此 {@code IIII}、{@code VV}、{@code IL}、{@code IC}、{@code IM}、{@code VX}、{@code LC}、{@code DM} 都非法。
     * 同一组里减法和加法不能混用，例如 {@code DCD}、{@code CDC}、{@code XCX}、{@code IXI} 非法。
     * 不区分大小写的输入也不接受：小写和大小写混合都非法。不 trim。空格、制表符和其他空白都非法。
     * null 或空串抛出 {@link IllegalArgumentException}，消息是 {@code roman is empty}。
     * 其他非法文本抛出 {@link IllegalArgumentException}，消息是 {@code roman is invalid}，不返回部分结果。
     * 成功时结果一定在 1 到 3999，并且 {@code toRoman(parse(text))} 等于 text。
     *
     * @param text 大写标准罗马数字，不能为 null
     * @return 1 到 3999
     */
    public static int parse(String text) {
        if (text == null || text.length() == 0) {
            throw new IllegalArgumentException("roman is empty");
        }
        int index = 0;
        int total = 0;
        int thousands = consume(text, index, 'M', 3);
        total += thousands * 1000;
        index += thousands;
        if (startsWith(text, index, "CM")) {
            total += 900;
            index += 2;
        } else if (startsWith(text, index, "CD")) {
            total += 400;
            index += 2;
        } else {
            int fiveHundreds = consume(text, index, 'D', 1);
            total += fiveHundreds * 500;
            index += fiveHundreds;
            int hundreds = consume(text, index, 'C', 3);
            total += hundreds * 100;
            index += hundreds;
        }
        if (startsWith(text, index, "XC")) {
            total += 90;
            index += 2;
        } else if (startsWith(text, index, "XL")) {
            total += 40;
            index += 2;
        } else {
            int fifties = consume(text, index, 'L', 1);
            total += fifties * 50;
            index += fifties;
            int tens = consume(text, index, 'X', 3);
            total += tens * 10;
            index += tens;
        }
        if (startsWith(text, index, "IX")) {
            total += 9;
            index += 2;
        } else if (startsWith(text, index, "IV")) {
            total += 4;
            index += 2;
        } else {
            int fives = consume(text, index, 'V', 1);
            total += fives * 5;
            index += fives;
            int ones = consume(text, index, 'I', 3);
            total += ones;
            index += ones;
        }
        if (index != text.length() || total < 1) {
            throw new IllegalArgumentException("roman is invalid");
        }
        return total;
    }

    private static int consume(String text, int index, char symbol, int max) {
        int count = 0;
        while (index + count < text.length() && text.charAt(index + count) == symbol) {
            count++;
            if (count > max) {
                throw new IllegalArgumentException("roman is invalid");
            }
        }
        return count;
    }

    private static boolean startsWith(String text, int index, String symbol) {
        return index + symbol.length() <= text.length()
                && text.startsWith(symbol, index);
    }
}
