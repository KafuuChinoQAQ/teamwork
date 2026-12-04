package com.ximalaya.ting.android.host.util.a;

import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public static String n(double d) {
        StringBuilder sb;
        String str;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        StringBuilder sb2;
        String str2;
        Object objValueOf4;
        Object objValueOf5;
        Object objValueOf6;
        if (d < 3600.0d) {
            if (d < 60.0d) {
                if (d < 10.0d) {
                    sb = new StringBuilder();
                    str = "00:0";
                } else {
                    sb = new StringBuilder();
                    str = "00:";
                }
                sb.append(str);
                sb.append((int) d);
                return sb.toString();
            }
            int i = (int) (d / 60.0d);
            int i2 = (int) (d % 60.0d);
            StringBuilder sb3 = new StringBuilder();
            if (i < 10) {
                objValueOf = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i;
            } else {
                objValueOf = Integer.valueOf(i);
            }
            sb3.append(objValueOf);
            sb3.append(Constants.COLON_SEPARATOR);
            if (i2 < 10) {
                objValueOf2 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i2;
            } else {
                objValueOf2 = Integer.valueOf(i2);
            }
            sb3.append(objValueOf2);
            return sb3.toString();
        }
        int i3 = (int) (d / 3600.0d);
        int i4 = (int) (d % 3600.0d);
        if (i4 >= 60) {
            int i5 = i4 / 60;
            int i6 = i4 % 60;
            StringBuilder sb4 = new StringBuilder();
            if (i3 < 10) {
                objValueOf4 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i3;
            } else {
                objValueOf4 = Integer.valueOf(i3);
            }
            sb4.append(objValueOf4);
            sb4.append(Constants.COLON_SEPARATOR);
            if (i5 < 10) {
                objValueOf5 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i5;
            } else {
                objValueOf5 = Integer.valueOf(i5);
            }
            sb4.append(objValueOf5);
            sb4.append(Constants.COLON_SEPARATOR);
            if (i6 < 10) {
                objValueOf6 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i6;
            } else {
                objValueOf6 = Integer.valueOf(i6);
            }
            sb4.append(objValueOf6);
            return sb4.toString();
        }
        StringBuilder sb5 = new StringBuilder();
        if (i3 < 10) {
            objValueOf3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + i3;
        } else {
            objValueOf3 = Integer.valueOf(i3);
        }
        sb5.append(objValueOf3);
        sb5.append(Constants.COLON_SEPARATOR);
        if (i4 < 10) {
            sb2 = new StringBuilder();
            str2 = "00:0";
        } else {
            sb2 = new StringBuilder();
            str2 = "00:";
        }
        sb2.append(str2);
        sb2.append(i4);
        sb5.append(sb2.toString());
        return sb5.toString();
    }

    public static String aS(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0 || jCurrentTimeMillis < j) {
            return aA(j);
        }
        long j2 = (jCurrentTimeMillis - j) / 1000;
        if (j2 < 60) {
            return "刚刚";
        }
        long j3 = j2 / 2592000;
        long j4 = j2 / 86400;
        long j5 = j2 / 3600;
        long j6 = j2 / 60;
        if (j3 >= 1) {
            return new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(new Date(j));
        }
        if (j4 >= 1) {
            return j4 + "天前";
        }
        if (j5 >= 1) {
            return j5 + "小时前";
        }
        if (j6 < 1) {
            return "刚刚";
        }
        return j6 + "分钟前";
    }

    public static String aA(long j) {
        return j <= 0 ? "" : new SimpleDateFormat("yy-MM", Locale.getDefault()).format(new Date(j));
    }

    public static boolean isToday(long j) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        return j > 0 && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static boolean aT(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j));
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static long f(Album album) {
        if (album.getLastUptrack() != null && album.getLastUptrack().getUpdatedAt() > 0) {
            return album.getLastUptrack().getUpdatedAt();
        }
        return album.getUpdatedAt();
    }
}
