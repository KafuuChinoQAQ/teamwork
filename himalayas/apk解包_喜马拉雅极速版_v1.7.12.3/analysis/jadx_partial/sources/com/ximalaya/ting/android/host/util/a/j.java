package com.ximalaya.ting.android.host.util.a;

import com.ximalaya.ting.android.framework.g.x;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/* JADX INFO: loaded from: classes.dex */
public class j extends x {
    private static final int[] cnn = {1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5590};
    private static final char[] cno = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'W', 'X', 'Y', 'Z'};

    public static String jv(int i) {
        return aw(i);
    }

    public static String aw(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        long j2 = j / 10000;
        if (j2 < 10000) {
            return d(j / 1000, "万");
        }
        return d(j2 / 1000, "亿");
    }

    private static String d(long j, String str) {
        if (j % 10 == 0) {
            return String.valueOf(j / 10) + str;
        }
        String strValueOf = String.valueOf(j);
        int length = strValueOf.length();
        StringBuilder sb = new StringBuilder();
        int i = length - 1;
        sb.append(strValueOf.substring(0, i));
        sb.append(".");
        sb.append(strValueOf.substring(i, length));
        sb.append(str);
        return sb.toString();
    }

    public static String m(double d) {
        return a(d, 2);
    }

    public static String a(double d, int i) {
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        decimalFormat.setMaximumFractionDigits(i);
        return decimalFormat.format(d);
    }

    public static String b(double d, int i) {
        return String.format("%." + i + "f", Double.valueOf(d));
    }

    public static byte[] jJ(String str) {
        byte[] bArr = new byte[str.length() / 2];
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((((byte) (Character.digit(str.charAt(i), 16) & 255)) << 4) | ((byte) (Character.digit(str.charAt(i + 1), 16) & 255)));
            i += 2;
        }
        return bArr;
    }

    public static boolean H(CharSequence charSequence) {
        int length;
        if (charSequence == null || (length = charSequence.length()) == 0 || charSequence.equals("null")) {
            return true;
        }
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean jK(String str) {
        return str == null || str.length() == 0 || str.equals("null");
    }

    public static boolean equals(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
