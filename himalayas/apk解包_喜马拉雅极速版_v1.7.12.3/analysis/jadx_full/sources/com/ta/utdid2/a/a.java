package com.ta.utdid2.a;

import android.content.Context;
import android.util.Log;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.ta.utdid2.b.a.f;
import com.ta.utdid2.b.a.i;
import com.ta.utdid2.b.a.j;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String TAG = "com.ta.utdid2.a.a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3335a;
    private Context mContext;

    public static synchronized a a(Context context) {
        if (f3335a == null) {
            f3335a = new a(context);
        }
        return f3335a;
    }

    private a(Context context) {
        this.mContext = context;
    }

    public void a(String str, String str2, String str3, com.ut.device.a aVar) {
        if (aVar == null) {
            Log.e(TAG, "callback is null!");
            return;
        }
        if (this.mContext == null || i.m8a(str) || i.m8a(str2)) {
            String str4 = TAG;
            StringBuilder sb = new StringBuilder("mContext:");
            sb.append(this.mContext);
            sb.append("; callback:");
            sb.append(aVar);
            sb.append("; has appName:");
            sb.append(!i.m8a(str));
            sb.append("; has token:");
            sb.append(!i.m8a(str2));
            Log.e(str4, sb.toString());
            aVar.a(1002, "");
            return;
        }
        String strM5a = c.m5a(this.mContext, str, str2);
        if (!i.m8a(strM5a) && j.a(c.a(this.mContext, str, str2), 1)) {
            aVar.a(CommonCode.StatusCode.API_CLIENT_EXPIRED, strM5a);
        } else if (f.m7a(this.mContext)) {
            b.a(this.mContext).a(str, str2, str3, strM5a, aVar);
        } else {
            aVar.a(1003, strM5a);
        }
    }

    public String a(String str, String str2, String str3) {
        if (this.mContext == null || i.m8a(str) || i.m8a(str2)) {
            String str4 = TAG;
            StringBuilder sb = new StringBuilder("mContext:");
            sb.append(this.mContext);
            sb.append("; has appName:");
            sb.append(!i.m8a(str));
            sb.append("; has token:");
            sb.append(!i.m8a(str2));
            Log.e(str4, sb.toString());
            return "";
        }
        String strM5a = c.m5a(this.mContext, str, str2);
        return ((i.m8a(strM5a) || !j.a(c.a(this.mContext, str, str2), 1)) && f.m7a(this.mContext)) ? b(str, str2, str3) : strM5a;
    }

    private synchronized String b(String str, String str2, String str3) {
        if (this.mContext == null) {
            Log.e(TAG, "no context!");
            return "";
        }
        String strA = f.m7a(this.mContext) ? b.a(this.mContext).a(str, str2, str3, c.m5a(this.mContext, str, str2)) : "";
        c.a(this.mContext, str, strA, str2);
        return strA;
    }
}
