package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3977a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3978b = "umeng+";
    private static final String c = "ek__id";
    private static final String d = "ek_key";
    private static w e;

    private w() {
    }

    public static w a() {
        if (e == null) {
            synchronized (w.class) {
                if (e == null) {
                    e = new w();
                }
            }
        }
        return e;
    }

    public void a(Context context) {
        try {
            if (TextUtils.isEmpty(f3977a)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(context, c);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(context).getString(c, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = DeviceConfig.getDBencryptID(context);
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(context, c, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String strSubstring = multiProcessSP.substring(1, 9);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < strSubstring.length(); i++) {
                        char cCharAt = strSubstring.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                                sb.append(0);
                            } else {
                                sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                    f3977a = sb.toString();
                }
                if (TextUtils.isEmpty(f3977a)) {
                    return;
                }
                f3977a += new StringBuilder(f3977a).reverse().toString();
                String multiProcessSP2 = UMUtils.getMultiProcessSP(context, d);
                if (TextUtils.isEmpty(multiProcessSP2)) {
                    UMUtils.setMultiProcessSP(context, d, a(f3978b));
                } else {
                    f3978b.equals(b(multiProcessSP2));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        try {
            return TextUtils.isEmpty(f3977a) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f3977a.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public String b(String str) {
        try {
            return TextUtils.isEmpty(f3977a) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f3977a.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }
}
