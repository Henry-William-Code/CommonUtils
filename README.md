# CommonUtils

Android 里可直接静态调用的 Java 工具库。源码语言是 Java 8，库模块 `minSdkVersion` 为 23。

工具按类组织。当前已发布版本仍是 `1.0.14`。main 上另有一批尚未发布的 API，不能通过 JitPack `CommonUtils:1.0.14` 调用：新类 `GrayCodeUtil`（包 `com.henry.common.utils.gray`）、`Base64UrlUtil`（包 `com.henry.common.utils.base64url`）、`ZigZagUtil`（包 `com.henry.common.utils.zigzag`）、`HttpStatusUtil`（包 `com.henry.common.utils.http`）、`Crc16Util`（包 `com.henry.common.utils.checksum`）、`PointUtil`（包 `com.henry.common.utils.point`）、`Fletcher16Util`（包 `com.henry.common.utils.checksum`）、`NibbleUtil`（包 `com.henry.common.utils.nibble`），以及 `StatsUtil.mean`、`CivilDateUtil.isLeapYear`、`PortUtil.isRegistered`、`PageUtil.itemCount`、`FractionUtil.divide`、`AlignUtil.isAligned`、`EndianUtil.getUnsignedShort`、`ObjectUtil.firstNonNullIndex`、`TimeUtil.monthOfUtcYear`、`BitUtil.hammingDistance`、`ColorUtil.isTransparent`、`BytesUtil.commonPrefixLength`、`MathematicsUtil.isCube`、`CollectionUtil.containsAny`、`IntervalUtil.gapLength`、`RectUtil.area`、`ArrayUtil.copy`、`StatsUtil.span`、`CivilDateUtil.dayOfYear`、`PortUtil.isDynamic`、`EndianUtil.putUnsignedShort`、`FractionUtil.negate`、`VarintUtil.encodedUnsignedLength`、`ObjectUtil.lastNonNullIndex`、`HttpStatusUtil.isRedirect`、`AlignUtil.padding`、`PageUtil.lastPage`、`TimeUtil.isUtcWeekday`、`BytesUtil.commonSuffixLength`、`RectUtil.perimeter`、`EndianUtil.getUnsignedInt`、`BitUtil.signBit`。`1.0.14` 增加 `GridUtil`、`NewlineUtil`、`DisplayWidthUtil`、`StatsUtil`、`TimeOfDayUtil`、`EditDistanceUtil`、`Adler32Util`、`CivilDateUtil`、`VarintUtil` 和 `PortUtil`，并给已有类追加了方法。`1.0.13` 增加 `AlignUtil`、`BomUtil`、`PageUtil`、`AspectUtil`、`ZoneOffsetUtil`、`RectUtil`、`FractionUtil`、`EndianUtil`、`AngleUtil` 和 `TemperatureUtil`，并给已有类追加了方法。`1.0.12` 增加 `PercentUtil`、`IntervalUtil`、`MoneyUtil`、`BitUtil`、`UlidUtil`、`E164Util`、`Ipv6Util`、`Base58Util`、`RomanUtil`、`GtinUtil`、`CidrUtil`、`DurationUtil`、`BicUtil`、`GeoUtil`、`IbanUtil` 和 `MediaTypeUtil`，并给已有类追加了方法。`1.0.11` 增加 `IsbnUtil`、`HttpDateUtil`、`EmailUtil` 和 `IdnUtil`，并给已有类追加了方法。`1.0.10` 增加 `LuhnUtil`、`Base32Util`、`ColorUtil` 和 `WildcardUtil`，并给已有类追加了方法。`1.0.9` 增加 `XmlEscapeUtil`、`QueryStringUtil`、`CsvUtil` 和 `ByteSizeUtil`，并给已有类追加了方法。`1.0.8` 增加 `IpUtil`、`JsonEscapeUtil`、`MacUtil` 和 `NamingUtil`，并给已有类追加了方法。`1.0.7` 增加 `UuidUtil`、`VersionUtil`、`BytesUtil` 和 `HtmlEscapeUtil`，并给已有类追加了方法。`1.0.6` 增加 `GzipUtil`、`UrlCodecUtil`、`RegexUtil` 和 `Crc32Util`，并给已有类追加了方法。`1.0.5` 增加 `HexUtil` 和 `ArrayUtil`。`1.0.4` 再增加 `IoUtil` 和 `ObjectUtil`。`1.0.3` 增加了 `CollectionUtil`、`ConvertUtil`、`Sha256Util` 和 `FileUtil`。`1.0.2` 有 8 个工具类，放在 6 个包里，并不是 8 个包。`calculate` 包同时包含 `DecimalUtil` 和 `MathematicsUtil`。

## 版本说明

| 范围 | 怎么用 | 包含什么 |
| --- | --- | --- |
| main 上尚未发布 | 不能通过 JitPack `CommonUtils:1.0.14` 调用 | `GrayCodeUtil`、`Base64UrlUtil`、`ZigZagUtil`、`HttpStatusUtil`、`Crc16Util`、`PointUtil`、`Fletcher16Util`、`NibbleUtil`，以及「main 上尚未发布」一节的已有类新方法 |
| 已发布 `1.0.14` | JitPack `CommonUtils:1.0.14` | 包含 `1.0.13` 的全部方法，以及「1.0.14 新增」一节 |
| 已发布 `1.0.13` | JitPack `CommonUtils:1.0.13` | 包含 `1.0.12` 的全部方法，以及「1.0.13 新增」一节 |
| 已发布 `1.0.12` | JitPack `CommonUtils:1.0.12` | 包含 `1.0.11` 的全部方法，以及「1.0.12 新增」一节 |
| 已发布 `1.0.11` | JitPack `CommonUtils:1.0.11` | 包含 `1.0.10` 的全部方法，以及「1.0.11 新增」一节 |
| 已发布 `1.0.10` | JitPack `CommonUtils:1.0.10` | 包含 `1.0.9` 的全部方法，以及「1.0.10 新增」一节 |
| 已发布 `1.0.9` | JitPack `CommonUtils:1.0.9` | 包含 `1.0.8` 的全部方法，以及「1.0.9 新增」一节 |
| 已发布 `1.0.8` | JitPack `CommonUtils:1.0.8` | 包含 `1.0.7` 的全部方法，以及「1.0.8 新增」一节 |
| 已发布 `1.0.7` | JitPack `CommonUtils:1.0.7` | 包含 `1.0.6` 的全部方法，以及「1.0.7 新增」一节 |
| 已发布 `1.0.6` | JitPack `CommonUtils:1.0.6` | 包含 `1.0.5` 的全部方法，以及「1.0.6 新增」一节 |
| 已发布 `1.0.5` | JitPack `CommonUtils:1.0.5` | 包含 `1.0.4` 的全部方法，以及「1.0.5 新增」一节 |
| 已发布 `1.0.4` | JitPack `CommonUtils:1.0.4` | 包含 `1.0.3` 的全部方法，以及「1.0.4 新增」一节 |
| 已发布 `1.0.3` | JitPack `CommonUtils:1.0.3` | 包含 `1.0.2` 的全部方法，以及「1.0.3 新增」一节 |
| 已发布 `1.0.2` | JitPack `CommonUtils:1.0.2` | 只包含「已发布 1.0.2 的工具类」一节里的方法 |

`1.0.1` 的类还在 `com.henry.common.utils` 根包下。`1.0.2` 起改为下面的子包。`1.0.1` 与 `1.0.2` 的类名位置不同，不能混用。`1.0.3` 至 `1.0.14` 沿用该包结构，没有修改此前已发布方法的签名和返回值。main 上尚未发布的 API 同样没有修改这些签名和返回值，也不能通过 `1.0.1` 至 `1.0.14` 的任何一个 tag 调用。

## 依赖 1.0.14

在工程的 `build.gradle` 中加入：

```gradle
allprojects {
    repositories {
        maven { url 'https://jitpack.io' }
    }
}
```

在使用该库的模块里加入：

```gradle
dependencies {
    implementation 'com.github.Henry-William-Code:CommonUtils:1.0.14'
}
```

`1.0.14` 包含到「1.0.14 新增」为止的全部已发布方法。仍使用 `1.0.13` 的工程不能调用「1.0.14 新增」。

上面的坐标保持 `implementation 'com.github.Henry-William-Code:CommonUtils:1.0.14'`。`1.0.14` 不包含下面「main 上尚未发布」里的 `GrayCodeUtil`、`Base64UrlUtil`、`ZigZagUtil`、`HttpStatusUtil`、`Crc16Util`、`PointUtil`、`Fletcher16Util`、`NibbleUtil` 和该节的已有类新方法。

## main 上尚未发布

这一节的类和方法已经在 main 源码里，但还没有打 tag，也还没有 GitHub Release。不能通过 JitPack `CommonUtils:1.0.14` 调用。`1.0.14` 已发布方法的签名和返回值没有改。

这一节的目录。周二、周三、周四、周五的未发布批次分开列出：

2026-12-29 周二：

- 新类 `GrayCodeUtil`：`toGray`、`fromGray`
- 新类 `Base64UrlUtil`：`encode`、`decode`
- `StatsUtil.mean`
- `CivilDateUtil.isLeapYear`
- `PortUtil.isRegistered`
- `PageUtil.itemCount`
- `FractionUtil.divide`
- `AlignUtil.isAligned`
- `EndianUtil.getUnsignedShort`
- `ObjectUtil.firstNonNullIndex`

2026-12-30 周三：

- 新类 `ZigZagUtil`：`encode`、`decode`
- 新类 `HttpStatusUtil`：`isValid`、`isSuccess`
- `TimeUtil.monthOfUtcYear`
- `BitUtil.hammingDistance`
- `ColorUtil.isTransparent`
- `BytesUtil.commonPrefixLength`
- `MathematicsUtil.isCube`
- `CollectionUtil.containsAny`
- `IntervalUtil.gapLength`
- `RectUtil.area`

2026-12-31 周四：

- 新类 `Crc16Util`：`checksum`、`checksumUtf8`
- 新类 `PointUtil`：`manhattan`、`chebyshev`
- `ArrayUtil.copy`
- `StatsUtil.span`
- `CivilDateUtil.dayOfYear`
- `PortUtil.isDynamic`
- `EndianUtil.putUnsignedShort`
- `FractionUtil.negate`
- `VarintUtil.encodedUnsignedLength`
- `ObjectUtil.lastNonNullIndex`

2027-01-01 周五：

- 新类 `Fletcher16Util`：`checksum`、`checksumUtf8`
- 新类 `NibbleUtil`：`high`、`low`
- `HttpStatusUtil.isRedirect`
- `AlignUtil.padding`
- `PageUtil.lastPage`
- `TimeUtil.isUtcWeekday`
- `BytesUtil.commonSuffixLength`
- `RectUtil.perimeter`
- `EndianUtil.getUnsignedInt`
- `BitUtil.signBit`

### 2026-12-29 周二

### 新类 GrayCodeUtil

包名 `com.henry.common.utils.gray`。二进制反射格雷码。相邻值只有一位不同。类不能实例化。`1.0.14` 没有这个类。

#### `long toGray(long value)`

把普通二进制转成格雷码。`toGray(2)` 是 3，`toGray(3)` 是 2。不抛异常。

```java
GrayCodeUtil.toGray(0L); // 0
GrayCodeUtil.toGray(2L); // 3
GrayCodeUtil.toGray(3L); // 2
```

#### `long fromGray(long gray)`

把格雷码转回普通二进制。`fromGray(toGray(value))` 等于 value。不抛异常。不改变 `toGray`。

```java
GrayCodeUtil.fromGray(3L); // 2
GrayCodeUtil.fromGray(2L); // 3
GrayCodeUtil.fromGray(GrayCodeUtil.toGray(-1L)); // -1
```

### 新类 Base64UrlUtil

包名 `com.henry.common.utils.base64url`。RFC 4648 的 URL 安全 Base64。字母表是 `A-Z a-z 0-9 - _`，编码带 `=` 填充。与 `Base64Util` 的标准字母表不同。类不能实例化。`1.0.14` 没有这个类。

#### `String encode(byte[] data)`

把字节编成 URL 安全 Base64。null 或空数组返回空串。`Man` 得到 `TWFu`。`{(byte) 0xfb, (byte) 0xff}` 得到 `-_8=`。不修改 data。

```java
Base64UrlUtil.encode("Man".getBytes(java.nio.charset.StandardCharsets.US_ASCII)); // "TWFu"
Base64UrlUtil.encode(new byte[] {(byte) 0xfb, (byte) 0xff}); // "-_8="
Base64UrlUtil.encode(null); // ""
```

#### `byte[] decode(String text)`

解码 URL 安全 Base64。接受带填充或不带填充的文本。空串返回空数组。null、标准字母表的 `+` 或 `/`、长度不合法时抛出 `IllegalArgumentException`。不改变 `encode`。

```java
Base64UrlUtil.decode("TWFu"); // Man
Base64UrlUtil.decode("TQ");   // M
Base64UrlUtil.decode("+/8="); // IllegalArgumentException
```

### 已有类新增

#### `int StatsUtil.mean(int[] data)`

返回算术平均数，按向负无穷取整。`mean(new int[] {1, 2})` 是 1。`mean(new int[] {-3, -2})` 是 -3。null 或空数组抛出 `IllegalArgumentException`。不修改 data。不改变 `median`。

```java
StatsUtil.mean(new int[] {1, 2, 3}); // 2
StatsUtil.mean(new int[] {1, 2});    // 1
StatsUtil.mean(new int[] {-3, -2});  // -3
```

#### `boolean CivilDateUtil.isLeapYear(int year)`

判断 year 是不是闰年。`isLeapYear(2024)` 和 `isLeapYear(2000)` 为 true。`isLeapYear(1900)` 为 false。年可以是 0 或负数。不抛异常。不改变 `daysInMonth`。

```java
CivilDateUtil.isLeapYear(2024); // true
CivilDateUtil.isLeapYear(1900); // false
CivilDateUtil.isLeapYear(0);    // true
```

#### `boolean PortUtil.isRegistered(int port)`

port 是 1024 到 49151 的注册端口时返回 true。非法端口返回 false，不抛异常。不改变 `isWellKnown`。

```java
PortUtil.isRegistered(1024);  // true
PortUtil.isRegistered(49151); // true
PortUtil.isRegistered(80);    // false
```

#### `int PageUtil.itemCount(int total, int page, int pageSize)`

返回这一页实际有多少条。`itemCount(25, 2, 10)` 是 5。页号超出最后一页时返回 0。total 或 page 小于 0，或 pageSize 小于等于 0 时抛出 `IllegalArgumentException`。不改变 `pageCount`。

```java
PageUtil.itemCount(25, 0, 10); // 10
PageUtil.itemCount(25, 2, 10); // 5
PageUtil.itemCount(25, 3, 10); // 0
```

#### `long[] FractionUtil.divide(long leftNumerator, long leftDenominator, long rightNumerator, long rightDenominator)`

返回两个分数的商，并约成最简形式，分母为正。`divide(1, 2, 1, 3)` 是 `{3, 2}`。任一分母为 0，或右分子为 0，或约分后超出 long 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `multiply`。

```java
FractionUtil.divide(1L, 2L, 1L, 3L); // {3, 2}
FractionUtil.divide(1L, 2L, 1L, 2L); // {1, 1}
FractionUtil.divide(1L, 2L, 0L, 3L); // IllegalArgumentException
```

#### `boolean AlignUtil.isAligned(long value, long alignment)`

value 是 alignment 的整数倍时返回 true。`isAligned(8, 8)` 为 true，`isAligned(9, 8)` 为 false。alignment 不是正的 2 的幂时抛出 `IllegalArgumentException`。不改变 `alignDown`。

```java
AlignUtil.isAligned(8L, 8L); // true
AlignUtil.isAligned(9L, 8L); // false
AlignUtil.isAligned(8L, 3L); // IllegalArgumentException
```

#### `int EndianUtil.getUnsignedShort(byte[] data, int offset)`

按大端读取 2 个字节，返回 0 到 65535。`{(byte) 0xff, (byte) 0xff}` 得到 65535。null 或剩余不足 2 字节时抛出 `IllegalArgumentException`。不改变 `getShort`。

```java
EndianUtil.getUnsignedShort(new byte[] {0, 1}, 0); // 1
EndianUtil.getUnsignedShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0); // 65535
```

#### `int ObjectUtil.firstNonNullIndex(Object... values)`

返回第一个不是 null 的参数下标。数组本身为 null、没有参数，或全部是 null 时返回 -1。`firstNonNullIndex(null, "a")` 是 1。不改变 `firstNullIndex`。

```java
ObjectUtil.firstNonNullIndex(null, "a", "b"); // 1
ObjectUtil.firstNonNullIndex((Object) null);  // -1
ObjectUtil.firstNonNullIndex();               // -1
```

### 2026-12-30 周三

### 新类 ZigZagUtil

包名 `com.henry.common.utils.zigzag`。ZigZag 编码。把有符号 long 映射成适合变长整数的形态。类不能实例化。`1.0.14` 没有这个类。

#### `long encode(long value)`

把有符号值编成 ZigZag。`encode(0)` 是 0，`encode(-1)` 是 1，`encode(1)` 是 2。`encode(Long.MIN_VALUE)` 是 -1。不抛异常。

```java
ZigZagUtil.encode(0L);  // 0
ZigZagUtil.encode(-1L); // 1
ZigZagUtil.encode(1L);  // 2
```

#### `long decode(long encoded)`

把 ZigZag 编码还原成有符号值。`decode(encode(value))` 等于 value。不抛异常。不改变 `encode`。

```java
ZigZagUtil.decode(1L); // -1
ZigZagUtil.decode(2L); // 1
ZigZagUtil.decode(ZigZagUtil.encode(Long.MIN_VALUE)); // Long.MIN_VALUE
```

### 新类 HttpStatusUtil

包名 `com.henry.common.utils.http`。判断 HTTP 状态码。合法范围是 100 到 599。类不能实例化。`1.0.14` 没有这个类。

#### `boolean isValid(int code)`

code 落在 100 到 599 时返回 true。端点都合法。超出范围返回 false，不抛异常。

```java
HttpStatusUtil.isValid(100); // true
HttpStatusUtil.isValid(599); // true
HttpStatusUtil.isValid(99);  // false
```

#### `boolean isSuccess(int code)`

code 是 200 到 299 时返回 true。其他值返回 false，不抛异常。不改变 `isValid`。

```java
HttpStatusUtil.isSuccess(200); // true
HttpStatusUtil.isSuccess(204); // true
HttpStatusUtil.isSuccess(404); // false
```

### 已有类新增

#### `int TimeUtil.monthOfUtcYear(long millis)`

返回 millis 所在 UTC 月，范围是 1 到 12。日界是 floor。`0` 返回 1，`-1` 返回 12。不抛出 `ArithmeticException`。不改变 `dayOfUtcMonth`。

```java
TimeUtil.monthOfUtcYear(0L);  // 1
TimeUtil.monthOfUtcYear(-1L); // 12
```

#### `int BitUtil.hammingDistance(long left, long right)`

返回两个 long 有多少位不同，范围是 0 到 64。`hammingDistance(-1, 0)` 是 64。不抛异常。不改变 `bitCount`。这和 `BytesUtil.hamming` 不是同一个方法。

```java
BitUtil.hammingDistance(1L, 0L);  // 1
BitUtil.hammingDistance(-1L, 0L); // 64
```

#### `boolean ColorUtil.isTransparent(int color)`

alpha 等于 0 时返回 true。`isTransparent(0x00ABCDEF)` 为 true，`isTransparent(0x80ABCDEF)` 为 false。不抛异常。不改变 `isOpaque`。

```java
ColorUtil.isTransparent(0x00ABCDEF); // true
ColorUtil.isTransparent(0x80ABCDEF); // false
```

#### `int BytesUtil.commonPrefixLength(byte[] left, byte[] right)`

返回从开头起相同的字节数。任一边为空时返回 0。null 抛出 `IllegalArgumentException`。不改变 `mismatch`。

```java
BytesUtil.commonPrefixLength(new byte[] {1, 2, 3}, new byte[] {1, 2, 9}); // 2
BytesUtil.commonPrefixLength(new byte[] {1}, new byte[] {2});            // 0
```

#### `boolean MathematicsUtil.isCube(long value)`

完全立方数返回 true。`isCube(8)` 和 `isCube(-8)` 为 true。`isCube(9)` 为 false。`Long.MIN_VALUE` 为 true。不抛异常。不改变 `isSquare`。

```java
MathematicsUtil.isCube(8L);  // true
MathematicsUtil.isCube(-8L); // true
MathematicsUtil.isCube(9L);  // false
```

#### `boolean CollectionUtil.containsAny(Collection<?> data, Collection<?> candidates)`

data 包含 candidates 里至少一个元素时返回 true。任一边为 null 或空时返回 false。不改变 `containsAll`。

```java
CollectionUtil.containsAny(Arrays.asList("a", "b"), Arrays.asList("c", "b")); // true
CollectionUtil.containsAny(Arrays.asList("a"), Arrays.asList("b"));          // false
```

#### `long IntervalUtil.gapLength(long leftStart, long leftEnd, long rightStart, long rightEnd)`

返回两个半开区间之间的空隙长度。重叠或端点相接时返回 0。`gapLength(0, 2, 5, 7)` 是 3。上界小于下界时抛出 `IllegalArgumentException`。空隙超出 long 时抛出 `ArithmeticException`。不改变 `unionLength`。

```java
IntervalUtil.gapLength(0L, 2L, 5L, 7L); // 3
IntervalUtil.gapLength(0L, 2L, 2L, 4L); // 0
IntervalUtil.gapLength(2L, 1L, 0L, 2L); // IllegalArgumentException
```

#### `long RectUtil.area(long left, long top, long right, long bottom)`

返回宽乘高。宽或高为 0 时返回 0。任一边反向时抛出 `IllegalArgumentException`。乘积超出 long 时抛出 `ArithmeticException`。不改变 `width`。

```java
RectUtil.area(0L, 0L, 2L, 3L);                 // 6
RectUtil.area(0L, 0L, 0L, 3L);                 // 0
RectUtil.area(0L, 0L, Long.MAX_VALUE, 2L);     // ArithmeticException
```

### 2026-12-31 周四

### 新类 Crc16Util

包名 `com.henry.common.utils.checksum`。CRC-16/CCITT-FALSE。多项式 `0x1021`，初始值 `0xFFFF`，不反射，结果不异或。与同包的 `Crc32Util`、`Adler32Util` 不是同一个算法。类不能实例化。`1.0.14` 没有这个类。

#### `int checksum(byte[] data)`

计算 CRC-16/CCITT-FALSE。null 或空数组返回 `0xFFFF`。结果范围是 0 到 65535。ASCII `123456789` 的结果是 `0x29B1`。不修改 data。

```java
Crc16Util.checksum(null);        // 0xFFFF
Crc16Util.checksum(new byte[0]); // 0xFFFF
Crc16Util.checksum("123456789".getBytes(java.nio.charset.StandardCharsets.US_ASCII)); // 0x29B1
```

#### `int checksumUtf8(String text)`

按 UTF-8 计算文本的 CRC-16。null 或空串返回 `0xFFFF`。不改变 `checksum`。

```java
Crc16Util.checksumUtf8(null);        // 0xFFFF
Crc16Util.checksumUtf8("123456789"); // 0x29B1
```

### 新类 PointUtil

包名 `com.henry.common.utils.point`。平面整数点的距离。与 `GeoUtil` 的经纬度距离不同。类不能实例化。`1.0.14` 没有这个类。

#### `long manhattan(long x1, long y1, long x2, long y2)`

返回 `|x1-x2| + |y1-y2|`。`manhattan(0, 0, 3, 4)` 是 7。同一点返回 0。结果超出 long 时抛出 `ArithmeticException`。

```java
PointUtil.manhattan(0L, 0L, 3L, 4L); // 7
PointUtil.manhattan(1L, 2L, 1L, 2L); // 0
PointUtil.manhattan(Long.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE, Long.MAX_VALUE); // ArithmeticException
```

#### `long chebyshev(long x1, long y1, long x2, long y2)`

返回横纵坐标差的绝对值中较大的那个。`chebyshev(0, 0, 3, 4)` 是 4。结果超出 long 时抛出 `ArithmeticException`。不改变 `manhattan`。

```java
PointUtil.chebyshev(0L, 0L, 3L, 4L); // 4
PointUtil.chebyshev(5L, 5L, 5L, 5L); // 0
PointUtil.chebyshev(Long.MIN_VALUE, 0L, Long.MAX_VALUE, 0L); // ArithmeticException
```

### 已有类新增

#### `int[] ArrayUtil.copy(int[] data)`

返回 data 的副本。null 返回 null。空数组返回新的空数组。修改返回值不影响原数组。不改变 `reverse`。

```java
ArrayUtil.copy(new int[] {1, 2, 3}); // 新数组 {1, 2, 3}
ArrayUtil.copy(null);                // null
```

#### `long StatsUtil.span(int[] data)`

返回最大值减最小值。单元素返回 0。`span(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE})` 是 4294967295。null 或空数组抛出 `IllegalArgumentException`。不修改 data。不改变 `mean`。

```java
StatsUtil.span(new int[] {3, 1, 2}); // 2
StatsUtil.span(new int[] {7});       // 0
StatsUtil.span(new int[0]);          // IllegalArgumentException
```

#### `int CivilDateUtil.dayOfYear(int year, int month, int day)`

返回该日期在当年的第几天，从 1 开始。闰年 2 月 29 日是 60。非法日期抛出 `IllegalArgumentException`。不改变 `isLeapYear`。

```java
CivilDateUtil.dayOfYear(2024, 1, 1);  // 1
CivilDateUtil.dayOfYear(2024, 2, 29); // 60
CivilDateUtil.dayOfYear(2023, 2, 29); // IllegalArgumentException
```

#### `boolean PortUtil.isDynamic(int port)`

port 是 49152 到 65535 的动态端口时返回 true。非法端口返回 false，不抛异常。不改变 `isRegistered`。

```java
PortUtil.isDynamic(49152); // true
PortUtil.isDynamic(65535); // true
PortUtil.isDynamic(49151); // false
```

#### `void EndianUtil.putUnsignedShort(byte[] data, int offset, int value)`

把 0 到 65535 的 value 按大端写入 2 个字节。value 超出范围，或 data 为 null，或 offset 越界时抛出 `IllegalArgumentException`。不改变 `getUnsignedShort`。

```java
byte[] data = new byte[2];
EndianUtil.putUnsignedShort(data, 0, 1);     // 00 01
EndianUtil.putUnsignedShort(data, 0, 65535); // FF FF
EndianUtil.putUnsignedShort(data, 0, 65536); // IllegalArgumentException
```

#### `long[] FractionUtil.negate(long numerator, long denominator)`

返回分数的相反数，并约成最简形式，分母为正。`negate(1, 2)` 是 `{-1, 2}`。分母为 0，或约分后超出 long 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `reduce`。

```java
FractionUtil.negate(1L, 2L);              // {-1, 2}
FractionUtil.negate(0L, -5L);             // {0, 1}
FractionUtil.negate(Long.MIN_VALUE, 1L);  // IllegalArgumentException
```

#### `int VarintUtil.encodedUnsignedLength(long value)`

返回非负 long 编成无符号 LEB128 后的字节数，范围是 1 到 9。`encodedUnsignedLength(127)` 是 1，`encodedUnsignedLength(128)` 是 2。负数抛出 `IllegalArgumentException`。不改变 `encodeUnsigned`。

```java
VarintUtil.encodedUnsignedLength(0L);   // 1
VarintUtil.encodedUnsignedLength(128L); // 2
VarintUtil.encodedUnsignedLength(-1L);  // IllegalArgumentException
```

#### `int ObjectUtil.lastNonNullIndex(Object... values)`

返回最后一个不是 null 的参数下标。数组本身为 null、没有参数，或全部是 null 时返回 -1。`lastNonNullIndex("a", null, "b", null)` 是 2。不改变 `firstNonNullIndex`。

```java
ObjectUtil.lastNonNullIndex("a", null, "b", null); // 2
ObjectUtil.lastNonNullIndex((Object) null);        // -1
ObjectUtil.lastNonNullIndex();                     // -1
```

### 2027-01-01 周五

### 新类 Fletcher16Util

包名 `com.henry.common.utils.checksum`。Fletcher-16。两个累加器都对 255 取模，结果是 `(sum2 << 8) | sum1`。与同包的 `Crc16Util`、`Crc32Util`、`Adler32Util` 不是同一个算法。类不能实例化。`1.0.14` 没有这个类。

#### `int checksum(byte[] data)`

计算 Fletcher-16。null 或空数组返回 0。结果范围是 0 到 65535。ASCII `abcde` 的结果是 `0xC8F0`。不修改 data。

```java
Fletcher16Util.checksum(null);        // 0
Fletcher16Util.checksum(new byte[0]); // 0
Fletcher16Util.checksum("abcde".getBytes(java.nio.charset.StandardCharsets.US_ASCII)); // 0xC8F0
```

#### `int checksumUtf8(String text)`

按 UTF-8 计算文本的 Fletcher-16。null 或空串返回 0。其余规则与 `checksum(byte[])` 相同。不改变 `checksum(byte[])`。

```java
Fletcher16Util.checksumUtf8(null);    // 0
Fletcher16Util.checksumUtf8("abcde"); // 0xC8F0
```

### 新类 NibbleUtil

包名 `com.henry.common.utils.nibble`。读取一个字节里的高低半字节。每个半字节的范围是 0 到 15。类不能实例化。`1.0.14` 没有这个类。

#### `int high(byte value)`

返回高 4 位。`high((byte) 0xAB)` 是 10。`high((byte) 0xFF)` 是 15。不抛异常。

```java
NibbleUtil.high((byte) 0xAB); // 10
NibbleUtil.high((byte) 0xFF); // 15
NibbleUtil.high((byte) 0x0F); // 0
```

#### `int low(byte value)`

返回低 4 位。`low((byte) 0xAB)` 是 11。`low((byte) 0xFF)` 是 15。不抛异常。不改变 `high`。

```java
NibbleUtil.low((byte) 0xAB); // 11
NibbleUtil.low((byte) 0xFF); // 15
NibbleUtil.low((byte) 0x10); // 0
```

### 已有类新增

#### `boolean HttpStatusUtil.isRedirect(int code)`

code 是 300 到 399 时返回 true。其他值返回 false，不抛异常。不改变 `isSuccess`。

```java
HttpStatusUtil.isRedirect(301); // true
HttpStatusUtil.isRedirect(200); // false
HttpStatusUtil.isRedirect(404); // false
```

#### `long AlignUtil.padding(long value, long alignment)`

返回把 value 向上对齐还需要加上的数量。已经对齐时返回 0。`padding(9, 8)` 是 7。alignment 不是正的 2 的幂时抛出 `IllegalArgumentException`。向上对齐溢出时抛出 `ArithmeticException`。不改变 `alignUp`。

```java
AlignUtil.padding(9L, 8L);  // 7
AlignUtil.padding(8L, 8L);  // 0
AlignUtil.padding(-1L, 8L); // 1
```

#### `int PageUtil.lastPage(int total, int pageSize)`

返回最后一页的页号。页号从 0 开始。没有条目时返回 -1。`lastPage(11, 10)` 是 1。total 小于 0，或 pageSize 小于等于 0 时抛出 `IllegalArgumentException`。不改变 `pageCount`。

```java
PageUtil.lastPage(0, 10);  // -1
PageUtil.lastPage(10, 10); // 0
PageUtil.lastPage(11, 10); // 1
```

#### `boolean TimeUtil.isUtcWeekday(long millis)`

millis 所在的 UTC 日是周一到周五时返回 true。`isUtcWeekday(0)` 为 true，因为 1970-01-01 是周四。日界是 floor。不抛出 `ArithmeticException`。不改变 `isUtcWeekend`。

```java
TimeUtil.isUtcWeekday(0L);              // true
TimeUtil.isUtcWeekday(2L * 86400000L);  // false
```

#### `int BytesUtil.commonSuffixLength(byte[] left, byte[] right)`

返回从末尾起相同的字节数。任一边为空时返回 0。null 抛出 `IllegalArgumentException`。不改变 `commonPrefixLength`。

```java
BytesUtil.commonSuffixLength(new byte[] {1, 2, 3}, new byte[] {9, 2, 3}); // 2
BytesUtil.commonSuffixLength(new byte[] {1}, new byte[] {2});            // 0
```

#### `long RectUtil.perimeter(long left, long top, long right, long bottom)`

返回 `2 * (width + height)`。宽和高都为 0 时返回 0。任一边反向时抛出 `IllegalArgumentException`。结果超出 long 时抛出 `ArithmeticException`。不改变 `area`。

```java
RectUtil.perimeter(0L, 0L, 2L, 3L);             // 10
RectUtil.perimeter(0L, 0L, 0L, 0L);             // 0
RectUtil.perimeter(0L, 0L, Long.MAX_VALUE, 1L); // ArithmeticException
```

#### `long EndianUtil.getUnsignedInt(byte[] data, int offset)`

按大端读取 4 个字节，返回 0 到 4294967295。四个 `(byte) 0xff` 得到 4294967295。null 或剩余不足 4 字节时抛出 `IllegalArgumentException`。不改变 `getInt`。

```java
EndianUtil.getUnsignedInt(new byte[] {0, 0, 0, 1}, 0); // 1
EndianUtil.getUnsignedInt(new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff}, 0); // 4294967295
```

#### `boolean BitUtil.signBit(long value)`

最高位是 1 时返回 true。`signBit(0)` 为 false，`signBit(-1)` 为 true。不抛异常。不改变 `highestSetBit`。

```java
BitUtil.signBit(0L);              // false
BitUtil.signBit(-1L);             // true
BitUtil.signBit(Long.MIN_VALUE);  // true
```

## 1.0.14 新增

下面的类和方法从 `1.0.14` 起可以通过 JitPack 使用。`1.0.13` 没有它们，不能通过 `CommonUtils:1.0.13` 调用。`1.0.13` 已有方法的签名和返回值没有改。这一节收录 2026-12-22 至 2026-12-28 加到 main 上的全部 API。

这一节的目录：

- 新类 `GridUtil`：`column`、`row`
- 新类 `NewlineUtil`：`toLf`、`toCrlf`
- `TimeUtil.millisOfUtcSecond`
- `BitUtil.bitCount`
- `ColorUtil.withRed`
- `BytesUtil.count`
- `MathematicsUtil.divides`
- `CollectionUtil.countNull`
- `IntervalUtil.clamp`
- `EndianUtil.getLong`
- 新类 `DisplayWidthUtil`：`width`、`isWide`
- 新类 `StatsUtil`：`median`、`mode`
- `TimeUtil.weekYear`
- `BitUtil.evenParity`
- `ColorUtil.withGreen`
- `ArrayUtil.indexOfMin`
- `BytesUtil.hamming`
- `MathematicsUtil.isSquare`
- `IntervalUtil.intersectionLength`
- `EndianUtil.putLong`
- 新类 `TimeOfDayUtil`：`isValid`、`toSecondOfDay`
- 新类 `EditDistanceUtil`：`distance`、`within`
- `TimeUtil.secondOfUtcDay`
- `BitUtil.leadingZeros`
- `ColorUtil.withBlue`
- `ArrayUtil.indexOfMax`
- `MathematicsUtil.absDiff`
- `IntervalUtil.containsInterval`
- `FractionUtil.add`
- `RectUtil.width`
- 新类 `Adler32Util`：`checksum`、`checksumUtf8`
- 新类 `CivilDateUtil`：`isValid`、`daysInMonth`
- `TimeUtil.minuteOfUtcDay`
- `BitUtil.trailingZeros`
- `ColorUtil.of`
- `BytesUtil.mismatch`
- `MathematicsUtil.midpoint`
- `CollectionUtil.countNonNull`
- `FractionUtil.subtract`
- `RectUtil.height`
- 新类 `VarintUtil`：`encodeUnsigned`、`decodeUnsigned`
- 新类 `PortUtil`：`isValid`、`isWellKnown`
- `TimeUtil.isUtcWeekend`
- `BitUtil.oddParity`
- `ColorUtil.isOpaque`
- `ArrayUtil.isSorted`
- `CollectionUtil.containsAll`
- `IntervalUtil.unionLength`
- `FractionUtil.multiply`
- `RectUtil.containsRect`

### 新类 GridUtil

包名 `com.henry.common.utils.grid`。把从 0 开始的一维下标拆成行和列。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `int column(int index, int width)`

返回列号，范围是 0 到 width - 1。`column(0, 3)` 是 0，`column(4, 3)` 是 1。index 小于 0，或 width 小于等于 0 时抛出 `IllegalArgumentException`。

```java
GridUtil.column(0, 3);  // 0
GridUtil.column(4, 3);  // 1
GridUtil.column(-1, 3); // IllegalArgumentException
```

#### `int row(int index, int width)`

返回行号。`row(2, 3)` 是 0，`row(3, 3)` 是 1。拒绝规则与 `column` 相同。不改变 `column`。

```java
GridUtil.row(2, 3); // 0
GridUtil.row(4, 3); // 1
GridUtil.row(1, 0); // IllegalArgumentException
```

### 新类 NewlineUtil

包名 `com.henry.common.utils.newline`。只统一 CR 和 LF，不改其他字符，也不 trim。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `String toLf(String text)`

把 CR 和 CRLF 收成 LF。没有 CR 时返回原字符串。null 返回 null。

```java
NewlineUtil.toLf("a\r\nb"); // "a\nb"
NewlineUtil.toLf("a\rb");   // "a\nb"
NewlineUtil.toLf(null);     // null
```

#### `String toCrlf(String text)`

把 CR、LF 和 CRLF 收成 CRLF。已经是 CRLF 的一段保持一对。没有 CR 或 LF 时返回原字符串。null 返回 null。不改变 `toLf`。

```java
NewlineUtil.toCrlf("a\nb");   // "a\r\nb"
NewlineUtil.toCrlf("a\r\nb"); // "a\r\nb"
NewlineUtil.toCrlf(null);     // null
```

### 已有类新增

#### `int TimeUtil.millisOfUtcSecond(long millis)`

返回该 UTC 秒内的毫秒，0 到 999。按 floor。`0` 是 0，`999` 是 999，`1000` 是 0，`-1` 是 999。不抛异常。不改变 `secondOfUtcMinute`。

```java
TimeUtil.millisOfUtcSecond(0L);    // 0
TimeUtil.millisOfUtcSecond(999L);  // 999
TimeUtil.millisOfUtcSecond(-1L);   // 999
```

#### `int BitUtil.bitCount(long value)`

返回 1 的个数，0 到 64。`bitCount(0)` 是 0，`bitCount(-1)` 是 64，`bitCount(Long.MIN_VALUE)` 是 1。不抛异常。不改变 `rotateRight`。

```java
BitUtil.bitCount(0L);              // 0
BitUtil.bitCount(-1L);             // 64
BitUtil.bitCount(Long.MIN_VALUE);  // 1
```

#### `int ColorUtil.withRed(int color, int red)`

替换红色，alpha、绿和蓝不变。red 只能是 0 到 255，否则抛出 `IllegalArgumentException`。`withRed(0x80ABCDEF, 1)` 是 `0x8001CDEF`。不改变 `red` 和 `invert`。

```java
ColorUtil.withRed(0x80ABCDEF, 1); // 0x8001CDEF
ColorUtil.withRed(0, 256);        // IllegalArgumentException
```

#### `int BytesUtil.count(byte[] data, byte value)`

统计相等字节的个数。null 抛出 `IllegalArgumentException`。空数组返回 0。`(byte) 0xff` 与 `(byte) -1` 相等。不修改原数组。不改变 `reverse`。

```java
BytesUtil.count(new byte[] {1, 1, 2}, (byte) 1); // 2
BytesUtil.count(new byte[0], (byte) 0);          // 0
BytesUtil.count(null, (byte) 0);                 // IllegalArgumentException
```

#### `boolean MathematicsUtil.divides(long divisor, long dividend)`

divisor 能整除 dividend 时返回 true。`divides(2, 4)` 和 `divides(-2, 4)` 为 true，`divides(3, 4)` 为 false，`divides(1, 0)` 为 true。`divides(-1, Long.MIN_VALUE)` 为 true。divisor 为 0 抛出 `IllegalArgumentException`。不使用会在 `Long.MIN_VALUE / -1` 上抛异常的 `%`。不改变 `negateExact`。

```java
MathematicsUtil.divides(2L, 4L);                 // true
MathematicsUtil.divides(-1L, Long.MIN_VALUE);    // true
MathematicsUtil.divides(0L, 1L);                 // IllegalArgumentException
```

#### `int CollectionUtil.countNull(Collection<?> data)`

统计集合里的 null 元素。data 为 null 或空时返回 0。不修改集合。`isEmpty(null)` 仍是 true。这和 `ObjectUtil.countNull(Object...)` 不是同一个方法。

```java
CollectionUtil.countNull(null);                          // 0
CollectionUtil.countNull(Arrays.asList("a", null));      // 1
```

#### `long IntervalUtil.clamp(long value, long startInclusive, long endExclusive)`

把 value 收进半开区间。小于下界时返回下界，大于等于上界时返回上界减 1。空区间或上界小于下界时抛出 `IllegalArgumentException`，不交换边界。这与 `MathematicsUtil.clamp` 的闭区间不同。不改变 `contains`。

```java
IntervalUtil.clamp(5L, 0L, 10L);  // 5
IntervalUtil.clamp(10L, 0L, 10L); // 9
IntervalUtil.clamp(0L, 1L, 1L);   // IllegalArgumentException
```

#### `long EndianUtil.getLong(byte[] data, int offset)`

从 offset 起读 8 个字节，按大端解释成 long。末字节是 1、其余是 0 时返回 1。最高字节是 `(byte) 0x80`、其余是 0 时返回 `Long.MIN_VALUE`。null、负偏移或剩余不足 8 字节时抛出 `IllegalArgumentException`。不修改数组。不改变 `getInt`。

```java
EndianUtil.getLong(new byte[] {0, 0, 0, 0, 0, 0, 0, 1}, 0); // 1
EndianUtil.getLong(new byte[] {1, 2, 3, 4, 5, 6, 7}, 0);    // IllegalArgumentException
```

### 新类 DisplayWidthUtil

包名 `com.henry.common.utils.width`。按显示宽度估算字符串。宽字符占 2，组合记号和 C0/C1 控制符占 0，其余占 1。这是固定范围的近似，不是完整的 Unicode East Asian Width 表。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `int width(String text)`

返回显示宽度。null 或空串返回 0。按码点计算。不成对的代理项按宽度 1，不抛异常。

```java
DisplayWidthUtil.width("ab");     // 2
DisplayWidthUtil.width("中");     // 2
DisplayWidthUtil.width("a中");    // 3
DisplayWidthUtil.width("e\u0301"); // 1
DisplayWidthUtil.width(null);     // 0
```

#### `boolean isWide(int codePoint)`

宽字符返回 true。组合记号、控制符和超出 Unicode 范围的码点返回 false，不抛异常。不改变 `width`。

```java
DisplayWidthUtil.isWide('中'); // true
DisplayWidthUtil.isWide('a');  // false
DisplayWidthUtil.isWide(-1);   // false
```

### 新类 StatsUtil

包名 `com.henry.common.utils.stats`。计算 int 数组的中位数和众数，不修改入参。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `int median(int[] data)`

先复制再排序。奇数长度返回正中间。偶数长度返回较小的那个中间值，不做平均。`median({3, 1, 2})` 是 2，`median({4, 1, 3, 2})` 是 2。null 或空数组抛出 `IllegalArgumentException`。

```java
StatsUtil.median(new int[] {3, 1, 2});    // 2
StatsUtil.median(new int[] {4, 1, 3, 2}); // 2
StatsUtil.median(new int[0]);             // IllegalArgumentException
```

#### `int mode(int[] data)`

返回出现次数最多的值。次数相同时返回较小的那个。`mode({1, 2, 2, 3})` 是 2，`mode({2, 1, 2, 1})` 是 1。null 或空数组抛出 `IllegalArgumentException`。不改变 `median`。

```java
StatsUtil.mode(new int[] {1, 2, 2, 3}); // 2
StatsUtil.mode(new int[] {2, 1, 2, 1}); // 1
```

### 已有类新增

#### `long TimeUtil.weekYear(long millis)`

返回 ISO 周年，由该周的周四决定，可以和日历年不同。`weekYear(0)` 是 1970。`-1` 是 1969-12-31，周年仍是 1970。2021-01-01 的周年是 2020。不抛异常。不改变 `weekOfUtcYear`。

```java
TimeUtil.weekYear(0L);                    // 1970
TimeUtil.weekYear(-1L);                   // 1970
TimeUtil.weekYear(18628L * 86400000L);    // 2020
```

#### `boolean BitUtil.evenParity(long value)`

1 的个数为偶数时返回 true。`evenParity(0)` 和 `evenParity(3)` 为 true，`evenParity(1)` 为 false，`evenParity(-1)` 为 true。不抛异常。不改变 `bitCount`。

```java
BitUtil.evenParity(0L); // true
BitUtil.evenParity(1L); // false
BitUtil.evenParity(3L); // true
```

#### `int ColorUtil.withGreen(int color, int green)`

替换绿色，alpha、红和蓝不变。green 只能是 0 到 255，否则抛出 `IllegalArgumentException`。`withGreen(0x80ABCDEF, 1)` 是 `0x80AB01EF`。不改变 `withRed`。

```java
ColorUtil.withGreen(0x80ABCDEF, 1); // 0x80AB01EF
ColorUtil.withGreen(0, -1);         // IllegalArgumentException
```

#### `int ArrayUtil.indexOfMin(int[] data)`

返回第一个最小值的下标。`indexOfMin({3, 1, 1})` 是 1。null 或空数组抛出 `IllegalArgumentException`。不修改原数组。不改变 `min`。

```java
ArrayUtil.indexOfMin(new int[] {3, 1, 1}); // 1
ArrayUtil.indexOfMin(new int[0]);          // IllegalArgumentException
```

#### `int BytesUtil.hamming(byte[] left, byte[] right)`

返回等长数组中不同字节的个数。这是普通比较。`(byte) 0xff` 与 `(byte) -1` 相同。null 或长度不同抛出 `IllegalArgumentException`。两个空数组返回 0。不修改入参。不改变 `equals`。

```java
BytesUtil.hamming(new byte[] {1, 2, 3}, new byte[] {1, 9, 8}); // 2
BytesUtil.hamming(new byte[] {1}, new byte[] {1, 2});          // IllegalArgumentException
```

#### `boolean MathematicsUtil.isSquare(long value)`

完全平方数返回 true。0 和 1 为 true，负数和 2 为 false。`Long.MAX_VALUE` 为 false。不抛异常。不改变 `divides`。

```java
MathematicsUtil.isSquare(9L);  // true
MathematicsUtil.isSquare(2L);  // false
MathematicsUtil.isSquare(-1L); // false
```

#### `long IntervalUtil.intersectionLength(long leftStart, long leftEnd, long rightStart, long rightEnd)`

返回两个半开区间重叠部分的长度。没有公共点时返回 0，包括端点相接和空区间。上界小于下界时抛出 `IllegalArgumentException`。重叠长度超出 long 时抛出 `ArithmeticException`。不改变 `overlaps`。

```java
IntervalUtil.intersectionLength(0L, 5L, 3L, 8L); // 2
IntervalUtil.intersectionLength(0L, 2L, 2L, 4L); // 0
IntervalUtil.intersectionLength(2L, 1L, 0L, 2L); // IllegalArgumentException
```

#### `void EndianUtil.putLong(byte[] data, int offset, long value)`

按大端写入 8 个字节。`1` 写成末字节 1、其余 0。`Long.MIN_VALUE` 写成 `80` 后面 7 个 0。null 或越界时抛出 `IllegalArgumentException`，不写入部分字节。不改变 `getLong` 的读取规则。

```java
byte[] data = new byte[8];
EndianUtil.putLong(data, 0, 1L); // 末字节是 1
EndianUtil.getLong(data, 0);     // 1
```

### 新类 TimeOfDayUtil

包名 `com.henry.common.utils.clock`。判断一天内的时分秒，并换成从 00:00:00 起的秒数。小时 0 到 23，分和秒 0 到 59。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `boolean isValid(int hour, int minute, int second)`

时分秒落在一天之内时返回 true。小时必须是 0 到 23，分和秒必须是 0 到 59。超出范围返回 false，不抛异常。

```java
TimeOfDayUtil.isValid(0, 0, 0);    // true
TimeOfDayUtil.isValid(23, 59, 59); // true
TimeOfDayUtil.isValid(24, 0, 0);   // false
```

#### `int toSecondOfDay(int hour, int minute, int second)`

返回当天秒数，范围是 0 到 86399。`toSecondOfDay(1, 2, 3)` 是 3723。`isValid` 为 false 时抛出 `IllegalArgumentException`。不改变 `isValid`。

```java
TimeOfDayUtil.toSecondOfDay(1, 2, 3);    // 3723
TimeOfDayUtil.toSecondOfDay(23, 59, 59); // 86399
TimeOfDayUtil.toSecondOfDay(24, 0, 0);   // IllegalArgumentException
```

### 新类 EditDistanceUtil

包名 `com.henry.common.utils.edit`。按 UTF-16 码元计算 Levenshtein 编辑距离。插入、删除、替换的代价都是 1。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `int distance(String left, String right)`

返回把 left 改成 right 的最少编辑次数。`distance("kitten", "sitting")` 是 3。空串到 `abc` 是 3。相同文本是 0。任一边为 null 时抛出 `IllegalArgumentException`。

```java
EditDistanceUtil.distance("kitten", "sitting"); // 3
EditDistanceUtil.distance("", "abc");           // 3
EditDistanceUtil.distance(null, "a");           // IllegalArgumentException
```

#### `boolean within(String left, String right, int max)`

编辑距离不超过 max 时返回 true。`within("a", "a", 0)` 为 true，`within("a", "b", 0)` 为 false。max 小于 0，或任一边为 null 时抛出 `IllegalArgumentException`。不改变 `distance`。

```java
EditDistanceUtil.within("a", "a", 0); // true
EditDistanceUtil.within("a", "b", 0); // false
EditDistanceUtil.within("a", "b", -1); // IllegalArgumentException
```

### 已有类新增

#### `int TimeUtil.secondOfUtcDay(long millis)`

返回 millis 在所在 UTC 日内的秒，范围是 0 到 86399。日界是 floor，不是向 0 截断。`0` 返回 0，`1000` 返回 1，`-1` 返回 86399。不抛出 `ArithmeticException`。不改变 `weekYear`。

```java
TimeUtil.secondOfUtcDay(0L);         // 0
TimeUtil.secondOfUtcDay(1000L);      // 1
TimeUtil.secondOfUtcDay(-1L);        // 86399
```

#### `int BitUtil.leadingZeros(long value)`

返回从最高位起连续 0 的个数，范围是 0 到 64。`leadingZeros(0)` 是 64，`leadingZeros(1)` 是 63，`leadingZeros(-1)` 是 0。不抛异常。不改变 `evenParity`。

```java
BitUtil.leadingZeros(0L);  // 64
BitUtil.leadingZeros(1L);  // 63
BitUtil.leadingZeros(-1L); // 0
```

#### `int ColorUtil.withBlue(int color, int blue)`

替换蓝色分量，alpha、红和绿保持不变。blue 只能是 0 到 255，否则抛出 `IllegalArgumentException`。`withBlue(0x80ABCDEF, 1)` 是 `0x80ABCD01`。不改变 `withGreen`。

```java
ColorUtil.withBlue(0x80ABCDEF, 1); // 0x80ABCD01
ColorUtil.withBlue(0, 255);        // 0x000000FF
ColorUtil.withBlue(0, 256);        // IllegalArgumentException
```

#### `int ArrayUtil.indexOfMax(int[] data)`

返回第一个最大值的下标。有多个最大值时返回最左边的那个。`indexOfMax(new int[] {1, 3, 3})` 是 1。null 或空数组抛出 `IllegalArgumentException`。不修改 data。不改变 `indexOfMin`。

```java
ArrayUtil.indexOfMax(new int[] {1, 3, 3}); // 1
ArrayUtil.indexOfMax(new int[] {7});      // 0
ArrayUtil.indexOfMax(new int[0]);         // IllegalArgumentException
```

#### `long MathematicsUtil.absDiff(long left, long right)`

返回两个 long 的绝对差。`absDiff(5, 2)` 和 `absDiff(2, 5)` 都是 3。差值无法用 long 表示时抛出 `ArithmeticException`，例如 `absDiff(Long.MIN_VALUE, Long.MAX_VALUE)`。不改变 `isSquare`。

```java
MathematicsUtil.absDiff(5L, 2L);                         // 3
MathematicsUtil.absDiff(Long.MIN_VALUE, -1L);            // 9223372036854775807
MathematicsUtil.absDiff(Long.MIN_VALUE, Long.MAX_VALUE); // ArithmeticException
```

#### `boolean IntervalUtil.containsInterval(long outerStart, long outerEnd, long innerStart, long innerEnd)`

判断内区间是否落在外区间里。非空内区间要求下界不小于外下界，且上界不大于外上界。空内区间在其下界落在外区间内时返回 true。`[10, 10)` 不在 `[0, 10)` 里。任一边的上界小于下界时抛出 `IllegalArgumentException`。不改变 `contains`。

```java
IntervalUtil.containsInterval(0L, 10L, 2L, 5L);  // true
IntervalUtil.containsInterval(0L, 10L, 10L, 10L); // false
IntervalUtil.containsInterval(0L, 10L, 5L, 2L);  // IllegalArgumentException
```

#### `long[] FractionUtil.add(long leftNumerator, long leftDenominator, long rightNumerator, long rightDenominator)`

返回两个分数的和，并约成最简形式，分母为正。`add(1, 2, 1, 2)` 是 `{1, 1}`。`add(1, 3, 1, 6)` 是 `{1, 2}`。任一分母为 0，或约分后的分子分母超出 long 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `reduce`。

```java
FractionUtil.add(1L, 2L, 1L, 2L); // {1, 1}
FractionUtil.add(1L, 3L, 1L, 6L); // {1, 2}
FractionUtil.add(1L, 0L, 1L, 1L); // IllegalArgumentException
```

#### `long RectUtil.width(long left, long right)`

返回半开矩形的宽度，也就是 right - left。左右相等时返回 0。right 小于 left 时抛出 `IllegalArgumentException`。差值无法用 long 表示时抛出 `ArithmeticException`。不改变 `contains`。

```java
RectUtil.width(0L, 5L);                         // 5
RectUtil.width(5L, 5L);                         // 0
RectUtil.width(Long.MIN_VALUE, Long.MAX_VALUE); // ArithmeticException
```

### 新类 Adler32Util

包名 `com.henry.common.utils.checksum`。计算 Adler-32，与同包的 `Crc32Util` 不是同一个算法。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `long checksum(byte[] data)`

计算字节数组的 Adler-32。null 或空数组返回 1。结果放在 long 的低 32 位。ASCII `123456789` 的结果是 `0x091E01DE`。不修改 data。

```java
Adler32Util.checksum(null);          // 1
Adler32Util.checksum(new byte[0]);   // 1
Adler32Util.checksum("123456789".getBytes(java.nio.charset.StandardCharsets.US_ASCII)); // 0x091E01DE
```

#### `long checksumUtf8(String text)`

按 UTF-8 计算文本的 Adler-32。null 或空串返回 1。`checksumUtf8("Wikipedia")` 是 `0x11E60398`。不改变 `checksum`。

```java
Adler32Util.checksumUtf8(null);        // 1
Adler32Util.checksumUtf8("123456789"); // 0x091E01DE
Adler32Util.checksumUtf8("Wikipedia"); // 0x11E60398
```

### 新类 CivilDateUtil

包名 `com.henry.common.utils.date`。判断公历年月日，并返回某月天数。日历是 proleptic Gregorian，年可以是 0 或负数。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `boolean isValid(int year, int month, int day)`

年月日合法时返回 true。月必须是 1 到 12，日必须落在该月天数内。闰年 2 月可以是 29 日。不抛异常。

```java
CivilDateUtil.isValid(2024, 2, 29); // true
CivilDateUtil.isValid(2023, 2, 29); // false
CivilDateUtil.isValid(2024, 13, 1); // false
```

#### `int daysInMonth(int year, int month)`

返回该月天数，范围是 28 到 31。`daysInMonth(2024, 2)` 是 29。`daysInMonth(1900, 2)` 是 28。month 不是 1 到 12 时抛出 `IllegalArgumentException`。不改变 `isValid`。

```java
CivilDateUtil.daysInMonth(2024, 2); // 29
CivilDateUtil.daysInMonth(1900, 2); // 28
CivilDateUtil.daysInMonth(2024, 13); // IllegalArgumentException
```

### 已有类新增

#### `int TimeUtil.minuteOfUtcDay(long millis)`

返回 millis 在所在 UTC 日内的分钟，范围是 0 到 1439。日界是 floor。`0` 返回 0，`60000` 返回 1，`-1` 返回 1439。不抛出 `ArithmeticException`。不改变 `secondOfUtcDay`。

```java
TimeUtil.minuteOfUtcDay(0L);     // 0
TimeUtil.minuteOfUtcDay(60000L); // 1
TimeUtil.minuteOfUtcDay(-1L);    // 1439
```

#### `int BitUtil.trailingZeros(long value)`

返回从最低位起连续 0 的个数，范围是 0 到 64。`trailingZeros(0)` 是 64，`trailingZeros(1)` 是 0，`trailingZeros(2)` 是 1。`trailingZeros(Long.MIN_VALUE)` 是 63。不抛异常。不改变 `leadingZeros`。

```java
BitUtil.trailingZeros(0L); // 64
BitUtil.trailingZeros(1L); // 0
BitUtil.trailingZeros(2L); // 1
```

#### `int ColorUtil.of(int alpha, int red, int green, int blue)`

把四个分量合成 ARGB int。每个分量只能是 0 到 255，否则抛出 `IllegalArgumentException`。`of(128, 171, 205, 239)` 是 `0x80ABCDEF`。不改变 `withBlue`。

```java
ColorUtil.of(128, 171, 205, 239); // 0x80ABCDEF
ColorUtil.of(0, 0, 0, 0);         // 0x00000000
ColorUtil.of(0, 0, 0, 256);       // IllegalArgumentException
```

#### `int BytesUtil.mismatch(byte[] left, byte[] right)`

返回第一个不同字节的下标。完全相同时返回 -1。一边是另一边的前缀时，返回较短数组的长度。任一边为 null 时抛出 `IllegalArgumentException`。不改变 `hamming`。

```java
BytesUtil.mismatch(new byte[] {1, 2, 3}, new byte[] {1, 9, 3}); // 1
BytesUtil.mismatch(new byte[] {1, 2}, new byte[] {1, 2, 3});   // 2
BytesUtil.mismatch(new byte[] {1, 2}, new byte[] {1, 2});      // -1
```

#### `long MathematicsUtil.midpoint(long left, long right)`

返回两个 long 的中点，按向负无穷取整。`midpoint(1, 2)` 是 1。`midpoint(-3, -2)` 是 -3。`midpoint(Long.MIN_VALUE, Long.MAX_VALUE)` 是 -1。不抛异常。不改变 `absDiff`。

```java
MathematicsUtil.midpoint(1L, 2L);                         // 1
MathematicsUtil.midpoint(-3L, -2L);                       // -3
MathematicsUtil.midpoint(Long.MIN_VALUE, Long.MAX_VALUE); // -1
```

#### `int CollectionUtil.countNonNull(Collection<?> data)`

统计集合里的非 null 元素个数。data 为 null 或空时返回 0。不修改 data。不改变 `countNull`。这和 `ObjectUtil.countNonNull(Object...)` 不是同一个方法。

```java
CollectionUtil.countNonNull(null);                         // 0
CollectionUtil.countNonNull(Arrays.asList("a", null, "b")); // 2
```

#### `long[] FractionUtil.subtract(long leftNumerator, long leftDenominator, long rightNumerator, long rightDenominator)`

返回两个分数的差，并约成最简形式，分母为正。`subtract(1, 2, 1, 2)` 是 `{0, 1}`。`subtract(1, 2, 1, 3)` 是 `{1, 6}`。任一分母为 0，或约分后超出 long 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `add`。

```java
FractionUtil.subtract(1L, 2L, 1L, 2L); // {0, 1}
FractionUtil.subtract(1L, 2L, 1L, 3L); // {1, 6}
FractionUtil.subtract(1L, 1L, 1L, 0L); // IllegalArgumentException
```

#### `long RectUtil.height(long top, long bottom)`

返回半开矩形的高度，也就是 bottom - top。上下相等时返回 0。bottom 小于 top 时抛出 `IllegalArgumentException`。差值无法用 long 表示时抛出 `ArithmeticException`。不改变 `width`。

```java
RectUtil.height(0L, 3L);                         // 3
RectUtil.height(5L, 5L);                         // 0
RectUtil.height(Long.MIN_VALUE, Long.MAX_VALUE); // ArithmeticException
```

### 新类 VarintUtil

包名 `com.henry.common.utils.varint`。无符号 LEB128 变长整数。只接受 0 到 `Long.MAX_VALUE`。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `byte[] encodeUnsigned(long value)`

把非负 long 编成无符号 LEB128。`encodeUnsigned(0)` 是 `{0}`。`encodeUnsigned(128)` 是 `{(byte) 0x80, 1}`。value 小于 0 时抛出 `IllegalArgumentException`。每次返回新数组。

```java
VarintUtil.encodeUnsigned(0L);   // {0}
VarintUtil.encodeUnsigned(128L); // {(byte) 0x80, 1}
VarintUtil.encodeUnsigned(-1L);  // IllegalArgumentException
```

#### `long decodeUnsigned(byte[] data, int offset)`

从 offset 起解码一个无符号 LEB128。最多 9 个字节。data 为 null、offset 越界、编码被截断或超过 9 字节时抛出 `IllegalArgumentException`。不改变 `encodeUnsigned`。

```java
VarintUtil.decodeUnsigned(new byte[] {(byte) 0x80, 1}, 0); // 128
VarintUtil.decodeUnsigned(new byte[] {9, 127}, 1);        // 127
VarintUtil.decodeUnsigned(new byte[] {(byte) 0x80}, 0);   // IllegalArgumentException
```

### 新类 PortUtil

包名 `com.henry.common.utils.port`。判断 TCP 和 UDP 端口号。合法范围是 0 到 65535。类不能实例化。`1.0.13` 没有这个类。从 `1.0.14` 起可以通过 JitPack 使用。

#### `boolean isValid(int port)`

port 落在 0 到 65535 时返回 true。端点都合法。超出范围返回 false，不抛异常。

```java
PortUtil.isValid(0);     // true
PortUtil.isValid(65535); // true
PortUtil.isValid(65536); // false
```

#### `boolean isWellKnown(int port)`

port 是 0 到 1023 的知名端口时返回 true。非法端口返回 false，不抛异常。不改变 `isValid`。

```java
PortUtil.isWellKnown(80);   // true
PortUtil.isWellKnown(1024); // false
PortUtil.isWellKnown(-1);   // false
```

### 已有类新增

#### `boolean TimeUtil.isUtcWeekend(long millis)`

millis 所在 UTC 日是周六或周日时返回 true。星期编号与 `dayOfUtcWeek` 相同。`isUtcWeekend(0)` 为 false，因为 1970-01-01 是周四。不抛出 `ArithmeticException`。不改变 `minuteOfUtcDay`。

```java
TimeUtil.isUtcWeekend(0L);              // false
TimeUtil.isUtcWeekend(2L * 86400000L);  // true
TimeUtil.isUtcWeekend(-1L);             // false
```

#### `boolean BitUtil.oddParity(long value)`

1 的个数是奇数时返回 true。`oddParity(1)` 为 true，`oddParity(0)` 和 `oddParity(-1)` 为 false。不抛异常。不改变 `evenParity`。

```java
BitUtil.oddParity(1L);  // true
BitUtil.oddParity(0L);  // false
BitUtil.oddParity(-1L); // false
```

#### `boolean ColorUtil.isOpaque(int color)`

alpha 等于 255 时返回 true。`isOpaque(0xFFABCDEF)` 为 true，`isOpaque(0x80ABCDEF)` 为 false。不抛异常。不改变 `of`。

```java
ColorUtil.isOpaque(0xFFABCDEF); // true
ColorUtil.isOpaque(0x80ABCDEF); // false
```

#### `boolean ArrayUtil.isSorted(int[] data)`

数组非递减时返回 true。空数组和单元素返回 true。`isSorted(new int[] {1, 1, 2})` 为 true。null 抛出 `IllegalArgumentException`。不修改 data。不改变 `indexOfMax`。

```java
ArrayUtil.isSorted(new int[] {1, 1, 2}); // true
ArrayUtil.isSorted(new int[] {2, 1});    // false
ArrayUtil.isSorted(null);                // IllegalArgumentException
```

#### `boolean CollectionUtil.containsAll(Collection<?> data, Collection<?> required)`

data 包含 required 的每一个元素时返回 true。required 为 null 或空时返回 true。data 为 null 且 required 非空时返回 false。不改变 `contains`。

```java
CollectionUtil.containsAll(Arrays.asList("a", "b"), Arrays.asList("b")); // true
CollectionUtil.containsAll(Arrays.asList("a"), Arrays.asList("b"));      // false
CollectionUtil.containsAll(null, Arrays.asList("a"));                   // false
```

#### `long IntervalUtil.unionLength(long leftStart, long leftEnd, long rightStart, long rightEnd)`

返回两个半开区间并集覆盖的长度。不相交或端点相接时返回两段长度之和。有重叠时减去重叠长度。上界小于下界时抛出 `IllegalArgumentException`。长度无法用 long 表示时抛出 `ArithmeticException`。不改变 `intersectionLength`。

```java
IntervalUtil.unionLength(0L, 5L, 3L, 8L); // 8
IntervalUtil.unionLength(0L, 2L, 2L, 4L); // 4
IntervalUtil.unionLength(2L, 1L, 0L, 2L); // IllegalArgumentException
```

#### `long[] FractionUtil.multiply(long leftNumerator, long leftDenominator, long rightNumerator, long rightDenominator)`

返回两个分数的积，并约成最简形式，分母为正。`multiply(1, 2, 2, 3)` 是 `{1, 3}`。任一分母为 0，或约分后超出 long 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `subtract`。

```java
FractionUtil.multiply(1L, 2L, 2L, 3L); // {1, 3}
FractionUtil.multiply(0L, 5L, 3L, 7L); // {0, 1}
FractionUtil.multiply(1L, 0L, 1L, 1L); // IllegalArgumentException
```

#### `boolean RectUtil.containsRect(long outerLeft, long outerTop, long outerRight, long outerBottom, long innerLeft, long innerTop, long innerRight, long innerBottom)`

内矩形落在外矩形里时返回 true。水平和垂直方向都按半开区间判断。任一边反向时抛出 `IllegalArgumentException`。不改变 `contains`。

```java
RectUtil.containsRect(0L, 0L, 10L, 10L, 2L, 2L, 5L, 5L); // true
RectUtil.containsRect(0L, 0L, 10L, 10L, 2L, 2L, 11L, 5L); // false
RectUtil.containsRect(0L, 0L, 10L, 10L, 5L, 0L, 2L, 3L); // IllegalArgumentException
```

## 1.0.13 新增

下面的类和方法从 `1.0.13` 起可以通过 JitPack 使用。`1.0.12` 没有它们，不能通过 `CommonUtils:1.0.12` 调用。`1.0.12` 已有方法的签名和返回值没有改。这一节收录 2026-12-15 至 2026-12-21 加到 main 上的全部 API。

这一节的目录：

- 新类 `AngleUtil`：`normalizeDegrees`、`shortestDelta`
- 新类 `TemperatureUtil`：`celsiusToFahrenheit`、`fahrenheitToCelsius`
- `ColorUtil.blue`
- `ArrayUtil.max`
- `BitUtil.toggleBit`
- `TimeUtil.minuteOfUtcHour`
- `MathematicsUtil.floorDiv`
- `CollectionUtil.isSingleton`
- `VersionUtil.segmentCount`
- `BytesUtil.reverse`
- 新类 `FractionUtil`：`reduce`、`compare`
- 新类 `EndianUtil`：`getInt`、`putInt`
- `TimeUtil.secondOfUtcMinute`
- `ColorUtil.opaque`
- `ArrayUtil.sum`
- `BitUtil.lowestSetBit`
- `CollectionUtil.only`
- `MathematicsUtil.addExact`
- `ObjectUtil.countNull`
- `IntervalUtil.overlaps`
- 新类 `ZoneOffsetUtil`：`toTotalMinutes`、`format`
- 新类 `RectUtil`：`contains`、`intersects`
- `TimeUtil.dayOfUtcWeek`
- `BitUtil.highestSetBit`
- `ColorUtil.withAlpha`
- `MathematicsUtil.subtractExact`
- `ConvertUtil.isByte`
- `VersionUtil.normalize`
- `QueryStringUtil.size`
- `UuidUtil.variant`
- 新类 `PageUtil`：`pageCount`、`offset`
- 新类 `AspectUtil`：`fits`、`contain`
- `TimeUtil.weekOfUtcYear`
- `BitUtil.rotateLeft`
- `ColorUtil.grayscale`
- `MathematicsUtil.multiplyExact`
- `FractionUtil.isInteger`
- `EndianUtil.getShort`
- `AngleUtil.opposite`
- `PercentUtil.of`
- 新类 `AlignUtil`：`alignDown`、`alignUp`
- 新类 `BomUtil`：`length`、`charset`
- `TimeUtil.quarterOfUtcYear`
- `BitUtil.rotateRight`
- `ColorUtil.invert`
- `ArrayUtil.count`
- `MathematicsUtil.negateExact`
- `ObjectUtil.firstNullIndex`
- `PageUtil.pageOf`
- `EndianUtil.putShort`

### 新类 AngleUtil

包名 `com.henry.common.utils.angle`。处理整数角度，不使用浮点，也不调用 API 24 的 `Math.floorMod`。类不能实例化。`1.0.12` 没有这个类。

#### `int normalizeDegrees(int degrees)`

把任意整数角度折进半开区间 `[0, 360)`。

- `360`、`-360` 和 `720` 得到 0。`-1` 得到 359。`361` 得到 1。
- 用 floor 取模，不是 Java `%` 的向 0 截断。
- `Integer.MIN_VALUE` 得到 232，不抛异常。

```java
AngleUtil.normalizeDegrees(0);                 // 0
AngleUtil.normalizeDegrees(360);               // 0
AngleUtil.normalizeDegrees(-1);                // 359
AngleUtil.normalizeDegrees(720);               // 0
AngleUtil.normalizeDegrees(Integer.MIN_VALUE); // 232
```

#### `int shortestDelta(int from, int to)`

从 `from` 转到 `to` 的最短有符号角度，范围是 `(-180, 180]`。朝角度增大的方向为正。

- `shortestDelta(10, 30)` 是 20，`shortestDelta(10, 350)` 是 -20，`shortestDelta(350, 10)` 是 20。
- 正好 180 度保持正 180。181 度折成 -179。
- 两边先按 long 相减再取模，`370` 和 `10` 的差值是 0。
- 不抛异常。不改变 `normalizeDegrees`。

```java
AngleUtil.shortestDelta(10, 30);  // 20
AngleUtil.shortestDelta(10, 350); // -20
AngleUtil.shortestDelta(0, 180);  // 180
AngleUtil.shortestDelta(0, 181);  // -179
AngleUtil.shortestDelta(370, 10); // 0
```

### 新类 TemperatureUtil

包名 `com.henry.common.utils.temperature`。只做整数摄氏和华氏的精确换算，不能整除就拒绝，不四舍五入。类不能实例化。`1.0.12` 没有这个类。

#### `long celsiusToFahrenheit(long celsius)`

按 `C * 9 / 5 + 32` 精确换成华氏度。

- `0` 得到 32，`5` 得到 41，`100` 得到 212，`-40` 得到 -40。
- `1` 得到 33.8，不能用整数表示，抛出 `IllegalArgumentException`。
- 结果超出 long 时抛出 `IllegalArgumentException`，不返回截断值。

```java
TemperatureUtil.celsiusToFahrenheit(0L);    // 32
TemperatureUtil.celsiusToFahrenheit(5L);    // 41
TemperatureUtil.celsiusToFahrenheit(-40L);  // -40
TemperatureUtil.celsiusToFahrenheit(1L);    // IllegalArgumentException
```

#### `long fahrenheitToCelsius(long fahrenheit)`

按 `(F - 32) * 5 / 9` 精确换成摄氏度。

- `32` 得到 0，`41` 得到 5，`-40` 得到 -40。
- `33` 不能整除，抛出 `IllegalArgumentException`。
- 不改变 `celsiusToFahrenheit`。

```java
TemperatureUtil.fahrenheitToCelsius(32L);  // 0
TemperatureUtil.fahrenheitToCelsius(41L);  // 5
TemperatureUtil.fahrenheitToCelsius(33L);  // IllegalArgumentException
```

### 已有类新增

#### `int ColorUtil.blue(int color)`

返回 ARGB int 的蓝色分量，范围 0 到 255。蓝色是最低字节。`blue(0x000000FF)` 是 255，`blue(0)` 是 0。不看 alpha、红和绿。不改变 `red` 和 `green`。

```java
ColorUtil.blue(0x000000FF); // 255
ColorUtil.blue(0x80FF00AA); // 170
ColorUtil.blue(0);          // 0
```

#### `int ArrayUtil.max(int[] data)`

返回 int 数组的最大值，包含 `Integer.MAX_VALUE`。null 或空数组抛出 `IllegalArgumentException`。不修改原数组。不改变 `min`。

```java
ArrayUtil.max(new int[] {3, Integer.MAX_VALUE, -1}); // Integer.MAX_VALUE
ArrayUtil.max(new int[] {7});                        // 7
ArrayUtil.max(null);                                 // IllegalArgumentException
ArrayUtil.max(new int[0]);                           // IllegalArgumentException
```

#### `long BitUtil.toggleBit(long value, int index)`

翻转第 index 位。0 变 1，1 变 0，其他位不变。index 只能是 0 到 63，否则抛出 `IllegalArgumentException`。`toggleBit(0, 63)` 是 `Long.MIN_VALUE`，`toggleBit(Long.MIN_VALUE, 63)` 是 0。不改变 `setBit` 和 `clearBit`。

```java
BitUtil.toggleBit(0L, 0);              // 1
BitUtil.toggleBit(1L, 0);              // 0
BitUtil.toggleBit(0L, 63);             // Long.MIN_VALUE
BitUtil.toggleBit(1L, 64);             // IllegalArgumentException
```

#### `int TimeUtil.minuteOfUtcHour(long millis)`

返回该 UTC 小时内的分钟，0 到 59。按 floor，不是向 0 截断。`0` 是 0，`60000` 是 1，`3599999` 是 59，`3600000` 是 0，`-1` 是 59。不使用设备时区，不抛异常。不改变 `hourOfUtcDay`。

```java
TimeUtil.minuteOfUtcHour(0L);       // 0
TimeUtil.minuteOfUtcHour(60000L);   // 1
TimeUtil.minuteOfUtcHour(3599999L); // 59
TimeUtil.minuteOfUtcHour(-1L);      // 59
```

#### `long MathematicsUtil.floorDiv(long dividend, long divisor)`

向负无穷取整的商。`floorDiv(5, 3)` 是 1，`floorDiv(-5, 3)` 是 -2，`floorDiv(5, -3)` 是 -2，`floorDiv(-5, -3)` 是 1。能整除时等于精确商。除数为 0 抛出 `IllegalArgumentException`。`Long.MIN_VALUE / -1` 抛出 `ArithmeticException`。不调用 `Math.floorDiv`。不改变 `ceilDiv` 和 `floorMod`。

```java
MathematicsUtil.floorDiv(5L, 3L);   // 1
MathematicsUtil.floorDiv(-5L, 3L);  // -2
MathematicsUtil.floorDiv(6L, 3L);   // 2
MathematicsUtil.floorDiv(1L, 0L);   // IllegalArgumentException
```

#### `boolean CollectionUtil.isSingleton(Collection<?> data)`

集合恰好有一个元素时返回 true。null 或空集合返回 false。唯一元素本身是 null 时仍返回 true。不修改集合。不改变 `isEmpty`：`isEmpty(null)` 仍是 true。

```java
CollectionUtil.isSingleton(null);                         // false
CollectionUtil.isSingleton(Collections.emptyList());      // false
CollectionUtil.isSingleton(Collections.singleton("a"));   // true
CollectionUtil.isSingleton(Collections.singleton(null));  // true
CollectionUtil.isSingleton(Arrays.asList("a", "b"));      // false
```

#### `int VersionUtil.segmentCount(String version)`

返回点号版本的实际段数。`1` 是 1，`1.2` 是 2，`1.2.10` 和 `1.2.03` 是 3。不 trim。null、空白、空段、非数字或某一段超出 long 时抛出 `IllegalArgumentException`。不改变 `major`、`minor` 和 `patch`：`patch("1")` 仍是 0。

```java
VersionUtil.segmentCount("1");      // 1
VersionUtil.segmentCount("1.2");    // 2
VersionUtil.segmentCount("1.2.10"); // 3
VersionUtil.segmentCount("1.");     // IllegalArgumentException
```

#### `byte[] BytesUtil.reverse(byte[] data)`

返回 byte 数组的逆序副本，不修改原数组。null 返回 null。空数组返回新的空数组，不是传入的引用。`(byte) 0xff` 按原字节保留。不改变 `xor`。

```java
BytesUtil.reverse(null);                         // null
BytesUtil.reverse(new byte[] {1, (byte) 0xff, 2}); // {2, (byte) 0xff, 1}
```

### 新类 FractionUtil

包名 `com.henry.common.utils.fraction`。用精确整数约分和比较分数，不转成浮点。类不能实例化。`1.0.12` 没有这个类。

#### `long[] reduce(long numerator, long denominator)`

把分数约成最简形式，分母为正，符号放在分子上。每次返回新数组。

- `reduce(2, 4)` 是 `{1, 2}`。`reduce(-2, 4)` 和 `reduce(2, -4)` 都是 `{-1, 2}`。`reduce(0, -5)` 是 `{0, 1}`。
- 分母为 0 时抛出 `IllegalArgumentException`。
- 约分后的分子或分母超出 long 时抛出 `IllegalArgumentException`。`reduce(Long.MIN_VALUE, -1)` 会超出。

```java
FractionUtil.reduce(2L, 4L);              // {1, 2}
FractionUtil.reduce(2L, -4L);             // {-1, 2}
FractionUtil.reduce(0L, -5L);             // {0, 1}
FractionUtil.reduce(1L, 0L);              // IllegalArgumentException
```

#### `int compare(long leftNumerator, long leftDenominator, long rightNumerator, long rightDenominator)`

比较两个分数。左小于右返回 -1，相等返回 0，大于返回 1。用交叉相乘，不先约分到 long。

- `compare(1, 2, 2, 4)` 是 0，`compare(-1, 2, 1, -2)` 也是 0，`compare(1, 3, 1, 2)` 是 -1。
- 任一分母为 0 时抛出 `IllegalArgumentException`。
- 不改变 `reduce`。

```java
FractionUtil.compare(1L, 2L, 2L, 4L);    // 0
FractionUtil.compare(1L, 3L, 1L, 2L);    // -1
FractionUtil.compare(-1L, 2L, 1L, -2L);  // 0
```

### 新类 EndianUtil

包名 `com.henry.common.utils.endian`。按大端读写 32 位整数，高字节在低下标。类不能实例化。`1.0.12` 没有这个类。

#### `int getInt(byte[] data, int offset)`

从 offset 起读 4 个字节。`getInt(new byte[] {0, 0, 0, 1}, 0)` 是 1。最高字节是 `(byte) 0xff` 时结果为负。data 为 null、offset 小于 0 或剩余不足 4 字节时抛出 `IllegalArgumentException`。不修改 data。

```java
EndianUtil.getInt(new byte[] {0, 0, 0, 1}, 0);                 // 1
EndianUtil.getInt(new byte[] {(byte) 0xff, 0, 0, 0}, 0);       // 0xFF000000
EndianUtil.getInt(new byte[] {1, 2, 3}, 0);                    // IllegalArgumentException
```

#### `void putInt(byte[] data, int offset, int value)`

把 value 按大端写入 4 个字节。`0x01020304` 写成 `01 02 03 04`。`Integer.MIN_VALUE` 写成 `80 00 00 00`。越界或 data 为 null 时抛出 `IllegalArgumentException`，不写入部分字节。只修改目标数组中的这 4 个字节。

```java
byte[] data = new byte[4];
EndianUtil.putInt(data, 0, 0x01020304);           // data 变成 {1, 2, 3, 4}
EndianUtil.getInt(data, 0);                       // 0x01020304
```

### 已有类新增

#### `int TimeUtil.secondOfUtcMinute(long millis)`

返回该 UTC 分钟内的秒，0 到 59。按 floor，不是向 0 截断。`0` 是 0，`1000` 是 1，`59999` 是 59，`60000` 是 0，`-1` 是 59。不使用设备时区，不抛异常。不改变 `minuteOfUtcHour`。

```java
TimeUtil.secondOfUtcMinute(0L);     // 0
TimeUtil.secondOfUtcMinute(1000L);  // 1
TimeUtil.secondOfUtcMinute(59999L); // 59
TimeUtil.secondOfUtcMinute(-1L);    // 59
```

#### `int ColorUtil.opaque(int color)`

把 alpha 设为 255，红绿蓝不变。`opaque(0)` 是 `0xFF000000`，`opaque(0x80ABCDEF)` 是 `0xFFABCDEF`。已经不透明时返回原值。不改变 `blue` 的读取规则。

```java
ColorUtil.opaque(0);            // 0xFF000000
ColorUtil.opaque(0x80ABCDEF);   // 0xFFABCDEF
ColorUtil.blue(ColorUtil.opaque(0x000000AA)); // 170
```

#### `long ArrayUtil.sum(int[] data)`

用 long 累加 int 数组。`Integer.MAX_VALUE` 加 1 得到 `2147483648`，不会在 int 里溢出。null 或空数组抛出 `IllegalArgumentException`。不修改原数组。不改变 `max`。

```java
ArrayUtil.sum(new int[] {Integer.MAX_VALUE, 1}); // 2147483648
ArrayUtil.sum(new int[] {Integer.MIN_VALUE});    // Integer.MIN_VALUE 的 long 值
ArrayUtil.sum(new int[0]);                       // IllegalArgumentException
```

#### `int BitUtil.lowestSetBit(long value)`

返回最低的那个 1 的位号。`lowestSetBit(1)` 是 0，`lowestSetBit(8)` 是 3，`lowestSetBit(Long.MIN_VALUE)` 是 63。value 为 0 时返回 -1，不抛异常。不改变 `testBit`。

```java
BitUtil.lowestSetBit(1L);              // 0
BitUtil.lowestSetBit(8L);              // 3
BitUtil.lowestSetBit(Long.MIN_VALUE);  // 63
BitUtil.lowestSetBit(0L);              // -1
```

#### `<T> T CollectionUtil.only(List<T> list)`

返回列表里唯一的元素。list 为 null，或元素个数不是 1 时抛出 `IllegalArgumentException`。唯一元素本身是 null 时返回 null。不修改列表。`isSingleton` 的返回值不变。

```java
CollectionUtil.only(Collections.singletonList("a"));   // "a"
CollectionUtil.only(Collections.singletonList(null));  // null
CollectionUtil.only(null);                             // IllegalArgumentException
CollectionUtil.only(Arrays.asList("a", "b"));          // IllegalArgumentException
```

#### `long MathematicsUtil.addExact(long left, long right)`

返回两个 long 的精确和。结果超出 long 时抛出 `ArithmeticException`。`addExact(Long.MAX_VALUE, 1)` 和 `addExact(Long.MIN_VALUE, -1)` 都会溢出。不调用 `Math.addExact`。不改变 `signum`。

```java
MathematicsUtil.addExact(1L, 2L);            // 3
MathematicsUtil.addExact(Long.MAX_VALUE, 0L); // Long.MAX_VALUE
MathematicsUtil.addExact(Long.MAX_VALUE, 1L); // ArithmeticException
```

#### `int ObjectUtil.countNull(Object... values)`

统计参数里的 null 元素。数组本身为 null 或没有参数时返回 0；这个 null 是数组，不是元素。`countNull((Object) null)` 是 1。`countNull("a", null, "b")` 是 1。不改变 `countNonNull`。

```java
ObjectUtil.countNull((Object[]) null);     // 0
ObjectUtil.countNull((Object) null);       // 1
ObjectUtil.countNull("a", null, "b");      // 1
ObjectUtil.countNonNull("a", null);        // 1
```

#### `boolean IntervalUtil.overlaps(long leftStart, long leftEnd, long rightStart, long rightEnd)`

判断两个半开区间是否有公共点。只在端点相接时不算重叠：`[0, 2)` 与 `[2, 4)` 返回 false，`[0, 3)` 与 `[2, 4)` 返回 true。空区间不与任何区间重叠。任一边上界小于下界时抛出 `IllegalArgumentException`，不交换边界。不改变 `contains`。

```java
IntervalUtil.overlaps(0L, 2L, 2L, 4L); // false
IntervalUtil.overlaps(0L, 3L, 2L, 4L); // true
IntervalUtil.overlaps(2L, 2L, 0L, 4L); // false
IntervalUtil.overlaps(3L, 1L, 0L, 2L); // IllegalArgumentException
```

### 新类 ZoneOffsetUtil

包名 `com.henry.common.utils.zone`。把 UTC 偏移和总分钟数互转，不使用 `java.time`。东区为正。类不能实例化。`1.0.12` 没有这个类。

#### `int toTotalMinutes(String text)`

把偏移文本换成相对 UTC 的总分钟数，范围是 -1080 到 1080。

- `Z` 和 `z` 是 0。`+08:00`、`+0800` 和 `+08` 都是 480。`-05:30` 是 -330。`+18:00` 是 1080。
- 小时必须是两位，00 到 18。分钟 00 到 59。小时为 18 时分钟只能是 00。
- 不 trim。null、空串、缺少正负号、位数不对或超出范围时抛出 `IllegalArgumentException`。

```java
ZoneOffsetUtil.toTotalMinutes("Z");       // 0
ZoneOffsetUtil.toTotalMinutes("+08:00");  // 480
ZoneOffsetUtil.toTotalMinutes("+0800");   // 480
ZoneOffsetUtil.toTotalMinutes("-05:30");  // -330
ZoneOffsetUtil.toTotalMinutes("08:00");   // IllegalArgumentException
```

#### `String format(int totalMinutes)`

0 返回 `Z`。正数返回 `+HH:mm`，负数返回 `-HH:mm`。`format(480)` 是 `+08:00`，`format(-330)` 是 `-05:30`。超出 -1080 到 1080 时抛出 `IllegalArgumentException`。不改变 `toTotalMinutes`。

```java
ZoneOffsetUtil.format(0);     // "Z"
ZoneOffsetUtil.format(480);   // "+08:00"
ZoneOffsetUtil.format(-330);  // "-05:30"
ZoneOffsetUtil.format(1081);  // IllegalArgumentException
```

### 新类 RectUtil

包名 `com.henry.common.utils.rect`。半开矩形 `[left, right) × [top, bottom)`，与 `IntervalUtil` 的一维区间不同。类不能实例化。`1.0.12` 没有这个类。

#### `boolean contains(long x, long y, long left, long top, long right, long bottom)`

点落在矩形内时返回 true。x 含 left、不含 right；y 含 top、不含 bottom。宽或高为 0 时返回 false。right 小于 left，或 bottom 小于 top 时抛出 `IllegalArgumentException`，不交换边界。

```java
RectUtil.contains(0L, 0L, 0L, 0L, 2L, 3L); // true
RectUtil.contains(2L, 1L, 0L, 0L, 2L, 3L); // false
RectUtil.contains(0L, 0L, 0L, 0L, 0L, 1L); // false
```

#### `boolean intersects(long left, long top, long right, long bottom, long otherLeft, long otherTop, long otherRight, long otherBottom)`

两个半开矩形有公共点时返回 true。只在边相接时不算相交。空矩形不与任何矩形相交。任一边反向时抛出 `IllegalArgumentException`，不交换边界。不改变 `contains`。

```java
RectUtil.intersects(0L, 0L, 2L, 2L, 2L, 0L, 4L, 2L); // false
RectUtil.intersects(0L, 0L, 3L, 2L, 2L, 1L, 4L, 3L); // true
```

### 已有类新增

#### `int TimeUtil.dayOfUtcWeek(long millis)`

返回 ISO 星期，周一是 1，周日是 7。1970-01-01 是周四，所以 `dayOfUtcWeek(0)` 是 4。按 floor 取日界。`-1` 仍是周三，返回 3。不使用设备时区，不抛异常。不改变 `dayOfUtcYear`。

```java
TimeUtil.dayOfUtcWeek(0L);         // 4
TimeUtil.dayOfUtcWeek(86400000L);  // 5
TimeUtil.dayOfUtcWeek(-1L);        // 3
```

#### `int BitUtil.highestSetBit(long value)`

返回最高的那个 1 的位号。`highestSetBit(1)` 是 0，`highestSetBit(8)` 是 3，`highestSetBit(Long.MIN_VALUE)` 和 `highestSetBit(-1)` 都是 63。value 为 0 时返回 -1，不抛异常。不改变 `lowestSetBit`。

```java
BitUtil.highestSetBit(1L);              // 0
BitUtil.highestSetBit(8L);              // 3
BitUtil.highestSetBit(Long.MIN_VALUE);  // 63
BitUtil.highestSetBit(0L);              // -1
```

#### `int ColorUtil.withAlpha(int color, int alpha)`

替换 alpha，红绿蓝不变。alpha 只能是 0 到 255，否则抛出 `IllegalArgumentException`。`withAlpha(0x80ABCDEF, 0)` 是 `0x00ABCDEF`。不改变 `opaque`：`opaque` 仍会把 alpha 设成 255。

```java
ColorUtil.withAlpha(0x80ABCDEF, 0);    // 0x00ABCDEF
ColorUtil.withAlpha(0x80ABCDEF, 255);  // 0xFFABCDEF
ColorUtil.withAlpha(0, 256);           // IllegalArgumentException
```

#### `long MathematicsUtil.subtractExact(long left, long right)`

返回精确的差。`subtractExact(5, 3)` 是 2。`Long.MIN_VALUE - 1`、`Long.MAX_VALUE - -1` 和 `0 - Long.MIN_VALUE` 抛出 `ArithmeticException`。不调用 `Math.subtractExact`。不改变 `addExact`。

```java
MathematicsUtil.subtractExact(5L, 3L);            // 2
MathematicsUtil.subtractExact(Long.MIN_VALUE, 1L); // ArithmeticException
```

#### `boolean ConvertUtil.isByte(String text)`

文本能否按十进制解析成 byte。去掉首尾空白，允许 ASCII 正负号。`127` 和 `-128` 为 true，`128` 和 `-129` 为 false。null、空白、小数或十六进制为 false，不抛异常。不改变 `isShort`：`isShort("128")` 仍为 true。

```java
ConvertUtil.isByte("127");   // true
ConvertUtil.isByte("-128");  // true
ConvertUtil.isByte("128");   // false
ConvertUtil.isByte(null);    // false
```

#### `String VersionUtil.normalize(String version)`

去掉每一段的前导零。`normalize("01.002.0")` 是 `1.2.0`，`normalize("00")` 是 `0`。本来没有前导零时返回原字符串。不 trim。空白、空段、非数字或超出 long 时抛出 `IllegalArgumentException`。不改变 `patch`：`patch("1.2.03")` 仍是 3。

```java
VersionUtil.normalize("01.002.0"); // "1.2.0"
VersionUtil.normalize("1.2");      // "1.2"
VersionUtil.normalize(" ");        // IllegalArgumentException
```

#### `int QueryStringUtil.size(String query)`

返回解码后不同键的个数。重复键只算一次。null、空串、只有 `?` 或空段返回 0。`a=1&b=` 是 2，`a=1&a=2` 是 1。解码失败时异常原样抛出。不改变 `containsKey`。

```java
QueryStringUtil.size(null);       // 0
QueryStringUtil.size("a=1&b=");   // 2
QueryStringUtil.size("a=1&a=2");  // 1
```

#### `int UuidUtil.variant(String text)`

返回 UUID 变体：高位是 0 时返回 0，高两位是 `10` 时返回 2，高三位是 `110` 时返回 6，高三位是 `111` 时返回 7。全 0 的 nil UUID 返回 0。接受的输入与 `version` 相同。不合法时抛出 `IllegalArgumentException`，不 trim。不改变 `version` 和 `isNil`。

```java
UuidUtil.variant("00000000-0000-0000-0000-000000000000"); // 0
UuidUtil.variant("00000000-0000-0000-8000-000000000000"); // 2
UuidUtil.variant("00000000-0000-0000-C000-000000000000"); // 6
UuidUtil.variant(null);                                   // IllegalArgumentException
```

### 新类 PageUtil

包名 `com.henry.common.utils.page`。从 0 开始的分页。类不能实例化。`1.0.12` 没有这个类。

#### `int pageCount(int total, int pageSize)`

返回总页数。`pageCount(0, 10)` 是 0，`pageCount(10, 10)` 是 1，`pageCount(11, 10)` 是 2。total 小于 0，或 pageSize 小于等于 0 时抛出 `IllegalArgumentException`。用 long 做除法，结果落在 int 内。

```java
PageUtil.pageCount(0, 10);  // 0
PageUtil.pageCount(11, 10); // 2
PageUtil.pageCount(1, 0);   // IllegalArgumentException
```

#### `int offset(int page, int pageSize)`

返回这一页第一条的下标。页号从 0 开始。`offset(0, 10)` 是 0，`offset(2, 10)` 是 20。page 小于 0、pageSize 小于等于 0，或乘积超出 int 时抛出 `IllegalArgumentException`。不改变 `pageCount`。

```java
PageUtil.offset(0, 10);                  // 0
PageUtil.offset(2, 10);                  // 20
PageUtil.offset(Integer.MAX_VALUE, 2);   // IllegalArgumentException
```

### 新类 AspectUtil

包名 `com.henry.common.utils.aspect`。把整数宽高缩进限制框，不放大。类不能实例化。`1.0.12` 没有这个类。

#### `boolean fits(long width, long height, long maxWidth, long maxHeight)`

四个数都必须大于 0，否则抛出 `IllegalArgumentException`。宽和高都小于等于上限时返回 true。

```java
AspectUtil.fits(10L, 10L, 40L, 40L);  // true
AspectUtil.fits(100L, 50L, 40L, 40L); // false
AspectUtil.fits(0L, 1L, 1L, 1L);      // IllegalArgumentException
```

#### `long[] contain(long width, long height, long maxWidth, long maxHeight)`

已经放得下时返回原宽高，不放大。更宽时宽取最大宽，高按比例向下取整；更高时高取最大高，宽按比例向下取整。取整后另一边变成 0 时抛出 `IllegalArgumentException`。每次返回新数组。不改变 `fits`。

```java
AspectUtil.contain(10L, 10L, 40L, 40L);   // {10, 10}
AspectUtil.contain(100L, 50L, 40L, 40L);  // {40, 20}
AspectUtil.contain(50L, 100L, 40L, 40L);  // {20, 40}
AspectUtil.contain(3L, 1L, 1L, 100L);     // IllegalArgumentException
```

### 已有类新增

#### `int TimeUtil.weekOfUtcYear(long millis)`

返回 ISO 周数，1 到 53。一周从周一开始，由该周的周四决定周数。1970-01-01 是第 1 周，1970-01-05 是第 2 周。`-1` 仍是 1969-12-31，这一周的周四是 1970-01-01，所以返回 1。不使用设备时区，不抛异常。不改变 `dayOfUtcWeek`。

```java
TimeUtil.weekOfUtcYear(0L);              // 1
TimeUtil.weekOfUtcYear(4L * 86400000L);  // 2
TimeUtil.weekOfUtcYear(-1L);             // 1
```

#### `long BitUtil.rotateLeft(long value, int distance)`

循环左移。移出的高位从低位补回。distance 只取低 6 位，64 与 0 相同，-1 等于左移 63 位。`rotateLeft(1, 1)` 是 2，`rotateLeft(1, 63)` 是 `Long.MIN_VALUE`。不抛异常。不改变 `highestSetBit`。

```java
BitUtil.rotateLeft(1L, 1);   // 2
BitUtil.rotateLeft(1L, 63);  // Long.MIN_VALUE
BitUtil.rotateLeft(1L, 64);  // 1
BitUtil.rotateLeft(1L, -1);  // Long.MIN_VALUE
```

#### `int ColorUtil.grayscale(int color)`

按 `(77 * red + 150 * green + 29 * blue) / 256` 收成灰色，alpha 不变。三个权重加起来是 256，向下取整。`grayscale(0xFFFF0000)` 的红绿蓝都是 76。不改变 `red` 和 `withAlpha`。

```java
ColorUtil.grayscale(0);            // 0
ColorUtil.grayscale(0xFFFF0000);   // 0xFF4C4C4C
ColorUtil.grayscale(0x80FFFFFF);   // 0x80FFFFFF
```

#### `long MathematicsUtil.multiplyExact(long left, long right)`

返回精确的积。`multiplyExact(2, 3)` 是 6。任一乘数为 0 时返回 0。`Long.MAX_VALUE * 2` 和 `Long.MIN_VALUE * -1` 抛出 `ArithmeticException`。不调用 `Math.multiplyExact`。不改变 `subtractExact`。

```java
MathematicsUtil.multiplyExact(2L, 3L);             // 6
MathematicsUtil.multiplyExact(0L, Long.MIN_VALUE); // 0
MathematicsUtil.multiplyExact(Long.MAX_VALUE, 2L); // ArithmeticException
```

#### `boolean FractionUtil.isInteger(long numerator, long denominator)`

分母能整除分子时返回 true。`isInteger(4, 2)`、`isInteger(0, -5)` 和 `isInteger(Long.MIN_VALUE, -1)` 为 true，`isInteger(2, 4)` 为 false。分母为 0 时抛出 `IllegalArgumentException`。不要求约分结果落在 long 里。`reduce(Long.MIN_VALUE, -1)` 仍然会因为超出 long 而抛异常。

```java
FractionUtil.isInteger(4L, 2L);              // true
FractionUtil.isInteger(2L, 4L);              // false
FractionUtil.isInteger(Long.MIN_VALUE, -1L); // true
FractionUtil.isInteger(1L, 0L);              // IllegalArgumentException
```

#### `short EndianUtil.getShort(byte[] data, int offset)`

从 offset 起读 2 个字节，按大端解释成 short。`getShort(new byte[] {0, 1}, 0)` 是 1。最高字节是 `(byte) 0xff` 时结果为负。data 为 null、offset 小于 0 或剩余不足 2 字节时抛出 `IllegalArgumentException`。不修改数组。不改变 `getInt`。

```java
EndianUtil.getShort(new byte[] {0, 1}, 0);                    // 1
EndianUtil.getShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0); // -1
EndianUtil.getShort(new byte[] {1}, 0);                       // IllegalArgumentException
```

#### `int AngleUtil.opposite(int degrees)`

再转 180 度后折进 `[0, 360)`。`opposite(0)` 是 180，`opposite(180)` 是 0，`opposite(10)` 是 190。先按 long 加 180，`Integer.MIN_VALUE` 得到 52，不抛异常。不改变 `normalizeDegrees`。

```java
AngleUtil.opposite(0);                 // 180
AngleUtil.opposite(180);               // 0
AngleUtil.opposite(Integer.MIN_VALUE); // 52
```

#### `long PercentUtil.of(long percent, long amount)`

返回 amount 的 percent%。`of(25, 200)` 是 50，`of(100, 5)` 是 5，`of(-25, 8)` 是 -2。不能被 100 整除，或结果超出 long 时抛出 `IllegalArgumentException`，不四舍五入。不改变 `percent` 和 `basisPoints`。

```java
PercentUtil.of(25L, 200L);            // 50
PercentUtil.of(-25L, 8L);             // -2
PercentUtil.of(1L, 3L);               // IllegalArgumentException
PercentUtil.of(200L, Long.MAX_VALUE); // IllegalArgumentException
```

### 新类 AlignUtil

包名 `com.henry.common.utils.align`。把整数对齐到正的 2 的幂。类不能实例化。`1.0.12` 没有这个类。

#### `long alignDown(long value, long alignment)`

向下对齐，结果是不大于 value 的最大倍数。`alignDown(0, 8)` 是 0，`alignDown(9, 8)` 是 8，`alignDown(-1, 8)` 是 -8。已经对齐时返回原值。alignment 不是正的 2 的幂时抛出 `IllegalArgumentException`。

```java
AlignUtil.alignDown(9L, 8L);  // 8
AlignUtil.alignDown(-1L, 8L); // -8
AlignUtil.alignDown(8L, 6L);  // IllegalArgumentException
```

#### `long alignUp(long value, long alignment)`

向上对齐，结果是不小于 value 的最小倍数。`alignUp(1, 8)` 是 8，`alignUp(-1, 8)` 是 0。已经对齐时返回原值。加法溢出时抛出 `ArithmeticException`，例如 `alignUp(Long.MAX_VALUE, 2)`。不改变 `alignDown`。

```java
AlignUtil.alignUp(1L, 8L);              // 8
AlignUtil.alignUp(-1L, 8L);             // 0
AlignUtil.alignUp(Long.MAX_VALUE, 2L);  // ArithmeticException
```

### 新类 BomUtil

包名 `com.henry.common.utils.bom`。只识别开头的字节序标记，不解码正文。类不能实例化。`1.0.12` 没有这个类。

#### `int length(byte[] data)`

返回 BOM 字节数。UTF-8 是 3，UTF-16 是 2，UTF-32 是 4。没有 BOM 时返回 0。`FF FE 00 00` 按 UTF-32LE 算 4，不是 UTF-16LE。data 为 null 时抛出 `IllegalArgumentException`。空数组返回 0。不修改数组。

```java
BomUtil.length(new byte[] {(byte) 0xef, (byte) 0xbb, (byte) 0xbf}); // 3
BomUtil.length(new byte[] {(byte) 0xff, (byte) 0xfe, 0x00, 0x00});  // 4
BomUtil.length(new byte[] {0x41});                                  // 0
BomUtil.length(null);                                               // IllegalArgumentException
```

#### `String charset(byte[] data)`

返回 `UTF-8`、`UTF-16LE`、`UTF-16BE`、`UTF-32LE` 或 `UTF-32BE`。没有 BOM 时返回空串。规则与 `length` 相同。不修改数组。

```java
BomUtil.charset(new byte[] {(byte) 0xef, (byte) 0xbb, (byte) 0xbf}); // "UTF-8"
BomUtil.charset(new byte[] {(byte) 0xff, (byte) 0xfe});              // "UTF-16LE"
BomUtil.charset(new byte[] {0x41});                                  // ""
```

### 已有类新增

#### `int TimeUtil.quarterOfUtcYear(long millis)`

返回 UTC 年的季度，1 到 4。1 月到 3 月是 1，10 月到 12 月是 4。`0` 是 1970-01-01，返回 1。`-1` 是 1969-12-31，返回 4。不使用设备时区，不抛异常。不改变 `dayOfUtcMonth` 和 `weekOfUtcYear`。

```java
TimeUtil.quarterOfUtcYear(0L);               // 1
TimeUtil.quarterOfUtcYear(90L * 86400000L);  // 2
TimeUtil.quarterOfUtcYear(-1L);              // 4
```

#### `long BitUtil.rotateRight(long value, int distance)`

循环右移。移出的低位从高位补回。distance 只取低 6 位。`rotateRight(1, 1)` 是 `Long.MIN_VALUE`。不抛异常。不改变 `rotateLeft`。

```java
BitUtil.rotateRight(1L, 1);               // Long.MIN_VALUE
BitUtil.rotateRight(Long.MIN_VALUE, 1);   // 1L << 62
BitUtil.rotateRight(1L, 64);              // 1
```

#### `int ColorUtil.invert(int color)`

反转红绿蓝，alpha 不变。`invert(0)` 是 `0x00FFFFFF`，`invert(0x80FF0000)` 是 `0x8000FFFF`。不改变 `red` 和 `grayscale`。

```java
ColorUtil.invert(0);            // 0x00FFFFFF
ColorUtil.invert(0x80FF0000);   // 0x8000FFFF
```

#### `int ArrayUtil.count(int[] data, int value)`

统计等于 value 的元素个数。null 抛出 `IllegalArgumentException`。空数组返回 0。不修改原数组。不改变 `sum`。

```java
ArrayUtil.count(new int[] {1, 1, 2}, 1); // 2
ArrayUtil.count(new int[0], 0);          // 0
ArrayUtil.count(null, 0);                // IllegalArgumentException
```

#### `long MathematicsUtil.negateExact(long value)`

返回相反数。`negateExact(0)` 是 0，`negateExact(-5)` 是 5。`Long.MIN_VALUE` 抛出 `ArithmeticException`。不调用 `Math.negateExact`。`abs(Long.MIN_VALUE)` 仍抛出 `IllegalArgumentException`。

```java
MathematicsUtil.negateExact(-5L);          // 5
MathematicsUtil.negateExact(Long.MIN_VALUE); // ArithmeticException
```

#### `int ObjectUtil.firstNullIndex(Object... values)`

返回第一个 null 元素的下标，没有时返回 -1。数组本身为 null 或没有参数时返回 -1。`firstNullIndex((Object) null)` 是 0。不改变 `countNull`。

```java
ObjectUtil.firstNullIndex("a", null, "b"); // 1
ObjectUtil.firstNullIndex((Object) null);  // 0
ObjectUtil.firstNullIndex("a");            // -1
```

#### `int PageUtil.pageOf(int index, int pageSize)`

返回下标所在的页号，从 0 开始。`pageOf(9, 10)` 是 0，`pageOf(10, 10)` 是 1。index 小于 0 或 pageSize 小于等于 0 时抛出 `IllegalArgumentException`。不改变 `offset`。

```java
PageUtil.pageOf(9, 10);  // 0
PageUtil.pageOf(10, 10); // 1
PageUtil.pageOf(-1, 10); // IllegalArgumentException
```

#### `void EndianUtil.putShort(byte[] data, int offset, short value)`

把 short 的低 16 位按大端写入 2 个字节。`0x0102` 写成 `01 02`，`-1` 写成 `FF FF`。越界或 data 为 null 时抛出 `IllegalArgumentException`，不写入部分字节。不改变 `getShort` 的读取规则。

```java
byte[] data = new byte[2];
EndianUtil.putShort(data, 0, (short) 0x0102); // data 变成 {1, 2}
EndianUtil.getShort(data, 0);                 // 0x0102
```

## 1.0.12 新增

下面的类和方法从 `1.0.12` 起可以通过 JitPack 使用。`1.0.11` 没有它们，不能通过 `CommonUtils:1.0.11` 调用。`1.0.11` 已有方法的签名和返回值没有改。这一节收录 2026-12-02 至 2026-12-14 加到 main 上的全部 API。

这一节的目录：

- 新类 `IbanUtil`：`isValid`、`normalize`
- 新类 `MediaTypeUtil`：`parse`、`matches`
- `StringUtil.padEnd`
- `ArrayUtil.startsWith(Object[], Object[])`
- `BytesUtil.contains(byte[], byte[])`
- `CollectionUtil.lastIndexOf(List, Object)`
- `TimeUtil.endOfUtcWeek`
- `EmailUtil.local`
- `ObjectUtil.allNonNull`
- `HexUtil.encodeUpper`
- 新类 `BicUtil`：`isValid`、`normalize`
- 新类 `GeoUtil`：`isValid`、`distanceMeters`
- `ObjectUtil.anyNonNull`
- `TimeUtil.startOfUtcMonth`、`TimeUtil.endOfUtcMonth`
- `FileUtil.stripTrailingSeparators`
- `IpUtil.isDocumentation`
- `RegexUtil.countMatches`
- `VersionUtil.isAtLeast`
- `MathematicsUtil.nextPowerOfTwo`
- 新类 `CidrUtil`：`isValid`、`contains`
- 新类 `DurationUtil`：`format`、`parse`
- `TimeUtil.startOfUtcYear`、`TimeUtil.endOfUtcYear`
- `ArrayUtil.reverse`
- `BytesUtil.equals`
- `ObjectUtil.anyNull`
- `VersionUtil.isAtMost`
- `IpUtil.isCarrierGradeNat`
- `RegexUtil.findAll`
- 新类 `RomanUtil`：`toRoman`、`parse`
- 新类 `GtinUtil`：`isValid`、`checkDigit`
- `NamingUtil.toDotCase`
- `ColorUtil.toRgbHex`
- `MacUtil.isMulticast`
- `UuidUtil.version`
- `IsbnUtil.toIsbn10`
- `TimeUtil.lengthOfUtcMonth`
- `MathematicsUtil.isPrime`
- `MediaTypeUtil.parameter`
- 新类 `Ipv6Util`：`isIpv6`、`normalize`
- 新类 `Base58Util`：`encode`、`decode`
- `IpUtil.isUnspecified`
- `TimeUtil.lengthOfUtcYear`
- `MathematicsUtil.floorMod`
- `ArrayUtil.equals(int[], int[])`
- `MacUtil.isLocallyAdministered`
- `ConvertUtil.isShort`
- `UuidUtil.isNil`
- `FileUtil.toSlash`
- 新类 `UlidUtil`：`random`、`isValid`
- 新类 `E164Util`：`isValid`、`digits`
- `VersionUtil.major`
- `MathematicsUtil.ceilDiv`
- `TimeUtil.dayOfUtcMonth`
- `ColorUtil.alpha`
- `ObjectUtil.allNull`
- `FileUtil.hasTrailingSeparator`
- `CollectionUtil.reversed`
- `RegexUtil.quote`
- 新类 `MoneyUtil`：`toMinor`、`fromMinor`
- 新类 `BitUtil`：`testBit`、`setBit`
- `TimeUtil.dayOfUtcYear`
- `ColorUtil.red`
- `VersionUtil.minor`
- `BytesUtil.xor`
- `Ipv6Util.isLoopback`
- `CollectionUtil.disjoint`
- `FileUtil.isHiddenName`
- `QueryStringUtil.get`
- 新类 `PercentUtil`：`percent`、`basisPoints`
- 新类 `IntervalUtil`：`contains`、`length`
- `TimeUtil.hourOfUtcDay`
- `ColorUtil.green`
- `BitUtil.clearBit`
- `Ipv6Util.isUnspecified`
- `ArrayUtil.min`
- `VersionUtil.patch`
- `QueryStringUtil.containsKey`
- `EmailUtil.normalize`

### 新类 IbanUtil

包名 `com.henry.common.utils.iban`。按 ISO 13616 的字符结构和 ISO 7064 MOD-97-10 校验 IBAN，不登记各国长度。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。

#### `boolean isValid(String text)`

判断文本是不是结构合法且校验位正确的 IBAN。

- 不 trim。开头或结尾是空格、制表符或其他 `Character.isWhitespace` 空白时返回 false。
- 只忽略中间的空格 U+0020。制表符、换行、不间断空格 U+00A0 都不是分隔符。
- 去掉中间空格后转成大写再校验。长度必须是 15 到 34。前 2 位是 `A-Z`，接着 2 位是 `0-9`，其余是 `A-Z` 或 `0-9`。
- 校验时把前 4 个字符移到末尾，`A=10` 到 `Z=35`，按 MOD-97-10 逐位取模，余数为 1 才算合法。
- null、空串、只含空白、非法字符、长度不对或校验失败时返回 false，不抛异常。
- 大小写不敏感。不解析 BIC，不访问网络。

```java
IbanUtil.isValid("GB82WEST12345698765432");           // true
IbanUtil.isValid("GB82 WEST 1234 5698 7654 32");      // true
IbanUtil.isValid("gb82west12345698765432");           // true
IbanUtil.isValid("NO9386011117947");                  // true，15 位
IbanUtil.isValid("ZZ64AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"); // true，34 位
IbanUtil.isValid(null);                               // false
IbanUtil.isValid("");                                 // false
IbanUtil.isValid("   ");                              // false
IbanUtil.isValid(" GB82WEST12345698765432");          // false
IbanUtil.isValid("GB82WEST12345698765432 ");          // false
IbanUtil.isValid("GB82\tWEST12345698765432");         // false
IbanUtil.isValid("GB82WEST12345698765433");           // false，校验失败
IbanUtil.isValid("GB82WEST123456");                   // false，长度不够
```

#### `String normalize(String text)`

仅当 `isValid` 为 true 时，返回去掉空格后的大写 IBAN。否则抛出 `IllegalArgumentException`，不返回残缺结果。不改变 `isValid`。

```java
IbanUtil.normalize("gb82 west 1234 5698 7654 32"); // "GB82WEST12345698765432"
IbanUtil.normalize("NO93 8601 1117 947");          // "NO9386011117947"
IbanUtil.isValid("GB82WEST12345698765433");        // false
IbanUtil.normalize("GB82WEST12345698765433");      // 抛出 IllegalArgumentException
IbanUtil.normalize(null);                          // 抛出 IllegalArgumentException
```

### 新类 MediaTypeUtil

包名 `com.henry.common.utils.mediatype`。解析 HTTP Content-Type / media type 的 type/subtype。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。

#### `String parse(String header)`

从类似 `application/json; charset=UTF-8` 的文本取出 type/subtype，返回小写 `type/subtype`，去掉参数。

- type 和 subtype 必须是非空的 RFC 7230 token：ASCII 字母、数字，以及 `! # $ % & ' * + - . ^ _ | ~` 和反引号。`*` 也是 token，所以 `*/*` 和 `application/*` 可以解析。本类不做通配匹配。
- type 与 subtype 之间必须是单个 `/`，斜杠两侧不能有空白。
- subtype 之后可以结束，也可以先写可选空白再写 `;`。`;` 之后的参数不校验，直接忽略。
- 空白按 `Character.isWhitespace` 判断，与 `StringUtil.isBlank` 相同。不间断空格 U+00A0 不是空白。
- 不 trim。整个 header 以空白开头或结尾时返回 `""`。type 或 subtype 内部的空白不删除，直接判为非法。
- null、空串、只含空白、缺少斜杠、空 type/subtype、非法字符、斜杠两侧有空白、只有参数时返回 `""`，不抛异常，也不返回残缺结果。
- 字母大小写不敏感，返回值一律小写。

```java
MediaTypeUtil.parse("application/json; charset=UTF-8"); // "application/json"
MediaTypeUtil.parse("Application/JSON");                // "application/json"
MediaTypeUtil.parse("application/vnd.api+json");        // "application/vnd.api+json"
MediaTypeUtil.parse("*/*");                             // "*/*"
MediaTypeUtil.parse("application/*");                   // "application/*"
MediaTypeUtil.parse(null);                              // ""
MediaTypeUtil.parse("");                                // ""
MediaTypeUtil.parse(" ");                               // ""
MediaTypeUtil.parse(" application/json");               // ""
MediaTypeUtil.parse("application/json ");               // ""
MediaTypeUtil.parse("application /json");               // ""
MediaTypeUtil.parse("application/ json");               // ""
MediaTypeUtil.parse("application/json/extra");          // ""
MediaTypeUtil.parse("; charset=utf-8");                 // ""
```

#### `boolean matches(String header, String expected)`

两侧都调用 `parse`。任一侧结果是空串时返回 false。解析后的 type/subtype 完全相等才返回 true。不做通配符匹配，`text/*` 不等于 `text/plain`。不改变 `parse`。

```java
MediaTypeUtil.matches("Application/JSON; charset=UTF-8", "application/json"); // true
MediaTypeUtil.matches("text/*", "TEXT/*");                                    // true
MediaTypeUtil.matches("text/*", "text/plain");                                // false
MediaTypeUtil.matches("application/*", "application/json");                   // false
MediaTypeUtil.matches(null, "text/plain");                                    // false
MediaTypeUtil.matches("text/plain", "text/plain ");                           // false
```

### StringUtil 新增

已有的 `padStart` 没有变化。

#### `String padEnd(String text, int minLength, char padChar)`

在 text 右侧补 `padChar`，直到长度达到 `minLength`。规则与 `padStart` 对称。

- `text` 为 null 时返回 null，不抛异常。`minLength` 为负数时也是这样。
- `text` 不是 null 且 `minLength < 0` 时抛出 `IllegalArgumentException`。
- `text.length() >= minLength` 时返回原来的字符串。不 trim，也不修改 `padStart`。

```java
StringUtil.padEnd(null, 4, '0');   // null
StringUtil.padEnd(null, -1, '0');  // null
StringUtil.padEnd("abc", 5, '0');  // "abc00"
StringUtil.padEnd("abc", 3, '0');  // "abc"
StringUtil.padEnd("abc", 2, '0');  // "abc"
StringUtil.padEnd("", 2, 'x');     // "xx"
StringUtil.padEnd(" a", 4, '0');   // " a00"
StringUtil.padEnd("abc", -1, '0'); // 抛出 IllegalArgumentException
StringUtil.padStart("abc", 5, '0'); // "00abc"
```

### ArrayUtil 新增

已有的 `startsWith(int[], int[])` 和 `endsWith(Object[], Object[])` 没有改行为。

#### `boolean startsWith(Object[] data, Object[] prefix)`

判断对象数组是否以前缀开头。补上 `startsWith(int[], int[])` 和 `endsWith(Object[], Object[])` 之间的缺口。

- `data` 或 `prefix` 为 null 时返回 false。
- `prefix` 为空数组且 `data` 不是 null 时返回 true，包括 `data` 也是空数组。
- 前缀比原数组长时返回 false。不修改入参。
- 元素比较与 `endsWith(Object[], Object[])`、`indexOf(Object[], Object)` 相同：两端都为 null 算匹配，否则用 `equals`。元素本身是数组时只按引用相等，不做深比较。
- `startsWith(null, null)` 会同时匹配 `int[]` 和 `Object[]`。调用处要把 null 转成 `(int[])` 或 `(Object[])`。

```java
ArrayUtil.startsWith(new Object[] {null, "b", "a"}, new Object[] {null, "b"}); // true
ArrayUtil.startsWith(new Object[] {"a"}, new Object[0]);                       // true
ArrayUtil.startsWith(new Object[0], new Object[0]);                            // true
ArrayUtil.startsWith((Object[]) null, (Object[]) null);                        // false
ArrayUtil.startsWith((int[]) null, (int[]) null);                              // false
ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {1, 2});                   // true
ArrayUtil.startsWith(new String[] {"A", "b"}, new Object[] {"a"});             // false
```

### BytesUtil 新增

已有的 `contains(byte[], byte)` 和 `indexOf(byte[], byte[])` 没有变化。

#### `boolean contains(byte[] data, byte[] pattern)`

判断 byte 数组是否包含一段字节。

- `data` 或 `pattern` 为 null 时返回 false。
- `pattern` 为空数组且 `data` 不是 null 时返回 true，包括 `data` 也是空数组。
- 其余情况等价于 `indexOf(data, pattern) >= 0`。`(byte) 0xff` 与 `(byte) -1` 相同。不修改入参。

```java
byte[] data = new byte[] {1, 2, 3, 2, 3};
BytesUtil.contains(data, new byte[] {2, 3});                 // true
BytesUtil.contains(data, new byte[] {3, 4});                 // false
BytesUtil.contains(new byte[] {1}, new byte[0]);             // true
BytesUtil.contains((byte[]) null, new byte[] {1});           // false
BytesUtil.contains(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}); // true
BytesUtil.contains(data, (byte) 2);                          // true
```

### CollectionUtil 新增

已有的 `indexOf(List, Object)` 没有变化。

#### `int lastIndexOf(List<?> data, Object value)`

返回 value 在列表中最后一次出现的下标。规则与 `indexOf(List, Object)` 对称，从末尾往前找。

- `data` 为 null 或未找到时返回 -1，不抛异常。
- `value` 允许为 null。列表里的 null 元素与 `value == null` 算匹配。
- 其他元素用 `value.equals(item)`。不修改列表，也不修改 `indexOf`。

```java
List<String> data = Arrays.asList("a", null, "b", "a", null);
CollectionUtil.lastIndexOf(data, "a");  // 3
CollectionUtil.lastIndexOf(data, null); // 4
CollectionUtil.indexOf(data, "a");      // 0
CollectionUtil.lastIndexOf(null, "a");  // -1
CollectionUtil.lastIndexOf(data, "c");  // -1
```

### TimeUtil 新增

已有的 `startOfUtcWeek`、`endOfUtcDay` 和 `endOfUtcHour` 没有变化。

#### `long endOfUtcWeek(long millis)`

返回 millis 所在 ISO 周的周日 23:59:59.999 UTC。一周从周一开始。结果等于 `startOfUtcWeek(millis) + 604799999`。不使用设备时区。

- `startOfUtcWeek` 溢出，或终点无法用 long 表示时，抛出 `ArithmeticException`。溢出检测与 `endOfUtcDay`、`endOfUtcHour` 相同。
- 1970-01-01 属于从 1969-12-29 开始的那一周，该周终点是 1970-01-04 23:59:59.999 UTC，也就是 `345599999`。

```java
TimeUtil.endOfUtcWeek(0L);             // 345599999
TimeUtil.endOfUtcWeek(-1L);            // 345599999
TimeUtil.endOfUtcWeek(-259200000L);    // 345599999
TimeUtil.endOfUtcWeek(-259200001L);    // -259200001
TimeUtil.endOfUtcWeek(345600000L);     // 950399999，1970-01-05 那一周的周日终点
TimeUtil.endOfUtcWeek(Long.MAX_VALUE); // 抛出 ArithmeticException
TimeUtil.endOfUtcWeek(Long.MIN_VALUE); // 抛出 ArithmeticException
TimeUtil.startOfUtcWeek(0L);           // -259200000，原方法不变
```

### EmailUtil 新增

已有的 `isValid` 和 `domain` 没有变化。

#### `String local(String email)`

仅当 `isValid` 为 true 时，返回 `@` 之前的原文，保留大小写。否则返回 `""`。不抛异常，也不 trim。不修改 `isValid` 和 `domain`。

```java
EmailUtil.local("User+tag@Example.COM"); // "User+tag"
EmailUtil.local("A@B.C");                // "A"
EmailUtil.domain("User+tag@Example.COM"); // "Example.COM"
EmailUtil.local(null);                   // ""
EmailUtil.local(" a@b.c");               // ""
EmailUtil.local("not-an-email");         // ""
EmailUtil.local("a@localhost");          // ""
```

### ObjectUtil 新增

已有的 `countNonNull` 和 `firstNonNull` 没有变化。

#### `boolean allNonNull(Object... values)`

全部元素都不是 null 时返回 true。任一元素为 null 时返回 false。

- `values` 本身为 null，或没有参数时返回 true。空集合上每个元素都不是 null。
- `allNonNull(null)` 里的 null 是数组本身，返回 true。要表示单个 null 元素，写成 `allNonNull((Object) null)`，返回 false。

```java
ObjectUtil.allNonNull("a", "b");        // true
ObjectUtil.allNonNull();                // true
ObjectUtil.allNonNull((Object[]) null); // true
ObjectUtil.allNonNull((Object) null);   // false
ObjectUtil.allNonNull("a", null);       // false
ObjectUtil.allNonNull("");              // true
```

### HexUtil 新增

已有的 `encode`、`decode` 和 `isHex` 没有变化。`decode` 仍然同时接受大小写。

#### `String encodeUpper(byte[] data)`

把字节数组编成大写十六进制。规则与 `encode` 相同，但字母是 `A-F`。每个字节两个字符，不带 `0x` 前缀。

- `data` 为 null 或长度为 0 时返回空串。

```java
HexUtil.encodeUpper(null);                              // ""
HexUtil.encodeUpper(new byte[0]);                       // ""
HexUtil.encodeUpper(new byte[] {0x0f, (byte) 0xff});    // "0FFF"
HexUtil.encode(new byte[] {0x0f, (byte) 0xff});         // "0fff"
HexUtil.decode("0FFF");                                 // {0x0f, (byte) 0xff}
```

### 新类 BicUtil

包名 `com.henry.common.utils.bic`。按 ISO 9362 的 8 位或 11 位字符布局校验 SWIFT BIC，并采用 SWIFT 对地点码的限制。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。不解析 IBAN，也不调用 `IbanUtil`。

#### `boolean isValid(String text)`

判断文本是不是结构合法的 SWIFT BIC。

- 不 trim。开头或结尾是空格、制表符或其他 `Character.isWhitespace` 空白时返回 false。
- 只忽略中间的空格 U+0020。制表符、换行、不间断空格 U+00A0 都不是分隔符。
- 去掉中间空格后转成大写。长度必须是 8 或 11。
- 前 4 位是机构码 `A-Z`，接着 2 位是国家码 `A-Z`，再 2 位是地点码。地点码是字母或数字，但第一位不能是 `0` 或 `1`。
- 地点码第二位是 `0`（测试 BIC）或 `1`（未连接 SWIFT）仍然合法。
- 11 位时末 3 位是分行码，字母或数字均可。`XXX` 不会被单独拒绝。8 位形式不会自动补成 `XXX`。
- 国家码只检查是两个字母，不查 ISO 3166 代码表，也不访问 SWIFT 名册。
- null、空串、只含空白、非法字符或结构不对时返回 false，不抛异常。大小写不敏感。

```java
BicUtil.isValid("DEUTDEFF");                 // true
BicUtil.isValid("deut de ff");               // true
BicUtil.isValid("DEUTDEFF500");              // true
BicUtil.isValid("DEUTDEFFXXX");              // true
BicUtil.isValid("CHASUS33");                 // true
BicUtil.isValid("DEUTDEA0");                 // true，测试 BIC 仍算结构合法
BicUtil.isValid("DEUTDEA1");                 // true，未连接 SWIFT 仍算结构合法
BicUtil.isValid("DEUTDFFF");                 // true，不查 ISO 3166
BicUtil.isValid("DEUTDE0F");                 // false，地点码以 0 开头
BicUtil.isValid("DEUTDE1F");                 // false，地点码以 1 开头
BicUtil.isValid("GB82WEST12345698765432");   // false，这不是 BIC
BicUtil.isValid(null);                       // false
BicUtil.isValid("");                         // false
BicUtil.isValid(" DEUTDEFF");                // false
BicUtil.isValid("DEUTDEFF ");                // false
BicUtil.isValid("DEUT\tDEFF");               // false
```

#### `String normalize(String text)`

仅当 `isValid` 为 true 时，返回去掉空格后的大写 BIC。8 位保持 8 位，不补 `XXX`。否则抛出 `IllegalArgumentException`，不返回残缺结果。不改变 `isValid`。

```java
BicUtil.normalize("deut de ff");       // "DEUTDEFF"
BicUtil.normalize("deut de ff xxx");   // "DEUTDEFFXXX"
BicUtil.normalize("DEUTDEFF");         // "DEUTDEFF"
BicUtil.isValid("DEUTDE0F");           // false
BicUtil.normalize("DEUTDE0F");         // 抛出 IllegalArgumentException
BicUtil.normalize(null);               // 抛出 IllegalArgumentException
```

### 新类 GeoUtil

包名 `com.henry.common.utils.geo`。判断纬度、经度是否在闭区间内，并用固定平均地球半径计算大圆距离。半径是 6371000 米，不是 WGS84 椭球半径 6378137。不加新依赖，不使用 Android API，也不使用 `java.time`。类不能实例化。`1.0.11` 没有这个类。

#### `boolean isValid(double latitude, double longitude)`

纬度必须在 -90 到 90，经度必须在 -180 到 180，端点都合法。

- `NaN`、正无穷和负无穷都不合法。`-0.0` 与 `0.0` 都合法。
- 不抛异常。

```java
GeoUtil.isValid(0.0, 0.0);             // true
GeoUtil.isValid(90.0, 180.0);          // true
GeoUtil.isValid(-90.0, -180.0);        // true
GeoUtil.isValid(-0.0, -0.0);           // true
GeoUtil.isValid(90.0000001, 0.0);      // false
GeoUtil.isValid(0.0, 180.0000001);     // false
GeoUtil.isValid(0.0, Double.NaN);      // false
GeoUtil.isValid(Double.POSITIVE_INFINITY, 0.0); // false
```

#### `double distanceMeters(double latitude1, double longitude1, double latitude2, double longitude2)`

返回两点的大圆距离，单位米。使用 haversine 公式和半径 6371000 米。结果是平均球面上的最短弧长，不是路面距离，也不考虑海拔。

- 合法输入的结果在 0 到 π×6371000（约 20015086.796 米）之间，不会变成 `NaN` 或无穷。
- 同一坐标返回精确的 `0.0`。纬度恰好同为 90，或恰好同为 -90 时，忽略经度并返回精确的 `0.0`。
- 经度差先折进 [-180, 180]。经度 180 与 -180 在相同纬度上的距离是精确的 `0.0`。
- 其他结果是 double，可能有舍入误差。赤道上 1 度大约是 111194.927 米。
- 任一坐标不能通过 `isValid` 时抛出 `IllegalArgumentException`。不改变 `isValid`。

```java
GeoUtil.distanceMeters(0.0, 0.0, 0.0, 0.0);           // 0.0
GeoUtil.distanceMeters(90.0, 0.0, 90.0, 180.0);       // 0.0，同一北极点
GeoUtil.distanceMeters(0.0, 180.0, 0.0, -180.0);      // 0.0
GeoUtil.distanceMeters(0.0, 0.0, 0.0, 1.0);           // 约 111194.927
GeoUtil.distanceMeters(0.0, 0.0, 0.0, 180.0);         // 约 20015086.796
GeoUtil.distanceMeters(39.9042, 116.4074, 31.2304, 121.4737); // 约 1067310.171
GeoUtil.distanceMeters(91.0, 0.0, 0.0, 0.0);          // 抛出 IllegalArgumentException
GeoUtil.isValid(91.0, 0.0);                           // false
```

### ObjectUtil 新增

已有的 `allNonNull`、`countNonNull` 和 `firstNonNull` 没有变化。

#### `boolean anyNonNull(Object... values)`

至少有一个元素不是 null 时返回 true。这是存在判断，和 `allNonNull` 的全称判断相反。

- `values` 本身为 null，或没有参数时返回 false。空集合上不存在非 null 元素。
- `anyNonNull(null)` 里的 null 是数组本身，返回 false。`allNonNull(null)` 仍然返回 true。
- 要表示单个 null 元素，写成 `anyNonNull((Object) null)`，返回 false。
- 空串和数值 0 都不是 null，返回 true。
- 数组本身为 null 时，`anyNonNull` 为 true 当且仅当 `countNonNull` 大于 0。

```java
ObjectUtil.anyNonNull("a", null);        // true
ObjectUtil.anyNonNull("");               // true
ObjectUtil.anyNonNull();                 // false
ObjectUtil.anyNonNull((Object[]) null);  // false
ObjectUtil.anyNonNull((Object) null);    // false
ObjectUtil.anyNonNull(null, null);       // false
ObjectUtil.allNonNull((Object[]) null);  // true，全称与存在不同
ObjectUtil.countNonNull(null, "a");      // 1
```

### TimeUtil 新增

已有的 `startOfUtcDay`、`endOfUtcDay`、`startOfUtcWeek` 和 `endOfUtcWeek` 没有变化。

#### `long startOfUtcMonth(long millis)`

返回 millis 所在 UTC 月 1 日 00:00:00.000 的毫秒值。

- 日历是 proleptic Gregorian，按 400 年置闰规则向两侧延伸，没有 1582 年的儒略历切换。
- 一天固定 86400000 毫秒，日界与 `startOfUtcDay` 相同，是 floor 而不是向 0 截断。不使用设备时区，不考虑闰秒，也不使用 `java.time`。
- 月起点无法用 long 表示时抛出 `ArithmeticException`。

#### `long endOfUtcMonth(long millis)`

返回该 UTC 月的最后一毫秒，也就是下月 1 日 00:00:00.000 的前一毫秒。

- 先调用 `startOfUtcMonth`。月起点溢出时，本方法也抛出 `ArithmeticException`，即使该月终点本身落在 long 范围内。这与 `endOfUtcDay`、`endOfUtcWeek` 先求起点的做法一致。
- 下月起点无法用 long 表示时同样抛出 `ArithmeticException`。
- 1970-02 有 28 天，1972-02 有 29 天，1900-02 有 28 天。

```java
TimeUtil.startOfUtcMonth(0L);                 // 0
TimeUtil.endOfUtcMonth(0L);                   // 2678399999，1970-01-31 23:59:59.999 UTC
TimeUtil.startOfUtcMonth(2678400000L);        // 2678400000，1970-02-01
TimeUtil.endOfUtcMonth(2678400000L);          // 5097599999，1970-02 不是闰月
TimeUtil.endOfUtcMonth(68169600000L);         // 68255999999，1972-02-29 仍在该闰月
TimeUtil.startOfUtcMonth(-1L);                // -2678400000，1969-12-01
TimeUtil.endOfUtcMonth(-1L);                  // -1
TimeUtil.startOfUtcMonth(-2203977600000L);    // -2206310400000，1900-02 不是闰月
TimeUtil.endOfUtcMonth(951782400000L);        // 951868799999，2000-02 是闰月
TimeUtil.startOfUtcMonth(Long.MAX_VALUE);     // 9223372035446400000
TimeUtil.endOfUtcMonth(Long.MAX_VALUE);       // 抛出 ArithmeticException
TimeUtil.startOfUtcMonth(-9223372035619200000L); // 抛出 ArithmeticException，该月起点放不进 long
TimeUtil.endOfUtcMonth(-9223372035619200000L);   // 抛出 ArithmeticException
TimeUtil.startOfUtcMonth(Long.MIN_VALUE);     // 抛出 ArithmeticException
TimeUtil.endOfUtcWeek(0L);                    // 345599999，原方法不变
```

### FileUtil 新增

已有的 `getParent`、`join` 和 `isAbsolute` 没有变化。

#### `String stripTrailingSeparators(String pathOrName)`

去掉路径末尾连续的 `/` 和 `\`。不访问磁盘，也不解析 `.` 和 `..`。

- null、空串或只含空白时返回空串。空白规则与 `getExtension` 相同，其余文本不 trim。
- 开头的分隔符保留。`/foo/` 得到 `/foo`。
- 整个文本都是分隔符时保留第一个字符。`/` 和 `///` 得到 `/`，`\\` 得到 `\`。
- 末尾不是分隔符时返回原字符串，包括末尾空格。
- `join("/", "bar")` 仍然得到 `bar`。

```java
FileUtil.stripTrailingSeparators(null);        // ""
FileUtil.stripTrailingSeparators(" \t");       // ""
FileUtil.stripTrailingSeparators("foo/bar/");  // "foo/bar"
FileUtil.stripTrailingSeparators("foo/bar\\"); // "foo/bar"
FileUtil.stripTrailingSeparators("/foo/");     // "/foo"
FileUtil.stripTrailingSeparators("/");         // "/"
FileUtil.stripTrailingSeparators("///");       // "/"
FileUtil.stripTrailingSeparators("\\\\");      // "\\"
FileUtil.stripTrailingSeparators("foo/ ");     // "foo/ "
FileUtil.stripTrailingSeparators(" foo/");     // " foo"
FileUtil.join("/", "bar");                     // "bar"
FileUtil.getParent("foo/bar/");                // "foo"
FileUtil.isAbsolute("/");                      // true
```

### IpUtil 新增

已有的 `isIpv4`、`isPrivate`、`isLoopback`、`toLong` 和 `fromLong` 没有变化。

#### `boolean isDocumentation(String text)`

判断文本是不是 RFC 5737 文档用 IPv4。只认 `192.0.2.0/24`、`198.51.100.0/24` 和 `203.0.113.0/24`，含每段的网络地址和广播地址。

- 必须先通过 `isIpv4`：无前导零，不 trim，不接受 IPv6。非法文本返回 false，不抛异常。
- `192.168.0.1` 仍由 `isPrivate` 判断，不是文档地址。`192.0.2.1` 不是私网地址。

```java
IpUtil.isDocumentation("192.0.2.0");      // true
IpUtil.isDocumentation("192.0.2.1");      // true
IpUtil.isDocumentation("192.0.2.255");    // true
IpUtil.isDocumentation("198.51.100.10");  // true
IpUtil.isDocumentation("203.0.113.255");  // true
IpUtil.isDocumentation("192.0.3.1");      // false
IpUtil.isDocumentation("192.168.0.1");    // false
IpUtil.isDocumentation("10.0.0.1");       // false
IpUtil.isDocumentation("192.00.2.1");     // false
IpUtil.isDocumentation(" 192.0.2.1");     // false
IpUtil.isDocumentation(null);             // false
IpUtil.isPrivate("192.0.2.1");            // false
IpUtil.isIpv4("192.0.2.1");               // true
```

### RegexUtil 新增

已有的 `matches`、`findFirst`、`replaceAll` 和 `split` 没有变化。

#### `int countMatches(String text, String regex)`

统计非重叠匹配的次数。

- `text` 或 `regex` 为 null 时返回 0，不编译正则。
- 使用 `Matcher.find()`。下一次搜索从上一处匹配的结尾开始，不统计重叠匹配。`"aaa"` 对 `"aa"` 计数为 1，对 `"a"` 计数为 3。
- 零长度匹配也计数。`Matcher` 遇到零长度匹配后会向前推进一位，不会死循环。空正则在长度为 n 的文本上计数为 n + 1，空串配空正则计数为 1。
- `"aa"` 对 `"a*"` 计数为 2：贪婪匹配先吃掉两个 a，末尾还有一处空匹配。
- 正则语法错误时抛出 `PatternSyntaxException`。匹配次数超过 `Integer.MAX_VALUE` 时抛出 `ArithmeticException`。

```java
RegexUtil.countMatches("aaa", "a");    // 3
RegexUtil.countMatches("aaa", "aa");   // 1
RegexUtil.countMatches("ababa", "aba"); // 1
RegexUtil.countMatches("ab", "");      // 3
RegexUtil.countMatches("", "");        // 1
RegexUtil.countMatches("aa", "a*");    // 2
RegexUtil.countMatches(null, "a");     // 0
RegexUtil.countMatches(null, "[");     // 0
RegexUtil.countMatches("abc", "[");    // 抛出 PatternSyntaxException
RegexUtil.findFirst("abc", "");        // ""，原方法不变
```

### VersionUtil 新增

已有的 `compare` 和 `isValid` 没有变化。

#### `boolean isAtLeast(String version, String minimum)`

判断 version 是否不低于 minimum。等价于 `compare(version, minimum) >= 0`。相等时返回 true，缺少的段仍按 0 处理。

- 参数顺序是待判断的版本在前，下界在后。
- null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 `IllegalArgumentException`，规则与 `compare` 相同。不 trim。
- 非法文本调用 `isValid` 仍然返回 false，调用 `compare` 仍然抛异常。

```java
VersionUtil.isAtLeast("1.0.10", "1.0.2"); // true
VersionUtil.isAtLeast("1.0", "1.0.0");    // true
VersionUtil.isAtLeast("1.0", "1.0.1");    // false
VersionUtil.isAtLeast("1.2", "1.10");     // false
VersionUtil.isAtLeast("01", "1");         // true
VersionUtil.isAtLeast(" 1", "1");         // 抛出 IllegalArgumentException
VersionUtil.compare("1.0", "1.0.0");      // 0
VersionUtil.isValid(" 1");                // false
```

### MathematicsUtil 新增

已有的 `clamp`、`isPowerOfTwo`、`gcd` 和 `lcm` 没有变化。

#### `long nextPowerOfTwo(long value)`

返回大于等于 value 的最小 2 的幂。value 本身已经是 2 的幂时返回 value。

- value 小于或等于 0 时抛出 `IllegalArgumentException`，不把 0 提升成 1。`Long.MIN_VALUE` 同样抛出。
- 结果必须是正的 long。大于 `2^62` 且不是 `2^62` 本身时，下一个 2 的幂无法用正 long 表示，抛出 `IllegalArgumentException`。`2^62` 本身返回原值。
- 不修改 `isPowerOfTwo`：0 和负数仍然返回 false，不抛异常。

```java
MathematicsUtil.nextPowerOfTwo(1L);             // 1
MathematicsUtil.nextPowerOfTwo(3L);             // 4
MathematicsUtil.nextPowerOfTwo(8L);             // 8
MathematicsUtil.nextPowerOfTwo(1L << 62);       // 4611686018427387904
MathematicsUtil.nextPowerOfTwo(0L);             // 抛出 IllegalArgumentException
MathematicsUtil.nextPowerOfTwo((1L << 62) + 1L); // 抛出 IllegalArgumentException
MathematicsUtil.isPowerOfTwo(8L);               // true
MathematicsUtil.isPowerOfTwo(0L);               // false
```

### 新类 CidrUtil

包名 `com.henry.common.utils.cidr`。校验 IPv4 CIDR，并判断一个 IPv4 地址是否落在该网段内。只支持 IPv4，不支持 IPv6。地址规则复用 `IpUtil.isIpv4` 和 `IpUtil.toLong`，不修改 `IpUtil`。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。不能通过 JitPack `CommonUtils:1.0.11` 或 `1.0.1` 至 `1.0.11` 的任何一个 tag 调用。

#### `boolean isValid(String cidr)`

判断文本是不是语法合法的 IPv4 CIDR。

- 不 trim。合法形式严格是 `address/prefix`，有且只有一个 `/`。
- `address` 必须能通过 `IpUtil.isIpv4`。前导零、前后空格和 IPv6 都不合法。
- `prefix` 是 0 到 32 的十进制整数，只允许数字。不允许正负号、空格或小数。`0` 合法；`00`、`01`、`032` 因前导零非法。
- 主机位可以不为 0。`192.168.1.10/24` 仍然语法合法。
- null、空串、缺少 `/`、多个 `/`、非法地址或非法前缀返回 false，不抛异常。

#### `boolean contains(String cidr, String ipv4)`

判断 IPv4 地址是否落在 CIDR 网段内。

- 仅当 `cidr` 能通过 `isValid`，且 `ipv4` 能通过 `IpUtil.isIpv4` 时才比较。任一非法返回 false，不抛异常。
- 按前缀掩码比较，不要求主机位已经清零。`192.168.1.10/24` 包含 `192.168.1.0` 到 `192.168.1.255`。
- `/0` 包含全部合法 IPv4，`/32` 只包含这一个地址。`0.0.0.0/0` 包含 `0.0.0.0` 和 `255.255.255.255`。

```java
CidrUtil.isValid("192.168.1.10/24");                 // true
CidrUtil.isValid("0.0.0.0/0");                       // true
CidrUtil.isValid("192.168.1.1/00");                  // false，前导零
CidrUtil.isValid("192.168.1.1/33");                  // false
CidrUtil.isValid(" 192.168.1.1/24");                 // false，不 trim
CidrUtil.isValid(null);                              // false
CidrUtil.contains("192.168.1.10/24", "192.168.1.0"); // true
CidrUtil.contains("192.168.1.10/24", "192.168.1.255"); // true
CidrUtil.contains("192.168.1.10/24", "192.168.2.0"); // false
CidrUtil.contains("0.0.0.0/0", "255.255.255.255");   // true
CidrUtil.contains("10.0.0.1/32", "10.0.0.1");        // true
CidrUtil.contains("10.0.0.1/32", "10.0.0.2");        // false
CidrUtil.contains("10.0.0.0/33", "10.0.0.1");        // false
CidrUtil.contains(null, "1.2.3.4");                  // false
IpUtil.isIpv4("192.168.1.10");                       // true，原方法不变
```

### 新类 DurationUtil

包名 `com.henry.common.utils.duration`。把毫秒格式化或解析成固定单位的紧凑时长文本。一天按 86400000 毫秒，不考虑闰秒，也不考虑月和年。`m` 是分钟，不是月。不使用 `java.time`，不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。不能通过 JitPack `CommonUtils:1.0.11` 或 `1.0.1` 至 `1.0.11` 的任何一个 tag 调用。

#### `String format(long millis)`

把毫秒格式化成紧凑时长。单位从大到小是 `d`、`h`、`m`、`s`、`ms`。只输出非零单位，单位之间没有空格，也没有加号。

- `90061001` 得到 `1d1h1m1s1ms`，`3600000` 得到 `1h`，`0` 得到 `0ms`。
- 负数先写 `-`，再格式化绝对值。`-1500` 得到 `-1s500ms`。
- `Long.MIN_VALUE` 无法取绝对值，抛出 `ArithmeticException`，不返回残缺结果。
- 除 `Long.MIN_VALUE` 外，对任意 long n，`parse(format(n))` 等于 n。

#### `long parse(String text)`

把紧凑时长文本解析成毫秒。

- 可去掉两端空白。空白按 `Character.isWhitespace` 判断，不间断空格 U+00A0 会保留。数字和单位之间、段和段之间都不允许空白。
- 允许开头一个 `+` 或 `-`，符号在 trim 之后、数字之前。
- 单位不区分大小写。`MS` 和 `Ms` 都是毫秒；单独的 `m` 或 `M` 是分钟。
- 至少一段「非负整数 + 单位」。单位必须是 d、h、m、s、ms 之一，每种最多一次，并且必须从大到小。
- 允许中间的零单位。`1h0m` 等于 `1h`。单独的 `0ms`、`0s`、`0d` 都等于 0。
- 数字不得有前导零，除非该数字就是 `0`。`01h` 非法，`0h1m` 合法。不允许小数，也不允许没有单位的裸数字。
- null、空串、只含空白、符号后没有段、未知单位、单位重复或乱序、前导零，以及结果超出 long 范围，都抛出 `IllegalArgumentException`，不返回部分结果。
- 负数先按绝对值累加再取负。`Long.MIN_VALUE` 的绝对值大于 `Long.MAX_VALUE`，不能这样得到，因此抛出 `IllegalArgumentException`。

```java
DurationUtil.format(90061001L);                         // "1d1h1m1s1ms"
DurationUtil.format(3600000L);                          // "1h"
DurationUtil.format(0L);                                // "0ms"
DurationUtil.format(-1500L);                            // "-1s500ms"
DurationUtil.format(Long.MIN_VALUE);                    // 抛出 ArithmeticException
DurationUtil.parse("1d1h1m1s1ms");                      // 90061001
DurationUtil.parse(" 1h0m ");                           // 3600000
DurationUtil.parse("1MS");                              // 1
DurationUtil.parse("1M");                               // 60000
DurationUtil.parse("-0ms");                             // 0
DurationUtil.parse("0h1m");                             // 60000
DurationUtil.parse(DurationUtil.format(-1500L));        // -1500
DurationUtil.parse(null);                               // 抛出 IllegalArgumentException
DurationUtil.parse("01h");                              // 抛出 IllegalArgumentException
DurationUtil.parse("1s1m");                             // 抛出 IllegalArgumentException
DurationUtil.parse("-9223372036854775808ms");           // 抛出 IllegalArgumentException
```

### TimeUtil 新增

已有的 `startOfUtcMonth`、`endOfUtcMonth`、`startOfUtcDay` 和 `endOfUtcWeek` 没有变化。

#### `long startOfUtcYear(long millis)`

返回 millis 所在 UTC 年 1 月 1 日 00:00:00.000 的毫秒值。

- 日历与 `startOfUtcMonth` 相同：proleptic Gregorian，一天固定 86400000 毫秒，日界是 floor。不使用设备时区，不考虑闰秒，也不使用 `java.time`。
- 年起点无法用 long 表示时抛出 `ArithmeticException`。

#### `long endOfUtcYear(long millis)`

返回该 UTC 年的最后一毫秒，也就是下一年 1 月 1 日 00:00:00.000 的前一毫秒。

- 先调用 `startOfUtcYear`。年起点溢出时，本方法也抛出 `ArithmeticException`，即使该年终点本身落在 long 范围内。这与 `endOfUtcMonth` 先求起点的做法一致。
- 下一年起点无法用 long 表示时同样抛出 `ArithmeticException`。`Long.MAX_VALUE` 所在年的起点可以表示，终点超出 long。
- 1970 和 1900 有 365 天，1972 和 2000 有 366 天。

```java
TimeUtil.startOfUtcYear(0L);                    // 0，1970-01-01
TimeUtil.endOfUtcYear(0L);                      // 31535999999，1970-12-31 23:59:59.999 UTC
TimeUtil.startOfUtcYear(31536000000L);          // 31536000000，1971-01-01
TimeUtil.startOfUtcYear(-1L);                   // -31536000000，1969-01-01
TimeUtil.endOfUtcYear(-1L);                     // -1
TimeUtil.endOfUtcYear(68169600000L);            // 94694399999，1972 是闰年
TimeUtil.startOfUtcYear(-2208988800000L);       // -2208988800000，1900-01-01
TimeUtil.endOfUtcYear(-2203977600000L);         // -2177452800001，1900 不是闰年
TimeUtil.endOfUtcYear(951782400000L);           // 978307199999，2000 是闰年
TimeUtil.startOfUtcYear(Long.MAX_VALUE);        // 9223372017129600000
TimeUtil.endOfUtcYear(Long.MAX_VALUE);          // 抛出 ArithmeticException
TimeUtil.startOfUtcYear(-9223372035532800000L); // 抛出 ArithmeticException，年起点放不进 long
TimeUtil.endOfUtcYear(-9223372035532800000L);   // 抛出 ArithmeticException
TimeUtil.startOfUtcMonth(-9223372035532800000L); // -9223372035532800000，原方法不变
TimeUtil.endOfUtcMonth(0L);                     // 2678399999，原方法不变
```

### ArrayUtil 新增

已有的 `startsWith`、`endsWith`、`subarray` 和 `concat` 没有变化。

#### `int[] reverse(int[] data)`

返回 int 数组的逆序副本。不修改入参。

- `data` 为 null 时返回 null。
- 空数组返回新的空数组，不是传入的那个引用。
- 单元素返回只含该元素的新数组。

```java
ArrayUtil.reverse(null);                 // null
ArrayUtil.reverse(new int[] {});         // 新的空数组
ArrayUtil.reverse(new int[] {1});        // {1}，新数组
ArrayUtil.reverse(new int[] {1, 2, 3});  // {3, 2, 1}
ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {1, 2}); // true，原方法不变
```

### BytesUtil 新增

已有的 `contains`、`indexOf` 和 `subarray` 没有变化。

#### `boolean equals(byte[] left, byte[] right)`

判断两个 byte 数组的内容是否相同。这是普通相等，不是密码学比较。

- 两边都为 null 时返回 true。只有一边为 null 时返回 false。同一引用返回 true。
- 长度不同返回 false。长度相同后按每个字节比较，`(byte) 0xff` 与 `(byte) -1` 相同。
- 不修改入参。

```java
BytesUtil.equals(null, null);                              // true
BytesUtil.equals(null, new byte[] {1});                    // false
BytesUtil.equals(new byte[] {1, (byte) 0xff}, new byte[] {1, (byte) -1}); // true
BytesUtil.equals(new byte[] {1, 2}, new byte[] {1});       // false
BytesUtil.contains(new byte[] {(byte) 0xff}, (byte) -1);   // true，原方法不变
```

### ObjectUtil 新增

已有的 `allNonNull` 和 `anyNonNull` 没有变化。

#### `boolean anyNull(Object... values)`

判断参数中是否至少有一个 null。这是存在判断。

- 任一元素为 null 时返回 true。全部元素都不是 null 时返回 false。
- `values` 本身为 null，或没有参数时返回 false。没有元素可以是 null。
- `anyNull(null)` 里的 null 是数组本身，返回 false。`allNonNull(null)` 仍然返回 true。
- 要表示单个 null 元素，写成 `anyNull((Object) null)`，返回 true。
- `anyNull(1, null)` 为 true，`anyNull(1, 2)` 为 false。

```java
ObjectUtil.anyNull(Integer.valueOf(1), null); // true
ObjectUtil.anyNull(Integer.valueOf(1), Integer.valueOf(2)); // false
ObjectUtil.anyNull();                         // false
ObjectUtil.anyNull((Object[]) null);          // false
ObjectUtil.anyNull((Object) null);            // true
ObjectUtil.allNonNull((Object[]) null);       // true，原方法不变
ObjectUtil.anyNonNull((Object[]) null);       // false，原方法不变
```

### VersionUtil 新增

已有的 `compare`、`isValid` 和 `isAtLeast` 没有变化。

#### `boolean isAtMost(String version, String maximum)`

判断 version 是否不高于 maximum。等价于 `compare(version, maximum) <= 0`。相等时返回 true，缺少的段仍按 0 处理。

- 参数顺序是待判断的版本在前，上界在后。
- null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 `IllegalArgumentException`，规则与 `compare` 相同。不 trim。
- 非法文本调用 `isValid` 仍然返回 false，调用 `compare` 仍然抛异常。

```java
VersionUtil.isAtMost("1.0.2", "1.0.10"); // true
VersionUtil.isAtMost("1.0", "1.0.0");    // true
VersionUtil.isAtMost("1.0.10", "1.0.2"); // false
VersionUtil.isAtMost("1.10", "1.2");     // false
VersionUtil.isAtMost("01", "1");         // true
VersionUtil.isAtMost(" 1", "1");         // 抛出 IllegalArgumentException
VersionUtil.isAtLeast("1.0.10", "1.0.2"); // true，原方法不变
VersionUtil.compare("1.0", "1.0.0");     // 0
```

### IpUtil 新增

已有的 `isIpv4`、`isPrivate`、`isLoopback` 和 `isDocumentation` 没有变化。

#### `boolean isCarrierGradeNat(String text)`

判断文本是不是 RFC 6598 运营商级 NAT 共享地址。只认 `100.64.0.0/10`，也就是 `100.64.0.0` 到 `100.127.255.255`。

- 必须先通过 `isIpv4`：无前导零，不 trim，不接受 IPv6。非法文本返回 false，不抛异常。
- `100.63.255.255` 和 `100.128.0.0` 不在这段里。`10.64.0.1` 仍由 `isPrivate` 判断。

```java
IpUtil.isCarrierGradeNat("100.64.0.0");       // true
IpUtil.isCarrierGradeNat("100.127.255.255");  // true
IpUtil.isCarrierGradeNat("100.63.255.255");   // false
IpUtil.isCarrierGradeNat("100.128.0.0");      // false
IpUtil.isCarrierGradeNat("100.064.0.1");      // false
IpUtil.isCarrierGradeNat(" 100.64.0.1");      // false
IpUtil.isCarrierGradeNat(null);               // false
IpUtil.isPrivate("100.64.0.1");               // false
IpUtil.isIpv4("100.64.0.1");                  // true
IpUtil.isDocumentation("192.0.2.1");          // true，原方法不变
```

### RegexUtil 新增

已有的 `countMatches`、`findFirst`、`matches` 和 `split` 没有变化。

#### `String[] findAll(String text, String regex)`

收集全部非重叠匹配，返回新数组。元素是每次匹配的 `group()` 文本，也就是整段匹配，不是某个捕获组。

- 匹配方式与 `countMatches` 相同，使用 `Matcher.find()`。下一次搜索从上一处匹配的结尾开始，不收集重叠匹配。
- 零长度匹配也收集。`Matcher` 遇到零长度匹配后会把下一次搜索起点向前推进一位，不会死循环。空正则在长度为 n 的文本上得到 n + 1 个空串。
- `text` 或 `regex` 为 null 时返回长度为 0 的新数组，并且不编译正则。没有匹配时同样返回长度为 0 的新数组。
- 正则语法错误时抛出 `PatternSyntaxException`。

```java
RegexUtil.findAll("aaa", "a");     // {"a", "a", "a"}
RegexUtil.findAll("aaa", "aa");    // {"aa"}
RegexUtil.findAll("ababa", "aba"); // {"aba"}
RegexUtil.findAll("ab", "");       // {"", "", ""}
RegexUtil.findAll("", "");         // {""}
RegexUtil.findAll("aa", "a*");     // {"aa", ""}
RegexUtil.findAll(null, "a");      // {}
RegexUtil.findAll(null, "[");      // {}，不编译
RegexUtil.findAll("abc", "[");     // 抛出 PatternSyntaxException
RegexUtil.countMatches("aaa", "aa"); // 1，原方法不变
```

### 新类 RomanUtil

包名 `com.henry.common.utils.roman`。把 1 到 3999 写成标准大写罗马数字，或把这种写法解析回整数。减法组合只有 `IV`、`IX`、`XL`、`XC`、`CD`、`CM`。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。不能通过 JitPack `CommonUtils:1.0.11` 或 `1.0.1` 至 `1.0.11` 的任何一个 tag 调用。

#### `String toRoman(int value)`

把 1 到 3999 的整数写成唯一的标准大写罗马数字。

- 按 `M`、`CM`、`D`、`CD`、`C`、`XC`、`L`、`XL`、`X`、`IX`、`V`、`IV`、`I` 从大到小贪心。`4` 是 `IV`，不是 `IIII`。`1994` 是 `MCMXCIV`。
- 小于 1、大于 3999，以及 `Integer.MIN_VALUE`、`Integer.MAX_VALUE`，抛出 `IllegalArgumentException`，消息是 `roman is out of range`。
- 对 1 到 3999 的每个整数 n，`parse(toRoman(n))` 等于 n。

#### `int parse(String text)`

只接受 `toRoman` 会生成的大写形式。

- 千位最多 3 个 `M`。百位是 `CM`、`CD`，或可选的一个 `D` 再加最多 3 个 `C`。十位和个位同样只接受一组标准组合。
- `IIII`、`VV`、`IL`、`IC`、`IM`、`VX`、`LC`、`DM`，以及 `DCD`、`CDC`、`XCX`、`IXI` 都非法。
- 不接受小写或大小写混合。不 trim。空格和其他空白都非法。
- null 或空串抛出 `IllegalArgumentException`，消息是 `roman is empty`。其他非法文本的消息是 `roman is invalid`，不返回部分结果。
- 成功时结果在 1 到 3999，并且 `toRoman(parse(text))` 等于 text。

```java
RomanUtil.toRoman(4);            // "IV"
RomanUtil.toRoman(1994);         // "MCMXCIV"
RomanUtil.toRoman(3999);         // "MMMCMXCIX"
RomanUtil.toRoman(0);            // 抛出 IllegalArgumentException
RomanUtil.toRoman(4000);         // 抛出 IllegalArgumentException
RomanUtil.parse("MCMXCIV");      // 1994
RomanUtil.parse("XIV");          // 14
RomanUtil.parse("III");          // 3
RomanUtil.parse(null);           // 抛出 IllegalArgumentException，roman is empty
RomanUtil.parse("");             // 抛出 IllegalArgumentException，roman is empty
RomanUtil.parse("xiv");          // 抛出 IllegalArgumentException，roman is invalid
RomanUtil.parse("IIII");         // 抛出 IllegalArgumentException，roman is invalid
RomanUtil.parse(" III");         // 抛出 IllegalArgumentException，不 trim
RomanUtil.parse(RomanUtil.toRoman(44)); // 44
```

### 新类 GtinUtil

包名 `com.henry.common.utils.gtin`。校验 GS1 GTIN-8（EAN-8）、GTIN-12（UPC-A）、GTIN-13（EAN-13）和 GTIN-14。从右往左，校验位权重是 1，其左侧一位权重是 3，再交替为 1 和 3。这不是 Luhn，也不调用 `LuhnUtil`。长度 13 时权重和 ISBN-13 相同，但不要求 978 或 979，也不去掉连字符，因此不调用 `IsbnUtil`。不加新依赖，不使用 Android API。类不能实例化。`1.0.11` 没有这个类。不能通过 JitPack `CommonUtils:1.0.11` 或 `1.0.1` 至 `1.0.11` 的任何一个 tag 调用。

#### `boolean isValid(String text)`

判断文本是不是合法的 GTIN-8、GTIN-12、GTIN-13 或 GTIN-14。

- 必须整段都是 `0-9`，长度恰好是 8、12、13 或 14。前导零有意义，`00000000` 和 `0000000000000` 合法。
- 不 trim。空格、连字符、字母和全角数字都非法。带连字符的 ISBN 在这里返回 false。
- null、空串、长度不对或校验位错误时返回 false，不抛异常。

#### `int checkDigit(String payload)`

计算校验位。payload 只能是数字，长度恰好是 7、11、12 或 13。

- 对任意合法 payload，`isValid(payload + checkDigit(payload))` 为 true。返回值是 0 到 9。
- null、空串、含非数字，或长度不是这四档（包括已经带校验位的完整号码）抛出 `IllegalArgumentException`，消息是 `gtin payload is invalid`。不 trim。

```java
GtinUtil.isValid("96385074");                 // true，GTIN-8
GtinUtil.isValid("036000291452");             // true，GTIN-12
GtinUtil.isValid("4006381333931");            // true，GTIN-13
GtinUtil.isValid("00012345678905");           // true，GTIN-14
GtinUtil.isValid("9780306406157");            // true，同时是 ISBN-13
GtinUtil.isValid("978-0-306-40615-7");        // false，不去掉连字符
GtinUtil.isValid("0000000000000");            // true，但不是合法 ISBN
GtinUtil.isValid("96385075");                 // false，校验位错误
GtinUtil.isValid(null);                       // false
GtinUtil.isValid(" 96385074");                // false，不 trim
GtinUtil.checkDigit("9638507");               // 4
GtinUtil.checkDigit("978030640615");          // 7
GtinUtil.checkDigit("96385074");              // 抛出 IllegalArgumentException
IsbnUtil.isValid("978-0-306-40615-7");        // true，原方法不变
LuhnUtil.isValid("96385074");                 // false，算法不同
```

### NamingUtil 新增

已有的 `toSnakeCase`、`toCamelCase`、`toKebabCase`、`toPascalCase` 和 `toConstantCase` 没有变化。点没有被加入分隔符。

#### `String toDotCase(String text)`

按与 `toKebabCase` 相同的分段，用 `.` 连接成小写点分形式。

- `HelloWorld`、`hello_world` 和 `hello-world` 都得到 `hello.world`。
- 输入里的点不是分隔符。`hello.world` 仍是 `hello.world`，`a..b` 仍是 `a..b`。
- 连续大写不拆开。`XMLParser` 得到 `xmlparser`，`getHTTPResponse` 得到 `get.httpresponse`。
- null，或去掉分隔后没有内容时返回空串。

```java
NamingUtil.toDotCase("HelloWorld");       // "hello.world"
NamingUtil.toDotCase("hello_world");      // "hello.world"
NamingUtil.toDotCase("hello-world");      // "hello.world"
NamingUtil.toDotCase("getHTTPResponse");  // "get.httpresponse"
NamingUtil.toDotCase("a..b");             // "a..b"
NamingUtil.toDotCase(null);               // ""
NamingUtil.toKebabCase("HelloWorld");     // "hello-world"，原方法不变
NamingUtil.toSnakeCase("hello.world");    // "hello.world"，点仍然不是分隔符
```

### ColorUtil 新增

已有的 `parse` 和 `toHex` 没有变化。

#### `String toRgbHex(int color)`

把 ARGB int 写成大写 `#RRGGBB`，共 7 个字符，丢掉 alpha。

- `toRgbHex(0)` 和 `toRgbHex(0xFF000000)` 都是 `#000000`。`toRgbHex(0x80FF00AA)` 是 `#FF00AA`。
- 对任意 int n，`parse(toRgbHex(n))` 等于把 n 的 alpha 改成 `FF`。
- `toHex` 仍然返回 9 个字符的 `#AARRGGBB`。

```java
ColorUtil.toRgbHex(0x80FF00AA);                 // "#FF00AA"
ColorUtil.toRgbHex(0);                          // "#000000"
ColorUtil.toRgbHex(0xFF000000);                 // "#000000"
ColorUtil.parse(ColorUtil.toRgbHex(0x80FF00AA)); // 0xFFFF00AA
ColorUtil.toHex(0x80FF00AA);                    // "#80FF00AA"，原方法不变
ColorUtil.parse("#0F8");                        // 0xFF00FF88，原方法不变
```

### MacUtil 新增

已有的 `isValid` 和 `normalize` 没有变化。这不是 `IpUtil.isMulticast`。

#### `boolean isMulticast(String text)`

判断合法 MAC 的 I/G 位是否为组地址。首字节最低位是 1 时返回 true，包括广播 `ff:ff:ff:ff:ff:ff`。

- `01:00:5e:00:00:01` 和 `33:33:00:00:00:01` 返回 true。`02:00:00:00:00:00` 是本地管理单播，返回 false。
- 文本必须先通过 `isValid`。null、空串、空白、长度不对或非法字符返回 false，不抛异常，也不 trim。

```java
MacUtil.isMulticast("ff:ff:ff:ff:ff:ff");     // true
MacUtil.isMulticast("01:00:5e:00:00:01");     // true
MacUtil.isMulticast("33:33:00:00:00:01");     // true
MacUtil.isMulticast("02:00:00:00:00:00");     // false
MacUtil.isMulticast("aa:bb:cc:dd:ee:ff");     // false
MacUtil.isMulticast(null);                    // false
MacUtil.isMulticast(" ff:ff:ff:ff:ff:ff");    // false
MacUtil.isValid("ff:ff:ff:ff:ff:ff");         // true，原方法不变
MacUtil.normalize("01-00-5E-00-00-01");       // "01:00:5e:00:00:01"
IpUtil.isMulticast("224.0.0.1");              // true，这是 IPv4，不是 MAC
```

### UuidUtil 新增

已有的 `random`、`isValid`、`normalize` 和 `toCompact` 没有变化。

#### `int version(String text)`

返回第三组的高 4 位，范围 0 到 15。

- 接受的输入与 `normalize` 相同：带连字符的标准形式，或恰好 32 位十六进制且没有连字符。大小写不敏感。
- nil UUID 返回 0。半字节是 `f` 时返回 15。不检查 variant，也不限制版本必须是 1 到 5。
- null、空串、空白、长度或字符不合法时抛出 `IllegalArgumentException`。不 trim。
- 无连字符的 32 位文本调用 `isValid` 仍然返回 false。

```java
UuidUtil.version("00000000-0000-4000-8000-000000000000"); // 4
UuidUtil.version("00000000-0000-0000-0000-000000000000"); // 0
UuidUtil.version("00000000-0000-F000-0000-000000000000"); // 15
UuidUtil.version("00000000000040008000000000000000");     // 4
UuidUtil.isValid("00000000000040008000000000000000");     // false，原方法不变
UuidUtil.version(null);                                   // 抛出 IllegalArgumentException
UuidUtil.version("00000000-0000-4000-8000-000000000000 "); // 抛出 IllegalArgumentException
UuidUtil.normalize("00000000-0000-4000-8000-000000000000"); // 原样小写
```

### IsbnUtil 新增

已有的 `isValid` 和 `toIsbn13` 没有变化。

#### `String toIsbn10(String text)`

把可转换的 ISBN 收成 10 位，不含连字符。校验位为 10 时写成大写 `X`。

- 合法 ISBN-10 去掉分隔符后重算校验位。`080442957x` 得到 `080442957X`。
- 前缀 `978` 的合法 ISBN-13 去掉 `978`，用前 9 位重算 ISBN-10 校验位。`978-0-306-40615-7` 得到 `0306406152`。
- 前缀 `979` 的合法 ISBN-13 不能转换，抛出 `IllegalArgumentException`，消息是 `isbn cannot be converted to isbn-10`。
- 其他非法输入抛出 `IllegalArgumentException`，消息是 `isbn is invalid`。不 trim。

```java
IsbnUtil.toIsbn10("978-0-306-40615-7"); // "0306406152"
IsbnUtil.toIsbn10("0-306-40615-2");     // "0306406152"
IsbnUtil.toIsbn10("080442957x");        // "080442957X"
IsbnUtil.toIsbn10("9780804429573");     // "080442957X"
IsbnUtil.toIsbn13(IsbnUtil.toIsbn10("9780306406157")); // "9780306406157"
IsbnUtil.toIsbn10("9791234567896");     // 抛出 IllegalArgumentException
IsbnUtil.toIsbn10(null);                // 抛出 IllegalArgumentException
IsbnUtil.toIsbn13("0-306-40615-2");     // "9780306406157"，原方法不变
IsbnUtil.isValid("9791234567896");      // true，原方法不变
```

### TimeUtil 新增

已有的 `startOfUtcMonth`、`endOfUtcMonth`、`startOfUtcYear` 和 `endOfUtcYear` 没有变化。

#### `int lengthOfUtcMonth(long millis)`

返回 millis 所在 UTC 月的天数，只可能是 28、29、30 或 31。

- 日历与 `startOfUtcMonth` 相同：proleptic Gregorian，一天 86400000 毫秒，日界是 floor。不使用设备时区，不考虑闰秒，也不使用 `java.time`。
- 2 月在年份能被 4 整除、且不能被 100 整除或能被 400 整除时是 29 天。公元 0 年和公元前 400 年是闰年，1900 和公元前 100 年不是。4、6、9、11 月是 30 天，其余是 31 天。
- 月起点和终点都能放进 long 时，天数等于 `(endOfUtcMonth(millis) - startOfUtcMonth(millis) + 1) / 86400000`。
- 本方法不调用那两个方法。它们因溢出抛出 `ArithmeticException` 时，本方法仍然返回天数，包括 `Long.MIN_VALUE` 和 `Long.MAX_VALUE`。

```java
TimeUtil.lengthOfUtcMonth(0L);                     // 31，1970-01
TimeUtil.lengthOfUtcMonth(2678400000L);            // 28，1970-02
TimeUtil.lengthOfUtcMonth(7776000000L);            // 30，1970-04
TimeUtil.lengthOfUtcMonth(68169600000L);           // 29，1972-02-29
TimeUtil.lengthOfUtcMonth(-2206310400000L);        // 28，1900-02
TimeUtil.lengthOfUtcMonth(951782400000L);          // 29，2000-02-29
TimeUtil.lengthOfUtcMonth(-62164540800000L);       // 29，公元 0 年 2 月
TimeUtil.lengthOfUtcMonth(-65320214400000L);       // 28，公元前 100 年 2 月
TimeUtil.lengthOfUtcMonth(Long.MIN_VALUE);         // 31
TimeUtil.lengthOfUtcMonth(Long.MAX_VALUE);         // 31
TimeUtil.startOfUtcMonth(Long.MIN_VALUE);          // 抛出 ArithmeticException，原方法不变
TimeUtil.endOfUtcMonth(Long.MAX_VALUE);            // 抛出 ArithmeticException，原方法不变
TimeUtil.endOfUtcMonth(0L);                       // 2678399999，原方法不变
```

### MathematicsUtil 新增

已有的 `isPowerOfTwo`、`gcd`、`lcm` 和 `nextPowerOfTwo` 没有变化。

#### `boolean isPrime(int value)`

判断 int 是不是素数。大于 1，且不能被 1 和自身以外的正整数整除。

- `2` 和 `3` 返回 true。小于等于 1 的数返回 false，包括 0、1、负数和 `Integer.MIN_VALUE`。不抛异常。
- `Integer.MAX_VALUE` 是素数，返回 true。

```java
MathematicsUtil.isPrime(2);              // true
MathematicsUtil.isPrime(97);             // true
MathematicsUtil.isPrime(2147483647);     // true
MathematicsUtil.isPrime(1);              // false
MathematicsUtil.isPrime(0);              // false
MathematicsUtil.isPrime(-11);            // false
MathematicsUtil.isPrime(Integer.MIN_VALUE); // false
MathematicsUtil.isPrime(9);              // false
MathematicsUtil.isPowerOfTwo(8L);        // true，原方法不变
MathematicsUtil.nextPowerOfTwo(8L);      // 8，原方法不变
```

### MediaTypeUtil 新增

已有的 `parse` 和 `matches` 没有变化。它们仍然不解释参数，也不做通配匹配。

#### `String parameter(String header, String name)`

读取第一个同名参数的值。参数名按 ASCII 大小写不敏感比较。

- header 必须能被 `parse` 接受，否则返回空串。name 为 null、空串或不是 token 时返回空串。
- token 值按原文返回。`charset=UTF-8` 得到 `UTF-8`。引号值去掉引号并还原反斜杠。`charset="a\"b"` 得到 `a"b`。
- `=` 两侧不允许空白。token 值不能为空，也不能含 `/`。斜杠必须放进引号，例如 `boundary="a/b"`。未加引号的 `boundary=a/b` 返回空串，但 `parse` 仍然返回 `multipart/form-data`。
- 参数区必须一直合法到结尾。同名参数返回第一处。没有该参数、引号值为空，或后面的参数非法时，都返回空串。
- 不 trim 整个 header。首尾空白与 `parse` 一样直接拒绝。

```java
MediaTypeUtil.parameter("application/json; charset=UTF-8", "charset"); // "UTF-8"
MediaTypeUtil.parameter("text/plain; CharSet=utf-8", "charset");       // "utf-8"
MediaTypeUtil.parameter("text/plain; charset=\"a\\\"b\"", "charset");  // a"b
MediaTypeUtil.parameter("multipart/form-data; boundary=\"a/b\"", "boundary"); // "a/b"
MediaTypeUtil.parameter("text/plain; charset=utf-8; charset=ascii", "charset"); // "utf-8"
MediaTypeUtil.parameter("application/json", "charset");                // ""
MediaTypeUtil.parameter("application/json; charset=utf-8 ", "charset"); // ""
MediaTypeUtil.parameter("multipart/form-data; boundary=a/b", "boundary"); // ""
MediaTypeUtil.parameter(null, "charset");                              // ""
MediaTypeUtil.parse("application/json; charset=UTF-8");                // "application/json"，原方法不变
MediaTypeUtil.parse("multipart/form-data; boundary=a/b");              // "multipart/form-data"
MediaTypeUtil.matches("text/plain; charset=UTF-8", "text/plain");      // true，原方法不变
```

### 新类 Ipv6Util

包名 `com.henry.common.utils.ipv6`。只处理 IPv6 地址文本，不处理方括号、端口、网卡区域或 CIDR。不修改 `IpUtil`。类不能实例化。`1.0.11` 没有这个类。

#### `boolean isIpv6(String text)`

判断文本是不是 IPv6 地址。

- 接受 8 组 1 到 4 位十六进制，也接受恰好一处 `::`。十六进制不区分大小写。
- 末尾可以用点分十进制表示最后 32 位，例如 `::ffff:192.0.2.1`。这一段不接受前导零。
- 不 trim。null、空串、前后空格、方括号、`%`、两处 `::`、空组或组数不对时返回 false，不抛异常。

```java
Ipv6Util.isIpv6("2001:db8::1");       // true
Ipv6Util.isIpv6("::ffff:192.0.2.1");  // true
Ipv6Util.isIpv6("[::1]");             // false
Ipv6Util.isIpv6(null);                // false
```

#### `String normalize(String text)`

把合法地址规范成 RFC 5952 的小写压缩形式。

- 去掉每组前导零。连续至少两个 0 的最长一段写成 `::`；长度相同时取最左边的一段。
- 点分十进制会改写成两个十六进制组，输出不再保留点分形式。
- 非法输入抛出 `IllegalArgumentException`。

```java
Ipv6Util.normalize("2001:0db8:0000:0000:0000:0000:0000:0001"); // "2001:db8::1"
Ipv6Util.normalize("2001:db8:0:0:1:0:0:1");                   // "2001:db8::1:0:0:1"
Ipv6Util.normalize("::ffff:192.0.2.1");                       // "::ffff:c000:201"
```

### 新类 Base58Util

包名 `com.henry.common.utils.base58`。Bitcoin Base58，字母表去掉 `0`、`O`、`I` 和 `l`。不是 Base58Check，也不修改 `Base32Util` 或 `Base64Util`。类不能实例化。`1.0.11` 没有这个类。

#### `String encode(byte[] data)`

把字节编成 Base58。

- `data` 为 null 或长度为 0 时返回空串。
- 每个前导 0 字节写成一个 `1`。不附加校验和。
- 对非 null 的 data，`decode(encode(data))` 的内容与 data 相同。

```java
Base58Util.encode(null);                 // ""
Base58Util.encode(new byte[] {0, 1});    // "12"
Base58Util.encode(new byte[] {(byte) 0xff}); // "5Q"
```

#### `byte[] decode(String text)`

把 Base58 解回字节。

- `text` 为 null、空串或只含空白时返回长度为 0 的新数组。
- 前导 `1` 还原成前导 0 字节。不 trim 非空白文本。
- `0`、`O`、`I`、`l`、空格或其他字母表外字符抛出 `IllegalArgumentException`，不返回截断结果。

```java
Base58Util.decode("12"); // {0, 1}
Base58Util.decode(null); // 长度为 0
Base58Util.decode("0");  // 抛出 IllegalArgumentException
```

### IpUtil 新增

已有的 `isIpv4` 和 `isLoopback` 没有变化。

#### `boolean isUnspecified(String text)`

判断是不是 `0.0.0.0`。

- 必须先满足 `isIpv4`：无前导零，不 trim。非法文本返回 false，不抛异常。
- 四段都必须是 0。`0.0.0.1`、`127.0.0.1`、IPv6 和前后空格返回 false。

```java
IpUtil.isUnspecified("0.0.0.0"); // true
IpUtil.isUnspecified("0.0.0.1"); // false
IpUtil.isUnspecified(" 0.0.0.0"); // false
```

### TimeUtil 新增

已有的 `lengthOfUtcMonth` 没有变化。

#### `int lengthOfUtcYear(long millis)`

返回所在 UTC 年的天数，只可能是 365 或 366。

- 日历与 `lengthOfUtcMonth` 相同：proleptic Gregorian，一天 86400000 毫秒，日界是 floor，不使用设备时区。
- 能被 4 整除、且不能被 100 整除或能被 400 整除时返回 366。1970 是 365，1972 和 2000 是 366，1900 是 365。
- 不调用 `startOfUtcYear` 或 `endOfUtcYear`。那两个方法因溢出抛异常时，本方法仍然返回天数。

```java
TimeUtil.lengthOfUtcYear(0L);            // 365
TimeUtil.lengthOfUtcYear(63072000000L);  // 366，1972
TimeUtil.lengthOfUtcYear(Long.MIN_VALUE); // 365 或 366，不抛异常
```

### MathematicsUtil 新增

已有的 `isPrime` 没有变化。

#### `long floorMod(long dividend, long divisor)`

返回 floor 余数。结果的符号与 divisor 相同，绝对值更小。

- divisor 为正时结果大于等于 0。`floorMod(-5, 3)` 是 1，而 `-5 % 3` 是 -2。
- divisor 为 0 时抛出 `IllegalArgumentException`。
- `Long.MIN_VALUE` 除以 -1 抛出 `ArithmeticException`。不调用 `Math.floorMod`。

```java
MathematicsUtil.floorMod(-5L, 3L); // 1
MathematicsUtil.floorMod(5L, 3L);  // 2
MathematicsUtil.floorMod(5L, -3L); // -1
```

### ArrayUtil 新增

已有的 `reverse(int[])` 没有变化。

#### `boolean equals(int[] left, int[] right)`

判断两个 int 数组的内容是否相同。

- 两边都为 null 时返回 true。只有一边为 null 时返回 false。
- 长度不同返回 false。不修改入参。

```java
ArrayUtil.equals(new int[] {1, 2}, new int[] {1, 2}); // true
ArrayUtil.equals(null, null);                         // true
ArrayUtil.equals(null, new int[0]);                   // false
```

### MacUtil 新增

已有的 `isMulticast` 没有变化。

#### `boolean isLocallyAdministered(String text)`

判断合法 MAC 地址的 U/L 位是否为本地管理。

- U/L 位是首字节的次低位。1 是本地管理，0 是全球唯一。I/G 位仍由 `isMulticast` 判断。
- `02:00:00:00:00:00` 返回 true。`01:00:00:00:00:00` 返回 false。`ff:ff:ff:ff:ff:ff` 的 U/L 位也是 1，返回 true。
- 非法文本返回 false，不抛异常，也不 trim。

```java
MacUtil.isLocallyAdministered("02:00:00:00:00:00"); // true
MacUtil.isLocallyAdministered("01:00:00:00:00:00"); // false
MacUtil.isMulticast("01:00:00:00:00:00");           // true，原方法不变
```

### ConvertUtil 新增

已有的 `isInt` 没有变化。

#### `boolean isShort(String text)`

判断文本能否按 `parseInt` 的数字规则解析成 short。

- null、空白、非法格式或超出 short 范围时返回 false，不抛异常。
- 去掉首尾空白。允许 ASCII 正负号。不接受小数点。
- `32768` 超出 short，但 `isInt("32768")` 仍然返回 true。

```java
ConvertUtil.isShort("32767"); // true
ConvertUtil.isShort("32768"); // false
ConvertUtil.isInt("32768");   // true
```

### UuidUtil 新增

已有的 `isValid` 没有变化。

#### `boolean isNil(String text)`

判断是不是全 0 的标准 UUID。

- 必须先满足 `isValid`：带连字符，分段 8-4-4-4-12。
- 十六进制位全部是 0 时返回 true。无连字符的 32 个 0 返回 false。
- null 和空串返回 false，不抛异常。

```java
UuidUtil.isNil("00000000-0000-0000-0000-000000000000"); // true
UuidUtil.isNil("00000000000000000000000000000000");     // false
UuidUtil.isNil(null);                                   // false
```

### FileUtil 新增

已有的 `stripTrailingSeparators` 没有变化。

#### `String toSlash(String pathOrName)`

把 `\` 换成 `/`。

- null、空串或只含空白时返回空串。其余文本不 trim。
- 没有反斜杠时返回原字符串。不合并连续分隔符，也不解析 `.` 和 `..`。不访问磁盘。

```java
FileUtil.toSlash("a\\b\\c"); // "a/b/c"
FileUtil.toSlash(" a\\b ");  // " a/b "
FileUtil.toSlash(null);      // ""
```

### 新类 UlidUtil

包名 `com.henry.common.utils.ulid`。生成和校验 ULID。26 位 Crockford Base32，前 10 位是 48 位毫秒时间，后 16 位是随机数。不是 UUID，也不计算校验位。类不能实例化。`1.0.11` 没有这个类。

#### `String random()`

生成一个新的 ULID。

- 时间取 `System.currentTimeMillis()` 的低 48 位，随机部分是 80 位。
- 结果固定 26 个大写字符，不含连字符。字母表没有 `I`、`L`、`O`、`U`。
- 返回值可以通过 `isValid`。

```java
String id = UlidUtil.random();
UlidUtil.isValid(id); // true
```

#### `boolean isValid(String text)`

判断文本是不是规范 ULID。

- 必须恰好 26 个字符，只用 Crockford 字母表，大小写不敏感。
- 不接受 `I`、`L`、`O`、`U`，也不把它们当成 1 或 0。
- 第一位只能是 `0-7`。不带连字符，不 trim。
- null、空串、长度不对或非法字符返回 false，不抛异常。

```java
UlidUtil.isValid("00000000000000000000000000"); // true
UlidUtil.isValid("80000000000000000000000000"); // false
UlidUtil.isValid(null);                         // false
```

### 新类 E164Util

包名 `com.henry.common.utils.e164`。只做 E.164 的基础文本校验，不识别国家、区号或分机。类不能实例化。`1.0.11` 没有这个类。

#### `boolean isValid(String text)`

判断文本是不是带 `+` 的连续数字。

- 必须以 `+` 开头，后面是 8 到 15 位数字，第一位数字是 `1-9`。
- 不 trim。不接受空格、连字符、括号或前导零。
- null 和非法文本返回 false，不抛异常。

```java
E164Util.isValid("+12345678");        // true
E164Util.isValid("+123456789012345"); // true
E164Util.isValid("+012345678");       // false
E164Util.isValid("12345678");         // false
```

#### `String digits(String text)`

返回去掉前导 `+` 后的数字。

- 规则与 `isValid` 相同。非法文本抛出 `IllegalArgumentException`，不返回截断结果。

```java
E164Util.digits("+12345678"); // "12345678"
```

### VersionUtil 新增

已有的 `compare` 和 `isValid` 没有变化。

#### `long major(String version)`

返回版本号的第一段。

- `1.10.2` 返回 1，`01.2` 返回 1，`0.1` 返回 0。
- 解析规则与 `compare` 的单侧相同。不 trim。
- null、空白、空段、非数字或段溢出抛出 `IllegalArgumentException`。

```java
VersionUtil.major("1.10.2"); // 1
VersionUtil.major("0.1");    // 0
```

### MathematicsUtil 新增

已有的 `floorMod` 没有变化。

#### `long ceilDiv(long dividend, long divisor)`

返回向正无穷取整的商。

- `ceilDiv(5, 3)` 是 2，`ceilDiv(-5, 3)` 是 -1，`ceilDiv(5, -3)` 是 -1，`ceilDiv(-5, -3)` 是 2。
- 能整除时等于精确商。divisor 为 0 时抛出 `IllegalArgumentException`。
- `Long.MIN_VALUE` 除以 -1 抛出 `ArithmeticException`。不调用 `Math.ceilDiv`。

```java
MathematicsUtil.ceilDiv(5L, 3L);  // 2
MathematicsUtil.ceilDiv(-5L, 3L); // -1
```

### TimeUtil 新增

已有的 `lengthOfUtcMonth` 没有变化。

#### `int dayOfUtcMonth(long millis)`

返回所在 UTC 月内的日，范围是 1 到 31。

- 日历与 `lengthOfUtcMonth` 相同。`0` 是 1970-01-01，返回 1。
- 不使用设备时区。long 边界不抛异常。

```java
TimeUtil.dayOfUtcMonth(0L);                 // 1
TimeUtil.dayOfUtcMonth(30L * 86400000L);    // 31
```

### ColorUtil 新增

已有的 `toHex` 和 `toRgbHex` 没有变化。

#### `int alpha(int color)`

返回 ARGB int 的 alpha，范围是 0 到 255。

- alpha 是最高字节。`alpha(0)` 是 0，`alpha(0x80FFFFFF)` 是 128，`alpha(0xFF000000)` 是 255。

```java
ColorUtil.alpha(0x80FFFFFF); // 128
ColorUtil.alpha(0);          // 0
```

### ObjectUtil 新增

已有的 `allNonNull` 和 `anyNull` 没有变化。

#### `boolean allNull(Object... values)`

判断参数是否全部为 null。

- 任一元素不是 null 时返回 false。全部元素都是 null 时返回 true。
- 数组本身为 null，或没有参数时返回 true。因此 `allNull(null)` 和 `allNonNull(null)` 都是 true。
- 空串和数值 0 都不是 null。

```java
ObjectUtil.allNull(null, null); // true
ObjectUtil.allNull("");         // false
ObjectUtil.allNull();           // true
```

### FileUtil 新增

已有的 `toSlash` 和 `stripTrailingSeparators` 没有变化。

#### `boolean hasTrailingSeparator(String pathOrName)`

判断路径最后一个字符是不是 `/` 或 `\`。

- null、空串或只含空白时返回 false。其余文本不 trim。
- `a/`、`a\` 和 `/` 返回 true。末尾空格返回 false。不访问磁盘。

```java
FileUtil.hasTrailingSeparator("a/");  // true
FileUtil.hasTrailingSeparator("a");   // false
FileUtil.hasTrailingSeparator(null);  // false
```

### CollectionUtil 新增

已有的 `lastIndexOf` 没有变化。

#### `<T> List<T> reversed(List<T> list)`

返回列表的逆序副本。

- `list` 为 null 时返回 null。不修改原列表。
- 空列表返回新的空 `ArrayList`。null 元素保留。结果可以修改。

```java
CollectionUtil.reversed(Arrays.asList("a", null, "b")); // b, null, a
CollectionUtil.reversed(null);                          // null
```

### RegexUtil 新增

已有的 `matches` 和 `findAll` 没有变化。

#### `String quote(String literal)`

把文本转成匹配其字面内容的正则。

- `literal` 为 null 时返回 null。其余情况返回 `Pattern.quote` 的结果。
- 空串得到 `\Q\E`。点、星号和反斜杠都按字面处理。

```java
RegexUtil.matches("a.b", RegexUtil.quote("a.b")); // true
RegexUtil.matches("axb", RegexUtil.quote("a.b")); // false
RegexUtil.quote(null);                            // null
```

### 新类 MoneyUtil

包名 `com.henry.common.utils.money`。把十进制金额换成最小货币单位，不用浮点，也不四舍五入。类不能实例化。`1.0.11` 没有这个类。

#### `long toMinor(String amount, int scale)`

把十进制金额换成最小单位。

- `scale` 只能是 0 到 8。`toMinor("12.34", 2)` 是 1234，`toMinor("1.2", 2)` 是 120，`toMinor("12", 2)` 是 1200。
- 允许首尾空白和可选的 `+`、`-`。必须有至少一位整数。小数位少于 scale 时在末尾补 0。
- 小数位多于 scale、空小数、第二个点、千分位或中间空格抛出 `IllegalArgumentException`，不四舍五入。
- `-0.00` 返回 0。结果超出 long 时抛出 `IllegalArgumentException`。

```java
MoneyUtil.toMinor("12.34", 2); // 1234
MoneyUtil.toMinor("1.2", 2);   // 120
MoneyUtil.toMinor("-0.00", 2); // 0
```

#### `String fromMinor(long minor, int scale)`

把最小单位写成十进制金额。

- `scale` 为 0 时不写小数点。否则按 scale 补齐小数，不去掉末尾 0。
- `fromMinor(5, 2)` 是 `0.05`，`fromMinor(-5, 2)` 是 `-0.05`，`fromMinor(100, 2)` 是 `1.00`。
- 不写千分位。`toMinor(fromMinor(minor, scale), scale)` 等于 minor。

```java
MoneyUtil.fromMinor(1234L, 2); // "12.34"
MoneyUtil.fromMinor(5L, 2);    // "0.05"
MoneyUtil.fromMinor(12L, 0);   // "12"
```

### 新类 BitUtil

包名 `com.henry.common.utils.bit`。读写 long 的单个二进制位。位号 0 是最低位，63 是符号位。类不能实例化。`1.0.11` 没有这个类。

#### `boolean testBit(long value, int index)`

判断第 index 位是否为 1。

- index 只能是 0 到 63，超出抛出 `IllegalArgumentException`。
- `testBit(Long.MIN_VALUE, 63)` 为 true。

```java
BitUtil.testBit(1L, 0);            // true
BitUtil.testBit(Long.MIN_VALUE, 63); // true
```

#### `long setBit(long value, int index)`

把第 index 位设为 1，其他位不变。

- 该位已经是 1 时返回原值。index 超出 0 到 63 抛出 `IllegalArgumentException`。
- `setBit(0L, 63)` 等于 `Long.MIN_VALUE`。

```java
BitUtil.setBit(0L, 0);  // 1
BitUtil.setBit(1L, 0);  // 1
BitUtil.setBit(0L, 63); // Long.MIN_VALUE
```

### TimeUtil 新增

已有的 `dayOfUtcMonth` 没有变化。

#### `int dayOfUtcYear(long millis)`

返回所在 UTC 年的第几天，范围是 1 到 366。

- 1 月 1 日是 1。闰年 2 月 29 日是 60，平年 3 月 1 日是 60。
- 日历与 `dayOfUtcMonth` 相同，不使用设备时区。long 边界不抛异常。

```java
TimeUtil.dayOfUtcYear(0L);              // 1
TimeUtil.dayOfUtcYear(31L * 86400000L); // 32，1970-02-01
```

### ColorUtil 新增

已有的 `alpha` 没有变化。

#### `int red(int color)`

返回 ARGB int 的红色分量，范围是 0 到 255。

- 红色是次高字节。`red(0x00FF0000)` 是 255，`red(0)` 是 0。不看 alpha。

```java
ColorUtil.red(0x80FF00AA); // 255
ColorUtil.red(0);          // 0
```

### VersionUtil 新增

已有的 `major` 没有变化。

#### `long minor(String version)`

返回版本号的第二段。

- 只有一段时返回 0。`minor("1")` 是 0，`minor("1.10.2")` 是 10，`minor("1.02")` 是 2。
- 解析规则与 `major` 相同。不 trim。非法文本抛出 `IllegalArgumentException`。

```java
VersionUtil.minor("1.10.2"); // 10
VersionUtil.minor("1");      // 0
```

### BytesUtil 新增

已有的 `equals` 没有变化。

#### `byte[] xor(byte[] left, byte[] right)`

按位异或两个等长数组，返回新数组。

- 任一边为 null，或长度不同，抛出 `IllegalArgumentException`。
- 两边都是空数组时返回空数组。不修改入参。`(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.xor(new byte[] {(byte) 0xff}, new byte[] {0x0f}); // {(byte) 0xf0}
BytesUtil.xor(new byte[0], new byte[0]);                    // 空数组
```

### Ipv6Util 新增

已有的 `isIpv6` 和 `normalize` 没有变化。

#### `boolean isLoopback(String text)`

判断是不是 IPv6 回环地址 `::1`。

- 必须先是合法 IPv6。`::1` 和 `0:0:0:0:0:0:0:1` 为 true。
- `::2`、`::`、`127.0.0.1`、`::ffff:127.0.0.1` 和 null 为 false，不抛异常。

```java
Ipv6Util.isLoopback("::1");                 // true
Ipv6Util.isLoopback("0:0:0:0:0:0:0:1");     // true
Ipv6Util.isLoopback("127.0.0.1");           // false
```

### CollectionUtil 新增

已有的 `reversed` 没有变化。

#### `boolean disjoint(Collection<?> left, Collection<?> right)`

判断两个集合有没有公共元素。

- 没有公共元素时返回 true。任一边为 null 时返回 false。任一边为空时返回 true。
- null 元素按集合自己的 `contains` 比较。`contains` 抛出的异常原样向外抛。不修改入参。

```java
CollectionUtil.disjoint(Arrays.asList("a"), Arrays.asList("b")); // true
CollectionUtil.disjoint(null, Arrays.asList("a"));               // false
```

### FileUtil 新增

已有的 `hasTrailingSeparator` 没有变化。

#### `boolean isHiddenName(String pathOrName)`

判断最后一段文件名是不是隐藏名。

- 文件名以 `.` 开头，并且不是 `.` 或 `..` 时返回 true。
- `dir/.gitignore` 为 true。`a.`、空白和以分隔符结尾的目录为 false。不访问磁盘。

```java
FileUtil.isHiddenName("dir/.gitignore"); // true
FileUtil.isHiddenName("..");             // false
FileUtil.isHiddenName(null);             // false
```

### QueryStringUtil 新增

已有的 `parse` 和 `build` 没有变化。

#### `String get(String query, String key)`

读取查询串里某个键的值。

- 解析规则与 `parse` 相同。重复键返回最后一次的值。
- key 为 null，或键不存在时返回 null。存在但值为空串时返回空串。
- 解码失败时异常原样抛出。

```java
QueryStringUtil.get("?a=1&b=2", "a"); // "1"
QueryStringUtil.get("a=", "a");       // ""
QueryStringUtil.get("a=1", "b");      // null
```

### 新类 PercentUtil

包名 `com.henry.common.utils.percent`。计算精确百分比和基点，不能整除时拒绝，不四舍五入。类不能实例化。`1.0.11` 没有这个类。

#### `long percent(long numerator, long denominator)`

返回精确的整数百分比。

- `percent(1, 4)` 是 25。`percent(1, 3)` 不能整除，抛出 `IllegalArgumentException`。
- 结果符号与商相同。`percent(-1, 4)` 是 -25。分子为 0 时返回 0。
- 分母为 0，或结果超出 long 时抛出 `IllegalArgumentException`。

```java
PercentUtil.percent(1L, 4L);  // 25
PercentUtil.percent(-1L, 4L); // -25
```

#### `long basisPoints(long numerator, long denominator)`

返回精确的基点。10000 基点等于 100%。

- `basisPoints(1, 4)` 是 2500。不能整除、分母为 0 或结果超出 long 时抛出 `IllegalArgumentException`。

```java
PercentUtil.basisPoints(1L, 4L);     // 2500
PercentUtil.basisPoints(1L, 10000L); // 1
```

### 新类 IntervalUtil

包名 `com.henry.common.utils.interval`。半开区间 `[startInclusive, endExclusive)`。与 `MathematicsUtil.isInRange` 的闭区间不同。类不能实例化。`1.0.11` 没有这个类。

#### `boolean contains(long value, long startInclusive, long endExclusive)`

判断值是否落在半开区间内。

- 包含下界，不包含上界。两端相等时区间为空，返回 false。
- 上界小于下界时抛出 `IllegalArgumentException`，不交换边界。

```java
IntervalUtil.contains(0L, 0L, 10L);  // true
IntervalUtil.contains(10L, 0L, 10L); // false
```

#### `long length(long startInclusive, long endExclusive)`

返回半开区间的长度。

- 两端相等时返回 0。上界小于下界时抛出 `IllegalArgumentException`。
- 差值无法用 long 表示时抛出 `ArithmeticException`。

```java
IntervalUtil.length(0L, 10L); // 10
IntervalUtil.length(5L, 5L);  // 0
```

### TimeUtil 新增

已有的 `dayOfUtcYear` 没有变化。

#### `int hourOfUtcDay(long millis)`

返回所在 UTC 日的小时，范围是 0 到 23。

- 日界是 floor，不是向 0 截断。`0` 返回 0，`-1` 返回 23。
- 不使用设备时区，也不抛异常。

```java
TimeUtil.hourOfUtcDay(3600000L); // 1
TimeUtil.hourOfUtcDay(-1L);      // 23
```

### ColorUtil 新增

已有的 `red` 没有变化。

#### `int green(int color)`

返回 ARGB int 的绿色分量，范围是 0 到 255。

- 绿色是第三个字节。`green(0x0000FF00)` 是 255。不看 alpha 和红色。

```java
ColorUtil.green(0x0000FF00); // 255
ColorUtil.green(0);          // 0
```

### BitUtil 新增

已有的 `setBit` 和 `testBit` 没有变化。

#### `long clearBit(long value, int index)`

把第 index 位清为 0，其他位不变。

- 该位已经是 0 时返回原值。index 超出 0 到 63 抛出 `IllegalArgumentException`。
- `clearBit(Long.MIN_VALUE, 63)` 等于 0。

```java
BitUtil.clearBit(3L, 0);              // 2
BitUtil.clearBit(Long.MIN_VALUE, 63); // 0
```

### Ipv6Util 新增

已有的 `isLoopback` 没有变化。

#### `boolean isUnspecified(String text)`

判断是不是未指定地址 `::`。

- 必须先是合法 IPv6。全写的 8 个 0 也算。
- `::1`、`0.0.0.0` 和 null 返回 false，不抛异常。

```java
Ipv6Util.isUnspecified("::");                 // true
Ipv6Util.isUnspecified("0:0:0:0:0:0:0:0");    // true
Ipv6Util.isUnspecified("::1");                // false
```

### ArrayUtil 新增

已有的 `equals(int[], int[])` 没有变化。

#### `int min(int[] data)`

返回 int 数组中的最小值。

- data 为 null 或长度为 0 时抛出 `IllegalArgumentException`。
- 包含 `Integer.MIN_VALUE`。不修改 data。

```java
ArrayUtil.min(new int[] {3, -1, 1}); // -1
```

### VersionUtil 新增

已有的 `minor` 没有变化。

#### `long patch(String version)`

返回版本号的第三段。

- 不足三段时返回 0。`patch("1.2.10")` 是 10，`patch("1.2")` 是 0。
- 解析规则与 `minor` 相同。非法文本抛出 `IllegalArgumentException`。

```java
VersionUtil.patch("1.2.10"); // 10
VersionUtil.patch("1");      // 0
```

### QueryStringUtil 新增

已有的 `get` 没有变化。

#### `boolean containsKey(String query, String key)`

判断解码后的查询串是否包含某个键。

- 空值的键也算存在。query 或 key 为 null，或键不存在时返回 false。
- 解码失败时异常原样抛出。

```java
QueryStringUtil.containsKey("a=", "a"); // true
QueryStringUtil.containsKey("a=1", "b"); // false
```

### EmailUtil 新增

已有的 `isValid`、`domain` 和 `local` 没有变化。

#### `String normalize(String email)`

把合法邮箱的域名转成小写，local 部分保持原样。

- 只把域名里的 `A-Z` 转成小写。不合法时返回空串，不抛异常，也不 trim。
- 域名本来没有大写字母时返回原字符串。

```java
EmailUtil.normalize("User@Example.COM"); // "User@example.com"
EmailUtil.normalize("not-an-email");     // ""
```

## 1.0.11 新增

下面的类和方法从 `1.0.11` 起可以通过 JitPack 使用。`1.0.10` 没有它们，不能通过 `CommonUtils:1.0.10` 调用。`1.0.10` 已有方法的签名和返回值没有改。

这一节收录 `1.0.10` 之后的全部新 API，包括 2026-11-30 起就在 main 上的 `EmailUtil`、`IdnUtil` 和当时新增的已有类方法。这些 API 不能通过 `CommonUtils:1.0.10` 调用。

这一节的目录：

- 新类 `IsbnUtil`：`isValid`、`toIsbn13`
- 新类 `HttpDateUtil`：`format`、`parse`
- `StringUtil.padStart`
- `ArrayUtil.endsWith(Object[], Object[])`
- `BytesUtil.subarray`
- `CollectionUtil.indexOf(List, Object)`
- `TimeUtil.startOfUtcWeek`
- `IpUtil.isBroadcast`
- `UuidUtil.toCompact`
- `GzipUtil.isGzip`
- 新类 `EmailUtil`：`isValid`、`domain`
- 新类 `IdnUtil`：`toAscii`、`toUnicode`
- `StringUtil.lastIndexOfIgnoreCase`
- `ArrayUtil.endsWith(int[], int[])`
- `BytesUtil.lastIndexOf(byte[], byte[])`
- `CollectionUtil.getOrDefault(List, int, T)`
- `TimeUtil.endOfUtcMinute`
- `IpUtil.isMulticast`
- `UuidUtil.normalize`
- `VersionUtil.isValid`

### 新类 IsbnUtil

包名 `com.henry.common.utils.isbn`。校验 ISBN-10 和 ISBN-13，并把合法 ISBN-10 转成 ISBN-13。不加新依赖，不使用 Android API。类不能实例化。`1.0.10` 没有这个类。

#### `boolean isValid(String text)`

判断文本是不是合法 ISBN-10 或 ISBN-13。

- 允许内嵌的 `-` 和空格。不 trim 首尾。以空格开头或结尾时返回 false，这些空格不会被删掉。
- 去掉全部 `-` 和其余空格后再校验。制表符、换行、不间断空格都不是分隔符，出现时返回 false。
- null、空串、去掉分隔符后长度不是 10 或 13、含非法字符时返回 false，不抛异常。
- ISBN-10：前 9 位是数字，最后一位是数字或 `X`/`x`（值为 10）。权重从左到右是 10 到 1，加权和是 11 的倍数。
- ISBN-13：必须是 13 位数字，前缀必须是 `978` 或 `979`。权重从左起交替为 1 和 3，加权和是 10 的倍数。
- 不接受 9 位无校验本、前缀不是 978/979 的 13 位数字，以及错误校验位。

```java
IsbnUtil.isValid("978-0-306-40615-7"); // true
IsbnUtil.isValid("0 306 40615 2");     // true
IsbnUtil.isValid("0-8044-2957-x");     // true
IsbnUtil.isValid("9791234567896");     // true
IsbnUtil.isValid(null);                // false
IsbnUtil.isValid("");                  // false
IsbnUtil.isValid(" 9780306406157");    // false
IsbnUtil.isValid("9780306406157 ");    // false
IsbnUtil.isValid("978\t0306406157");   // false
IsbnUtil.isValid("030640615");         // false
IsbnUtil.isValid("9771234567898");     // false
IsbnUtil.isValid("978-0-306-40615-6"); // false
```

#### `String toIsbn13(String text)`

按与 `isValid` 相同的规则识别，返回 13 位数字。

- 已经是合法 ISBN-13 时，返回去掉分隔符的 13 位数字，不加连字符。
- 合法 ISBN-10 转成 `978` + 前 9 位数字 + 新的 ISBN-13 校验位。`X`/`x` 不进入结果。
- 非法输入抛出 `IllegalArgumentException`。不改变 `isValid`：非法文本仍然返回 false，不抛异常。

```java
IsbnUtil.toIsbn13("0-306-40615-2");     // "9780306406157"
IsbnUtil.toIsbn13("978-0-306-40615-7"); // "9780306406157"
IsbnUtil.toIsbn13("0 306 40615 2");     // "9780306406157"
IsbnUtil.toIsbn13("080442957X");        // "9780804429573"
IsbnUtil.toIsbn13("9791234567896");     // "9791234567896"
IsbnUtil.isValid("978-0-306-40615-6");  // false
IsbnUtil.toIsbn13(null);                // 抛出 IllegalArgumentException
IsbnUtil.toIsbn13("030640615");         // 抛出 IllegalArgumentException
```

### 新类 HttpDateUtil

包名 `com.henry.common.utils.httpdate`。只实现 RFC 7231 的 IMF-fixdate（RFC 1123），例如 `Sun, 06 Nov 1994 08:49:37 GMT`。不实现 rfc850，也不实现 asctime。始终使用 GMT。星期和月份是固定英文缩写（`Sun` 到 `Sat`，`Jan` 到 `Dec`），不受设备默认 Locale 影响。使用 `Locale.US` 和 GMT 的 `Calendar`，不使用 `java.time`，不使用 Android API。不考虑闰秒。类不能实例化。`1.0.10` 没有这个类。

#### `String format(long millis)`

把 epoch 毫秒格式化成固定 29 字符 `"EEE, dd MMM yyyy HH:mm:ss GMT"`。日是两位，不足补 0。年也是四位。毫秒不写入结果，相当于落到该秒，不四舍五入进位。

- 公历年不在 1 到 9999，因而不能写成这 29 个字符时，抛出 `IllegalArgumentException`。`Long.MIN_VALUE` 和 `Long.MAX_VALUE` 都属于这种情况。

```java
HttpDateUtil.format(784111777000L); // "Sun, 06 Nov 1994 08:49:37 GMT"
HttpDateUtil.format(0L);            // "Thu, 01 Jan 1970 00:00:00 GMT"
HttpDateUtil.format(345600000L);    // "Mon, 05 Jan 1970 00:00:00 GMT"
HttpDateUtil.format(-1L);           // "Wed, 31 Dec 1969 23:59:59 GMT"
HttpDateUtil.format(Long.MAX_VALUE); // 抛出 IllegalArgumentException
```

#### `long parse(String text)`

只接受上面这种 IMF-fixdate。不 trim。

- null、空串、格式不对、日期不存在（如 31 Feb）、星期与日期不一致、时区不是 `GMT`，以及其他非法输入，都抛出 `IllegalArgumentException`，不返回 0。
- 不接受 `UTC`、`gmt`、小写星期或月份、rfc850 和 asctime。秒为 60 时拒绝。
- 成功时毫秒位是 0。`parse(format(millis))` 等于该毫秒所在秒的起点。

```java
HttpDateUtil.parse("Sun, 06 Nov 1994 08:49:37 GMT"); // 784111777000
HttpDateUtil.parse("Thu, 01 Jan 1970 00:00:00 GMT"); // 0
HttpDateUtil.parse("Wed, 31 Dec 1969 23:59:59 GMT"); // -1000
HttpDateUtil.parse("Tue, 29 Feb 2000 00:00:00 GMT"); // 合法闰日
HttpDateUtil.parse(null);                            // 抛出 IllegalArgumentException
HttpDateUtil.parse("");                              // 抛出 IllegalArgumentException
HttpDateUtil.parse(" Sun, 06 Nov 1994 08:49:37 GMT"); // 抛出 IllegalArgumentException
HttpDateUtil.parse("Mon, 06 Nov 1994 08:49:37 GMT");  // 抛出 IllegalArgumentException
HttpDateUtil.parse("Sun, 31 Feb 2000 00:00:00 GMT");  // 抛出 IllegalArgumentException
HttpDateUtil.parse("Sun, 06 Nov 1994 08:49:37 UTC");  // 抛出 IllegalArgumentException
HttpDateUtil.parse("Sunday, 06-Nov-94 08:49:37 GMT"); // 抛出 IllegalArgumentException
HttpDateUtil.parse("Sun Nov  6 08:49:37 1994");       // 抛出 IllegalArgumentException
```

### StringUtil 新增

已有的 `lastIndexOfIgnoreCase` 没有变化。

#### `String padStart(String text, int minLength, char padChar)`

在 text 左侧补 `padChar`，直到长度达到 `minLength`。

- `text` 为 null 时返回 null，不抛异常。`minLength` 为负数时也是这样。
- `text` 不是 null 且 `minLength < 0` 时抛出 `IllegalArgumentException`。
- `text.length() >= minLength` 时返回原来的字符串。
- 否则在左侧补 `padChar`，直到长度为 `minLength`。不 trim，也不修改现有方法。

```java
StringUtil.padStart(null, 4, '0');  // null
StringUtil.padStart(null, -1, '0'); // null
StringUtil.padStart("abc", 5, '0'); // "00abc"
StringUtil.padStart("abc", 3, '0'); // "abc"
StringUtil.padStart("abc", 2, '0'); // "abc"
StringUtil.padStart("", 2, 'x');    // "xx"
StringUtil.padStart(" a", 4, '0');  // "00 a"
StringUtil.padStart("abc", -1, '0'); // 抛出 IllegalArgumentException
```

### ArrayUtil 新增

已有的 `endsWith(int[], int[])` 没有改行为。见本节后面的 int[] 说明。

#### `boolean endsWith(Object[] data, Object[] suffix)`

判断对象数组是否以后缀结尾。规则与 `endsWith(int[], int[])` 对称。

- `data` 或 `suffix` 为 null 时返回 false。
- `suffix` 为空数组且 `data` 不是 null 时返回 true，包括 `data` 也是空数组。
- 后缀比原数组长时返回 false。不修改入参。
- 元素比较与 `indexOf(Object[], Object)` 相同：两端都为 null 算匹配，否则用 `equals`。元素本身是数组时只按引用相等。
- `endsWith(null, null)` 会同时匹配 `int[]` 和 `Object[]`。调用处要把 null 转成 `(int[])` 或 `(Object[])`。

```java
ArrayUtil.endsWith(new Object[] {"a", null, "b"}, new Object[] {null, "b"}); // true
ArrayUtil.endsWith(new Object[] {"a", null}, new Object[] {null});           // true
ArrayUtil.endsWith(new Object[] {"a"}, new Object[0]);                       // true
ArrayUtil.endsWith(new Object[0], new Object[0]);                            // true
ArrayUtil.endsWith((Object[]) null, new Object[] {"a"});                     // false
ArrayUtil.endsWith((Object[]) null, (Object[]) null);                        // false
ArrayUtil.endsWith((int[]) null, (int[]) null);                              // false
ArrayUtil.endsWith(new int[] {1, 2, 3}, new int[] {2, 3});                   // true
ArrayUtil.endsWith(new String[] {"A", "b"}, new Object[] {"B"});             // false
```

### BytesUtil 新增

已有的 `lastIndexOf(byte[], byte[])` 没有变化。

#### `byte[] subarray(byte[] data, int startInclusive, int endExclusive)`

返回 byte 数组的一段。语义与 `ArrayUtil.subarray(int[], int, int)` 完全一致。

- `data` 为 null 时返回 null。
- 要求 `0 <= startInclusive <= endExclusive <= data.length`，否则抛出 `IndexOutOfBoundsException`。
- 不修改原数组，返回新数组。起止相等时返回长度为 0 的新数组。超过长度时不补 0。

```java
byte[] data = new byte[] {1, 2, 3, 4};
BytesUtil.subarray(null, 0, 0);          // null
BytesUtil.subarray(data, 1, 3);          // {2, 3}
BytesUtil.subarray(data, 2, 2).length;   // 0
BytesUtil.subarray(data, 0, 4).length;   // 4
BytesUtil.subarray(data, 0, 5);          // 抛出 IndexOutOfBoundsException
BytesUtil.subarray(data, -1, 1);         // 抛出 IndexOutOfBoundsException
BytesUtil.subarray(data, 3, 2);          // 抛出 IndexOutOfBoundsException
```

### CollectionUtil 新增

已有的 `getOrDefault(List, int, T)` 没有变化。

#### `int indexOf(List<?> data, Object value)`

返回 value 在列表中第一次出现的下标。

- `data` 为 null 或未找到时返回 -1，不抛异常。
- `value` 允许为 null。列表里的 null 元素与 `value == null` 算匹配。
- 其他元素用 `equals`。从左往右找第一次匹配。不修改列表。

```java
List<String> data = Arrays.asList("a", null, "a");
CollectionUtil.indexOf(data, "a");   // 0
CollectionUtil.indexOf(data, null);  // 1
CollectionUtil.indexOf(data, "b");   // -1
CollectionUtil.indexOf(null, "a");   // -1
CollectionUtil.indexOf(null, null);  // -1
CollectionUtil.getOrDefault(data, 0, "fallback"); // "a"
```

### TimeUtil 新增

已有的 `startOfUtcDay`、`startOfUtcHour`、`startOfUtcMinute` 和各个 `endOf` 方法没有变化。

#### `long startOfUtcWeek(long millis)`

返回 millis 所在 ISO-8601 周的起点，也就是该周周一 00:00:00.000 UTC。不使用设备时区。

- 1970-01-01 是周四，它所在周的起点是 1969-12-29 00:00:00.000 UTC，即 `-259200000`。
- 已经是周一时返回该日 00:00:00.000 UTC。周日属于前一周，起点是再往前的那个周一。
- 结果无法用 long 表示时抛出 `ArithmeticException`，检测方式和 `startOfUtcDay`、`startOfUtcHour` 一样。`Long.MIN_VALUE`，以及比 long 能表示的最早 UTC 日更早的时间，都会抛出。

```java
TimeUtil.startOfUtcWeek(0L);                  // -259200000
TimeUtil.startOfUtcWeek(-1L);                 // -259200000
TimeUtil.startOfUtcWeek(-259200000L);         // -259200000
TimeUtil.startOfUtcWeek(-259200001L);         // -864000000
TimeUtil.startOfUtcWeek(345600000L);          // 345600000，1970-01-05 周一
TimeUtil.startOfUtcWeek(Long.MIN_VALUE);      // 抛出 ArithmeticException
TimeUtil.startOfUtcDay(0L);                   // 0
TimeUtil.startOfUtcHour(0L);                  // 0
```

### IpUtil 新增

已有的 `isIpv4`、`isPrivate`、`isMulticast`、`isLinkLocal` 和 `isLoopback` 没有变化。

#### `boolean isBroadcast(String text)`

判断文本是不是有限广播地址 `255.255.255.255`。

- 必须先是本类认可的合法 IPv4：不 trim，不接受前导零，不接受 IPv6。然后四段都必须是 255。
- 其他地址、非法 IPv4、null 和空串都返回 false，不抛异常。
- 不做网段定向广播判断。`192.168.0.255` 返回 false。

```java
IpUtil.isBroadcast("255.255.255.255");  // true
IpUtil.isBroadcast("255.255.255.254");  // false
IpUtil.isBroadcast("192.168.0.255");    // false
IpUtil.isBroadcast("224.0.0.1");        // false
IpUtil.isBroadcast(null);               // false
IpUtil.isBroadcast("");                 // false
IpUtil.isBroadcast(" 255.255.255.255"); // false
IpUtil.isBroadcast("255.255.255.255 "); // false
IpUtil.isBroadcast("0255.255.255.255"); // false
IpUtil.isMulticast("255.255.255.255");  // false
IpUtil.isPrivate("10.0.0.1");           // true
IpUtil.isIpv4("255.255.255.255");       // true
```

### UuidUtil 新增

已有的 `isValid` 和 `normalize` 没有变化。无连字符的 32 位十六进制仍然不是 `isValid`。`normalize` 成功时仍然返回带连字符的 36 字符文本。

#### `String toCompact(String text)`

把 UUID 文本收成 32 位小写十六进制，不含连字符。输入规则与 `normalize` 相同。

- 接受 `isValid` 的带连字符形式（大小写不敏感），以及恰好 32 位十六进制且没有任何连字符的文本（大小写不敏感）。
- 成功时返回 32 位小写十六进制。
- null、空串、只含空白、长度或字符不合法、连字符位置不对，都抛出 `IllegalArgumentException`。不 trim。错误信息与 `normalize` 相同。

```java
UuidUtil.toCompact("550E8400-E29B-41D4-A716-446655440000"); // "550e8400e29b41d4a716446655440000"
UuidUtil.toCompact("550E8400E29B41D4A716446655440000");     // "550e8400e29b41d4a716446655440000"
UuidUtil.isValid("550E8400E29B41D4A716446655440000");       // false
UuidUtil.normalize("550E8400E29B41D4A716446655440000");     // "550e8400-e29b-41d4-a716-446655440000"
UuidUtil.toCompact(null); // 抛出 IllegalArgumentException
UuidUtil.toCompact(" ");   // 抛出 IllegalArgumentException
```

### GzipUtil 新增

已有的 `compress` 和 `decompress` 没有变化。

#### `boolean isGzip(byte[] data)`

只检查 gzip 魔数，不尝试完整解压。

- 长度至少为 2，且 `data[0] == (byte) 0x1f`、`data[1] == (byte) 0x8b` 时返回 true。
- `data` 为 null、长度不足 2，或魔数不匹配时返回 false，不抛异常。
- `compress(null)` 得到的空数组返回 false。`compress` 传入非 null（包括空数组）的结果返回 true。
- 不修改入参，也不修改 `compress` 和 `decompress`。

```java
GzipUtil.isGzip(null);                              // false
GzipUtil.isGzip(new byte[0]);                       // false
GzipUtil.isGzip(GzipUtil.compress(null));           // false
GzipUtil.isGzip(GzipUtil.compress(new byte[0]));    // true
GzipUtil.isGzip(GzipUtil.compress(new byte[] {1})); // true
GzipUtil.isGzip(new byte[] {(byte) 0x1f});          // false
GzipUtil.isGzip(new byte[] {(byte) 0x1f, (byte) 0x8b}); // true
```

### 新类 EmailUtil

包名 `com.henry.common.utils.email`。实用的邮箱格式判断，不是完整的 RFC 5322。不使用 Android API。类不能实例化。`1.0.10` 没有这个类。

#### `boolean isValid(String text)`

判断文本是不是本类接受的邮箱。

- 必须恰好有一个 `@`，而且 `@` 两侧都非空。
- local 只允许 ASCII 字母、数字和 `. _ % + -`。
- domain 只允许 ASCII 字母、数字和 `. -`，并且至少含一个点。因此 `a@localhost` 返回 false。
- local 和 domain 都不能以点开头或结尾，也不能有连续点。
- 连字符可以出现在标签首尾。本方法只限制点的位置，所以 `a@-b.c`、`a@b-.c`、`a@b.-c` 都返回 true。
- 不含空白、CR、LF。不 trim。null 和空串返回 false。
- 不支持显示名（`Name <a@b.com>`）、引号局部（`"a"@b.com`）、尖括号、注释（`a(b)@c.com`）和方括号 IP 字面量（`a@[127.0.0.1]`）。
- `a@127.0.0.1` 没有方括号，域名只用了允许的数字和点，返回 true。这不是方括号 IP 字面量。
- 不识别非 ASCII 邮箱。不抛异常。

```java
EmailUtil.isValid("user.name+tag@example.com"); // true
EmailUtil.isValid("A@B.C");                     // true
EmailUtil.isValid(null);                        // false
EmailUtil.isValid("");                          // false
EmailUtil.isValid(" a@b.c");                    // false
EmailUtil.isValid("a@b.c ");                    // false
EmailUtil.isValid("a@@b.com");                  // false
EmailUtil.isValid("a@localhost");               // false
EmailUtil.isValid("a..b@c.com");                // false
EmailUtil.isValid("Name <a@b.com>");            // false
EmailUtil.isValid("a@[127.0.0.1]");             // false
```

#### `String domain(String email)`

仅当 `isValid(email)` 为 true 时，返回 `@` 之后的域名原文，保留大小写。否则返回 `""`。不抛异常，也不 trim。

```java
EmailUtil.domain("User+tag@Example.COM"); // "Example.COM"
EmailUtil.domain("A@B.C");                // "B.C"
EmailUtil.domain(null);                   // ""
EmailUtil.domain("a@localhost");          // ""
EmailUtil.domain("not-an-email");         // ""
```

### 新类 IdnUtil

包名 `com.henry.common.utils.idn`。只处理点分隔的域名标签，不解析 URL、scheme 或路径。使用 JDK `java.net.IDN`，不附加 flag，因此没有 `ALLOW_UNASSIGNED`，也没有 `USE_STD3_ASCII_RULES`。不加新依赖，不使用 Android API。类不能实例化。`1.0.10` 没有这个类。

#### `String toAscii(String domain)`

把 Unicode 域名转成 ASCII / Punycode，直接调用 `IDN.toASCII(domain)`。

- null 或空串返回 `""`。非法输入抛出 `IllegalArgumentException`，不截断。
- 纯 ASCII 标签保留原大小写。`Example.COM` 仍是 `Example.COM`。
- 含非 ASCII 的标签按 Nameprep 折叠大小写。同一域名里的纯 ASCII 标签仍保留大小写：`Bücher.Example` 得到 `xn--bcher-kva.Example`。
- 已经是 Punycode 的 ASCII 标签原样返回，包括 `xn--` 前缀的大小写。`XN--FIQS8S` 仍是 `XN--FIQS8S`，不会先解码再编码成小写。
- 尾随点保留。`中国.cn.` 得到 `xn--fiqs8s.cn.`。根标签 `.` 得到 `.`。
- 前导点或连续点是空标签，抛出 `IllegalArgumentException`。
- 单个标签最长 63。更长时抛出 `IllegalArgumentException`。
- `U+002E`、`U+3002`、`U+FF0E`、`U+FF61` 都当作分隔点，输出统一成 `.`。
- `ß` 按 Nameprep 映射成 `ss`：`straße.de` 得到 `strasse.de`。
- 未启用 STD3，所以空格、下划线和标签首尾的连字符不会仅因此被拒绝。
- 不拆 URL。`http://中国.cn` 会把 `http://中国` 整段当成一个标签，得到 `xn--http://-m43k486d.cn`。

```java
IdnUtil.toAscii("中国.cn");       // "xn--fiqs8s.cn"
IdnUtil.toAscii("例子.测试");     // "xn--fsqu00a.xn--0zwm56d"
IdnUtil.toAscii("例子。测试");    // "xn--fsqu00a.xn--0zwm56d"
IdnUtil.toAscii("Example.COM");   // "Example.COM"
IdnUtil.toAscii("XN--FIQS8S");    // "XN--FIQS8S"
IdnUtil.toAscii("中国.cn.");      // "xn--fiqs8s.cn."
IdnUtil.toAscii(null);            // ""
IdnUtil.toAscii("");              // ""
IdnUtil.toAscii("example..com");  // 抛出 IllegalArgumentException
IdnUtil.toAscii("straße.de");     // "strasse.de"
```

#### `String toUnicode(String domain)`

反向转换。null 或空串返回 `""`。`IDN.toUnicode` 失败时会原样返回；本方法先用同样的 `IDN.toASCII` 规则检查，非法输入抛出 `IllegalArgumentException`，不静默留下原文。

- ACE 前缀大小写不敏感。`XN--FIQS8S.CN` 得到 `中国.CN`，ASCII 标签 `CN` 保留大写。
- 纯 ASCII 且不是有效 Punycode 的文本原样返回，大小写不变。
- 已经是 Unicode、且不是 ACE 的标签也原样返回。`toUnicode("straße.de")` 仍是 `straße.de`，而 `toUnicode(toAscii("straße.de"))` 是 `strasse.de`。Nameprep 有映射时，往返不一定回到原文。
- 尾随点保留。分隔点 `U+3002`、`U+FF0E`、`U+FF61` 会变成 `.`。
- 空标签、超长标签，以及 `toAscii` 拒绝的其他输入，都抛出 `IllegalArgumentException`。
- 畸形但全为 ASCII 的 `xn--` 文本（如 `xn--`、`xn--zzzz`）按普通标签原样返回，不抛异常。

```java
IdnUtil.toUnicode("xn--fiqs8s.cn");             // "中国.cn"
IdnUtil.toUnicode("XN--FIQS8S.CN");             // "中国.CN"
IdnUtil.toUnicode("xn--fsqu00a.xn--0zwm56d");   // "例子.测试"
IdnUtil.toUnicode("xn--fiqs8s.cn.");            // "中国.cn."
IdnUtil.toUnicode("Example.COM");               // "Example.COM"
IdnUtil.toUnicode(null);                        // ""
IdnUtil.toUnicode("");                          // ""
IdnUtil.toUnicode("a..b");                      // 抛出 IllegalArgumentException
IdnUtil.toUnicode(IdnUtil.toAscii("中国.cn"));  // "中国.cn"
IdnUtil.toUnicode("straße.de");                 // "straße.de"
IdnUtil.toUnicode(IdnUtil.toAscii("straße.de")); // "strasse.de"
```

### StringUtil 新增

已有的 `indexOfIgnoreCase` 没有变化，仍然返回第一次出现的下标。

#### `int lastIndexOfIgnoreCase(String text, String search)`

返回 search 在 text 中最后一次出现的下标，只忽略 ASCII 大小写。规则与 `indexOfIgnoreCase` 相同。

- `text` 或 `search` 为 null 时返回 -1。
- `search` 为空串且 `text` 不是 null 时返回 `text.length()`，包括 `text` 也是空串。这与 `String.lastIndexOf("")` 一致，空串最后出现在末尾。
- 未找到时返回 -1。多次出现时返回最后一次的起始下标。
- 只把 `A-Z` 看成与 `a-z` 相同。`İ` 不等于 `i`，`Ω` 不等于 `ω`。
- 不 trim。

```java
StringUtil.lastIndexOfIgnoreCase("aAaA", "aa");     // 2
StringUtil.indexOfIgnoreCase("aAaA", "aa");         // 0
StringUtil.lastIndexOfIgnoreCase("xxAbCxxAbC", "abc"); // 7
StringUtil.lastIndexOfIgnoreCase("abc", "");        // 3
StringUtil.lastIndexOfIgnoreCase(null, "a");        // -1
StringUtil.lastIndexOfIgnoreCase("İ", "i");         // -1
StringUtil.lastIndexOfIgnoreCase(" abc", "ab");     // 1
```

### ArrayUtil 新增 `endsWith(int[], int[])`

已有的 `startsWith(int[], int[])` 没有变化。`endsWith(Object[], Object[])` 见上面，`int[]` 方法的行为没有改。

#### `boolean endsWith(int[] data, int[] suffix)`

判断 int 数组是否以后缀结尾。规则与 `startsWith(int[], int[])` 对称。

- `data` 或 `suffix` 为 null 时返回 false。
- `suffix` 为空数组且 `data` 不是 null 时返回 true，包括 `data` 也是空数组。
- 后缀比原数组长时返回 false。不修改入参。
- 另有 `endsWith(Object[], Object[])`。`endsWith(null, null)` 会同时匹配两个重载，调用处要把 null 转成 `(int[])` 或 `(Object[])`。本方法本身的行为不变。

```java
ArrayUtil.endsWith(new int[] {1, 2, 3}, new int[] {2, 3}); // true
ArrayUtil.endsWith(new int[] {1, 2, 3}, new int[0]);       // true
ArrayUtil.endsWith((int[]) null, new int[] {1});           // false
ArrayUtil.endsWith((int[]) null, (int[]) null);            // false
ArrayUtil.endsWith(new int[0], new int[0]);                // true
ArrayUtil.endsWith(new int[] {1, 2}, new int[] {1, 2, 3}); // false
ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {1, 2}); // true
```

### BytesUtil 新增

已有的 `indexOf(byte[], byte[])` 和 `lastIndexOf(byte[], byte)` 没有变化。

#### `int lastIndexOf(byte[] data, byte[] pattern)`

查找 pattern 在 data 中最后一次出现的起始下标。规则与 `indexOf(byte[], byte[])` 对称，从后往前找。

- `data` 或 `pattern` 为 null 时返回 -1。
- `pattern` 为空数组且 `data` 不是 null 时返回 `data.length`，包括 `data` 也是空数组。
- 找不到时返回 -1。比较的是 8 位值，`(byte) 0xff` 与 `(byte) -1` 相同。不修改入参。

```java
byte[] data = new byte[] {1, 2, 3, 2, 3};
BytesUtil.lastIndexOf(data, new byte[] {2, 3});                 // 3
BytesUtil.indexOf(data, new byte[] {2, 3});                     // 1
BytesUtil.lastIndexOf(new byte[] {1}, new byte[0]);             // 1
BytesUtil.lastIndexOf((byte[]) null, new byte[] {1});           // -1
BytesUtil.lastIndexOf(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}); // 0
BytesUtil.lastIndexOf(data, (byte) 2);                          // 3
```

### CollectionUtil 新增

已有的 `getOrDefault(Map, Object, V)` 没有变化。`getOrDefault(null, "k", "fallback")` 的键是字符串，仍然走 Map 重载。

#### `<T> T getOrDefault(List<T> list, int index, T defaultValue)`

按下标读取列表元素；下标不可用时返回默认值。这是 List 重载。

- `list` 为 null、`index < 0`，或 `index >= size` 时返回 `defaultValue`。`defaultValue` 允许为 null。
- 下标合法时返回该元素。元素本身是 null 时仍返回 null，不用 `defaultValue` 代替。
- 不修改 list。
- 第二个参数是 int。`null` 字面量需要强制转换成 `List`，否则会和 Map 重载冲突。

```java
List<String> data = Arrays.asList("a", null);
CollectionUtil.getOrDefault(data, 0, "fallback");              // "a"
CollectionUtil.getOrDefault(data, 1, "fallback");              // null
CollectionUtil.getOrDefault(data, 2, "fallback");              // "fallback"
CollectionUtil.getOrDefault(data, -1, "fallback");             // "fallback"
CollectionUtil.getOrDefault((List<String>) null, 0, "fallback"); // "fallback"
CollectionUtil.getOrDefault(null, "k", "fallback");            // "fallback"，仍是 Map 重载
```

### TimeUtil 新增

已有的 `startOfUtcMinute` 和 `endOfUtcHour` 没有变化。

#### `long endOfUtcMinute(long millis)`

返回 millis 所在 UTC 分钟的最后一毫秒。等于 `startOfUtcMinute(millis) + 59999`。不使用设备时区。

- 溢出检测与 `endOfUtcHour` 相同。分钟起点无法表示，或起点加 59999 溢出时，抛出 `ArithmeticException`。
- `endOfUtcMinute(0)` 是 `59999`。`endOfUtcMinute(59999)` 是 `59999`。`endOfUtcMinute(60000)` 是 `119999`。
- `endOfUtcMinute(-1)` 是 `-1`。`endOfUtcMinute(-60001)` 是 `-60001`。
- `Long.MAX_VALUE` 和 `Long.MIN_VALUE` 都抛出 `ArithmeticException`。

```java
TimeUtil.endOfUtcMinute(0L);           // 59999
TimeUtil.endOfUtcMinute(59999L);       // 59999
TimeUtil.endOfUtcMinute(60000L);       // 119999
TimeUtil.endOfUtcMinute(-1L);          // -1
TimeUtil.endOfUtcMinute(-60001L);      // -60001
TimeUtil.endOfUtcMinute(Long.MAX_VALUE); // 抛出 ArithmeticException
TimeUtil.endOfUtcMinute(Long.MIN_VALUE); // 抛出 ArithmeticException
TimeUtil.startOfUtcMinute(0L);         // 0
TimeUtil.endOfUtcHour(0L);             // 3599999
```

### IpUtil 新增

已有的 `isIpv4`、`isPrivate`、`isLinkLocal`、`isLoopback` 没有变化。

#### `boolean isMulticast(String text)`

判断文本是不是 `224.0.0.0/4` 里的 IPv4 组播地址。必须先是合法 IPv4：不 trim，不接受前导零，不接受 IPv6。然后第一段是 224 到 239。

- `224.0.0.0` 和 `239.255.255.255` 返回 true。
- `223.255.255.255`、`240.0.0.0`、非法文本、IPv6、前后空格和前导零都返回 false。不抛异常。

```java
IpUtil.isMulticast("224.0.0.0");       // true
IpUtil.isMulticast("239.255.255.255"); // true
IpUtil.isMulticast("223.255.255.255"); // false
IpUtil.isMulticast("240.0.0.0");       // false
IpUtil.isMulticast(" 224.0.0.1");      // false
IpUtil.isMulticast("224.00.0.1");      // false
IpUtil.isMulticast("ff02::1");         // false
IpUtil.isMulticast(null);              // false
IpUtil.isIpv4("224.0.0.1");            // true
IpUtil.isPrivate("224.0.0.1");         // false
```

### UuidUtil 新增

已有的 `isValid` 没有变化。无连字符的 32 位十六进制仍然不是 `isValid`。

#### `String normalize(String text)`

把 UUID 文本规范成与 `random()` 相同的形式：36 个字符、小写十六进制、8-4-4-4-12。

- 接受两种输入：`isValid` 接受的带连字符形式（大小写不敏感），以及恰好 32 位十六进制且没有任何连字符的文本（大小写不敏感）。
- null、空串、只含空白、长度或字符不合法、连字符位置不对，都抛出 `IllegalArgumentException`。不 trim，也不返回残缺结果。
- 成功返回的文本可以通过 `isValid`。

```java
UuidUtil.normalize("550E8400-E29B-41D4-A716-446655440000"); // "550e8400-e29b-41d4-a716-446655440000"
UuidUtil.normalize("550E8400E29B41D4A716446655440000");     // "550e8400-e29b-41d4-a716-446655440000"
UuidUtil.isValid("550E8400E29B41D4A716446655440000");       // false
UuidUtil.isValid(UuidUtil.normalize("550E8400E29B41D4A716446655440000")); // true
UuidUtil.normalize(null);   // 抛出 IllegalArgumentException
UuidUtil.normalize(" ");    // 抛出 IllegalArgumentException
UuidUtil.normalize("550e8400-e29b41d4-a716-446655440000"); // 抛出 IllegalArgumentException
```

### VersionUtil 新增

已有的 `compare` 没有变化。非法文本调用 `compare` 仍然抛出 `IllegalArgumentException`。

#### `boolean isValid(String text)`

当且仅当该文本可以被现有 `compare` 接受时返回 true。点号分段，每段是无符号十进制，无空段，无正负号、字母或空格，段不溢出 long。前导零可以。

- null、空串、只含空白和非法格式返回 false，不抛异常。

```java
VersionUtil.isValid("1.0.10");              // true
VersionUtil.isValid("1.0");                 // true
VersionUtil.isValid("01.02");               // true
VersionUtil.isValid("9223372036854775807"); // true
VersionUtil.isValid(null);                  // false
VersionUtil.isValid("");                    // false
VersionUtil.isValid(" ");                   // false
VersionUtil.isValid("1.");                  // false
VersionUtil.isValid("1..2");                // false
VersionUtil.isValid("+1");                  // false
VersionUtil.isValid("9223372036854775808"); // false
VersionUtil.compare("1.0", "1.0.0");        // 0
```

## 1.0.10 新增

下面的类和方法从 `1.0.10` 起可以通过 JitPack 使用。`1.0.9` 没有它们，不能通过 `CommonUtils:1.0.9` 调用。`1.0.9` 已有方法的签名和返回值没有改。

这一节的目录：

- 新类 `ColorUtil`：`parse`、`toHex`
- 新类 `WildcardUtil`：`matches`、`escape`
- `StringUtil.endsWithIgnoreCase`
- `ArrayUtil.subarray(Object[], int, int)`
- `BytesUtil.endsWith`
- `CollectionUtil.lastOrDefault`
- `NamingUtil.toPascalCase`
- `ConvertUtil.isFloat`
- `TimeUtil.endOfUtcHour`
- `IpUtil.isPrivate`
- 新类 `LuhnUtil`：`isValid`、`checkDigit`
- 新类 `Base32Util`：`encode`、`decode`
- `StringUtil.indexOfIgnoreCase`
- `ArrayUtil.startsWith(int[], int[])`
- `BytesUtil.indexOf(byte[], byte[])`
- `CollectionUtil.frequency`
- `NamingUtil.toConstantCase`
- `ConvertUtil.isBoolean`
- `TimeUtil.startOfUtcMinute`
- `IpUtil.isLinkLocal`

### 新类 ColorUtil

包名 `com.henry.common.utils.color`。只处理十六进制颜色，不识别 `red`、`black` 等颜色名，也不解析 `rgb()` 或 `argb()`。不加新依赖，不使用 Android API。类不能实例化。`1.0.9` 没有这个类。

#### `int parse(String text)`

把带 `#` 的十六进制颜色解析成 ARGB 的 32 位 int，alpha 在最高字节。

- 接受 `#RGB`、`#ARGB`、`#RRGGBB`、`#AARRGGBB`。`#` 必须有。十六进制不区分大小写。
- `#RGB` 扩展为不透明的 `#FFRRGGBB`，每个半字节重复一次。`#0F8` 是 `0xFF00FF88`。
- `#ARGB` 扩展为 `#AARRGGBB`，每个半字节重复一次。`#80F8` 是 `0x8800FF88`。
- `#RRGGBB` 的 alpha 是 `FF`。`#000` 是 `0xFF000000`（不透明黑），不是 `0`。
- 不 trim。前后空格、缺 `#`、`0x` 前缀、长度不是 3/4/6/8、非十六进制字符，以及 null 或空串，都抛出 `IllegalArgumentException`，不返回 0，也不截断。

```java
ColorUtil.parse("#0F8");       // 0xFF00FF88
ColorUtil.parse("#80F8");      // 0x8800FF88
ColorUtil.parse("#000");       // 0xFF000000
ColorUtil.parse("#00ff00");    // 0xFF00FF00
ColorUtil.parse("#80FF00FF");  // 0x80FF00FF
ColorUtil.parse("#00000000");  // 0
ColorUtil.parse("FFF");        // 抛出 IllegalArgumentException
ColorUtil.parse(null);         // 抛出 IllegalArgumentException
```

#### `String toHex(int color)`

把 ARGB int 写成大写 `#AARRGGBB`，共 9 个字符，alpha 不省略。

- `toHex(0)` 是 `"#00000000"`（全透明），不是 `"#FF000000"`。
- 对任意 int `n`，`parse(toHex(n)) == n`。
- `toHex(parse("#000"))` 是 `"#FF000000"`。

```java
ColorUtil.toHex(0);                         // "#00000000"
ColorUtil.toHex(ColorUtil.parse("#000"));   // "#FF000000"
ColorUtil.toHex(ColorUtil.parse("#0F8"));   // "#FF00FF88"
ColorUtil.parse(ColorUtil.toHex(0x80FF00FF)); // 0x80FF00FF
```

### 新类 WildcardUtil

包名 `com.henry.common.utils.wildcard`。通用字符串通配，不是文件系统路径 glob，也不是正则。`*` 匹配任意长度（含空串，也含 `/`），`?` 恰好匹配一个 Java `char`（任意字符，含 `/`，也含换行；一个代理项的一半算一个字符）。大小写敏感，不 trim。不调用 `Pattern`。类不能实例化。`1.0.9` 没有这个类。

#### `boolean matches(String text, String pattern)`

判断文本是否匹配通配模式。

- `text` 或 `pattern` 为 null 时返回 false，不抛异常。
- 空模式只匹配空串。`"*"` 匹配任意非 null 文本，包括空串。
- 反斜杠只转义 `*`、`?`、`\`。其他转义（如 `\a`）或末尾孤立 `\` 抛出 `IllegalArgumentException`。这是模式非法，不是不匹配。
- 连续 `*` 合法。字面量按精确字符匹配，包括空白。`a+`、`.`、`[a]` 都是字面量，不会按正则解释。因此 `*.txt` 能匹配 `a/b.txt`。

```java
WildcardUtil.matches(null, "*");       // false
WildcardUtil.matches("", "*");         // true
WildcardUtil.matches("a", "");         // false
WildcardUtil.matches("", "");          // true
WildcardUtil.matches("a/b.txt", "*.txt"); // true
WildcardUtil.matches("A", "a");        // false
WildcardUtil.matches(" a", "a");       // false
WildcardUtil.matches("a*b", "a\\*b");  // true
WildcardUtil.matches("ab", "a\\*b");   // false
WildcardUtil.matches("a", "\\a");      // 抛出 IllegalArgumentException
```

#### `String escape(String literal)`

把 `*`、`?`、`\` 转成 `\*`、`\?`、`\\`，使结果作为 pattern 时只匹配该字面量。

- `literal` 为 null 时返回 `""`。`escape("")` 也是 `""`。
- 对任意非 null 的 `text`，`matches(text, escape(text))` 为 true。
- `other` 与 `text` 不等时，`matches(other, escape(text))` 为 false。

```java
WildcardUtil.escape(null);       // ""
WildcardUtil.escape("");         // ""
WildcardUtil.escape("a*b?c\\d"); // "a\\*b\\?c\\\\d"
WildcardUtil.matches("a*b", WildcardUtil.escape("a*b")); // true
WildcardUtil.matches("ab", WildcardUtil.escape("a*b"));  // false
```

### StringUtil 新增

已有的 `endsWith` 仍然区分大小写。`startsWithIgnoreCase` 没有变化。

#### `boolean endsWithIgnoreCase(String text, String suffix)`

判断文本是否以后缀结尾，只忽略 ASCII 大小写。与 `startsWithIgnoreCase` 对称。

- `text` 或 `suffix` 为 null 时返回 false。
- `suffix` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 只把 `A-Z` 看成与 `a-z` 相同，不处理 Unicode 大小写。`İ` 不等于 `i`。
- 不 trim。`abc ` 不以后缀 `bc` 结尾。

```java
StringUtil.endsWithIgnoreCase("AbC", "bc"); // true
StringUtil.endsWithIgnoreCase("abc", "BC"); // true
StringUtil.endsWithIgnoreCase(null, "a");   // false
StringUtil.endsWithIgnoreCase("abc", "");   // true
StringUtil.endsWithIgnoreCase("abcİ", "i"); // false
StringUtil.endsWith("abC", "bc");           // false
```

### ArrayUtil 新增

已有的 `subarray(int[], int, int)` 没有变化。

#### `Object[] subarray(Object[] data, int startInclusive, int endExclusive)`

返回对象数组的一段，结果是新的 `Object[]`。规则与 `subarray(int[], int, int)` 相同。

- `data` 为 null 时返回 null。不修改入参，也不补 null。
- 必须 `0 <= startInclusive <= endExclusive <= length`，否则抛出 `IndexOutOfBoundsException`。
- 起止相等返回长度为 0 的新数组。结果的运行时类型始终是 `Object[]`，即使入参是 `String[]`。
- 传入 `null` 字面量时与 `int[]` 重载存在歧义，调用处需要强制转换。这与现有 `isEmpty` 相同。`ArrayUtil.subarray((Object[]) null, 0, 0)` 走本方法。

```java
String[] data = new String[] {"a", null, "c"};
Object[] middle = ArrayUtil.subarray(data, 1, 3);
// middle 的运行时类型是 Object[]，内容是 null、c；data 不变
ArrayUtil.subarray(data, 1, 1);             // 长度为 0 的新 Object[]
ArrayUtil.subarray((Object[]) null, 0, 0);  // null
ArrayUtil.subarray(data, 0, 4);             // 抛出 IndexOutOfBoundsException
```

### BytesUtil 新增

已有的 `startsWith` 没有变化。

#### `boolean endsWith(byte[] data, byte[] suffix)`

判断 byte 数组是否以后缀结尾。与 `startsWith` 对称。

- `data` 或 `suffix` 为 null 时返回 false。
- `suffix` 为空数组且 `data` 不是 null 时返回 true，包括 `data` 也是空数组。
- `suffix` 比 `data` 长时返回 false。不修改入参。
- 比较的是 8 位值，`(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.endsWith(null, new byte[] {1});                      // false
BytesUtil.endsWith(new byte[] {1, 2, 3}, new byte[] {2, 3});   // true
BytesUtil.endsWith(new byte[] {1}, new byte[0]);               // true
BytesUtil.endsWith(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}); // true
```

### CollectionUtil 新增

已有的 `lastOrNull` 和 `firstOrDefault` 没有变化。

#### `<T> T lastOrDefault(List<T> list, T defaultValue)`

返回列表的最后一个元素；列表为 null 或空时返回默认值。与 `firstOrDefault` 对称。

- `list` 为 null 或空时返回 `defaultValue`。`defaultValue` 允许为 null。
- 最后一个元素本身是 null 时仍返回 null，不返回 `defaultValue`。
- 不修改 list。

```java
CollectionUtil.lastOrDefault(null, "fallback");                         // "fallback"
CollectionUtil.lastOrDefault(Collections.emptyList(), "fallback");     // "fallback"
CollectionUtil.lastOrDefault(Arrays.asList("a", "b"), "fallback");     // "b"
CollectionUtil.lastOrDefault(Collections.singletonList(null), "fallback"); // null
```

### NamingUtil 新增

已有的 `toSnakeCase`、`toCamelCase` 和 `toKebabCase` 没有变化。

#### `String toPascalCase(String text)`

把标识符转成 PascalCase。分段规则与 `toCamelCase`、`toSnakeCase` 完全相同，但每一段（含第一段）都是首字母大写、其余小写。

- `hello_world`、`hello-world`、`HelloWorld` 都得到 `HelloWorld`。
- 连续大写不拆开，因此 `XMLParser` 得到 `Xmlparser`，`getHTTPResponse` 得到 `GetHttpresponse`。
- 连字符、下划线和空白都是分隔符。连续分隔符合并，并去掉首尾分隔符。
- `text` 为 null，或去掉分隔后没有内容时返回空串。只处理 ASCII 大小写。

```java
NamingUtil.toPascalCase("hello_world");      // "HelloWorld"
NamingUtil.toPascalCase("hello-world");      // "HelloWorld"
NamingUtil.toPascalCase("HelloWorld");       // "HelloWorld"
NamingUtil.toPascalCase("XMLParser");        // "Xmlparser"
NamingUtil.toPascalCase("getHTTPResponse");  // "GetHttpresponse"
NamingUtil.toPascalCase(null);               // ""
NamingUtil.toCamelCase("hello_world");       // "helloWorld"
```

### ConvertUtil 新增

已有的 `parseFloat` 和 `isDouble` 没有变化。

#### `boolean isFloat(String text)`

判断文本能否按 `parseFloat` 的规则解析成有限 float。与 `isDouble` 对称，但范围对齐 float。

- null、空白、非法格式、NaN、无穷大，或超出 float 范围变成无穷的值，都返回 false，不抛异常。
- 去掉首尾空白。允许 ASCII 正负号、小数点和标准十进制指数。
- 不接受千分位、全角数字、逗号小数或十六进制浮点。
- 下溢成 0 的有限 float 返回 true。`1e-50` 是 true。`1e39` 对 float 是无穷，返回 false；`isDouble("1e39")` 仍是 true。
- 返回值不依赖默认值。

```java
ConvertUtil.isFloat("  +12.5 "); // true
ConvertUtil.isFloat("1e-50");    // true
ConvertUtil.isFloat("1e39");     // false
ConvertUtil.isFloat("NaN");      // false
ConvertUtil.isFloat(null);       // false
ConvertUtil.isFloat("1,5");      // false
ConvertUtil.isDouble("1e39");    // true
ConvertUtil.parseFloat("1e39", -1f); // -1f
```

### TimeUtil 新增

已有的 `startOfUtcHour` 和 `endOfUtcDay` 没有变化。

#### `long endOfUtcHour(long millis)`

返回 millis 所在 UTC 小时的最后一毫秒。与 `endOfUtcDay` 对称，不使用设备时区。

- 结果等于 `startOfUtcHour(millis) + 3599999`。
- `endOfUtcHour(0)` 是 `3599999`。`endOfUtcHour(-1)` 是 `-1`。
- `startOfUtcHour` 已会在 `Long.MIN_VALUE` 时抛出 `ArithmeticException`。本方法同样抛出。
- `Long.MAX_VALUE` 所在小时的终点无法用 long 表示，抛出 `ArithmeticException`。

```java
TimeUtil.endOfUtcHour(0L);          // 3599999
TimeUtil.endOfUtcHour(3600000L);    // 7199999
TimeUtil.endOfUtcHour(-1L);         // -1
TimeUtil.endOfUtcHour(Long.MAX_VALUE); // 抛出 ArithmeticException
TimeUtil.endOfUtcHour(Long.MIN_VALUE); // 抛出 ArithmeticException
```

### IpUtil 新增

已有的 `isIpv4`、`isLoopback`、`toLong` 和 `fromLong` 没有变化。

#### `boolean isPrivate(String text)`

判断文本是不是 RFC 1918 私网 IPv4。只认 `10.0.0.0/8`、`172.16.0.0/12`（第二段 16 到 31）和 `192.168.0.0/16`。

- 必须先通过现有 `isIpv4` 规则：无前导零，不 trim。非法文本返回 false，不抛异常。
- `127.0.0.1`、`169.254.0.1`、`0.0.0.0`、`192.0.2.1`、IPv6 和前后空格都是 false。
- `172.16.0.0` 和 `172.31.255.255` 是 true。`172.15.255.255` 和 `172.32.0.0` 是 false。

```java
IpUtil.isPrivate("10.1.2.3");       // true
IpUtil.isPrivate("172.16.0.1");     // true
IpUtil.isPrivate("192.168.1.1");    // true
IpUtil.isPrivate("127.0.0.1");      // false
IpUtil.isPrivate("169.254.0.1");    // false
IpUtil.isPrivate("0.0.0.0");        // false
IpUtil.isPrivate("192.0.2.1");      // false
IpUtil.isPrivate(" 10.0.0.1");      // false
IpUtil.isPrivate(null);             // false
```

### 新类 LuhnUtil

包名 `com.henry.common.utils.luhn`。标准 Luhn 校验：从右往左，偶数位（从右数第 2、4、… 位）乘 2，乘积大于 9 则减 9，再把所有位相加，和能被 10 整除才通过。只校验十进制数字串，不是 CRC，也不放进 `Crc32Util`。不加新依赖，不使用 Android API。类不能实例化。`1.0.9` 没有这个类。

#### `boolean isValid(String digits)`

判断数字串是否通过 Luhn 校验。

- 只接受十进制数字字符。null、空串、长度小于 2，或含任何非数字（空格、连字符、字母、全角数字等）都返回 false。
- 不抛异常，也不 trim。长度至少为 2 才可能返回 true。
- `00`、`18`、`79927398713` 为 true。单个数字 `0` 为 false。

```java
LuhnUtil.isValid("79927398713"); // true
LuhnUtil.isValid("79927398714"); // false
LuhnUtil.isValid("00");          // true
LuhnUtil.isValid("0");           // false
LuhnUtil.isValid(null);          // false
LuhnUtil.isValid("");            // false
LuhnUtil.isValid("12-3");        // false
LuhnUtil.isValid(" 00");         // false
```

#### `int checkDigit(String payload)`

计算使 `isValid(payload + 该数字)` 为 true 的校验位，返回 0 到 9。

- 对任意仅含数字且非空的 payload，`isValid(payload + String.valueOf(checkDigit(payload)))` 为 true。
- payload 为 null、空串，或含非数字时抛出 `IllegalArgumentException`。不 trim。
- `checkDigit("7992739871")` 是 3。`checkDigit("0")` 是 0，因为 `00` 通过校验。

```java
LuhnUtil.checkDigit("7992739871"); // 3
LuhnUtil.isValid("7992739871" + LuhnUtil.checkDigit("7992739871")); // true
LuhnUtil.checkDigit("0");          // 0
LuhnUtil.checkDigit(null);         // 抛出 IllegalArgumentException
LuhnUtil.checkDigit("");           // 抛出 IllegalArgumentException
LuhnUtil.checkDigit("12a");        // 抛出 IllegalArgumentException
```

### 新类 Base32Util

包名 `com.henry.common.utils.base32`。RFC 4648 Base32，字母表是 `A-Z` 和 `2-7`，填充字符是 `=`。不是 Base32hex，也不是 Base64。不修改 `Base64Util`、`HexUtil`、`UrlCodecUtil`。不加新依赖，不使用 Android API。类不能实例化。`1.0.9` 没有这个类。

#### `String encode(byte[] data)`

把字节编成大写 Base32，并按 RFC 4648 补齐 `=`。

- data 为 null 或长度为 0 时返回 `""`。
- 输出只用大写字母和 `2-7`，长度是 8 的倍数。1 字节补 6 个 `=`，2 字节补 4 个，3 字节补 3 个，4 字节补 1 个，5 字节不补。
- 对任意非 null 的 data，`decode(encode(data))` 的内容与 data 相同。

```java
Base32Util.encode(null);                         // ""
Base32Util.encode(new byte[0]);                  // ""
Base32Util.encode(new byte[] {'f'});             // "MY======"
Base32Util.encode(new byte[] {'f', 'o', 'o'});   // "MZXW6==="
Base32Util.encode(new byte[] {'f', 'o', 'o', 'b', 'a', 'r'}); // "MZXW6YTBOI======"
```

#### `byte[] decode(String text)`

把 Base32 解回字节。字母不区分大小写。

- text 为 null、空串，或只含空白时返回长度为 0 的新数组。空白规则与 `StringUtil.isBlank` 相同，因此空格、制表符、换行算空白，不间断空格 `\u00A0` 不算。
- 不接受空白夹在非空白文本中间，也不接受前后带空白的非空文本。这些字符在字母表外。
- 不接受字母表外字符（含 `0`、`1`、`8`、`9`），不接受错误或缺失的填充，也不接受末组里非 0 的多余位。长度不是 8 的倍数时同样非法。
- 上述非法情况抛出 `IllegalArgumentException`，不返回截断结果。

```java
Base32Util.decode(null);                  // 长度为 0 的新数组
Base32Util.decode(" \t\n");               // 长度为 0 的新数组
Base32Util.decode("my======");            // {'f'}
Base32Util.decode("MZXW6YTBOI======");    // "foobar" 的字节
Base32Util.decode("MY");                  // 抛出 IllegalArgumentException
Base32Util.decode("MY====== ");           // 抛出 IllegalArgumentException
Base32Util.decode("MZ======");            // 抛出 IllegalArgumentException，多余位不是 0
Base32Util.decode("0");                   // 抛出 IllegalArgumentException
```

### StringUtil 新增

已有的 `containsIgnoreCase` 和 `startsWithIgnoreCase` 没有变化。

#### `int indexOfIgnoreCase(String text, String search)`

返回 search 在 text 中首次出现的下标，只忽略 ASCII 大小写。

- text 或 search 为 null 时返回 -1。
- search 为空串且 text 不是 null 时返回 0，包括 text 也是空串。
- 只把 `A-Z` 看成与 `a-z` 相同，不处理 Unicode 大小写。`İ` 不等于 `i`。
- 不 trim。找不到时返回 -1。

```java
StringUtil.indexOfIgnoreCase("AbC", "bc"); // 1
StringUtil.indexOfIgnoreCase("abc", "BC"); // 1
StringUtil.indexOfIgnoreCase("aAaA", "aa"); // 0
StringUtil.indexOfIgnoreCase(null, "a");   // -1
StringUtil.indexOfIgnoreCase("abc", "");   // 0
StringUtil.indexOfIgnoreCase(null, "");    // -1
StringUtil.indexOfIgnoreCase("İ", "i");    // -1
StringUtil.indexOfIgnoreCase("I", "i");    // 0
StringUtil.indexOfIgnoreCase(" abc", "ab"); // 1
```

### ArrayUtil 新增

已有的 `subarray` 没有变化。本方法只有 `int[]` 重载，`null` 字面量不会和 `Object[]` 冲突。

#### `boolean startsWith(int[] data, int[] prefix)`

判断 int 数组是否以前缀开头。规则与 `BytesUtil.startsWith` 对称。

- data 或 prefix 为 null 时返回 false。
- prefix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
- prefix 比 data 长时返回 false。不修改入参。

```java
ArrayUtil.startsWith((int[]) null, new int[] {1});     // false
ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[0]); // true
ArrayUtil.startsWith(new int[0], new int[0]);          // true
ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {1, 2}); // true
ArrayUtil.startsWith(new int[] {1, 2}, new int[] {1, 2, 3}); // false
```

### BytesUtil 新增

已有的单字节 `indexOf(byte[], byte)` 没有变化。`indexOf(null, null)` 走本方法，因为另一个重载的第二个参数是基本类型 `byte`。

#### `int indexOf(byte[] data, byte[] pattern)`

返回 pattern 首次出现的起始下标。找不到时返回 -1。

- data 或 pattern 为 null 时返回 -1。
- pattern 为空数组且 data 不是 null 时返回 0，包括 data 也是空数组。
- pattern 比 data 长时返回 -1。不修改入参。
- 比较的是 8 位值，`(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.indexOf(null, new byte[] {1});                         // -1
BytesUtil.indexOf(new byte[] {1, 2, 3, 2, 3}, new byte[] {2, 3}); // 1
BytesUtil.indexOf(new byte[] {1}, new byte[0]);                  // 0
BytesUtil.indexOf(new byte[0], new byte[0]);                     // 0
BytesUtil.indexOf(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}); // 0
BytesUtil.indexOf(new byte[] {1, 2, 3}, (byte) 2);               // 1，仍是单字节重载
```

### CollectionUtil 新增

已有的 `contains`、`lastOrDefault` 没有变化。

#### `int frequency(Collection<?> data, Object value)`

统计 value 出现的次数。value 允许为 null。

- data 为 null 时返回 0。空集合返回 0。
- null 元素按引用为空计数，其他元素用 `equals`。内容相同的不同字符串会计入同一次数。
- 不修改集合。集合在迭代时抛出的异常不会被吞掉。

```java
CollectionUtil.frequency(null, "a");                          // 0
CollectionUtil.frequency(Arrays.asList("a", null, "a"), "a"); // 2
CollectionUtil.frequency(Arrays.asList("a", null, "a"), null); // 2
CollectionUtil.frequency(Arrays.asList("a"), "b");            // 0
```

### NamingUtil 新增

已有的 `toSnakeCase` 和 `toPascalCase` 没有变化。

#### `String toConstantCase(String text)`

把标识符转成 CONSTANT_CASE。分段规则与 `toSnakeCase`、`toCamelCase` 完全相同，然后把每段转成 ASCII 大写，用下划线连接。

- `hello_world`、`hello-world`、`HelloWorld` 都得到 `HELLO_WORLD`。
- 连续大写不拆开，因此 `XMLParser` 得到 `XMLPARSER`，`getHTTPResponse` 得到 `GET_HTTPRESPONSE`。
- 连字符、下划线和空白都是分隔符。连续分隔符合并，并去掉首尾分隔符。
- text 为 null，或去掉分隔后没有内容时返回空串。只把 `a-z` 转成大写。

```java
NamingUtil.toConstantCase("hello_world");     // "HELLO_WORLD"
NamingUtil.toConstantCase("hello-world");     // "HELLO_WORLD"
NamingUtil.toConstantCase("HelloWorld");      // "HELLO_WORLD"
NamingUtil.toConstantCase("XMLParser");       // "XMLPARSER"
NamingUtil.toConstantCase("getHTTPResponse"); // "GET_HTTPRESPONSE"
NamingUtil.toConstantCase(null);              // ""
NamingUtil.toSnakeCase("HelloWorld");         // "hello_world"
NamingUtil.toPascalCase("XMLParser");         // "Xmlparser"
```

### ConvertUtil 新增

已有的 `parseBoolean` 没有变化。

#### `boolean isBoolean(String text)`

判断文本是不是 `parseBoolean` 能识别的 `true` 或 `false`。

- 先按 `parseBoolean` 处理空白：`StringUtil.isBlank` 时返回 false；否则去掉首尾空白，再用 ASCII 忽略大小写比较。
- 只有恰好为 `true` 或 `false` 时返回 true。
- null、空串、只含空白、`1`、`0`、`yes` 和其他文本都返回 false，不抛异常。
- `parseBoolean` 遇到无法识别的文本仍返回调用方传入的默认值。`isBoolean` 不使用默认值。

```java
ConvertUtil.isBoolean(" true ");  // true
ConvertUtil.isBoolean("FALSE");   // true
ConvertUtil.isBoolean(null);      // false
ConvertUtil.isBoolean(" \t");     // false
ConvertUtil.isBoolean("1");       // false
ConvertUtil.isBoolean("yes");     // false
ConvertUtil.parseBoolean("yes", true); // true，仍返回默认值
ConvertUtil.parseBoolean("1", false);  // false
```

### TimeUtil 新增

已有的 `startOfUtcHour` 和 `startOfUtcDay` 没有变化。

#### `long startOfUtcMinute(long millis)`

返回 millis 所在 UTC 分钟的起始毫秒。按 floor 对齐到 60000，实现方式与 `startOfUtcHour` 对 3600000 的处理相同，包括负数方向。不使用设备时区。

- 结果是 60000 的整数倍，并且与原时间戳落在同一个 UTC 分钟。
- `startOfUtcMinute(0)` 是 0。`startOfUtcMinute(59999)` 是 0。`startOfUtcMinute(-1)` 是 -60000。
- `Long.MIN_VALUE` 所在分钟的起点无法用 long 表示，抛出 `ArithmeticException`。

```java
TimeUtil.startOfUtcMinute(0L);          // 0
TimeUtil.startOfUtcMinute(59999L);      // 0
TimeUtil.startOfUtcMinute(60000L);      // 60000
TimeUtil.startOfUtcMinute(-1L);         // -60000
TimeUtil.startOfUtcMinute(-60001L);     // -120000
TimeUtil.startOfUtcMinute(Long.MIN_VALUE); // 抛出 ArithmeticException
TimeUtil.startOfUtcHour(0L);            // 0
```

### IpUtil 新增

已有的 `isPrivate`、`isLoopback` 和 `isIpv4` 没有变化。

#### `boolean isLinkLocal(String text)`

判断文本是不是 `169.254.0.0/16` 里的 IPv4 链路本地地址。

- 必须先通过现有 `isIpv4` 规则：无前导零，不 trim。非法文本返回 false，不抛异常。
- 含 `169.254.0.0` 和 `169.254.255.255`。
- `127.0.0.1`、`192.168.0.1`、`10.0.0.1`、`169.253.0.1`、IPv6、前导零和前后空格都是 false。

```java
IpUtil.isLinkLocal("169.254.0.0");     // true
IpUtil.isLinkLocal("169.254.255.255"); // true
IpUtil.isLinkLocal("169.254.1.1");     // true
IpUtil.isLinkLocal("127.0.0.1");       // false
IpUtil.isLinkLocal("192.168.0.1");     // false
IpUtil.isLinkLocal("10.0.0.1");        // false
IpUtil.isLinkLocal("169.253.0.1");     // false
IpUtil.isLinkLocal("::1");             // false
IpUtil.isLinkLocal(" 169.254.0.1");    // false
IpUtil.isLinkLocal("169.254.00.1");    // false
IpUtil.isPrivate("169.254.0.1");       // false
```

## 1.0.9 新增

下面的类和方法从 `1.0.9` 起可以通过 JitPack 使用。`1.0.8` 没有它们，不能通过 `CommonUtils:1.0.8` 调用。`1.0.8` 已有方法的签名和返回值没有改。

这一节的目录：

- 新类 `XmlEscapeUtil`：`escape`、`unescape`
- 新类 `QueryStringUtil`：`parse`、`build`
- `StringUtil.containsIgnoreCase`
- `ArrayUtil.concat(Object[], Object[])`
- `BytesUtil.contains`
- `CollectionUtil.containsValue`
- `NamingUtil.toKebabCase`
- `ConvertUtil.isDouble`
- `RegexUtil.split`
- 新类 `CsvUtil`：`joinLine`、`splitLine`
- 新类 `ByteSizeUtil`：`format`、`parse`
- `StringUtil.startsWithIgnoreCase`
- `ArrayUtil.subarray`
- `BytesUtil.startsWith`
- `CollectionUtil.firstOrDefault`
- `FileUtil.hasExtension(String, String)`
- `TimeUtil.startOfUtcHour`
- `IpUtil.isLoopback`

### 新类 XmlEscapeUtil

包名 `com.henry.common.utils.xml`。只处理 XML 1.0 的 5 个预定义实体和数字字符引用，不加外层标签或引号。规则与 `HtmlEscapeUtil`、`JsonEscapeUtil` 不同，不复用 HTML 转义。类不能实例化。`1.0.8` 没有这个类。

#### `String escape(String text)`

转义 `& < > " '`。

- `text`：允许为 null。null 时返回空串。
- 先转义 `&`，再转义 `<`、`>`、`"`、`'`，分别得到 `&amp;`、`&lt;`、`&gt;`、`&quot;`、`&apos;`。
- 替换只作用在原文字符上，写出的实体不会被再次转义。因此 `&lt;` 得到 `&amp;lt;`。
- 其余字符（包括非 ASCII）原样保留。没有这些字符时返回原字符串。不修改入参，也不加外层标签或引号。
- 单引号写成 `&apos;`。`HtmlEscapeUtil.escape` 把单引号写成 `&#39;`，两者不同。

```java
XmlEscapeUtil.escape(null);          // ""
XmlEscapeUtil.escape("a<b>&\"'");    // "a&lt;b&gt;&amp;&quot;&apos;"
XmlEscapeUtil.escape("中文");        // "中文"
XmlEscapeUtil.escape("'");           // "&apos;"
```

#### `String unescape(String text)`

还原上述 5 个命名实体，以及十进制 `&#...;` 和十六进制 `&#x...;`。

- `text`：允许为 null。null 时返回空串。没有 `&` 时返回原字符串。
- 命名实体只接受 `amp`、`lt`、`gt`、`quot`、`apos`，区分大小写。`&AMP;`、`&nbsp;` 都抛出 `IllegalArgumentException`。
- 十六进制引用的 `x` 必须是小写，所以 `&#X41;` 非法。十六进制数字本身不区分大小写，`&#x4A;` 和 `&#x4a;` 都是 `J`。允许前导零。
- 数字引用接受 Unicode 标量值：U+0000 到 U+10FFFF，不包括代理项 U+D800 到 U+DFFF。U+0000 和非字符 U+FFFE 会保留。超出 U+10FFFF 的值拒绝。
- 非法数字、空数字、未知命名实体、缺少分号或其他不完整引用抛出 `IllegalArgumentException`，不返回截断结果。
- 只还原一层。`&amp;lt;` 得到 `&lt;`，不会再变成 `<`。
- 对 `escape` 的结果，`unescape(escape(text))` 回到原文。text 为 null 时两边都是空串。
- `HtmlEscapeUtil.unescape` 会原样留下 `&#60;` 和 `&nbsp;`。本方法把 `&#60;` 还原成 `<`，遇到 `&nbsp;` 则抛异常。

```java
XmlEscapeUtil.unescape("&amp;&lt;&gt;&quot;&apos;"); // "&<>\"'"
XmlEscapeUtil.unescape("&amp;lt;");                 // "&lt;"
XmlEscapeUtil.unescape("&#65;&#x41;");              // "AA"
XmlEscapeUtil.unescape("&#x1F600;");                // "😀"
XmlEscapeUtil.unescape(null);                       // ""
XmlEscapeUtil.unescape(XmlEscapeUtil.escape("a<b>")); // "a<b>"
```

### 新类 QueryStringUtil

包名 `com.henry.common.utils.query`。解析和拼接 `application/x-www-form-urlencoded` 查询串。编解码使用 `UrlCodecUtil`，因此是 UTF-8，空格与 `+` 按表单规则处理。入参是查询串，不是完整 URL，不会从 `http://...` 里抽取查询部分。类不能实例化。不修改 `UrlCodecUtil` 或 `WebUtil`。`1.0.8` 没有这个类。

#### `Map<String, String> parse(String query)`

把查询串解析成键值。

- `query`：允许为 null。null、空串或只含 `?` 时返回新的空 `LinkedHashMap`。
- 以 `?` 开头时只去掉开头的一个 `?`。`??a=1` 的键是 `?a`。中间的 `?` 留在键或值里，不会再按 URL 拆开。
- 按 `&` 分段。空段（`&&`、首尾 `&`）跳过。
- 没有 `=` 的段，值是空串。`=value` 的键是空串。一段里有多个 `=` 时，只按第一个分开，其余属于值。
- 键和值都用 `UrlCodecUtil.decode` 解码，不去掉空白。`+` 解成空格。
- 重复键保留最后一次的值，插入顺序以键首次出现为准。
- 返回的 Map 可以修改。每次调用都是新的 `LinkedHashMap`，不是内部共享实例。
- 解码失败时把 `UrlCodecUtil.decode` 的异常原样抛出，不返回已解析的部分。
- `http://example.com?a=1` 会被当成一条查询，键是 `http://example.com?a`，值是 `1`。

```java
QueryStringUtil.parse(null);                         // 空 LinkedHashMap
QueryStringUtil.parse("?b=1&a=2&b=3").get("b");      // "3"
QueryStringUtil.parse("a+b=c+d").get("a b");         // "c d"
QueryStringUtil.parse("a");                          // 键 "a"，值 ""
QueryStringUtil.parse("a=%");                        // 抛出 IllegalArgumentException
```

#### `String build(Map<String, String> params)`

按 Map 的迭代顺序拼接查询串。

- `params`：允许为 null。null 或空 Map 返回空串。
- 按迭代顺序输出 `key=value`，用 `&` 连接。始终包含 `=`，不加前导 `?`。
- 跳过 null 键。null 值按空串。键和值都用 `UrlCodecUtil.encode` 编码。空格编成 `+`。
- 不修改入参 Map。
- 键不为 null、值也不为 null 时，`parse(build(params))` 得到相同的键和值。空 Map 得到空 Map。
- null 值会变成空串，解析回来是空串，不是 null。

```java
Map<String, String> params = new LinkedHashMap<String, String>();
params.put("a b", "c&d");
params.put("q", "你");
QueryStringUtil.build(params); // "a+b=c%26d&q=%E4%BD%A0"
QueryStringUtil.parse(QueryStringUtil.build(params)); // 与 params 的键值相同
QueryStringUtil.build(null); // ""
```

### StringUtil 新增

已有的 `contains` 没有变化，仍然区分大小写。

#### `boolean containsIgnoreCase(String text, String search)`

判断文本是否包含另一段文本，只忽略 ASCII 大小写。

- `text` 或 `search` 为 null 时返回 false。
- `search` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 只把 `A-Z` 看成与 `a-z` 相同，不处理 Unicode 大小写。`İ` 不等于 `i`，`Ω` 不等于 `ω`。
- 不 trim。`abc` 不包含 ` b`。

```java
StringUtil.containsIgnoreCase("AbC", "bc"); // true
StringUtil.containsIgnoreCase("abc", "B");  // true
StringUtil.containsIgnoreCase(null, "a");   // false
StringUtil.containsIgnoreCase("abc", "");   // true
StringUtil.contains("abc", "B");            // false
```

### ArrayUtil 新增

已有的 `concat(int[], int[])` 没有变化。

#### `Object[] concat(Object[] left, Object[] right)`

拼接两个对象数组，返回新的 `Object[]`。

- 任一侧为 null 时按空数组处理。两侧都是 null 时返回长度为 0 的新数组，不返回 null。
- 不修改传入的数组。长度之和超出 int 时抛出 `IllegalArgumentException`。
- 结果始终是 `Object[]`。两个 `String[]` 拼出来也不是 `String[]`。
- `concat(null, null)` 同时匹配本方法和已有的 `concat(int[], int[])`，调用时要强制转换。`ArrayUtil.concat((Object[]) null, (Object[]) null)` 走本方法。

```java
Object[] joined = ArrayUtil.concat(new String[] {"a"}, new String[] {"b"});
// joined 的运行时类型是 Object[]，内容是 a、b
ArrayUtil.concat((Object[]) null, (Object[]) null); // 长度为 0 的新 Object[]
```

### BytesUtil 新增

已有的 `indexOf` 和 `lastIndexOf` 没有变化。

#### `boolean contains(byte[] data, byte value)`

判断 byte 数组是否包含指定字节。

- `data` 为 null 时返回 false。不修改 `data`。
- 比较的是 8 位值，`(byte) 0xff` 与 `(byte) -1` 相同。
- 查找使用已有的 `indexOf`。

```java
BytesUtil.contains(null, (byte) 1);                         // false
BytesUtil.contains(new byte[] {(byte) 0xff}, (byte) -1);    // true
```

### CollectionUtil 新增

已有的 `containsKey` 没有变化。

#### `boolean containsValue(Map<?, ?> map, Object value)`

判断 Map 是否包含指定值。

- `map` 为 null 时返回 false。不修改 map。
- `value` 为 null 时交给 Map 自己判断。支持 null 值则返回真实结果；Map 因不支持 null 值而抛出 `NullPointerException` 时返回 false。
- `value` 不是 null 时不吞掉 Map 的异常。`value` 为 null 时也只吞掉 `NullPointerException`，其他异常仍向外抛出。

```java
CollectionUtil.containsValue(null, "a"); // false
```

### NamingUtil 新增

已有的 `toSnakeCase` 和 `toCamelCase` 没有变化。

#### `String toKebabCase(String text)`

把标识符转成小写连字符形式。分段规则与 `toSnakeCase` 完全相同，只用 `-` 连接。

- `HelloWorld` 和 `helloWorld` 得到 `hello-world`。
- `XMLParser` 得到 `xmlparser`。`getHTTPResponse` 得到 `get-httpresponse`。
- 连字符、下划线和空白都是分隔符。连续分隔符合并为一个 `-`，并去掉首尾分隔符。
- `text` 为 null，或去掉分隔后没有内容时返回空串。只把 `A-Z` 转成小写。

```java
NamingUtil.toKebabCase("HelloWorld");      // "hello-world"
NamingUtil.toKebabCase("helloWorld");      // "hello-world"
NamingUtil.toKebabCase("XMLParser");       // "xmlparser"
NamingUtil.toKebabCase("getHTTPResponse"); // "get-httpresponse"
NamingUtil.toKebabCase(null);              // ""
NamingUtil.toSnakeCase("HelloWorld");      // "hello_world"
```

### ConvertUtil 新增

已有的 `parseDouble`、`isInt` 和 `isLong` 没有变化。

#### `boolean isDouble(String text)`

判断文本能否按 `parseDouble(String, double)` 的规则解析成有限 double。

- null、空白、非法格式、NaN 或无穷大时返回 false，不抛异常。
- 去掉首尾空白。允许 ASCII 正负号、小数点和标准十进制指数，例如 `1.5e2`。
- 不接受千分位、全角数字、逗号小数或十六进制浮点。
- 下溢成 0 的有限结果返回 true。返回值不依赖默认值。
- `1.5` 在这里返回 true，`isInt("1.5")` 和 `isLong("1.5")` 仍然返回 false。

```java
ConvertUtil.isDouble(" 1.5e2 "); // true
ConvertUtil.isDouble("1e-400");  // true
ConvertUtil.isDouble("NaN");     // false
ConvertUtil.isDouble("1e309");   // false
ConvertUtil.isDouble(null);      // false
ConvertUtil.parseDouble("NaN", 9); // 9
```

### RegexUtil 新增

已有的 `matches`、`findFirst`、`replaceFirst` 和 `replaceAll` 没有变化。

#### `String[] split(String text, String regex)`

按正则拆分，保留尾部空段。语义与 `String.split(regex, -1)` 相同。

- `text` 或 `regex` 为 null 时返回 null，不编译正则。这与 `findFirst`、`replaceAll` 对 null 的处理一致。
- 空正则是合法模式，与 `matches` 一样交给 `Pattern` 处理。`abc` 按空正则拆分得到 `a`、`b`、`c` 和尾部空串。
- 正则语法错误时抛出 `PatternSyntaxException`。`text` 为 null 时即使正则非法也不编译、不抛异常。
- `String.split(String)` 默认会丢掉尾部空段。本方法保留它们，所以 `a,` 按逗号拆分得到 `a` 和空串。

```java
RegexUtil.split("a,,b,", ","); // {"a", "", "b", ""}
RegexUtil.split("a,", ",");    // {"a", ""}
RegexUtil.split(null, ",");    // null
RegexUtil.split("abc", "[");   // 抛出 PatternSyntaxException
```

### 新类 CsvUtil

包名 `com.henry.common.utils.csv`。处理单行 CSV 记录，分隔符是逗号，引号是 `"`。不加文件级元数据，也不加 BOM。类不能实例化。`1.0.8` 没有这个类。

#### `String joinLine(String... fields)`

把字段转义后用逗号连接，不加前后换行。

- `fields` 为 null 或长度为 0 时返回 `""`。单个字段为 null 时按空字段处理。
- 字段里出现逗号、双引号、`\r` 或 `\n` 时用双引号包裹，内部的 `"` 写成 `""`。其他字段原样输出，不 trim。
- 全部字段都非 null 时，`splitLine(joinLine(fields))` 得到相同内容。空记录有一个歧义：`joinLine()` 和 `joinLine("")` 都输出 `""`，而 `splitLine("")` 一律得到 `[""]`。

```java
CsvUtil.joinLine("a", "b");          // "a,b"
CsvUtil.joinLine("a,b");             // "\"a,b\""
CsvUtil.joinLine("say \"hi\"");      // "\"say \"\"hi\"\"\""
CsvUtil.joinLine();                   // ""
```

#### `String[] splitLine(String line)`

解析一条记录，返回新数组。

- `line` 为 null 时返回长度为 0 的新数组。
- 末尾恰好是 `\r\n`、`\n` 或 `\r` 时，只去掉这一个记录结束符，不再 trim 其他空白。
- `""`，以及去掉结束符后变成空串的文本，解析为 `[""]`。
- 引号字段内的逗号、换行，以及 `""` 表示的字面 `"`，都属于字段内容。未加引号字段两侧的空格保留。
- 未闭合引号、未加引号字段中出现单独 `"`、关闭引号之后在逗号或结尾之前还有内容，都抛出 `IllegalArgumentException`，不返回截断结果。

```java
CsvUtil.splitLine("a,b\r\n");     // {"a", "b"}
CsvUtil.splitLine("\"a,b\"");     // {"a,b"}
CsvUtil.splitLine("");            // {""}
CsvUtil.splitLine(null);          // 长度为 0
CsvUtil.splitLine(" a ,b");       // {" a ", "b"}
```

### 新类 ByteSizeUtil

包名 `com.henry.common.utils.size`。按 1024 进制格式化和解析字节大小。单位是 B、KB、MB、GB、TB、PB、EB，不是 KiB。类不能实例化。`1.0.8` 没有这个类。

#### `String format(long bytes)`

把字节数格式化成可读文本。除 `Long.MIN_VALUE` 外，`parse(format(n))` 等于 n。

- `0` 返回 `"0 B"`。`Long.MIN_VALUE` 抛出 `ArithmeticException`。
- 负数先格式化绝对值，再加 `-`。数字和单位之间有一个空格。
- 从 EB 到 KB 选择能用整数或恰好一位小数精确表示、且数值绝对值大于等于 1 的最大单位。一位小数必须精确，不四舍五入。对 1024 进制，精确的一位小数只有 `.5`。
- 没有这样的单位时用整数字节加 ` B`。整数写成 `1 KB`，不写成 `1.0 KB`。

```java
ByteSizeUtil.format(1023L);    // "1023 B"
ByteSizeUtil.format(1024L);    // "1 KB"
ByteSizeUtil.format(1536L);    // "1.5 KB"
ByteSizeUtil.format(1537L);    // "1537 B"
ByteSizeUtil.format(1048576L); // "1 MB"
ByteSizeUtil.format(-1536L);   // "-1.5 KB"
```

#### `long parse(String text)`

把大小文本解析成字节数。

- 允许首尾空白。允许可选的 `+` 或 `-`。数字是整数，或恰好一位小数。
- 单位不区分大小写，只接受 B、KB、MB、GB、TB、PB、EB。数字和单位之间可以有一个空格，也可以没有，`1.5KB` 合法。
- 不带单位时只有整数按字节解析，`"1536"` 是 1536，`"1.5"` 非法。
- 结果必须是能放进 long 的整数字节。`1.1 KB` 不是整数字节。非法格式、空串、null、未知单位或溢出都抛出 `IllegalArgumentException`，不截断。
- `format` 产出的文本都能被还原。

```java
ByteSizeUtil.parse("1.5 KB"); // 1536
ByteSizeUtil.parse("1.5KB");  // 1536
ByteSizeUtil.parse("1536");   // 1536
ByteSizeUtil.parse("1.1 KB"); // 抛出 IllegalArgumentException
```

### StringUtil 新增

已有的 `startsWith` 没有变化，仍然区分大小写。

#### `boolean startsWithIgnoreCase(String text, String prefix)`

判断文本是否以前缀开头，只忽略 ASCII 大小写。

- `text` 或 `prefix` 为 null 时返回 false。
- `prefix` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 只把 `A-Z` 看成与 `a-z` 相同。不 trim。

```java
StringUtil.startsWithIgnoreCase("AbC", "ab"); // true
StringUtil.startsWithIgnoreCase(null, "a");   // false
StringUtil.startsWith("Abc", "ab");           // false
```

### ArrayUtil 新增

已有的 `concat` 没有变化。

#### `int[] subarray(int[] data, int startInclusive, int endExclusive)`

返回新的 int 数组，不修改入参。

- `data` 为 null 时返回 null。
- 要求 `0 <= startInclusive <= endExclusive <= data.length`，否则抛出 `IndexOutOfBoundsException`。
- 起止相等时返回长度为 0 的新数组。结束下标超过长度时不补 0。

```java
ArrayUtil.subarray(new int[] {1, 2, 3, 4}, 1, 3); // {2, 3}
ArrayUtil.subarray(new int[] {1, 2}, 1, 1);       // 长度为 0
ArrayUtil.subarray((int[]) null, 0, 0);           // null
```

`1.0.9` 只有 `int[]` 这一个 `subarray`。`subarray(Object[], int, int)` 从 `1.0.10` 起可用，不在 `CommonUtils:1.0.9` 里。`null` 字面量需要强制转换才能选中本方法。

### BytesUtil 新增

已有的 `contains` 没有变化。

#### `boolean startsWith(byte[] data, byte[] prefix)`

判断 data 是否以 prefix 开头。

- `data` 或 `prefix` 为 null 时返回 false。
- 空前缀对非 null 的 data 返回 true，包括空数组。前缀更长则返回 false。
- 不修改入参。`(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.startsWith(new byte[] {1, 2, 3}, new byte[] {1, 2}); // true
BytesUtil.startsWith(null, new byte[] {1});                    // false
BytesUtil.startsWith(new byte[0], new byte[0]);                // true
```

### CollectionUtil 新增

已有的 `firstOrNull` 没有变化。

#### `<T> T firstOrDefault(List<T> list, T defaultValue)`

返回列表的第一个元素；列表为 null 或空时返回默认值。

- `defaultValue` 可以为 null。
- 第一个元素本身是 null 时返回 null，不用 defaultValue 代替。

```java
CollectionUtil.firstOrDefault(null, "fallback");                 // "fallback"
CollectionUtil.firstOrDefault(Collections.singletonList(null), "fallback"); // null
```

### FileUtil 新增

已有的 `hasExtension(String)` 没有变化。

#### `boolean hasExtension(String pathOrName, String extension)`

判断扩展名是不是指定文本。路径分段和“有没有扩展名”的规则与 `getExtension`、`hasExtension(String)` 相同。

- `.gitignore`、`file.` 和空白路径视为没有扩展名，返回 false。
- `extension` 可以带或不带开头的点，`txt` 与 `.txt` 相同。比较时忽略 ASCII 大小写。
- `pathOrName` 或 `extension` 为 null，或去掉点之后为空白，返回 false。不访问磁盘，也不 trim 非空白文本。

```java
FileUtil.hasExtension("dir/a.TXT", "txt"); // true
FileUtil.hasExtension("dir/a.TXT", ".txt"); // true
FileUtil.hasExtension(".gitignore", "gitignore"); // false
```

### TimeUtil 新增

已有的 `startOfUtcDay` 没有变化。

#### `long startOfUtcHour(long millis)`

返回所在 UTC 小时的起点。

- 小时界是 `floor(millis / 3600000)`，不是向 0 截断，也不使用设备时区。
- 结果是 3600000 的整数倍，并且与原时间戳落在同一个 UTC 小时。负数也按 floor，所以 `-1` 的起点是 `-3600000`。
- 结果无法用 long 表示时抛出 `ArithmeticException`，例如 `Long.MIN_VALUE`。

```java
TimeUtil.startOfUtcHour(3600001L); // 3600000
TimeUtil.startOfUtcHour(-1L);      // -3600000
```

### IpUtil 新增

已有的 `isIpv4`、`toLong` 和 `fromLong` 没有变化。

#### `boolean isLoopback(String text)`

判断是不是 127.0.0.0/8。

- 必须先满足 `isIpv4`：无前导零，不 trim。非法文本返回 false，不抛异常。
- 第一段必须是 127，后三段是 0 到 255。
- `127.0.0.1` 和 `127.255.255.255` 为 true。`0.0.0.0`、`126.0.0.1`、`128.0.0.1`、`::1`、null 和空白为 false。

```java
IpUtil.isLoopback("127.0.0.1");       // true
IpUtil.isLoopback("127.255.255.255"); // true
IpUtil.isLoopback("128.0.0.1");       // false
IpUtil.isLoopback(" 127.0.0.1");      // false
```

## 1.0.8 新增

下面的类和方法从 `1.0.8` 起可以通过 JitPack 使用。`1.0.7` 没有它们。`1.0.7` 已有方法的签名和返回值没有改。

### 新类 IpUtil

包名 `com.henry.common.utils.ip`。只处理点分十进制 IPv4，不修改 `WebUtil`。

#### `boolean isIpv4(String text)`

判断文本是不是点分十进制 IPv4。

- 必须恰好 4 段，每段是 0 到 255 的十进制整数。除单个 `0` 外不接受前导零。
- `text`：允许为 null。null、空白、空段、前后空格、多余点号、IPv6、CIDR、端口或非数字都返回 false，不抛异常。
- 不 trim。`192.168.1.1` 和 `127.0.0.1` 为 true。`256.0.0.1`、`192.168.1`、`192.168.1.1.1`、`01.2.3.4` 为 false。

```java
IpUtil.isIpv4("192.168.1.1"); // true
IpUtil.isIpv4("01.2.3.4");    // false
IpUtil.isIpv4(null);          // false
```

#### `long toLong(String ipv4)`

把合法 IPv4 转成无符号 32 位整数，用 long 返回。

- 范围是 0 到 4294967295。`0.0.0.0` 为 0，`255.255.255.255` 为 4294967295，`127.0.0.1` 为 2130706433。
- `isIpv4` 为 false 时抛出 `IllegalArgumentException`。

```java
IpUtil.toLong("127.0.0.1");       // 2130706433
IpUtil.toLong("255.255.255.255"); // 4294967295
```

#### `String fromLong(long value)`

把无符号 32 位整数还原成点分十进制，是 `toLong` 的逆运算。

- `0` 得到 `0.0.0.0`，`4294967295` 得到 `255.255.255.255`，`2130706433` 得到 `127.0.0.1`。
- 每段不带前导零，段值本身是 0 时写成 `0`。
- 小于 0 或大于 4294967295 时抛出 `IllegalArgumentException`。

```java
IpUtil.fromLong(2130706433L); // "127.0.0.1"
IpUtil.fromLong(0L);          // "0.0.0.0"
```

### 新类 JsonEscapeUtil

包名 `com.henry.common.utils.json`。只转义 JSON 字符串内容，不加外层引号，也不解析整段 JSON。不修改 `HtmlEscapeUtil`。

#### `String escape(String text)`

按 JSON 字符串内容转义。

- 处理 `\\`、`\"`、`\b`、`\f`、`\n`、`\r`、`\t`，以及 U+0000 到 U+001F 的其他控制字符。控制字符写成 `\u00XX`，十六进制为小写。
- 不转义 `/`。`text` 为 null 时返回空串。没有需要转义的字符时返回原字符串。

```java
JsonEscapeUtil.escape("a\"b\\c"); // "a\\\"b\\\\c"
JsonEscapeUtil.escape(null);      // ""
```

#### `String unescape(String text)`

还原 `escape` 的结果，并接受 `\uXXXX` 与 `\/`。

- `\u` 的四位十六进制不区分大小写。`text` 为 null 时返回空串。
- 尾部孤立的 `\`、不完整的 `\u`、非法十六进制或不认识的转义抛出 `IllegalArgumentException`，不返回截断结果。
- 不要求外层引号。

```java
JsonEscapeUtil.unescape("a\\\"b"); // "a\"b"
JsonEscapeUtil.unescape("\\u0041"); // "A"
JsonEscapeUtil.unescape("\\/");     // "/"
```

### StringUtil 新增

已有的 `startsWith` 没有变化。

#### `boolean endsWith(String text, String suffix)`

判断文本是否以后缀结尾。规则与 `startsWith` 对称。

- `text` 或 `suffix` 为 null 时返回 false。
- `suffix` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 区分大小写，不去掉空白。

```java
StringUtil.endsWith("abc", "bc"); // true
StringUtil.endsWith(null, "c");   // false
StringUtil.endsWith("abc", "");   // true
```

### RegexUtil 新增

已有的 `replaceFirst` 没有变化。

#### `String replaceAll(String text, String regex, String replacement)`

替换全部匹配。规则与 `replaceFirst` 相同，但作用于每一处匹配。

- `text`、`regex` 或 `replacement` 为 null 时返回 null，不编译正则。
- 没有匹配时返回原 `text`。
- `replacement` 里的 `$` 和 `\` 按 `Matcher.replaceAll` 的替换语法处理。替换语法不合法时抛出 `IllegalArgumentException`。正则语法错误时抛出 `PatternSyntaxException`。

```java
RegexUtil.replaceAll("abcabc", "a", "x"); // "xbcxbc"
RegexUtil.replaceAll(null, "a", "x");     // null
```

### ConvertUtil 新增

已有的 `isInt` 没有变化。

#### `boolean isLong(String text)`

判断文本能否按 `parseLong` 的规则解析成 long。

- null、空白、非法格式或超出 long 范围时返回 false，不抛异常。
- 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
- `2147483648` 超出 int，但在 long 范围内，返回 true。

```java
ConvertUtil.isLong("2147483648");          // true
ConvertUtil.isLong("9223372036854775808"); // false
```

### BytesUtil 新增

已有的 `isEmpty` 和 `concat` 没有变化。

#### `int indexOf(byte[] data, byte value)`

返回第一处匹配下标。

- `data` 为 null 或未找到时返回 -1。不修改 `data`。
- 比较的是 8 位值，`(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.indexOf(new byte[] {1, 2, 1}, (byte) 2); // 1
BytesUtil.indexOf(null, (byte) 1);                 // -1
```

#### `int lastIndexOf(byte[] data, byte value)`

返回最后一处匹配下标。已有的 `indexOf` 没有变化。

- `data` 为 null 或未找到时返回 -1。不修改 `data`。
- `(byte) 0xff` 与 `(byte) -1` 相同。

```java
BytesUtil.lastIndexOf(new byte[] {1, 2, 1}, (byte) 1); // 2
BytesUtil.lastIndexOf(null, (byte) 1);                 // -1
```

### ArrayUtil 新增

已有的 `isEmpty(int[])` 没有变化。`CollectionUtil.isEmpty(Object[])` 也没有变化。传入 `null` 时需要强制转换，因为两个 `isEmpty` 重载都接受 `null`。

#### `boolean isEmpty(Object[] data)`

判断对象数组是否没有元素。

- `data` 为 null 或长度为 0 时返回 true。
- 含 null 元素但长度大于 0 时返回 false。

```java
ArrayUtil.isEmpty(new Object[0]);       // true
ArrayUtil.isEmpty(new Object[] {null}); // false
ArrayUtil.isEmpty((Object[]) null);     // true
```

### TimeUtil 新增

已有的 `addDays` 没有变化。

#### `long addWeeks(long millis, int weeks)`

在毫秒时间戳上增加或减少整周。

- 一周按 7 天、每天 86400000 毫秒计算。`weeks` 可以为负数或 0。
- 不使用设备时区，也不处理夏令时。
- 相加的结果无法用 long 表示时抛出 `ArithmeticException`。

```java
TimeUtil.addWeeks(0L, 1); // 604800000
TimeUtil.addWeeks(0L, 0); // 0
```

### MathematicsUtil 新增

已有的 `signum` 没有变化。

#### `boolean isPowerOfTwo(long value)`

判断 long 是不是 2 的非负整数次幂。

- `1` 是 `2^0`，返回 true。`2`、`4` 返回 true。
- `0` 和负数返回 false，不抛异常。`Long.MIN_VALUE` 返回 false。

```java
MathematicsUtil.isPowerOfTwo(1L);            // true
MathematicsUtil.isPowerOfTwo(0L);            // false
MathematicsUtil.isPowerOfTwo(Long.MIN_VALUE); // false
```

### 新类 MacUtil

包名 `com.henry.common.utils.mac`。处理 MAC 地址文本。

#### `boolean isValid(String text)`

判断文本是不是 MAC 地址。

- 接受 6 组各 2 位十六进制。分隔符全程是 `:`，或全程是 `-`，也可以是连续 12 位十六进制。
- 十六进制不区分大小写。不混用 `:` 和 `-`。
- `text`：允许为 null。null、空白、长度不对、非法字符、空段、多余分隔符或前后空格返回 false，不抛异常，也不 trim。

```java
MacUtil.isValid("aa:bb:cc:dd:ee:ff"); // true
MacUtil.isValid("aabbccddeeff");      // true
MacUtil.isValid("aa:bb-cc:dd:ee:ff"); // false
```

#### `String normalize(String text)`

把合法地址规范成小写冒号形式。

- `AA-BB-CC-DD-EE-FF` 和 `aabbccddeeff` 都得到 `aa:bb:cc:dd:ee:ff`。
- 非法输入抛出 `IllegalArgumentException`，不返回残缺结果。

```java
MacUtil.normalize("AA-BB-CC-DD-EE-FF"); // "aa:bb:cc:dd:ee:ff"
MacUtil.normalize("aabbccddeeff");      // "aa:bb:cc:dd:ee:ff"
```

### 新类 NamingUtil

包名 `com.henry.common.utils.naming`。把标识符转成蛇形或小驼峰。只在 ASCII 小写字母或数字后面紧跟 ASCII 大写字母时分段，连续大写不拆开。连字符、下划线和空白是分隔符。

#### `String toSnakeCase(String text)`

转成小写蛇形。

- `HelloWorld` 和 `helloWorld` 得到 `hello_world`。已经是 `hello_world` 的保持小写蛇形。
- 连续分隔符合并为一个 `_`，并去掉首尾分隔符。
- `XMLParser` 得到 `xmlparser`，`getHTTPResponse` 得到 `get_httpresponse`。
- `text` 为 null，或去掉分隔后没有内容时返回空串。只把 `A-Z` 转成小写。

```java
NamingUtil.toSnakeCase("helloWorld");     // "hello_world"
NamingUtil.toSnakeCase("XMLParser");      // "xmlparser"
NamingUtil.toSnakeCase(null);             // ""
```

#### `String toCamelCase(String text)`

转成 lowerCamelCase。分段规则与 `toSnakeCase` 相同。

- `hello_world`、`hello-world` 和 `HelloWorld` 都得到 `helloWorld`。
- 第一段全小写，后续段首字母大写、其余小写。后续段以数字开头时该数字保持不变。
- `text` 为 null，或去掉分隔后没有内容时返回空串。

```java
NamingUtil.toCamelCase("hello_world");    // "helloWorld"
NamingUtil.toCamelCase("getHTTPResponse"); // "getHttpresponse"
```

### StringUtil 新增

已有的 `endsWith` 没有变化。

#### `boolean contains(String text, String search)`

判断文本是否包含另一段文本。

- `text` 或 `search` 为 null 时返回 false。
- `search` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 区分大小写，不去掉空白。

```java
StringUtil.contains("abc", "b"); // true
StringUtil.contains(null, "a");  // false
StringUtil.contains("abc", "");  // true
```

### ArrayUtil 新增

已有的 `isEmpty(int[])` 没有变化。

#### `int[] concat(int[] left, int[] right)`

拼接两个 int 数组，返回新数组。语义与 `BytesUtil.concat` 相同。

- 任一侧为 null 时按空数组处理。两侧都是 null 时返回长度为 0 的新数组。
- 不修改传入的数组。长度之和超出 int 时抛出 `IllegalArgumentException`。

```java
ArrayUtil.concat(new int[] {1, 2}, new int[] {3}); // {1, 2, 3}
ArrayUtil.concat(null, null);                      // 空数组
```

### CollectionUtil 新增

已有的 `contains` 没有变化。

#### `boolean containsKey(Map<?, ?> map, Object key)`

判断 Map 是否包含指定键。

- `map` 为 null 时返回 false。不修改 map。
- `key` 为 null 时交给 Map 自己判断。支持 null 键则返回真实结果；Map 因 null 键抛出 `NullPointerException` 时返回 false。
- `key` 不是 null 时不吞掉 Map 抛出的异常。

```java
CollectionUtil.containsKey(null, "a"); // false
```

### FileUtil 新增

已有的 `getExtension`、`hasExtension` 和 `getNameWithoutExtension` 没有变化。

#### `String changeExtension(String pathOrName, String newExtension)`

替换最后一段扩展名，保留目录和主文件名。

- 空白路径返回空串。其余文本不 trim。不访问磁盘，也不解析 `.` 和 `..`。
- `newExtension` 可以带或不带前导点，结果统一用一个点连接。`a/b/c.txt` 配 `md` 或 `.md` 都得到 `a/b/c.md`。
- `newExtension` 为 null 或空白时去掉扩展名：`a/b/c.txt` 得到 `a/b/c`。本来就没有扩展名则返回原文本。
- 扩展名规则与 `getExtension` 相同。`file.` 的末尾点不算扩展名，接上 `md` 得到 `file..md`。`.gitignore` 没有扩展名。

```java
FileUtil.changeExtension("a/b/c.txt", "md"); // "a/b/c.md"
FileUtil.changeExtension("a/b/c.txt", null); // "a/b/c"
FileUtil.changeExtension("a/b/c", null);     // "a/b/c"
```

### TimeUtil 新增

已有的 `addWeeks` 没有变化。

#### `long weeksBetween(long startMillis, long endMillis)`

计算相差的整周数。

- 一周按 7 × 86400000 毫秒整除，向 0 截断。结束早于开始时为负数。
- 差值放不进 long 时抛出 `ArithmeticException`。不使用设备时区。

```java
TimeUtil.weeksBetween(0L, 604800000L); // 1
TimeUtil.weeksBetween(0L, 604799999L); // 0
```

## 1.0.7 新增

下面的类和方法从 `1.0.7` 起可以通过 JitPack 使用。`1.0.6` 没有它们。`1.0.6` 已有方法的签名和返回值没有改。

### 新类 UuidUtil

包名 `com.henry.common.utils.uuid`。生成和校验标准 UUID 文本。

#### `String random()`

生成随机 UUID 的标准文本。

- 固定 36 个字符，小写十六进制，连字符位置是 8-4-4-4-12。
- 每次调用生成一个新的值。

```java
String id = UuidUtil.random();
UuidUtil.isValid(id); // true
```

#### `boolean isValid(String text)`

判断文本是不是标准 UUID。

- `text`：允许为 null。null、空串、缺少连字符或长度不对时返回 false，不抛异常。
- 必须带连字符，分段长度是 8-4-4-4-12。十六进制不区分大小写。
- 不接受去掉连字符的 32 位文本。

```java
UuidUtil.isValid("550e8400-e29b-41d4-a716-446655440000"); // true
UuidUtil.isValid("550E8400-E29B-41D4-A716-446655440000"); // true
UuidUtil.isValid(null); // false
```

### 新类 VersionUtil

包名 `com.henry.common.utils.version`。比较点号数字版本，例如 `1.0.10` 和 `1.0.2`。

#### `int compare(String left, String right)`

按点号分段做数值比较。

- 缺少的段按 0 处理，因此 `1.0` 等于 `1.0.0`。`1.0.10` 大于 `1.0.2`。
- 前导零不改变数值。不 trim 非空白文本。
- null、空串、只含空白、空段、非数字，或某一段超出 long 范围时抛出 `IllegalArgumentException`。
- 不接受正负号、字母前缀或空格。
- 左侧较小返回负数，相等返回 0，左侧较大返回正数。

```java
VersionUtil.compare("1.0.10", "1.0.2"); // 大于 0
VersionUtil.compare("1.0", "1.0.0");    // 0
```

### StringUtil 新增

已有的 `isBlank`、`defaultIfBlank` 没有变化。

#### `String trimToEmpty(String text)`

去掉首尾空白；null 时返回空串。

- `text`：允许为 null。null 时返回 `""`。
- 空白规则与 `isBlank` 相同，使用 `Character.isWhitespace`。不间断空格 `\u00A0` 会保留。
- 中间的空白不删除。首尾本来就没有空白时返回原字符串。

```java
StringUtil.trimToEmpty(null);       // ""
StringUtil.trimToEmpty(" a b\t");    // "a b"
StringUtil.trimToEmpty("\u00A0");    // "\u00A0"
```

### ArrayUtil 新增

已有的 `lastIndexOf(int[], int)` 没有变化。

#### `int lastIndexOf(Object[] data, Object value)`

查找对象数组中最后一个匹配元素的下标。

- `data`：允许为 null。null 或没有匹配时返回 -1。
- `value`：允许为 null。元素和 value 都为 null 时算匹配。
- 比较使用 `Object.equals`。元素本身是数组时只按引用相等，不比较数组内容。

```java
ArrayUtil.lastIndexOf(new Object[] {"b", null, "b"}, "b"); // 2
ArrayUtil.lastIndexOf(new Object[] {"a", null}, null);     // 1
```

### IoUtil 新增

已有的 `readUtf8`、`writeBytes` 没有变化。

#### `void writeUtf8(OutputStream output, String text)`

按 UTF-8 把文本写入输出流。

- `output`：不能为 null，否则抛出 `IllegalArgumentException`。
- `text`：允许为 null。null 或空串时不写入任何字节。
- 不关闭 `output`。写入失败时抛出 `IOException`。

```java
ByteArrayOutputStream output = new ByteArrayOutputStream();
IoUtil.writeUtf8(output, "中文");
```

### FileUtil 新增

已有的 `exists` 没有变化。

#### `boolean isAbsolute(String pathOrName)`

判断路径文本是不是以分隔符开头。

- `pathOrName`：允许为 null。null、空串或只含空白时返回 false。
- 不 trim。第一个字符是 `/` 或 `\` 时返回 true。`" /tmp"` 返回 false。
- 不访问磁盘，也不解析 `.` 和 `..`。

```java
FileUtil.isAbsolute("/tmp/a"); // true
FileUtil.isAbsolute("a/b");    // false
```

### TimeUtil 新增

已有的 `addSeconds` 没有变化。

#### `long addMillis(long millis, long delta)`

在毫秒时间戳上增加或减少任意毫秒。

- `delta` 可以为负数或 0。不使用设备时区，也不把毫秒换成秒。
- 相加的结果无法用 long 表示时抛出 `ArithmeticException`。

```java
TimeUtil.addMillis(0L, 1L);  // 1
TimeUtil.addMillis(5L, -1L); // 4
```

### MathematicsUtil 新增

已有的 `isInRange` 没有变化。

#### `long abs(long value)`

返回 long 的绝对值。

- `value` 为 `Long.MIN_VALUE` 时抛出 `IllegalArgumentException`，因为该绝对值无法用 long 表示。
- 其余负数返回相反数，0 和非负数原样返回。

```java
MathematicsUtil.abs(-1L); // 1
MathematicsUtil.abs(0L);  // 0
```

### HexUtil 新增

已有的 `decode` 没有变化。`decode` 对非法输入抛异常；本方法只返回 false。

#### `boolean isHex(String hex)`

判断文本是不是偶数长度的十六进制。

- `hex`：允许为 null。null、空串、只含空白、奇数长度、非法字符、`0x` 前缀，或中间夹空白时返回 false，不抛异常。
- 字母不区分大小写。

```java
HexUtil.isHex("0f");   // true
HexUtil.isHex("0F");   // true
HexUtil.isHex(null);   // false
HexUtil.isHex("0x10"); // false
```

### 新类 BytesUtil

包名 `com.henry.common.utils.bytes`。处理 `byte[]`，不读取流，也不代替 `ArrayUtil` 的 `int[]` 和 `Object[]` 方法。

#### `boolean isEmpty(byte[] data)`

判断 byte 数组是否没有内容。

- `data`：允许为 null。null 或长度为 0 时返回 true。

```java
BytesUtil.isEmpty(null);          // true
BytesUtil.isEmpty(new byte[] {0}); // false
```

#### `byte[] concat(byte[] left, byte[] right)`

拼接两个 byte 数组，返回新数组。

- 任一侧为 null 时按空数组处理。两侧都是 null 时返回长度为 0 的新数组，不返回 null。
- 不修改传入的数组。长度之和超出 int 时抛出 `IllegalArgumentException`。

```java
BytesUtil.concat(new byte[] {1, 2}, new byte[] {3}); // {1, 2, 3}
BytesUtil.concat(null, null);                         // 空数组
```

### 新类 HtmlEscapeUtil

包名 `com.henry.common.utils.html`。只转义或还原五个字符，不删除标签。与 `WebUtil.removeHtmlTag` 不同。

#### `String escape(String text)`

转义 `& < > " '`。

- `text`：允许为 null。null 时返回空串。没有这些字符时返回原字符串。
- 实体依次是 `&amp;`、`&lt;`、`&gt;`、`&quot;`、`&#39;`。

```java
HtmlEscapeUtil.escape("a&b<c>"); // "a&amp;b&lt;c&gt;"
HtmlEscapeUtil.escape(null);     // ""
```

#### `String unescape(String text)`

还原 `escape` 写出的实体，并额外接受 `&apos;`。

- `text`：允许为 null。null 时返回空串。
- `&amp;lt;` 还原成 `&lt;`，不会再变成 `<`。
- 不认识的实体、缺少分号的 `&`，以及 `&#60;` 这类其他数字实体都原样保留。不删除标签。

```java
HtmlEscapeUtil.unescape("&amp;&lt;"); // "&<"
HtmlEscapeUtil.unescape("&amp;lt;");  // "&lt;"
HtmlEscapeUtil.unescape("&nbsp;");    // "&nbsp;"
```

### StringUtil 新增

已有的 `equals` 没有变化。

#### `boolean startsWith(String text, String prefix)`

判断文本是否以前缀开头。

- `text` 或 `prefix` 为 null 时返回 false。
- `prefix` 为空串且 `text` 不是 null 时返回 true，包括 `text` 也是空串。
- 区分大小写，不去掉空白。

```java
StringUtil.startsWith("abc", "ab"); // true
StringUtil.startsWith(null, "a");   // false
StringUtil.startsWith("abc", "");   // true
```

### RegexUtil 新增

已有的 `matches` 和 `findFirst` 没有变化。

#### `String replaceFirst(String text, String regex, String replacement)`

替换第一处匹配。

- `text`、`regex` 或 `replacement` 为 null 时返回 null，不编译正则。
- 没有匹配时返回原 `text`。
- `replacement` 里的 `$` 和 `\` 按 `Matcher.replaceFirst` 的替换语法处理，不是字面量。替换语法不合法时抛出 `IllegalArgumentException`。正则语法错误时抛出 `PatternSyntaxException`。

```java
RegexUtil.replaceFirst("abcabc", "a", "x"); // "xbcabc"
RegexUtil.replaceFirst(null, "a", "x");     // null
```

### FileUtil 新增

已有的 `getExtension` 没有变化。

#### `boolean hasExtension(String pathOrName)`

判断路径或文件名是否有扩展名。规则与 `getExtension` 相同。

- null、空白、`.gitignore`、`file.` 和没有小数点的名字返回 false。
- `archive.tar.gz` 返回 true。不访问磁盘。

```java
FileUtil.hasExtension("a.tar.gz"); // true
FileUtil.hasExtension(".gitignore"); // false
```

### TimeUtil 新增

已有的 `secondsBetween` 没有变化。

#### `long millisBetween(long startMillis, long endMillis)`

返回两个毫秒时间戳的精确差值，不换算成秒。

- 结果是 `endMillis - startMillis`。结束较早时为负数。
- 差值无法用 long 表示时抛出 `ArithmeticException`。不使用设备时区。

```java
TimeUtil.millisBetween(0L, 999L); // 999
TimeUtil.millisBetween(1L, 0L);   // -1
```

### ConvertUtil 新增

已有的 `parseInt` 没有变化。

#### `boolean isInt(String text)`

判断文本能否按 `parseInt` 的规则解析成 int。

- null、空白、非法格式或超出 int 范围时返回 false，不抛异常。
- 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
- 不使用默认值，因此可以区分文本本身是不是 int。

```java
ConvertUtil.isInt(" +12 ");      // true
ConvertUtil.isInt("2147483648"); // false
```

### ObjectUtil 新增

已有的 `firstNonNull` 没有变化。

#### `int countNonNull(Object... values)`

统计参数中不是 null 的个数。

- `values` 本身为 null 或没有参数时返回 0。null 元素不计数。
- 不调用元素的方法。

```java
ObjectUtil.countNonNull(null, "a", null); // 1
ObjectUtil.countNonNull();                // 0
```

### MathematicsUtil 新增

已有的 `abs(long)` 没有变化。

#### `int signum(long value)`

返回 long 的符号。

- 负数返回 -1，0 返回 0，正数返回 1。
- `Long.MIN_VALUE` 返回 -1，不抛异常。

```java
MathematicsUtil.signum(-2L);            // -1
MathematicsUtil.signum(0L);             // 0
MathematicsUtil.signum(Long.MIN_VALUE); // -1
```

## 1.0.6 新增

下面的类和方法从 `1.0.6` 起可以通过 JitPack 使用。`1.0.5` 没有它们。`1.0.5` 已有方法的签名和返回值没有改。

### 新类 GzipUtil

包名：`com.henry.common.utils.compress`

用 JDK 的 `java.util.zip` 做 gzip 压缩和解压。类不能实例化，也不使用 Android API。

#### `byte[] compress(byte[] data)`

把字节数组压成 gzip。

- `data`：允许为 null。null 时返回长度为 0 的数组，不做压缩。
- 空数组会压成合法的 gzip 字节，不是空数组。解压后仍是空数组。
- 不修改入参数组的内容。

```java
GzipUtil.compress(null);          // 空数组
GzipUtil.compress(new byte[0]);   // 合法 gzip，解压后为空数组
```

#### `byte[] decompress(byte[] data, int maxBytes)`

解压 gzip，结果不超过 `maxBytes`。

- `data`：不能为 null。null，或 `maxBytes` 小于 0 时抛出 `IllegalArgumentException`。
- `data` 长度为 0，或不是合法 gzip 时抛出 `IllegalArgumentException`，原因放在 cause 里。
- 解压后字节数大于 `maxBytes` 时抛出 `IllegalArgumentException`，不返回截断内容。
- 解压结果可以是空数组。`maxBytes` 为 0 时，只有解压结果也为空才允许。

```java
byte[] gzip = GzipUtil.compress(new byte[] {1, 2, 3});
GzipUtil.decompress(gzip, 3); // new byte[] {1, 2, 3}
```

### 新类 UrlCodecUtil

包名：`com.henry.common.utils.codec`

UTF-8 的 `application/x-www-form-urlencoded` 编解码。类不能实例化。不修改 `WebUtil`。使用 `URLEncoder` 和 `URLDecoder`，不另做一套百分号规则。

#### `String encode(String text)`

按表单规则编码。

- `text`：允许为 null。null 或空串返回 `""`。
- 空格编成 `+`。UTF-8 不可用时抛出 `IllegalStateException`。

```java
UrlCodecUtil.encode(null);  // ""
UrlCodecUtil.encode("a b"); // "a+b"
```

#### `String decode(String text)`

按表单规则解码。

- `text`：允许为 null。null 或空串返回 `""`。
- `+` 解成空格。
- 非法百分号序列，例如末尾单独的 `%`、不完整的 `%A` 或非十六进制，抛出 `IllegalArgumentException`，不返回截断结果。
- 对原文而言，`encode` 与 `decode` 互为逆运算。

```java
UrlCodecUtil.decode("a+b"); // "a b"
UrlCodecUtil.decode(UrlCodecUtil.encode("你")); // "你"
```

### StringUtil 新增

已发布的 `equals` 和 `isBlank` 没有变化。

#### `boolean equalsIgnoreCase(String left, String right)`

按 ASCII 大小写不敏感的方式比较两个字符串。

- 两者都为 null 时返回 true；只有一方为 null 时返回 false。
- 不 trim。只把 `A-Z` 看成与 `a-z` 相同，不处理 Unicode 大小写。
- 已有的 `equals` 仍然区分大小写。

```java
StringUtil.equalsIgnoreCase("AbC", "aBc"); // true
StringUtil.equalsIgnoreCase(null, null);   // true
StringUtil.equals("A", "a");                // false
```

#### `String defaultIfBlank(String text, String defaultValue)`

text 为空白时返回默认值，否则原样返回 text。

- 空白规则与 `isBlank` 相同。`defaultValue` 允许为 null。
- 非空白文本不去掉首尾空白。

```java
StringUtil.defaultIfBlank("  ", "fallback"); // "fallback"
StringUtil.defaultIfBlank(" a ", "fallback"); // " a "
```

### TimeUtil 新增

已发布的 `daysBetween` 没有变化。

#### `long hoursBetween(long startMillis, long endMillis)`

计算相差的整小时数。

- 一小时固定为 3600000 毫秒，整数除法向 0 截断，不使用设备时区。
- 结束早于开始时为负数。差值放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.hoursBetween(0L, 3600000L); // 1
TimeUtil.hoursBetween(0L, 3599999L); // 0
```

#### `long minutesBetween(long startMillis, long endMillis)`

计算相差的整分钟数。规则与 `hoursBetween` 相同，一分钟固定为 60000 毫秒。

```java
TimeUtil.minutesBetween(0L, 60000L); // 1
TimeUtil.minutesBetween(60000L, 0L); // -1
```

### CollectionUtil 新增

已有的 `isEmpty(Object[])` 没有变化，也没有改 `ArrayUtil`。

#### `int size(Object[] data)`

返回数组元素个数。

- `data`：允许为 null。null 时返回 0，否则返回 `data.length`。

```java
CollectionUtil.size((Object[]) null);      // 0
CollectionUtil.size(new Object[] {null});  // 1
```

### MathematicsUtil 新增

已发布的 `clamp` 没有变化。

#### `boolean isInRange(int value, int min, int max)`

判断整数是否落在闭区间内。

- `min > max` 时抛出 `IllegalArgumentException`，不互换边界。
- `value < min` 或 `value > max` 返回 false，否则返回 true。

```java
MathematicsUtil.isInRange(0, 0, 10);  // true
MathematicsUtil.isInRange(11, 0, 10); // false
```

### ObjectUtil 新增

#### `String toStringOrEmpty(Object value)`

把对象转成文本。

- `value`：允许为 null。null 时返回 `""`，否则返回 `String.valueOf(value)`。
- 不做数组内容的深度格式化。

```java
ObjectUtil.toStringOrEmpty(null); // ""
ObjectUtil.toStringOrEmpty(12);   // "12"
```

### 新类 RegexUtil

包名：`com.henry.common.utils.regex`

正则匹配。类不能实例化，也不使用 Android API。`CommonUtils:1.0.5` 没有这个类。

#### `boolean matches(String text, String regex)`

判断整个文本是否匹配正则。

- `text` 或 `regex` 为 null 时返回 false，不编译正则。
- 空正则是合法模式，只匹配空串。
- 正则语法错误时抛出 `PatternSyntaxException`，它是 `IllegalArgumentException` 的子类。

```java
RegexUtil.matches("abc", "a.c"); // true
RegexUtil.matches(null, "a");    // false
```

#### `String findFirst(String text, String regex)`

返回第一处匹配到的文本。

- `text` 或 `regex` 为 null，或没有匹配时返回 null。
- 匹配结果本身可以是空串，这和没有匹配不同。
- 正则语法错误时抛出 `PatternSyntaxException`。

```java
RegexUtil.findFirst("a12b", "\\d+"); // "12"
RegexUtil.findFirst("abc", "z");     // null
```

### 新类 Crc32Util

包名：`com.henry.common.utils.checksum`

用 JDK 的 `java.util.zip.CRC32` 计算 CRC-32。类不能实例化。

#### `long checksum(byte[] data)`

计算字节数组的 CRC-32。

- `data`：允许为 null。null 或空数组返回 0，因此无法从返回值区分这两种输入。
- 结果是无符号 32 位值，放在 long 的低 32 位。
- 不修改入参数组。

```java
Crc32Util.checksum(null); // 0
Crc32Util.checksum("123456789".getBytes(java.nio.charset.StandardCharsets.US_ASCII)); // 3421780262
```

#### `long checksumUtf8(String text)`

按 UTF-8 计算文本的 CRC-32。

- `text`：允许为 null。null 或空串返回 0。
- 其余规则与 `checksum(byte[])` 相同。

```java
Crc32Util.checksumUtf8("123456789"); // 3421780262
Crc32Util.checksumUtf8(null);        // 0
```

### ArrayUtil 新增

已有的 `indexOf(int[], int)` 仍返回第一处匹配。

#### `int lastIndexOf(int[] data, int value)`

返回最后一处匹配的下标。

- `data`：允许为 null。null 或没有匹配时返回 -1。

```java
ArrayUtil.lastIndexOf(new int[] {1, 3, 1}, 1); // 2
ArrayUtil.lastIndexOf(null, 1);                // -1
```

### IoUtil 新增

已有的 `copy` 没有变化。

#### `void writeBytes(OutputStream output, byte[] data)`

把字节数组写入输出流。

- `output`：不能为 null。null 时抛出 `IllegalArgumentException`。
- `data`：允许为 null。null 或空数组时不写入任何字节。
- 不关闭输出流，也不修改入参数组。写入失败时抛出 `IOException`。

```java
IoUtil.writeBytes(output, new byte[] {1, 2});
```

### ConvertUtil 新增

已有的 `parseDouble` 没有变化。

#### `float parseFloat(String text, float defaultValue)`

把十进制文本解析成有限的 float。

- 空白、正负号、指数和拒绝规则与 `parseDouble` 相同。
- 结果为 NaN、无穷大，或超出 float 范围而变成无穷大时返回 `defaultValue`，不抛异常。

```java
ConvertUtil.parseFloat("1.5e2", -1f); // 150
ConvertUtil.parseFloat("NaN", -1f);   // -1
```

### FileUtil 新增

已有的 `getParent` 没有变化。

#### `String join(String parent, String child)`

用一个 `/` 连接父路径和子路径。不访问磁盘，也不解析 `.` 和 `..`。

- null 或只含空白的一侧按空串处理，空白规则与 `getExtension` 相同。
- 去掉父路径末尾和子路径开头的 `/`、`\` 后再连接。
- 两侧都空时返回空串。只有一侧有内容时返回那一侧。
- 只由分隔符组成的路径去掉分隔符后为空，因此 `join("/", "bar")` 得到 `bar`，不保留根斜杠。

```java
FileUtil.join("foo/", "/bar"); // "foo/bar"
FileUtil.join(null, "bar");    // "bar"
FileUtil.join("/", "bar");     // "bar"
```

### TimeUtil 新增

已有的 `minutesBetween` 没有变化。

#### `long secondsBetween(long startMillis, long endMillis)`

计算相差的整秒数。

- 一秒固定为 1000 毫秒，整数除法向 0 截断，不使用设备时区。
- 结束早于开始时为负数。差值放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.secondsBetween(0L, 1000L); // 1
TimeUtil.secondsBetween(0L, 999L);  // 0
```

### MathematicsUtil 新增

已有的 int 版 `isInRange` 没有变化。

#### `boolean isInRange(long value, long min, long max)`

判断 long 是否落在闭区间内。

- `min > max` 时抛出 `IllegalArgumentException`，不互换边界。
- `value < min` 或 `value > max` 返回 false，否则返回 true。

```java
MathematicsUtil.isInRange(5L, 0L, 10L); // true
MathematicsUtil.isInRange(11L, 0L, 10L); // false
```

### ObjectUtil 新增

#### `int hashCode(Object value)`

返回对象的哈希码。

- `value`：允许为 null。null 时返回 0，否则返回 `value.hashCode()`。
- 数组不计算元素内容。

```java
ObjectUtil.hashCode(null); // 0
ObjectUtil.hashCode("a");  // 与 "a".hashCode() 相同
```

## 1.0.5 新增

下面的类和方法从 `1.0.5` 起可以通过 JitPack 使用。`1.0.4` 没有它们。`1.0.4` 已有方法的签名和返回值没有改。

### 新类 HexUtil

包名：`com.henry.common.utils.hex`

字节数组和十六进制文本的互相转换。类不能实例化，也不使用 Android API。这不是 `DecimalUtil.parseHex` 那种 int 进制转换，也不改 `Sha256Util` 或 `MD5Util`。

#### `String encode(byte[] data)`

把字节数组编成小写十六进制。每个字节两个字符，不带 `0x` 前缀。

- `data`：允许为 null。null 或空数组返回 `""`。
- `-1` 这个字节写成 `ff`，不是带符号的十进制。

```java
HexUtil.encode(null);                         // ""
HexUtil.encode(new byte[] {0x0f, (byte) 0xff}); // "0fff"
```

#### `byte[] decode(String hex)`

把十六进制文本解析成字节数组。

- `hex`：允许为 null。null、空串或只含空白时返回长度为 0 的数组。空白规则与 `StringUtil.isBlank` 相同。
- 字母不区分大小写。不接受 `0x` 或 `0X` 前缀，也不去掉非空白文本里的空格或换行。
- 长度为奇数、含非法字符，或非空白文本中夹着空白时抛出 `IllegalArgumentException`，不返回截断结果。

```java
HexUtil.decode(null);   // 空数组
HexUtil.decode("AB");   // new byte[] {(byte) 0xab}
HexUtil.decode("0x10"); // 抛出 IllegalArgumentException
```

### TimeUtil 新增

已发布的 `addMinutes` 没有变化。

#### `long addSeconds(long millis, int seconds)`

在毫秒时间戳上增加或减少整秒。

- `millis`：起始毫秒。`seconds`：增加的秒数，可以是负数或 0。
- 一秒固定为 1000 毫秒，不使用设备时区，也不处理夏令时。
- `seconds` 先提升为 long 再乘以一秒的毫秒数，这个乘法不会溢出。
- 相加结果放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.addSeconds(0L, 1);             // 1000
TimeUtil.addSeconds(1000L, -1);         // 0
TimeUtil.addSeconds(Long.MAX_VALUE, 1); // 抛出 ArithmeticException
```

### CollectionUtil 新增

#### `boolean contains(Collection<?> data, Object value)`

判断集合是否包含指定元素。

- `data`：允许为 null。null 时返回 false，不抛异常。
- `value`：允许为 null。集合里有 null 元素时，查找 null 返回 true。
- 其余情况调用 `data.contains(value)`，不吞掉集合自己抛出的异常。

```java
CollectionUtil.contains(null, "a");                         // false
CollectionUtil.contains(Arrays.asList("a", null), null);    // true
```

### FileUtil 新增

已发布的 `getExtension` 和 `getNameWithoutExtension` 没有变化。

#### `String getName(String pathOrName)`

取最后一个 `/` 或 `\` 之后的文件名，保留扩展名。

- `pathOrName`：允许为 null。null、空串或只含空白时返回 `""`。空白规则与 `getExtension` 相同，其余文本不 trim。
- 路径以分隔符结尾时返回 `""`。没有分隔符时返回原文本。
- `.gitignore` 和 `file.` 都原样保留，不去掉扩展名。

```java
FileUtil.getName("/path/to/archive.tar.gz"); // "archive.tar.gz"
FileUtil.getName("foo/bar/");                // ""
FileUtil.getName(null);                      // ""
```

### 新类 ArrayUtil

包名：`com.henry.common.utils.array`

数组查找。类不能实例化，也不使用 Android API。对象数组是否为空仍用 `CollectionUtil.isEmpty(Object[])`，本类不提供这个方法，也不改 `CollectionUtil`。

#### `boolean isEmpty(int[] data)`

判断 int 数组是否没有元素。

- `data`：允许为 null。null 或长度为 0 时返回 true。

```java
ArrayUtil.isEmpty(null);        // true
ArrayUtil.isEmpty(new int[]{0}); // false
```

#### `int indexOf(Object[] data, Object value)`

查找对象数组中第一个匹配元素的下标。

- `data`：允许为 null。null 或没有匹配时返回 -1。
- `value`：允许为 null。元素和 value 都是 null 时算匹配。
- 使用 `Object.equals`。元素本身是数组时只按引用相等，不比较数组内容。

```java
ArrayUtil.indexOf(new Object[]{null, "b"}, "b"); // 1
ArrayUtil.indexOf(null, "a");                    // -1
```

#### `boolean contains(Object[] data, Object value)`

判断对象数组是否包含指定元素。规则与上面的 `indexOf` 相同，`indexOf >= 0` 时返回 true。

```java
ArrayUtil.contains(new Object[]{null, "b"}, null); // true
```

#### `int indexOf(int[] data, int value)`

查找 int 数组中第一个等于 value 的下标。`data` 为 null 或没有匹配时返回 -1。

```java
ArrayUtil.indexOf(new int[]{1, 3}, 3); // 1
ArrayUtil.indexOf((int[]) null, 1);    // -1
```

#### `boolean contains(int[] data, int value)`

判断 int 数组是否包含指定值。`data` 为 null 时返回 false。

```java
ArrayUtil.contains(new int[]{0, -1}, -1); // true
```

### ConvertUtil 新增

已发布的 `parseInt`、`parseLong` 和 `parseBoolean` 没有变化。

#### `double parseDouble(String text, double defaultValue)`

把十进制文本解析成有限的 double。

- `text`：允许为 null。null、空串、只含空白、非法格式，或结果为 NaN、无穷大时返回 `defaultValue`，不抛异常。
- 空白规则和去掉首尾空白的方式与 `parseInt` 相同。中间空白不接受。
- 允许 ASCII 正负号、小数点和标准十进制指数，例如 `1.5e2`。
- 不接受千分位、全角数字、逗号小数，也不接受 `0x` 十六进制浮点。
- 文本本身是 NaN 或 Infinity，以及大数溢出成无穷大，都返回默认值。下溢成 0 的有限结果返回 0。

```java
ConvertUtil.parseDouble("1.5e2", -1); // 150
ConvertUtil.parseDouble("NaN", 9);    // 9
ConvertUtil.parseDouble(null, 9);     // 9
```

### IoUtil 新增

已发布的 `closeQuietly`、`readBytes` 和 `readUtf8` 没有变化。

#### `int copy(InputStream input, OutputStream output, int maxBytes)`

在字节上限内把输入流全部写入输出流，返回实际拷贝的字节数。

- `input`、`output`：都不能为 null。任一为 null，或 `maxBytes` 小于 0 时抛出 `IllegalArgumentException`。
- 先完整读入。实际字节数超过 `maxBytes` 时抛出 `IllegalArgumentException`，不会把截断内容写入 `output`。
- 返回值是 `int`，范围是 0 到 `maxBytes`。
- 不关闭两个流。读写失败时抛出 `IOException`。

```java
int copied = IoUtil.copy(input, output, 1024);
```

### FileUtil 新增

同属 `1.0.5` 的 `getName` 没有变化。

#### `String getParent(String pathOrName)`

取父路径。不访问磁盘，也不解析 `.` 和 `..`。

- `pathOrName`：允许为 null。null、空串或只含空白时返回 `""`。空白规则与 `getExtension` 相同，其余文本不 trim。
- 按最后一个 `/` 或 `\` 分割。没有分隔符时返回 `""`。
- 路径以分隔符结尾时，先去掉这一层目录，再取上一层：`foo/bar/` 得到 `foo`。
- 只有根分隔符 `/` 或 `\` 时返回 `""`。`/path/to/file.txt` 得到 `/path/to`。

```java
FileUtil.getParent("/path/to/file.txt"); // "/path/to"
FileUtil.getParent("foo/bar/");          // "foo"
FileUtil.getParent("file.txt");          // ""
```

## 1.0.4 新增

下面的类和方法从 `1.0.4` 起可以通过 JitPack 使用。`1.0.3` 没有它们。`1.0.3` 已有方法的签名和返回值没有改。

### 新类 IoUtil

包名：`com.henry.common.utils.io`

关闭流，以及在字节上限内读取输入流。类不能实例化，也不使用 Android API。

#### `void closeQuietly(Closeable closeable)`

关闭对象，并吞掉 `IOException`。

- `closeable`：允许为 null。null 时直接返回。
- 只捕获 `IOException`。其他运行时异常仍向外抛出。
- 不判断对象是否已经关闭。

```java
IoUtil.closeQuietly(null);
IoUtil.closeQuietly(inputStream);
```

#### `byte[] readBytes(InputStream input, int maxBytes)`

读取输入流的全部字节，但不超过 `maxBytes`。

- `input`：不能为 null。null 时抛出 `IllegalArgumentException`。
- `maxBytes`：小于 0 时抛出 `IllegalArgumentException`。
- 实际字节数大于 `maxBytes` 时抛出 `IllegalArgumentException`，不返回截断内容。
- 流里没有字节时返回长度为 0 的数组。`maxBytes` 为 0 且流为空时同样返回空数组。
- 不关闭 `input`。读取失败时抛出 `IOException`。

```java
byte[] data = IoUtil.readBytes(input, 1024);
```

#### `String readUtf8(InputStream input, int maxBytes)`

按 UTF-8 读取文本。字节上限和拒绝规则与 `readBytes` 相同。

- 非法 UTF-8 字节替换为 `U+FFFD`，不因此抛异常。
- 不关闭 `input`。

```java
String text = IoUtil.readUtf8(input, 1024);
```

### TimeUtil 新增

已发布的 `addDays` 没有变化。

#### `long addHours(long millis, int hours)`

在毫秒时间戳上增加或减少整小时。

- `millis`：起始毫秒。`hours`：增加的小时数，可以是负数或 0。
- 一小时固定为 3600000 毫秒，不使用设备时区，也不处理夏令时。
- `hours` 先提升为 long 再乘以一小时的毫秒数，这个乘法不会溢出。
- 相加结果放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.addHours(0L, 1);              // 3600000
TimeUtil.addHours(3600000L, -1);       // 0
TimeUtil.addHours(Long.MAX_VALUE, 1);  // 抛出 ArithmeticException
```

### ConvertUtil 新增

已发布的 `parseInt` 和 `parseLong` 没有变化。

#### `boolean parseBoolean(String text, boolean defaultValue)`

把文本解析成布尔值。

- `text`：允许为 null。null、空串、只含空白，或不是 true / false 时返回 `defaultValue`，不抛异常。
- 去掉首尾空白后，只接受 ASCII 大小写不敏感的 `true` 和 `false`。
- 不接受 `1`、`0`、`yes`、`no` 或全角字母。中间有空白时返回默认值。
- 文本无效时，无法从返回值区分“解析成功”和“使用了默认值”。

```java
ConvertUtil.parseBoolean(" TRUE ", false); // true
ConvertUtil.parseBoolean("no", true);      // true，因为 "no" 不是 false
ConvertUtil.parseBoolean(null, false);     // false
```

### FileUtil 新增

已发布的 `isEmpty` 没有变化。

#### `boolean isDirectory(File file)`

判断路径是不是已存在的目录。

- `file`：允许为 null。null、不存在，或存在但不是目录时返回 false。
- 普通文件返回 false。
- 空目录返回 true。这和 `isEmpty` 不同：空目录在 `isEmpty` 中返回 false。

```java
FileUtil.isDirectory(null);          // false
FileUtil.isDirectory(new File(".")); // 当前目录存在时为 true
```

### 新类 ObjectUtil

包名：`com.henry.common.utils.object`

对象的 null 安全判断。类不能实例化，也不使用 Android API。字符串内容比较仍用 `StringUtil.equals`。这个类从 `1.0.4` 开始提供。

#### `<T> T defaultIfNull(T value, T defaultValue)`

value 为 null 时返回默认值。

- `value`、`defaultValue` 都允许为 null。
- value 不是 null 时返回 value，即使它是空串。
- 默认值本身是 null 时，value 为 null 也会返回 null，无法区分“原值就是 null”和“使用了默认值”。

```java
ObjectUtil.defaultIfNull(null, "b"); // "b"
ObjectUtil.defaultIfNull("a", "b");  // "a"
ObjectUtil.defaultIfNull(null, null); // null
```

#### `boolean equals(Object left, Object right)`

按 `Object.equals` 做 null 安全比较。

- 两者都为 null 时返回 true；只有一方为 null 时返回 false。
- 不比较数组内容。两个不同的数组对象即使元素相同也返回 false。
- 字符串内容相同但大小写不同返回 false。这和 `StringUtil.equals` 对字符串的结果一致，但本方法接受任意对象。

```java
ObjectUtil.equals(null, null);              // true
ObjectUtil.equals("a", new String("a"));    // true
ObjectUtil.equals(new String[]{"a"}, new String[]{"a"}); // false
```

#### `<T> T firstNonNull(T... values)`

返回第一个不是 null 的参数。

- `values` 数组本身允许为 null，此时返回 null。
- 没有参数，或全部元素都是 null 时返回 null。
- 空串不是 null，会作为结果返回。不调用元素的 equals。

```java
ObjectUtil.firstNonNull(null, "b", "c"); // "b"
ObjectUtil.firstNonNull();               // null
ObjectUtil.firstNonNull("", "b");        // ""
```

### TimeUtil 新增

同属 `1.0.4` 的 `addHours` 没有变化。

#### `long addMinutes(long millis, int minutes)`

在毫秒时间戳上增加或减少整分钟。

- `millis`：起始毫秒。`minutes`：增加的分钟数，可以是负数或 0。
- 一分钟固定为 60000 毫秒，不使用设备时区，也不处理夏令时。
- `minutes` 先提升为 long 再乘以一分钟的毫秒数，这个乘法不会溢出。
- 相加结果放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.addMinutes(0L, 1);             // 60000
TimeUtil.addMinutes(60000L, -1);        // 0
TimeUtil.addMinutes(Long.MAX_VALUE, 1); // 抛出 ArithmeticException
```

### FileUtil 新增

同属 `1.0.4` 的 `isDirectory` 没有变化。

#### `boolean isFile(File file)`

判断路径是不是已存在的普通文件。

- `file`：允许为 null。null、不存在，或存在但不是普通文件时返回 false。
- 目录返回 false。
- 不存在的路径在这里返回 false，在 `isEmpty` 中返回 true。

```java
FileUtil.isFile(null); // false
```

#### `boolean exists(File file)`

判断路径是否存在。

- `file`：允许为 null。null 或不存在时返回 false。
- 普通文件和目录存在时都返回 true。
- 不读取内容，也不区分文件和目录。

```java
FileUtil.exists(null); // false
```

## 1.0.3 新增

下面的类和方法从 `1.0.3` 起可以通过 JitPack 使用。`1.0.2` 没有它们。`1.0.2` 已有方法的签名和返回值没有改。

### 新类 CollectionUtil

包名：`com.henry.common.utils.collection`

给集合、Map 和数组提供 null 安全的空判断与计数。类不能实例化。

#### `boolean isEmpty(Collection<?> data)`

判断集合是否没有元素。

- `data`：允许为 null。
- null 或 `isEmpty()` 为 true 时返回 true。
- 集合里有元素时返回 false；元素本身是 null 仍然算有元素。

```java
CollectionUtil.isEmpty((Collection<?>) null);          // true
CollectionUtil.isEmpty(Collections.emptyList());       // true
CollectionUtil.isEmpty(Collections.singletonList("a")); // false
```

#### `boolean isEmpty(Map<?, ?> data)`

判断 Map 是否没有元素。

- `data`：允许为 null。
- null 或没有条目时返回 true。
- 值为 null 的条目仍然算有元素。

```java
CollectionUtil.isEmpty((Map<?, ?>) null);    // true
CollectionUtil.isEmpty(Collections.emptyMap()); // true
```

#### `boolean isEmpty(Object[] data)`

判断数组是否没有元素。

- `data`：允许为 null。
- null 或长度为 0 时返回 true。
- 长度大于 0 时返回 false，即使元素是 null。

```java
CollectionUtil.isEmpty((Object[]) null);     // true
CollectionUtil.isEmpty(new Object[0]);       // true
CollectionUtil.isEmpty(new Object[]{null});  // false
```

#### `int size(Collection<?> data)`

返回集合元素个数。

- `data`：允许为 null。null 时返回 0。
- 其他情况返回 `data.size()`。不吞掉集合自己抛出的异常。

```java
CollectionUtil.size((Collection<?>) null);           // 0
CollectionUtil.size(Arrays.asList("a", null));       // 2
```

#### `int size(Map<?, ?> data)`

返回 Map 条目个数。

- `data`：允许为 null。null 时返回 0。
- 其他情况返回 `data.size()`。不吞掉 Map 自己抛出的异常。

```java
CollectionUtil.size((Map<?, ?>) null); // 0
```

#### `boolean isNotEmpty(Collection<?> data)`

集合是否至少有一个元素。规则与 `isEmpty(Collection)` 相反。

- `data`：允许为 null。null 或没有元素时返回 false。
- 元素本身是 null 时仍然返回 true。

```java
CollectionUtil.isNotEmpty((Collection<?>) null);            // false
CollectionUtil.isNotEmpty(Collections.singletonList(null)); // true
```

#### `boolean isNotEmpty(Map<?, ?> data)`

Map 是否至少有一个元素。规则与 `isEmpty(Map)` 相反。

- `data`：允许为 null。null 或没有条目时返回 false。
- 值为 null 的条目仍然算有元素。

```java
CollectionUtil.isNotEmpty(Collections.emptyMap()); // false
```

#### `boolean isNotEmpty(Object[] data)`

数组是否至少有一个元素。规则与 `isEmpty(Object[])` 相反。

- `data`：允许为 null。null 或长度为 0 时返回 false。
- 长度大于 0 时返回 true，即使元素是 null。

```java
CollectionUtil.isNotEmpty(new Object[]{null}); // true
```

#### `<T> T getOrNull(List<T> list, int index)`

按下标读取列表元素。

- `list`：允许为 null。null 时返回 null。
- `index`：小于 0，或大于等于列表长度时返回 null。
- 下标合法但元素本身是 null 时也返回 null。返回值无法区分“越界”和“元素是 null”。

```java
CollectionUtil.getOrNull(Arrays.asList("a", "b"), 1); // "b"
CollectionUtil.getOrNull(Arrays.asList("a"), -1);     // null
CollectionUtil.getOrNull(null, 0);                    // null
```

#### `<T> T firstOrNull(List<T> list)`

返回列表的第一个元素。

- `list`：允许为 null。null 或空列表返回 null。
- 第一个元素本身是 null 时也返回 null，无法和空列表区分。

```java
CollectionUtil.firstOrNull(Arrays.asList("a", "b")); // "a"
CollectionUtil.firstOrNull(Collections.emptyList()); // null
```

#### `<T> T lastOrNull(List<T> list)`

返回列表的最后一个元素。

- `list`：允许为 null。null 或空列表返回 null。
- 最后一个元素本身是 null 时也返回 null，无法和空列表区分。

```java
CollectionUtil.lastOrNull(Arrays.asList("a", "b")); // "b"
CollectionUtil.lastOrNull(null);                    // null
```

#### `<V> V getOrDefault(Map<?, V> map, Object key, V defaultValue)`

读取 Map 的值。键不存在或 Map 为 null 时返回默认值。

- `map`：允许为 null。null 时返回 `defaultValue`，不抛异常。
- `key`：允许为 null。是否存在用 `containsKey` 判断。
- 键存在且值是 null 时返回 null，不返回 `defaultValue`。
- `defaultValue` 可以是 null。这时键不存在也会返回 null，无法和“键存在但值为 null”区分。

```java
Map<String, String> data = new HashMap<String, String>();
data.put("present", null);
CollectionUtil.getOrDefault(data, "missing", "fallback"); // "fallback"
CollectionUtil.getOrDefault(data, "present", "fallback"); // null
CollectionUtil.getOrDefault(null, "k", "fallback");       // "fallback"
```

### StringUtil 新增

#### `boolean isBlank(String string)`

判断字符串是否为 null、空串，或只含空白。

- `string`：允许为 null。
- 空白使用 `Character.isWhitespace`。空格、制表符、换行算空白。不间断空格 `\u00A0` 不算空白。
- null、`""`、只含空白时返回 true。含任一非空白字符时返回 false。
- 与已发布的 `isEmpty` 不同：`isEmpty(" ")` 为 false，`isBlank(" ")` 为 true。

```java
StringUtil.isBlank(null);       // true
StringUtil.isBlank(" \t");      // true
StringUtil.isBlank(" a ");      // false
StringUtil.isEmpty(" ");        // false，这是 1.0.2 已有行为
```

#### `boolean equals(String left, String right)`

按内容比较两个字符串。

- `left`、`right`：都允许为 null。
- 两者都为 null 时返回 true；只有一方为 null 时返回 false。
- 区分大小写，不去掉首尾空白。

```java
StringUtil.equals(null, null); // true
StringUtil.equals(null, "a");  // false
StringUtil.equals("a", "A");   // false
StringUtil.equals("a", "a");   // true
```

#### `String repeat(String text, int count)`

把 `text` 重复 `count` 次。

- `text`：允许为 null。null 或空串时返回 `""`。
- `count`：小于 1 时返回 `""`。等于 1 时返回原文本。
- 结果字符数大于 `Integer.MAX_VALUE` 时抛出 `IllegalArgumentException`，不返回截断结果。

```java
StringUtil.repeat(null, 3);  // ""
StringUtil.repeat("ab", 0);  // ""
StringUtil.repeat("ab", 3);  // "ababab"
```

#### `String join(CharSequence delimiter, String... parts)`

用分隔符连接多段文本。

- `delimiter`：允许为 null，此时按空串处理。
- `parts`：为 null 或没有元素时返回 `""`。
- 某个元素为 null 时按空串参加拼接，保留这个位置，不会变成文本 `"null"`。
- 分隔符只出现在元素之间。

```java
StringUtil.join(",", "a", "b", "c");             // "a,b,c"
StringUtil.join(null, "a", "b");                 // "ab"
StringUtil.join(",", "a", null, "b");            // "a,,b"
StringUtil.join(",", (String[]) null);           // ""
```

### MathematicsUtil 新增

已发布的 `power` 没有变化。

#### `int clamp(int value, int min, int max)`

把整数限制在闭区间内。

- `value`：原值。
- `min`：下界，包含。`max`：上界，包含。
- `min > max` 时抛出 `IllegalArgumentException`，不会对调两个边界。
- `value < min` 返回 `min`，`value > max` 返回 `max`，否则返回 `value`。

```java
MathematicsUtil.clamp(12, 0, 10); // 10
MathematicsUtil.clamp(-1, 0, 10); // 0
MathematicsUtil.clamp(5, 0, 10);  // 5
```

#### `long clamp(long value, long min, long max)`

把 long 限制在闭区间内。已有的 int 重载不变。

- `value`、`min`、`max` 都是 long。`min > max` 时抛出 `IllegalArgumentException`，不会对调边界。
- 只做比较，`Long.MIN_VALUE` 和 `Long.MAX_VALUE` 可以作为原值或边界。
- 小于下界返回 `min`，大于上界返回 `max`，否则返回原值。

```java
MathematicsUtil.clamp(12L, 0L, 10L); // 10
MathematicsUtil.clamp(-1L, 0L, 10L); // 0
MathematicsUtil.clamp(5L, 0L, 10L);  // 5
```

#### `int gcd(int a, int b)`

计算最大公约数。

- 负数按绝对值计算，结果始终大于等于 0。
- `gcd(0, 0)` 返回 0。`gcd(0, n)` 返回 `n` 的绝对值。
- 任一参数为 `Integer.MIN_VALUE` 时抛出 `IllegalArgumentException`。

```java
MathematicsUtil.gcd(12, 8);   // 4
MathematicsUtil.gcd(-12, 8);  // 4
MathematicsUtil.gcd(0, 0);    // 0
```

#### `int lcm(int a, int b)`

计算最小公倍数。

- 负数按绝对值计算，结果始终大于等于 0。
- 任一参数为 0 时返回 0，包括 `lcm(0, 0)`。
- 任一参数为 `Integer.MIN_VALUE`，或结果大于 `Integer.MAX_VALUE` 时，抛出 `IllegalArgumentException`。参数含 `Integer.MIN_VALUE` 时即使另一方是 0 也抛异常，不返回 0。

```java
MathematicsUtil.lcm(4, 6);  // 12
MathematicsUtil.lcm(0, 5);  // 0
MathematicsUtil.lcm(-4, 6); // 12
```

### TimeUtil 新增

#### `long daysBetween(long startMillis, long endMillis)`

计算两个毫秒时间戳相差的整天数。

- `startMillis`：开始时间。`endMillis`：结束时间。单位都是毫秒。
- 用 `86400000` 毫秒作为一天，做整数除法，向 0 截断。不足一天的部分舍去。
- 不按设备时区换算日历日期。同一天内的两个本地时刻不会因为时区被改成 1 天。
- `endMillis` 小于 `startMillis` 时结果为负数；不足一整天的负数差值结果为 0。
- 两个时间戳相减溢出 long 时抛出 `ArithmeticException`。

```java
TimeUtil.daysBetween(0L, 86400000L);  // 1
TimeUtil.daysBetween(0L, 86399999L);  // 0
TimeUtil.daysBetween(0L, -1L);        // 0
TimeUtil.daysBetween(86400000L, 0L);  // -1
```

#### `long addDays(long millis, int days)`

在毫秒时间戳上增加或减少整天。

- `millis`：起始毫秒。`days`：增加的天数，可以是负数或 0。
- 一天固定为 86400000 毫秒，不使用设备时区，也不处理夏令时。
- `days` 先提升为 long 再乘以一天的毫秒数，这个乘法不会溢出。
- 相加结果放不进 long 时抛出 `ArithmeticException`。

```java
TimeUtil.addDays(0L, 1);             // 86400000
TimeUtil.addDays(86400000L, -1);     // 0
TimeUtil.addDays(Long.MAX_VALUE, 1); // 抛出 ArithmeticException
```

#### `boolean isSameDay(long millisA, long millisB)`

判断两个毫秒时间戳是否属于同一个 UTC 日。

- 日界是 `floor(millis / 86400000)`，不是设备本地日历。
- 不是 Java 整数除法的向 0 截断。纪元前不足一天的时间不会和 1970-01-01 算成同一天。
- 不读取设备时区。

```java
TimeUtil.isSameDay(0L, 86399999L); // true
TimeUtil.isSameDay(0L, 86400000L); // false
TimeUtil.isSameDay(-1L, 0L);       // false
```

#### `long startOfUtcDay(long millis)`

返回该毫秒时间戳所在 UTC 日的起始毫秒。

- 日界与 `isSameDay` 相同，使用 `floor(millis / 86400000)`，不是设备时区。
- 结果是 86400000 的整数倍，并且和原时间戳属于同一个 UTC 日。
- `-1` 属于前一天，起始毫秒是 `-86400000`，不是 `0`。
- `Long.MIN_VALUE` 所在 UTC 日的起点小于 long 最小值，抛出 `ArithmeticException`。`Long.MAX_VALUE` 可以正常返回。

```java
TimeUtil.startOfUtcDay(0L);          // 0
TimeUtil.startOfUtcDay(86399999L);   // 0
TimeUtil.startOfUtcDay(86400000L);   // 86400000
TimeUtil.startOfUtcDay(-1L);         // -86400000
```

#### `long endOfUtcDay(long millis)`

返回该毫秒时间戳所在 UTC 日的最后一毫秒。

- 日界与 `startOfUtcDay` 相同，结果是该日起点加 86399999 毫秒。
- 不使用设备时区。`-1` 的终点是 `-1`，不是 `86399999`。
- `Long.MIN_VALUE` 的日起点无法表示，`Long.MAX_VALUE` 所在日的终点大于 long 最大值，这两种情况都抛出 `ArithmeticException`。

```java
TimeUtil.endOfUtcDay(0L);         // 86399999
TimeUtil.endOfUtcDay(86400000L);  // 172799999
TimeUtil.endOfUtcDay(-1L);        // -1
```

### WebUtil 新增

#### `boolean isHttpUrl(String url)`

判断文本是不是 http 或 https 地址。只检查方案，不打开页面，也不代替 `intentBrowserWeb`。

- `url`：允许为 null。null、空串返回 false。
- 方案名只对 ASCII 字母 `A-Z` 忽略大小写。必须以 `http://` 或 `https://` 开头。
- `://` 后面至少要有一个非空白字符。`http://`、`https://` 以及方案后只有空白时返回 false。
- 不 trim。开头有空白返回 false。
- `javascript:`、`file:`、`intent:`、`ftp:` 以及其他少斜杠写法返回 false。
- 不检查主机是否真实存在。

```java
WebUtil.isHttpUrl("https://example.com/a"); // true
WebUtil.isHttpUrl("HTTP://example.com");    // true
WebUtil.isHttpUrl(" http://example.com");   // false
WebUtil.isHttpUrl("javascript:alert(1)");   // false
WebUtil.isHttpUrl(null);                    // false
```

### DecimalUtil 新增

已发布的 `toBinaryString`、`binary2Decimal`、`scale2Decimal`、`checkNumber` 没有变化。

#### `String toHexString(int number)`

把 int 的 32 个比特写成 8 位小写十六进制，高位用 0 补齐。

- `number`：任意 int，按无符号比特解释，不输出正负号。
- 结果长度始终是 8。`-1` 得到 `ffffffff`，`Integer.MIN_VALUE` 得到 `80000000`。

```java
DecimalUtil.toHexString(0);                 // "00000000"
DecimalUtil.toHexString(0xABC);             // "00000abc"
DecimalUtil.toHexString(-1);                // "ffffffff"
DecimalUtil.toHexString(Integer.MIN_VALUE); // "80000000"
```

#### `int parseHex(String hex)`

把十六进制文本按无符号 32 位比特解析成 int。`toHexString` 的反向解析，不改变 `checkNumber`。

- `hex`：允许为 null。null、空串或只含空白时抛出 `IllegalArgumentException`。
- 可以带 `0x` 或 `0X` 前缀。前缀后必须是 1 到 8 位十六进制数字，字母不区分大小写。
- 超过 8 位就抛异常，多出来的前导 0 也不接受。不 trim 非空白文本，夹着空格或正负号也会抛异常。
- `ffffffff` 得到 -1，`80000000` 得到 `Integer.MIN_VALUE`。

```java
DecimalUtil.parseHex("0xABC");     // 2748
DecimalUtil.parseHex("ffffffff");  // -1
DecimalUtil.parseHex(DecimalUtil.toHexString(Integer.MIN_VALUE)); // Integer.MIN_VALUE
```

### 新类 ConvertUtil

包名：`com.henry.common.utils.convert`

把十进制文本安全地解析成整数。失败时返回调用方给出的默认值，不抛出解析异常。类不能实例化。不代替会抛异常的 `DecimalUtil.checkNumber`，也不改 `DecimalUtil`。这个类从 `1.0.3` 开始提供。

#### `int parseInt(String text, int defaultValue)`

把十进制文本解析成 int。

- `text`：允许为 null。null、空串、只含空白、非法格式或超出 int 范围时返回 `defaultValue`。
- 空白规则与 `StringUtil.isBlank` 相同。非空白文本会去掉首尾空白，中间空格不接受。
- 允许 ASCII 的 `+` 和 `-`。不接受小数点、千分位、`0x` 前缀或全角数字。
- 默认值可以是任意 int。文本无效时如果默认值碰巧等于某个合法数字，调用方无法从返回值看出用的是默认值。

```java
ConvertUtil.parseInt("  +12 ", -1); // 12
ConvertUtil.parseInt(null, 9);      // 9
ConvertUtil.parseInt("2147483648", 9); // 9
```

#### `long parseLong(String text, long defaultValue)`

把十进制文本解析成 long。空白、正负号和非法格式与 `parseInt` 相同。

- 超出 long 范围时返回 `defaultValue`，不抛异常。
- `9223372036854775807` 得到 `Long.MAX_VALUE`，`-9223372036854775808` 得到 `Long.MIN_VALUE`。
- 再多一位就返回默认值。

```java
ConvertUtil.parseLong("-9223372036854775808", 0L); // Long.MIN_VALUE
ConvertUtil.parseLong("12a", 3L);                  // 3
```

### 新类 Sha256Util

包名：`com.henry.common.utils.encryption`

SHA-256 摘要。这是单向散列，不是可逆加密。类不能实例化。不修改 `MD5Util`。这个类从 `1.0.3` 开始提供。

#### `String digest(String text)`

计算文本的 SHA-256，返回 64 位小写十六进制。

- `text`：允许为 null。null 返回 `""`，不计算摘要。
- 空串会计算空字节的真实摘要，所以和 null 不同。
- 固定按 UTF-8 编码，不使用平台默认字符集。
- 运行环境缺少 SHA-256 时抛出 `IllegalStateException`。API 23 和 Java 8 都提供该算法。

```java
Sha256Util.digest(null); // ""
Sha256Util.digest("");   // "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"
Sha256Util.digest("abc"); // "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"
```

#### `String digest(byte[] data)`

计算字节数组的 SHA-256，返回 64 位小写十六进制。

- `data`：允许为 null。null 返回 `""`。
- 空数组计算真实摘要，不返回空串。
- 缺少 SHA-256 时抛出 `IllegalStateException`。

```java
Sha256Util.digest((byte[]) null); // ""
Sha256Util.digest(new byte[0]);   // 与 Sha256Util.digest("") 相同
```

### 新类 FileUtil

包名：`com.henry.common.utils.file`

本地路径和 `java.io.File` 的辅助方法。类不能实例化，也不使用 Android API。不递归遍历目录。

#### `String getExtension(String pathOrName)`

取扩展名，不包含小数点。

- `pathOrName`：允许为 null。null、空串或只含空白时返回 `""`。空白规则与 `StringUtil.isBlank` 相同。其余文本不 trim。
- 只看最后一个 `/` 或 `\` 之后的文件名。目录名里的小数点不算扩展名。
- 没有小数点、小数点在末尾，或小数点是文件名第一个字符时返回 `""`。`.gitignore` 没有扩展名，`archive.tar.gz` 的扩展名是 `gz`。
- 不改变大小写。路径以分隔符结尾时返回 `""`。

```java
FileUtil.getExtension("archive.tar.gz"); // "gz"
FileUtil.getExtension("dir.old/file");   // ""
FileUtil.getExtension(".gitignore");     // ""
FileUtil.getExtension(null);             // ""
```

#### `String getNameWithoutExtension(String pathOrName)`

取最后一个路径分隔符之后的文件名，并去掉扩展名。

- 判定扩展名的规则与 `getExtension` 相同。
- null、空串或只含空白时返回 `""`。
- 没有扩展名时返回文件名本身，所以 `file.`、`.gitignore` 和 `..` 都原样保留。
- 路径以分隔符结尾时返回 `""`。

```java
FileUtil.getNameWithoutExtension("/path/to/archive.tar.gz"); // "archive.tar"
FileUtil.getNameWithoutExtension(".gitignore");              // ".gitignore"
FileUtil.getNameWithoutExtension("file.");                   // "file."
```

#### `boolean isEmpty(File file)`

判断是不是空的普通文件。

- `file`：允许为 null。null、路径不存在，或普通文件长度为 0 时返回 true。
- 目录返回 false，即使目录里没有子项。已存在但既不是文件也不是目录的路径也返回 false。

```java
FileUtil.isEmpty(null);                         // true
FileUtil.isEmpty(new File("missing.txt"));      // 文件不存在时为 true
FileUtil.isEmpty(new File("."));                // 目录为 false
```

#### `long size(File file)`

返回普通文件的字节长度。

- `file`：允许为 null。null、不存在的路径、目录，以及其他非普通文件都返回 0。
- 不递归统计目录中的文件。

```java
FileUtil.size(null); // 0
```

#### `boolean deleteQuietly(File file)`

删除一个文件或空目录。

- `file`：允许为 null。null 或不存在时返回 false。
- 只调用 `File.delete()`，不递归删除。非空目录删除失败并返回 false，目录和里面的文件都还在。
- `SecurityException` 时返回 false，不向外抛出。

```java
FileUtil.deleteQuietly(null); // false
```

## 已发布 1.0.2 的工具类

这些方法在 `1.0.2` 中已经存在。签名与 `1.0.2` tag 一致。

### StringUtil

包名：`com.henry.common.utils.string`

- `boolean isEmpty(String string)`：字符串为 null 或长度为 0 时返回 true。只含空格时返回 false。
- `String outPrintEmptyString(String string)`：null 或空串返回 `""`，否则原样返回。

### Base64Util

包名：`com.henry.common.utils.encryption`

- `String encode(String data)`
- `String decode(String data)`
- `char[] encode(byte[] data)`
- `byte[] decode(char[] data)`
- `void encode(File file)`
- `void decode(File file)`

### MD5Util

包名：`com.henry.common.utils.encryption`

- `String addMD5(String original)`：计算一次 MD5，返回 32 位小写十六进制；原文为空时返回空串。
- `String addMD5Twice(String original)`：连续计算 2 次。
- `String addMD5Ten(String original)`：连续计算 10 次。
- `String addMD5Times(String original, int times)`：按给定次数连续计算。

### SystemUtil

包名：`com.henry.common.utils.system`

- `int getPackageVersion(Context context)`：当前应用的 `versionCode`。
- `String getPackageName(Context context)`：当前应用的 `versionName`，不是应用包名。
- `String getSystemVersion()`：系统版本号。
- `String getSystemModel()`：手机型号。
- `String getDeviceBrand()`：手机厂商。
- `void callPhone(Context context, String phoneNum)`：打开拨号界面，不直接拨出。
- `void settingsWidgetWidth(Context context, View view, int number, int count)`：按屏幕宽度比例设置宽度，父布局为 `RelativeLayout`。
- `void settingsWidgetWidth2(Context context, View view, int number, int count)`：同上，父布局为 `LinearLayout`。
- `void settingsWidgetHeight(Context context, View view, int number, int count)`：按屏幕高度比例设置高度，父布局为 `RelativeLayout`。
- `void settingsWidgetHeight2(Context context, View view, int number, int count)`：同上，父布局为 `LinearLayout`。
- `String extractYearMonthDayOfIdCard(String id)`：从身份证号截取日期文本。
- `int dip2px(Context context, float dpValue)`：dp 转 px。
- `int getRandomInt(int min, int max)`：按给定上下界取一个 int。
- `boolean isTablet(Context context)`：用屏幕尺寸档位判断是否像平板。

### TimeUtil

包名：`com.henry.common.utils.time`

- `String getFormatTime(String format, Date time)`
- `String getFormatTime(String format, String time)`：`time` 按毫秒数字的文本解析。
- `String getFormatTime(String format, long time)`
- `boolean isContainsTime(String startTime, String endTime)`：当前毫秒时间是否落在两个毫秒文本之间。
- `boolean isAfterEndTime(String endTime)`：当前时间是否不早于结束毫秒。
- `Date stringSwitchDate(String format, String dateText)`：按格式把文本转成 `Date`。

### WebUtil

包名：`com.henry.common.utils.web`

- `void intentBrowserWeb(Context context, String url)`：用外部浏览器打开地址。
- `List<String> getImageSrc(String htmlCode)`：从 HTML 中提取限定后缀的图片地址；没有图片时返回空列表。
- `String removeHtmlTag(String htmlStr)`：去掉脚本、样式和 HTML 标签后返回文本。

### DecimalUtil

包名：`com.henry.common.utils.calculate`

- `String toBinaryString(int number)`：输出 32 位二进制文本，高位用 0 补齐。
- `int binary2Decimal(String number)`：二进制文本转十进制。
- `int scale2Decimal(String number, int scale)`：2 到 32 进制文本转十进制。
- `void checkNumber(String number)`：检查文本是否只含十进制数字，否则抛出 `IllegalArgumentException`。

### MathematicsUtil

包名：`com.henry.common.utils.calculate`

- `int power(int number, int times)`：计算整数次幂。`times` 小于 1 时返回 0。
