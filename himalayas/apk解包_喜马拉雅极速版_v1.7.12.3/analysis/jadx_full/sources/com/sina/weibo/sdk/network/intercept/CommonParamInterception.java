package com.sina.weibo.sdk.network.intercept;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.sina.weibo.sdk.b.a;
import com.sina.weibo.sdk.b.e;
import com.sina.weibo.sdk.net.HttpManager;
import com.sina.weibo.sdk.network.IRequestIntercept;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.exception.InterceptException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CommonParamInterception implements IRequestIntercept {
    public static String aidInfo;
    private static String appKey;

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean needIntercept(IRequestParam iRequestParam, Bundle bundle) {
        return true;
    }

    public static void setAppKey(String str) {
        appKey = str;
    }

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean doIntercept(IRequestParam iRequestParam, Bundle bundle) throws InterceptException {
        Bundle postBundle;
        if (TextUtils.isEmpty(aidInfo)) {
            aidInfo = loadAidFromCache(iRequestParam.getContext());
        }
        if (TextUtils.isEmpty(aidInfo)) {
            try {
                aidInfo = a.aU(iRequestParam.getContext()).AK();
            } catch (Exception unused) {
            }
        }
        if (TextUtils.isEmpty(aidInfo)) {
            throw new InterceptException("aid get error");
        }
        if (!TextUtils.isEmpty(aidInfo)) {
            bundle.putString("aid", aidInfo);
        }
        String url = iRequestParam.getUrl();
        if (!TextUtils.isEmpty(url)) {
            url.startsWith("https://api.weibo.cn/2/sdk/login");
        }
        if (iRequestParam.getMethod() == IRequestParam.RequestType.GET) {
            postBundle = iRequestParam.getGetBundle();
        } else {
            postBundle = iRequestParam.getPostBundle();
        }
        String str = "";
        Object obj = postBundle.get("access_token");
        Object obj2 = postBundle.get("refresh_token");
        Object obj3 = postBundle.get("phone");
        if (obj != null && (obj instanceof String)) {
            str = (String) obj;
        } else if (obj2 != null && (obj2 instanceof String)) {
            str = (String) obj2;
        } else if (obj3 != null && (obj3 instanceof String)) {
            str = (String) obj3;
        }
        String timestamp = getTimestamp();
        bundle.putString("oauth_timestamp", timestamp);
        bundle.putString("oauth_sign", HttpManager.getOauthSign(iRequestParam.getContext(), aidInfo, str, appKey, timestamp));
        e.e("weiboSdk param", aidInfo + "  " + timestamp + "  " + appKey + "   " + str);
        if (iRequestParam.getMethod() == IRequestParam.RequestType.GET) {
            iRequestParam.getGetBundle().remove(CommandMessage.APP_KEY);
            return false;
        }
        iRequestParam.getPostBundle().remove(CommandMessage.APP_KEY);
        return false;
    }

    private static String getTimestamp() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public String loadAidFromCache(Context context) {
        a.C0122a c0122aLoadAidInfoFromCache = loadAidInfoFromCache(context);
        return (c0122aLoadAidInfoFromCache == null || c0122aLoadAidInfoFromCache.getAid() == null) ? "" : c0122aLoadAidInfoFromCache.getAid();
    }

    protected synchronized a.C0122a loadAidInfoFromCache(Context context) {
        FileInputStream fileInputStream;
        try {
            try {
                fileInputStream = new FileInputStream(getAidInfoFile(1, context));
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    a.C0122a c0122aCH = a.C0122a.cH(new String(bArr));
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                    return c0122aCH;
                } catch (Exception unused2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Exception unused5) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    private File getAidInfoFile(int i, Context context) {
        return new File(context.getFilesDir(), "weibo_sdk_aid" + i);
    }
}
