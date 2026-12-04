package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.a.a;
import com.alipay.apmobilesecuritysdk.e.d;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.ximalaya.ting.android.host.xdcs.a.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class APSecuritySdk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static APSecuritySdk f1102a;
    private static Object c = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1103b;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        this.f1103b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f1102a == null) {
            synchronized (c) {
                if (f1102a == null) {
                    f1102a = new APSecuritySdk(context);
                }
            }
        }
        return f1102a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String strA = a.a(this.f1103b, "");
        if (com.alipay.b.a.a.a.a.a(strA)) {
            initToken(0, new HashMap(), null);
        }
        return strA;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAYSDK";
    }

    public String getSdkVersion() {
        return "3.3.0.1905151001";
    }

    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = a.a(this.f1103b, "");
            tokenResult.clientKey = h.f(this.f1103b);
            tokenResult.apdid = a.a(this.f1103b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f1103b);
            if (com.alipay.b.a.a.a.a.a(tokenResult.apdid) || com.alipay.b.a.a.a.a.a(tokenResult.apdidToken) || com.alipay.b.a.a.a.a.a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        com.alipay.apmobilesecuritysdk.b.a.a().a(i);
        String strB = h.b(this.f1103b);
        String strC = com.alipay.apmobilesecuritysdk.b.a.a().c();
        if (com.alipay.b.a.a.a.a.b(strB) && !com.alipay.b.a.a.a.a.a(strB, strC)) {
            com.alipay.apmobilesecuritysdk.e.a.a(this.f1103b);
            d.a(this.f1103b);
            g.a(this.f1103b);
            i.h();
        }
        if (!com.alipay.b.a.a.a.a.a(strB, strC)) {
            h.c(this.f1103b, strC);
        }
        String strB2 = com.alipay.b.a.a.a.a.b(map, "utdid", "");
        String strB3 = com.alipay.b.a.a.a.a.b(map, "tid", "");
        String strB4 = com.alipay.b.a.a.a.a.b(map, b.USER_ID, "");
        if (com.alipay.b.a.a.a.a.a(strB2)) {
            strB2 = UtdidWrapper.getUtdid(this.f1103b);
        }
        final HashMap map2 = new HashMap();
        map2.put("utdid", strB2);
        map2.put("tid", strB3);
        map2.put(b.USER_ID, strB4);
        map2.put("appName", "");
        map2.put("appKeyClient", "");
        map2.put("appchannel", "");
        map2.put("rpcVersion", "8");
        com.alipay.apmobilesecuritysdk.f.b.a().a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new a(APSecuritySdk.this.f1103b).a(map2);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
