package com.alipay.sdk.g;

import android.content.Context;
import com.alipay.sdk.b.c;
import com.alipay.sdk.i.d;
import com.ta.utdid2.device.UTDevice;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static b aBS;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1164b;

    private b() {
    }

    public static b uh() {
        if (aBS == null) {
            aBS = new b();
        }
        return aBS;
    }

    public Context b() {
        return this.f1164b;
    }

    public void a(Context context, c cVar) {
        this.f1164b = context.getApplicationContext();
    }

    public c ui() {
        return c.ue();
    }

    public static boolean d() {
        for (String str : new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    public String e() {
        try {
            return UTDevice.getUtdid(this.f1164b);
        } catch (Throwable th) {
            d.a(th);
            com.alipay.sdk.app.a.a.a("third", "GetUtdidEx", th);
            return "";
        }
    }
}
