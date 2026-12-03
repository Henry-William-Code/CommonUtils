package com.henry.common.utils.geo;

/**
 * 纬度和经度的范围判断，以及平均球面上的大圆距离。
 * 半径固定为 6371000 米，不是 WGS84 椭球。不使用 Android {@code Location}，不使用 {@code java.time}。
 * 不加新依赖。类不能实例化。
 */
public class GeoUtil {

    /**
     * 平均地球半径，单位米。
     */
    private static final double MEAN_EARTH_RADIUS_METERS = 6371000.0;

    private GeoUtil() {
    }

    /**
     * 判断纬度和经度是否同时落在闭区间内。
     * 纬度必须在 -90 到 90，经度必须在 -180 到 180，端点都合法。
     * {@link Double#NaN}、正无穷和负无穷都不合法。{@code -0.0} 与 {@code 0.0} 都合法。
     * 不抛异常。
     *
     * @param latitude  纬度，单位度
     * @param longitude 经度，单位度
     * @return 两个坐标都在范围内时返回 true
     */
    public static boolean isValid(double latitude, double longitude) {
        return latitude >= -90.0 && latitude <= 90.0
                && longitude >= -180.0 && longitude <= 180.0;
    }

    /**
     * 返回两点的大圆距离，单位米。
     * 使用 haversine 公式和固定半径 6371000 米。结果是平均球面上的最短弧长，不是路面距离，也不考虑海拔。
     * 合法输入的结果在 0 到 π×6371000（约 20015086.796 米）之间，不会变成 {@link Double#NaN} 或无穷。
     * 同一坐标返回精确的 {@code 0.0}。纬度恰好同为 90，或恰好同为 -90 时，忽略经度并返回精确的 {@code 0.0}，因为极点只有一个位置。
     * 经度差先折进 [-180, 180]；因此经度 180 与 -180 在相同纬度上的距离也是精确的 {@code 0.0}。
     * 其他结果是 double，可能有舍入误差。
     * 任一坐标不能通过 {@link #isValid(double, double)} 时抛出 {@link IllegalArgumentException}。
     * 不改变 {@link #isValid(double, double)}：非法坐标调用 {@code isValid} 仍然返回 false，不抛异常。
     *
     * @param latitude1  第一点纬度，单位度
     * @param longitude1 第一点经度，单位度
     * @param latitude2  第二点纬度，单位度
     * @param longitude2 第二点经度，单位度
     * @return 大圆距离，单位米
     */
    public static double distanceMeters(double latitude1, double longitude1,
                                        double latitude2, double longitude2) {
        if (!isValid(latitude1, longitude1) || !isValid(latitude2, longitude2)) {
            throw new IllegalArgumentException("latitude or longitude is invalid");
        }
        if (latitude1 == latitude2 && longitude1 == longitude2) {
            return 0.0;
        }
        if (latitude1 == latitude2 && (latitude1 == 90.0 || latitude1 == -90.0)) {
            return 0.0;
        }
        double lat1 = Math.toRadians(latitude1);
        double lat2 = Math.toRadians(latitude2);
        double deltaLat = lat2 - lat1;
        double deltaLon = Math.toRadians(wrapDegrees(longitude2 - longitude1));
        double sinLat = Math.sin(deltaLat / 2.0);
        double sinLon = Math.sin(deltaLon / 2.0);
        double haversine = sinLat * sinLat + Math.cos(lat1) * Math.cos(lat2) * sinLon * sinLon;
        if (haversine < 0.0) {
            haversine = 0.0;
        } else if (haversine > 1.0) {
            haversine = 1.0;
        }
        double angle = 2.0 * Math.atan2(Math.sqrt(haversine), Math.sqrt(1.0 - haversine));
        return MEAN_EARTH_RADIUS_METERS * angle;
    }

    /**
     * 把角度差折进 [-180, 180]。360 的整数倍折成 0。
     */
    private static double wrapDegrees(double degrees) {
        double wrapped = degrees % 360.0;
        if (wrapped > 180.0) {
            wrapped -= 360.0;
        } else if (wrapped < -180.0) {
            wrapped += 360.0;
        }
        return wrapped;
    }
}
