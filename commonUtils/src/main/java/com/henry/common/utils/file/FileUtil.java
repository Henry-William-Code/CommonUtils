package com.henry.common.utils.file;

import com.henry.common.utils.string.StringUtil;

import java.io.File;

/**
 * 本地文件路径和 {@link File} 的辅助方法。
 * 已发布的 1.0.2 没有这个类。不使用 Android API，可以在普通 JVM 上调用。
 */
public class FileUtil {

    private FileUtil() {
    }

    /**
     * 取路径或文件名的扩展名，不包含小数点。
     * null、空串或只含空白时返回空串。空白规则与 {@link StringUtil#isBlank(String)} 相同，其余文本不 trim。
     * 只看最后一个 {@code /} 或 {@code \} 之后的文件名。目录部分里的小数点不算扩展名。
     * 文件名没有小数点、小数点在末尾，或小数点是文件名第一个字符时，返回空串。
     * 因此 {@code .gitignore} 的扩展名是空串，{@code archive.tar.gz} 的扩展名是 {@code gz}。
     * 不改变扩展名的大小写。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 扩展名；没有扩展名时返回空串
     */
    public static String getExtension(String pathOrName) {
        String name = getName(pathOrName);
        int dot = extensionDot(name);
        if (dot < 0) {
            return "";
        }
        return name.substring(dot + 1);
    }

    /**
     * 取最后一个路径分隔符之后的文件名，并去掉扩展名。
     * null、空串或只含空白时返回空串。没有扩展名时返回文件名本身，包括 {@code .gitignore}、{@code file.} 和 {@code ..}。
     * 扩展名的判定与 {@link #getExtension(String)} 相同。路径以分隔符结尾时，文件名为空串。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 去掉扩展名后的文件名
     */
    public static String getNameWithoutExtension(String pathOrName) {
        String name = getName(pathOrName);
        int dot = extensionDot(name);
        if (dot < 0) {
            return name;
        }
        return name.substring(0, dot);
    }

    /**
     * 判断路径或文件名是否有扩展名。
     * 判定与 {@link #getExtension(String)} 相同：扩展名非空时返回 true。
     * null、空白、{@code .gitignore}、{@code file.} 和没有小数点的名字返回 false。
     * 不访问磁盘，也不修改大小写。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 有扩展名时返回 true
     */
    public static boolean hasExtension(String pathOrName) {
        return getExtension(pathOrName).length() > 0;
    }

    /**
     * 判断路径或文件名的扩展名是不是指定文本。
     * 扩展名判定与 {@link #getExtension(String)} 和 {@link #hasExtension(String)} 相同。
     * pathOrName 或 extension 为 null，或去掉开头的点之后为空白时返回 false。
     * extension 可以带或不带开头的点，{@code txt} 与 {@code .txt} 相同。比较时忽略 ASCII 大小写。
     * 非空白文本不 trim。不访问磁盘。不修改 {@link #hasExtension(String)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @param extension  期望的扩展名，允许为 null
     * @return 扩展名匹配时返回 true
     */
    public static boolean hasExtension(String pathOrName, String extension) {
        if (pathOrName == null || extension == null) {
            return false;
        }
        String expected = stripLeadingDots(extension);
        if (expected == null || StringUtil.isBlank(expected)) {
            return false;
        }
        return equalsIgnoreAsciiCase(getExtension(pathOrName), expected);
    }

    /**
     * 替换路径或文件名最后一段扩展名。
     * 扩展名判定与 {@link #getExtension(String)} 相同。只改文件名，目录分隔符原样保留。
     * pathOrName 为 null、空串或只含空白时返回空串。其余文本不 trim。
     * newExtension 为 null、空串或只含空白时去掉扩展名；本来就没有扩展名则返回原文本。
     * newExtension 去掉开头的 {@code .} 后为空，也按去掉扩展名处理。非空白文本不 trim。
     * 有扩展名时替换最后一个扩展名点之后的内容。没有扩展名时在末尾用一个点接上。
     * 因此 {@code file.} 的末尾点不算扩展名，接上 {@code md} 得到 {@code file..md}。
     * 不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * 不修改 {@link #getExtension(String)}、{@link #hasExtension(String)} 和 {@link #getNameWithoutExtension(String)}。
     *
     * @param pathOrName   路径或文件名，允许为 null
     * @param newExtension 新扩展名，允许为 null，可以带或不带前导点
     * @return 替换后的路径；空白路径返回空串
     */
    public static String changeExtension(String pathOrName, String newExtension) {
        if (StringUtil.isBlank(pathOrName)) {
            return "";
        }
        String extension = stripLeadingDots(newExtension);
        String name = getName(pathOrName);
        int dot = extensionDot(name);
        int nameStart = pathOrName.length() - name.length();
        if (extension == null) {
            if (dot < 0) {
                return pathOrName;
            }
            return pathOrName.substring(0, nameStart + dot);
        }
        if (dot < 0) {
            return pathOrName + "." + extension;
        }
        return pathOrName.substring(0, nameStart + dot + 1) + extension;
    }

    private static String stripLeadingDots(String extension) {
        if (StringUtil.isBlank(extension)) {
            return null;
        }
        int start = 0;
        while (start < extension.length() && extension.charAt(start) == '.') {
            start++;
        }
        if (start == extension.length()) {
            return null;
        }
        if (start == 0) {
            return extension;
        }
        return extension.substring(start);
    }

    private static boolean equalsIgnoreAsciiCase(String left, String right) {
        if (left.length() != right.length()) {
            return false;
        }
        for (int i = 0; i < left.length(); i++) {
            char first = left.charAt(i);
            char second = right.charAt(i);
            if (first >= 'A' && first <= 'Z') {
                first = (char) (first + ('a' - 'A'));
            }
            if (second >= 'A' && second <= 'Z') {
                second = (char) (second + ('a' - 'A'));
            }
            if (first != second) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断是不是空的普通文件。
     * null、路径不存在，或普通文件长度为 0 时返回 true。
     * 目录返回 false，即使目录里没有子项。已存在但既不是文件也不是目录的路径也返回 false。
     *
     * @param file 允许为 null
     * @return 没有内容的普通文件，或不存在的路径，返回 true
     */
    public static boolean isEmpty(File file) {
        return file == null || !file.exists() || (file.isFile() && file.length() == 0L);
    }

    /**
     * 返回普通文件的字节长度。
     * null、不存在的路径、目录，以及其他非普通文件都返回 0。不递归统计目录里的文件。
     *
     * @param file 允许为 null
     * @return 普通文件的长度；其余情况返回 0
     */
    public static long size(File file) {
        if (file == null || !file.isFile()) {
            return 0L;
        }
        return file.length();
    }

    /**
     * 判断路径是不是已存在的目录。
     * file 为 null、路径不存在，或存在但不是目录时返回 false。
     * 普通文件返回 false。这和 {@link #isEmpty(File)} 不同：空目录在这里返回 true，在 isEmpty 中返回 false。
     *
     * @param file 允许为 null
     * @return 已存在的目录返回 true
     */
    public static boolean isDirectory(File file) {
        return file != null && file.isDirectory();
    }

    /**
     * 判断路径是不是已存在的普通文件。
     * file 为 null、路径不存在，或存在但不是普通文件时返回 false。
     * 目录返回 false。这和 {@link #isDirectory(File)} 互补，也和 {@link #isEmpty(File)} 不同：
     * 不存在的路径在这里返回 false，在 isEmpty 中返回 true。
     *
     * @param file 允许为 null
     * @return 已存在的普通文件返回 true
     */
    public static boolean isFile(File file) {
        return file != null && file.isFile();
    }

    /**
     * 判断路径是否存在。
     * file 为 null 或不存在时返回 false。普通文件和目录存在时都返回 true。
     * 不读取文件内容，也不区分文件和目录。
     *
     * @param file 允许为 null
     * @return 路径存在时返回 true
     */
    public static boolean exists(File file) {
        return file != null && file.exists();
    }

    /**
     * 判断路径文本是不是以分隔符开头。
     * pathOrName 为 null、空串或只含空白时返回 false。空白规则与 {@link #getExtension(String)} 相同。
     * 不 trim。第一个字符是 {@code /} 或 {@code \} 时返回 true。
     * 不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * 不修改 {@link #exists(File)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 以路径分隔符开头时返回 true
     */
    public static boolean isAbsolute(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return false;
        }
        char first = pathOrName.charAt(0);
        return first == '/' || first == '\\';
    }

    /**
     * 删除一个文件或空目录。
     * null 或不存在时返回 false。只调用 {@link File#delete()}，不递归删除目录内容。
     * 非空目录会删除失败并返回 false，目录仍然保留。
     * {@link SecurityException} 时返回 false，不向外抛出。
     *
     * @param file 允许为 null
     * @return 删除成功时返回 true
     */
    public static boolean deleteQuietly(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        try {
            return file.delete();
        } catch (SecurityException ex) {
            return false;
        }
    }

    /**
     * 取最后一个 {@code /} 或 {@code \} 之后的文件名，保留扩展名。
     * null、空串或只含空白时返回空串。空白规则与 {@link #getExtension(String)} 相同，其余文本不 trim。
     * 路径以分隔符结尾时返回空串。没有分隔符时返回原文本。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 文件名；没有文件名时返回空串
     */
    public static String getName(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return "";
        }
        int separator = Math.max(pathOrName.lastIndexOf('/'), pathOrName.lastIndexOf('\\'));
        if (separator < 0) {
            return pathOrName;
        }
        if (separator == pathOrName.length() - 1) {
            return "";
        }
        return pathOrName.substring(separator + 1);
    }

    /**
     * 取父路径，不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * null、空串或只含空白时返回空串。空白规则与 {@link #getExtension(String)} 相同，其余文本不 trim。
     * 按最后一个 {@code /} 或 {@code \} 分割。没有分隔符时返回空串。
     * 路径以分隔符结尾时，先把这一层目录去掉，再取上一层：{@code foo/bar/} 得到 {@code foo}。
     * 只有根分隔符 {@code /} 或 {@code \} 时返回空串。{@code /path/to/file.txt} 得到 {@code /path/to}。
     * 不修改 {@link #getName(String)}、{@link #getExtension(String)} 和 {@link #getNameWithoutExtension(String)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 父路径；没有父路径时返回空串
     */
    public static String getParent(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return "";
        }
        int end = pathOrName.length();
        char last = pathOrName.charAt(end - 1);
        if (last == '/' || last == '\\') {
            end--;
            if (end == 0) {
                return "";
            }
        }
        int separator = -1;
        for (int i = 0; i < end; i++) {
            char current = pathOrName.charAt(i);
            if (current == '/' || current == '\\') {
                separator = i;
            }
        }
        if (separator < 0) {
            return "";
        }
        return pathOrName.substring(0, separator);
    }

    /**
     * 用一个 {@code /} 连接父路径和子路径。不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * null 或只含空白的一侧按空串处理，空白规则与 {@link #getExtension(String)} 相同。
     * 去掉父路径末尾和子路径开头的 {@code /}、{@code \} 后再连接。
     * 两侧都空时返回空串。只有一侧有内容时返回那一侧。
     * 只由分隔符组成的路径去掉分隔符后为空，因此 {@code join("/", "bar")} 得到 {@code bar}，不保留根斜杠。
     * 不修改 {@link #getParent(String)} 和 {@link #getName(String)}。
     *
     * @param parent 父路径，允许为 null
     * @param child  子路径，允许为 null
     * @return 连接后的路径
     */
    public static String join(String parent, String child) {
        String left = stripSeparators(parent, false);
        String right = stripSeparators(child, true);
        if (left.length() == 0) {
            return right;
        }
        if (right.length() == 0) {
            return left;
        }
        return left + "/" + right;
    }

    /**
     * 去掉路径末尾连续的 {@code /} 和 {@code \}。不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * null、空串或只含空白时返回空串。空白规则与 {@link #getExtension(String)} 相同，其余文本不 trim。
     * 开头的分隔符保留，因此 {@code /foo/} 得到 {@code /foo}。
     * 整个文本都是分隔符时保留第一个字符：{@code /} 和 {@code ///} 得到 {@code /}，{@code \\} 得到 {@code \}。
     * 末尾不是分隔符时返回原字符串，包括末尾空格。中间的分隔符不改，{@code /} 和 {@code \} 可以混用。
     * 不修改 {@link #getParent(String)}、{@link #join(String, String)} 和 {@link #isAbsolute(String)}。
     * {@code join("/", "bar")} 仍然得到 {@code bar}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 去掉末尾分隔符后的路径；空白文本返回空串
     */
    public static String stripTrailingSeparators(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return "";
        }
        int end = pathOrName.length();
        while (end > 0 && isSeparator(pathOrName.charAt(end - 1))) {
            end--;
        }
        if (end == 0) {
            return pathOrName.substring(0, 1);
        }
        if (end == pathOrName.length()) {
            return pathOrName;
        }
        return pathOrName.substring(0, end);
    }

    /**
     * 把路径里的 {@code \} 换成 {@code /}。
     * null、空串或只含空白时返回空串。空白规则与 {@link #getExtension(String)} 相同，其余文本不 trim。
     * 没有反斜杠时返回原字符串。开头、中间和末尾的反斜杠都替换，不合并连续分隔符，也不解析 {@code .} 和 {@code ..}。
     * 不访问磁盘。不修改 {@link #stripTrailingSeparators(String)} 和 {@link #isAbsolute(String)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 只用 {@code /} 的路径；空白文本返回空串
     */
    public static String toSlash(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return "";
        }
        if (pathOrName.indexOf('\\') < 0) {
            return pathOrName;
        }
        return pathOrName.replace('\\', '/');
    }

    /**
     * 判断路径最后一个字符是不是 {@code /} 或 {@code \}。
     * null、空串或只含空白时返回 false。空白规则与 {@link #getExtension(String)} 相同，其余文本不 trim。
     * {@code a/}、{@code a\} 和 {@code /} 返回 true。末尾空格返回 false。
     * 不访问磁盘，也不解析 {@code .} 和 {@code ..}。
     * 不修改 {@link #stripTrailingSeparators(String)} 和 {@link #toSlash(String)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 以分隔符结尾时返回 true
     */
    public static boolean hasTrailingSeparator(String pathOrName) {
        if (StringUtil.isBlank(pathOrName)) {
            return false;
        }
        char last = pathOrName.charAt(pathOrName.length() - 1);
        return last == '/' || last == '\\';
    }

    /**
     * 判断最后一段文件名是不是隐藏名。
     * 文件名以 {@code .} 开头，并且不是 {@code .} 或 {@code ..} 时返回 true。
     * 只看 {@link #getName(String)} 的结果。{@code dir/.gitignore} 为 true，{@code .}、{@code ..}、{@code a.} 和空白为 false。
     * 不访问磁盘，也不把目录当隐藏项。不修改 {@link #getName(String)}。
     *
     * @param pathOrName 路径或文件名，允许为 null
     * @return 隐藏文件名时返回 true
     */
    public static boolean isHiddenName(String pathOrName) {
        String name = getName(pathOrName);
        if (name.length() < 2 || "..".equals(name)) {
            return false;
        }
        return name.charAt(0) == '.';
    }

    private static String stripSeparators(String path, boolean leading) {
        if (StringUtil.isBlank(path)) {
            return "";
        }
        int start = 0;
        int end = path.length();
        if (leading) {
            while (start < end && isSeparator(path.charAt(start))) {
                start++;
            }
        } else {
            while (end > start && isSeparator(path.charAt(end - 1))) {
                end--;
            }
        }
        return path.substring(start, end);
    }

    private static boolean isSeparator(char current) {
        return current == '/' || current == '\\';
    }

    /**
     * @return 扩展名小数点的下标；没有可去掉的扩展名时返回 -1
     */
    private static int extensionDot(String name) {
        if (name.length() == 0) {
            return -1;
        }
        int dot = name.lastIndexOf('.');
        if (dot <= 0 || dot == name.length() - 1) {
            return -1;
        }
        return dot;
    }
}
