package com.sdk.base.framework.b.a;

import android.content.Context;
import com.sdk.base.framework.bean.KInfo;
import com.sdk.base.framework.d.f;
import com.sdk.base.module.manager.SDKManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2976a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f2977b = Boolean.valueOf(f.f3030b);

    private static String a(Context context, int i) {
        ArrayList<KInfo> arrayListB = com.sdk.base.framework.d.a.b(context);
        if (arrayListB == null) {
            return null;
        }
        for (KInfo kInfo : arrayListB) {
            if (kInfo.isIdfd()) {
                return "accessCode" + i + kInfo.getIs();
            }
        }
        return null;
    }

    public static <T> String a(T t, String str) {
        return t + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
    }

    public static String a(String str) {
        return str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0];
    }

    public static void a(Context context) {
        c.a(f2976a, "cache clear", f2977b);
        com.sdk.base.framework.g.b.a.d(context, "accessCode");
    }

    public static void a(Context context, int i, String str) {
        if ((i != 1 || SDKManager.useCache()) && c.b(str).booleanValue()) {
            String strA = a(context, i);
            if (c.b(strA).booleanValue()) {
                com.sdk.base.framework.g.b.a.b(context, strA, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0040 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0080 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008a A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0014, B:10:0x0022, B:12:0x0030, B:14:0x0040, B:16:0x0052, B:18:0x0062, B:19:0x0067, B:21:0x0080, B:22:0x0084, B:23:0x008a), top: B:27:0x0004 }] */
    public static String b(Context context, int i, String str) {
        String strA;
        String strB;
        String str2;
        String str3;
        String strB2;
        String strA2;
        JSONObject jSONObject;
        if (i == 1) {
            try {
                if (!SDKManager.useCache()) {
                    c.a(f2976a, "oauth disable cache", f2977b);
                    return null;
                }
                strA = a(context, i);
                if (c.b(strA).booleanValue()) {
                    strB = com.sdk.base.framework.g.b.a.b(context, strA);
                    if (c.b(strB).booleanValue()) {
                        if (com.sdk.base.framework.g.h.b.a(context, strA.substring(11)).equals(str)) {
                            strB2 = b(strB);
                            strA2 = com.sdk.base.framework.g.l.a.a(context, a(strB));
                            if (!com.sdk.base.framework.g.l.a.a(strA2)) {
                                c.a(f2976a, "can use cache", f2977b);
                                jSONObject = new JSONObject(strA2);
                                if (i == 1) {
                                    jSONObject.remove("fakeMobile");
                                }
                                return jSONObject.toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strB2;
                            }
                            str2 = f2976a;
                            str3 = "OutDate cache invalid";
                        } else {
                            str2 = f2976a;
                            str3 = "Capacity mismatch cache invalid";
                        }
                        c.a(str2, str3, f2977b);
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            strA = a(context, i);
            if (c.b(strA).booleanValue()) {
                strB = com.sdk.base.framework.g.b.a.b(context, strA);
                if (c.b(strB).booleanValue()) {
                    if (com.sdk.base.framework.g.h.b.a(context, strA.substring(11)).equals(str)) {
                        strB2 = b(strB);
                        strA2 = com.sdk.base.framework.g.l.a.a(context, a(strB));
                        if (!com.sdk.base.framework.g.l.a.a(strA2)) {
                            c.a(f2976a, "can use cache", f2977b);
                            jSONObject = new JSONObject(strA2);
                            if (i == 1) {
                                jSONObject.remove("fakeMobile");
                            }
                            return jSONObject.toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strB2;
                        }
                        str2 = f2976a;
                        str3 = "OutDate cache invalid";
                    } else {
                        str2 = f2976a;
                        str3 = "Capacity mismatch cache invalid";
                    }
                    c.a(str2, str3, f2977b);
                }
            }
        }
        return null;
    }

    public static String b(String str) {
        return str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1];
    }

    public static void b(Context context) {
        c.a(f2976a, "oauth cache clear", f2977b);
        com.sdk.base.framework.g.b.a.d(context, "accessCode1");
    }
}
