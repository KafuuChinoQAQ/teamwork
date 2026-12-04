package com.sina.weibo.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.b.e;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final String TAG = "com.sina.weibo.sdk.b";
    private static b aXQ;
    private WbAppInfo aXR;
    private Context mContext;

    private b(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static synchronized b aR(Context context) {
        if (aXQ == null) {
            aXQ = new b(context);
        }
        return aXQ;
    }

    public synchronized WbAppInfo AH() {
        this.aXR = aS(this.mContext);
        return this.aXR;
    }

    public static WbAppInfo aS(Context context) throws Throwable {
        WbAppInfo wbAppInfoAT = aT(context);
        if (wbAppInfoAT != null) {
            return wbAppInfoAT;
        }
        return null;
    }

    private static WbAppInfo aT(Context context) throws Throwable {
        Intent intent = new Intent("com.sina.weibo.action.sdkidentity");
        intent.addCategory("android.intent.category.DEFAULT");
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        WbAppInfo wbAppInfo = null;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            if (resolveInfo.serviceInfo != null && resolveInfo.serviceInfo.applicationInfo != null && !TextUtils.isEmpty(resolveInfo.serviceInfo.packageName)) {
                String str = resolveInfo.serviceInfo.packageName;
                WbAppInfo wbAppInfoH = H(context, str);
                if (wbAppInfoH != null) {
                    wbAppInfo = wbAppInfoH;
                }
                if ("com.sina.weibo".equals(str) || "com.sina.weibog3".equals(str)) {
                    break;
                }
            }
        }
        return wbAppInfo;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static WbAppInfo H(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Context contextCreatePackageContext = context.createPackageContext(str, 2);
            byte[] bArr = new byte[Message.MESSAGE_BASE];
            inputStreamOpen = contextCreatePackageContext.getAssets().open("weibo_for_sdk.json");
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int i = inputStreamOpen.read(bArr, 0, Message.MESSAGE_BASE);
                        if (i == -1) {
                            break;
                        }
                        sb.append(new String(bArr, 0, i));
                        th = th;
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        a.G(context, str);
                    }
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    int iOptInt = jSONObject.optInt("support_api", -1);
                    WbAppInfo wbAppInfo = new WbAppInfo();
                    wbAppInfo.setPackageName(str);
                    wbAppInfo.setSupportVersion(iOptInt);
                    wbAppInfo.setAuthActivityName(jSONObject.optString("authActivityName", "com.sina.weibo.SSOActivity"));
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return wbAppInfo;
                } catch (Exception e) {
                    e = e;
                    e.e(TAG, e.getMessage());
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpen = null;
        }
    }
}
