package com.google.gson.b.a.a;

import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final TimeZone aTL = TimeZone.getTimeZone("UTC");

    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int iK;
        int iF;
        int iF2;
        int i;
        int i2;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i3 = index + 4;
            int iF3 = f(str, index, i3);
            if (a(str, i3, '-')) {
                i3++;
            }
            int i4 = i3 + 2;
            int iF4 = f(str, i3, i4);
            if (a(str, i4, '-')) {
                i4++;
            }
            int i5 = i4 + 2;
            int iF5 = f(str, i4, i5);
            boolean zA = a(str, i5, 'T');
            if (!zA && str.length() <= i5) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iF3, iF4 - 1, iF5);
                parsePosition.setIndex(i5);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i6 = i5 + 1;
                int i7 = i6 + 2;
                iF = f(str, i6, i7);
                if (a(str, i7, ':')) {
                    i7++;
                }
                iK = i7 + 2;
                iF2 = f(str, i7, iK);
                if (a(str, iK, ':')) {
                    iK++;
                }
                if (str.length() <= iK || (cCharAt = str.charAt(iK)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i = 0;
                    i2 = 0;
                } else {
                    int i8 = iK + 2;
                    int iF6 = f(str, iK, i8);
                    i2 = 59;
                    if (iF6 <= 59 || iF6 >= 63) {
                        i2 = iF6;
                    }
                    if (a(str, i8, '.')) {
                        int i9 = i8 + 1;
                        iK = k(str, i9 + 1);
                        int iMin = Math.min(iK, i9 + 3);
                        int iF7 = f(str, i9, iMin);
                        switch (iMin - i9) {
                            case 1:
                                iF7 *= 100;
                                break;
                            case 2:
                                iF7 *= 10;
                                break;
                        }
                        i = iF7;
                    } else {
                        iK = i8;
                        i = 0;
                    }
                }
            } else {
                iK = i5;
                iF = 0;
                iF2 = 0;
                i = 0;
                i2 = 0;
            }
            if (str.length() <= iK) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(iK);
            if (cCharAt2 == 'Z') {
                timeZone = aTL;
                length = iK + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(iK);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = iK + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = aTL;
                } else {
                    String str3 = "GMT" + strSubstring;
                    TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                    String id = timeZone2.getID();
                    if (!id.equals(str3) && !id.replace(Constants.COLON_SEPARATOR, "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iF3);
            gregorianCalendar2.set(2, iF4 - 1);
            gregorianCalendar2.set(5, iF5);
            gregorianCalendar2.set(11, iF);
            gregorianCalendar2.set(12, iF2);
            gregorianCalendar2.set(13, i2);
            gregorianCalendar2.set(14, i);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            String message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }

    private static boolean a(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static int f(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i3 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = -iDigit;
        } else {
            i3 = i;
            i4 = 0;
        }
        while (i3 < i2) {
            int i5 = i3 + 1;
            int iDigit2 = Character.digit(str.charAt(i3), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = (i4 * 10) - iDigit2;
            i3 = i5;
        }
        return -i4;
    }

    private static int k(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }
}
