package com.ximalaya.ting.android.tool.risk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private d cYj;
    private Context mContext;
    public static Handler mHandler = new Handler(Looper.getMainLooper());
    protected static com.ximalaya.ting.android.tool.risk.a cYi = new com.ximalaya.ting.android.tool.risk.a(mHandler);

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static g cYq = new g();
    }

    private g() {
    }

    public static g arO() {
        return a.cYq;
    }

    public void a(Context context, d dVar) {
        this.mContext = context;
        this.cYj = dVar;
    }

    public void a(FragmentActivity fragmentActivity, final long j, final b bVar) {
        long jIk;
        String str;
        d dVar = this.cYj;
        if (dVar == null) {
            Log.e("RiskVerifyManager", "RiskVerifyManager you should init first");
            cYi.a(1, "RiskVerifyManager you should init first", bVar);
            return;
        }
        if (dVar.cYc == null) {
            Log.e("RiskVerifyManager", "RiskVerifyManager deviceClientProxy is null");
            cYi.a(1, "RiskVerifyManager deviceClientProxy is null", bVar);
            return;
        }
        if (this.cYj.cYc != null) {
            str = this.cYj.cYc.getDeviceId() + System.currentTimeMillis();
            jIk = this.cYj.cYc.Ik();
        } else {
            jIk = -1;
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        }
        String strA = a(j, str, jIk);
        x xVarLF = LF();
        aa.a aVarOx = new aa.a().ox(strA);
        if (this.cYj.cYa != null) {
            this.cYj.cYa.a(aVarOx);
        }
        final WeakReference weakReference = new WeakReference(fragmentActivity);
        final String str2 = str;
        final long j2 = jIk;
        xVarLF.g(aVarOx.aDB()).a(new okhttp3.f() { // from class: com.ximalaya.ting.android.tool.risk.g.1
            @Override // okhttp3.f
            public void a(okhttp3.e eVar, IOException iOException) {
                g.cYi.a(1, "网络请求出错了", bVar);
            }

            @Override // okhttp3.f
            public void a(okhttp3.e eVar, ac acVar) throws IOException {
                String str3;
                if (acVar.isSuccessful()) {
                    try {
                        JSONObject jSONObject = new JSONObject(acVar.aDE().string());
                        if (Boolean.parseBoolean(jSONObject.optString("needCaptcha"))) {
                            String strOptString = jSONObject.optString("h5CaptchaUrl");
                            if (TextUtils.isEmpty(strOptString)) {
                                str3 = g.this.cYj.cXZ ? "https://static2.test.ximalaya.com/sr012018/captcha-html/1.0.0/dist/index.html" : "http://static2.test.ximalaya.com/yx/captcha-html/1.0.0/dist/index.html";
                            } else {
                                str3 = strOptString;
                            }
                            g.this.a((WeakReference<FragmentActivity>) weakReference, g.this.a(str3, j, str2, j2), bVar);
                        } else {
                            g.cYi.a(bVar, jSONObject.optString("token"));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        g.cYi.a(1, "请求结果解析出错了", bVar);
                    }
                } else {
                    g.cYi.a(1, "网络请求出错了", bVar);
                }
                acVar.aDE().close();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WeakReference<FragmentActivity> weakReference, String str, final b bVar) {
        FragmentActivity fragmentActivity = weakReference != null ? weakReference.get() : null;
        if (fragmentActivity == null) {
            cYi.a(1, "fragmentActivity为空", bVar);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            RiskVerifyDialogFragment riskVerifyDialogFragmentMA = RiskVerifyDialogFragment.mA(str);
            riskVerifyDialogFragmentMA.a(new RiskVerifyDialogFragment.a() { // from class: com.ximalaya.ting.android.tool.risk.g.2
                @Override // com.ximalaya.ting.android.tool.risk.RiskVerifyDialogFragment.a
                public void onSuccess(String str2) {
                    g.cYi.a(bVar, str2);
                }

                @Override // com.ximalaya.ting.android.tool.risk.RiskVerifyDialogFragment.a
                public void onFail(int i, String str2) {
                    g.cYi.a(i, str2, bVar);
                }
            });
            riskVerifyDialogFragmentMA.b(fragmentActivity.getSupportFragmentManager(), "RiskVerifyDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, long j, String str2, long j2) {
        StringBuilder sb = new StringBuilder();
        if (str.endsWith("/")) {
            str = str.substring(0, str.lastIndexOf("/"));
        }
        sb.append(str);
        sb.append("?");
        sb.append("bpid");
        sb.append("=");
        sb.append(j);
        sb.append("&");
        sb.append("sessionid");
        sb.append("=");
        sb.append(str2);
        if (j2 != -1) {
            sb.append("&");
            sb.append(Oauth2AccessToken.KEY_UID);
            sb.append("=");
            sb.append(j2);
        }
        return sb.toString();
    }

    private String a(long j, String str, long j2) {
        StringBuilder sb = new StringBuilder();
        String strSubstring = this.cYj.cYb;
        if (this.cYj.cYb != null && this.cYj.cYb.endsWith("/")) {
            strSubstring = this.cYj.cYb.substring(0, this.cYj.cYb.lastIndexOf("/"));
        }
        sb.append(strSubstring);
        sb.append("?");
        sb.append("bpId");
        sb.append("=");
        sb.append(j);
        sb.append("&");
        sb.append("sessionId");
        sb.append("=");
        sb.append(str);
        sb.append("&");
        if (j2 != -1) {
            sb.append(Oauth2AccessToken.KEY_UID);
            sb.append("=");
            sb.append(j2);
            sb.append("&");
        }
        sb.append("requestType=xmClient");
        return sb.toString();
    }

    private x LF() {
        x xVarLF = this.cYj.cYa != null ? this.cYj.cYa.LF() : null;
        return xVarLF == null ? new x.a().aDl() : xVarLF;
    }

    public d arP() {
        return this.cYj;
    }
}
