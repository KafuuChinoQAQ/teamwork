package com.ximalaya.ting.android.host.fragment.web.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.MainApplication;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    protected final com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a bIS;
    protected Activity mActivity;
    protected final Context mContext;

    public void destroy() {
    }

    public c(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        this.mContext = context;
        this.bIS = interfaceC0208a;
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a2 = this.bIS;
        if (interfaceC0208a2 != null) {
            this.mActivity = interfaceC0208a2.getActivity();
        } else {
            this.mActivity = MainApplication.getTopActivity();
        }
    }

    protected void runOnUiThread(Runnable runnable) {
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a = this.bIS;
        if (interfaceC0208a == null || interfaceC0208a.getActivity() == null) {
            return;
        }
        this.bIS.getActivity().runOnUiThread(runnable);
    }

    public void gp(String str) {
        if (TextUtils.isEmpty(str) || this.mActivity == null) {
            return;
        }
        g.eQ(str);
    }

    public void gy(String str) {
        if (TextUtils.isEmpty(str) || this.mActivity == null) {
            return;
        }
        g.eQ(str);
    }

    public void X(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "doJsCallback IN");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a = this.bIS;
        if (interfaceC0208a != null) {
            interfaceC0208a.Os().X(str, str2);
        }
        com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", "doJsCallback OUT");
    }

    public void ac(final String str, final String str2) {
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a;
        if (TextUtils.isEmpty(str2) || (interfaceC0208a = this.bIS) == null || interfaceC0208a.getWebView() == null) {
            return;
        }
        this.bIS.getWebView().post(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                String str3 = "javascript:nativeCall." + str2 + "('" + str + "')";
                com.ximalaya.ting.android.xmutil.d.d("JSBaseModule", str3);
                if (c.this.bIS == null || c.this.bIS.getWebView() == null) {
                    return;
                }
                c.this.bIS.getWebView().loadUrl(str3);
            }
        });
    }

    public String h(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, str2);
            jSONObject.put(str3, str4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        try {
            return URLEncoder.encode(jSONObject.toString(), "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
