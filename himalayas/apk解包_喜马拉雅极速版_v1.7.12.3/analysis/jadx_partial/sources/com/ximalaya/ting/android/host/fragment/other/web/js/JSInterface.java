package com.ximalaya.ting.android.host.fragment.other.web.js;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.n;
import com.ximalaya.ting.android.host.fragment.web.a.d;
import com.ximalaya.ting.android.host.fragment.web.a.f;
import com.ximalaya.ting.android.host.manager.a.c;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JSInterface {
    private static final String TAG = "JSInterface";
    List<com.ximalaya.ting.android.host.model.v.a> bIR = new ArrayList();
    private com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a bIS;
    private SoftReference<com.ximalaya.ting.android.host.fragment.web.a.a> bIT;
    private SoftReference<f> bIU;
    private com.ximalaya.ting.android.host.fragment.web.a.b bIV;
    private SoftReference<d> bIW;
    private SoftReference<a> bIX;
    private Activity mActivity;
    private final Context mContext;

    @JavascriptInterface
    public void get3rdAuthInfo(String str, String str2) {
    }

    public JSInterface(com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        this.bIS = interfaceC0208a;
        this.mContext = this.bIS.getContext();
        this.mActivity = this.bIS.getActivity();
    }

    public com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a NW() {
        return this.bIS;
    }

    public void N(List<com.ximalaya.ting.android.host.model.v.a> list) {
        this.bIR = list;
    }

    public com.ximalaya.ting.android.host.fragment.web.a.a NX() {
        SoftReference<com.ximalaya.ting.android.host.fragment.web.a.a> softReference = this.bIT;
        if (softReference == null || softReference.get() == null) {
            this.bIT = new SoftReference<>(new com.ximalaya.ting.android.host.fragment.web.a.a(this.mContext, this.bIS));
        }
        return this.bIT.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f NY() {
        SoftReference<f> softReference = this.bIU;
        if (softReference == null || softReference.get() == null) {
            this.bIU = new SoftReference<>(new f(this.mContext, this.bIS));
        }
        return this.bIU.get();
    }

    private com.ximalaya.ting.android.host.fragment.web.a.b NZ() {
        if (this.bIV == null) {
            this.bIV = new com.ximalaya.ting.android.host.fragment.web.a.b(this.mContext, this.bIS);
        }
        return this.bIV;
    }

    private d Oa() {
        SoftReference<d> softReference = this.bIW;
        if (softReference == null || softReference.get() == null) {
            this.bIW = new SoftReference<>(new d(this.mContext, this.bIS));
        }
        return this.bIW.get();
    }

    public a Ob() {
        SoftReference<a> softReference = this.bIX;
        if (softReference == null || softReference.get() == null) {
            this.bIX = new SoftReference<>(new a(this.mContext, this.bIS));
        }
        return this.bIX.get();
    }

    @JavascriptInterface
    public String getPhoneInfo() {
        return !this.bIS.isAdded() ? "" : NX().getPhoneInfo();
    }

    @JavascriptInterface
    public String appReady() {
        return !this.bIS.isAdded() ? "" : NX().appReady();
    }

    @JavascriptInterface
    public void appShareSound(String str, String str2) {
        NY().appShareSound(str, str2);
    }

    @JavascriptInterface
    public void appShareActivity(String str) {
        NY().appShareActivity(str);
    }

    @JavascriptInterface
    public void appShareActivity(String str, String str2) {
        NY().appShareActivity(str, str2);
    }

    @JavascriptInterface
    public void appShareVote(String str, String str2) {
        NY().appShareVote(str, str2);
    }

    @JavascriptInterface
    public void audioPlay(String str) {
        NZ().audioPlay(str);
    }

    @JavascriptInterface
    public void audioPause() {
        NZ().audioPause();
    }

    @JavascriptInterface
    public void notificationToast(final String str) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSInterface.this.gp(URLDecoder.decode(str, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @JavascriptInterface
    public void getApkStatus(String str, String str2) {
        NX().b(str, str2, this.bIR);
    }

    @JavascriptInterface
    public void resumeDownload(String str, String str2) {
        Oa().c(str, str2, this.bIR);
    }

    @JavascriptInterface
    public void pauseDownLoad(String str, String str2) {
        Oa().d(str, str2, this.bIR);
    }

    @JavascriptInterface
    public void closeWebView() {
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.2
            @Override // java.lang.Runnable
            public void run() {
                if (JSInterface.this.bIS.getActivity() == null || JSInterface.this.bIS.getActivity().isFinishing()) {
                    return;
                }
                if (JSInterface.this.bIS.getActivity() instanceof MainActivity) {
                    JSInterface.this.bIS.dy(true);
                    JSInterface.this.bIS.finish();
                    return;
                }
                if (JSInterface.this.bIS.Ot()) {
                    Intent intent = new Intent();
                    intent.putExtra("login_from_oauth_sdk", true);
                    JSInterface.this.bIS.getActivity().setResult(-1, intent);
                }
                JSInterface.this.bIS.getActivity().finish();
            }
        });
    }

    @JavascriptInterface
    public void downloadApk(String str, String str2) {
        Oa().e(str, str2, this.bIR);
    }

    @JavascriptInterface
    public void installApk(String str, String str2) {
        Oa().installApk(str, str2);
    }

    @JavascriptInterface
    public void launchApk(String str, String str2) {
        NX().launchApk(str, str2);
    }

    @JavascriptInterface
    public void passCookie(String str) {
        if (this.bIS.isAdded() && !TextUtils.isEmpty(str)) {
            NX().passCookie(str);
        }
    }

    @JavascriptInterface
    public void multiShare(final String str, final String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "multiShare IN:" + str);
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.3
            @Override // java.lang.Runnable
            public void run() {
                JSInterface.this.NY().multiShare(str, str2);
            }
        });
    }

    @JavascriptInterface
    public void share(final String str, final String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "share IN:" + str);
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.4
            @Override // java.lang.Runnable
            public void run() {
                JSInterface.this.NY().multiShare(str, str2);
            }
        });
    }

    @JavascriptInterface
    public void shareForCoupon(final String str, final String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "multiShare IN:" + str);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.5
                @Override // java.lang.Runnable
                public void run() {
                    JSInterface.this.NY().shareForCoupon(str, str2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    /* JADX WARN: Code duplicated, block: B:77:0x019a  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @JavascriptInterface
    public void notifyApp(String str) throws Throwable {
        String strDecode;
        JSONObject jSONObject;
        long jOptLong;
        long j;
        n nVarOu;
        n nVarOu2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            strDecode = URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            strDecode = str;
        }
        String strOptString = null;
        long jOptLong2 = 0;
        try {
            jSONObject = new JSONObject(strDecode);
            try {
                strOptString = jSONObject.optString("type");
                jOptLong = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID);
                try {
                    long jOptLong3 = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
                    try {
                        jOptLong2 = jSONObject.optLong("activityId");
                        boolean zOptBoolean = jSONObject.optBoolean("isVip");
                        n nVarOu3 = this.bIS.Ou();
                        if (nVarOu3 != null) {
                            if (TextUtils.equals("couponOfAlbum", strOptString)) {
                                nVarOu3.j(true, strOptString, Long.valueOf(jOptLong3), Long.valueOf(jOptLong));
                            } else if (TextUtils.equals("inviteQuora", strOptString)) {
                                nVarOu3.j(strOptString);
                            } else {
                                nVarOu3.j(true, strOptString, Long.valueOf(jOptLong2));
                            }
                        }
                        if (!jSONObject.has("isVip") || c.SH().SL() == null) {
                            return;
                        }
                        c.SH().SL().setVip(zOptBoolean);
                    } catch (JSONException e2) {
                        e = e2;
                        long j2 = jOptLong2;
                        jOptLong2 = jOptLong3;
                        j = j2;
                        try {
                            e.printStackTrace();
                            nVarOu2 = this.bIS.Ou();
                            if (nVarOu2 != null) {
                                if (TextUtils.equals("couponOfAlbum", strOptString)) {
                                    nVarOu2.j(false, strOptString, Long.valueOf(jOptLong2), Long.valueOf(jOptLong));
                                } else if (TextUtils.equals("inviteQuora", strOptString)) {
                                    nVarOu2.j(strOptString);
                                } else {
                                    nVarOu2.j(false, strOptString, Long.valueOf(j));
                                }
                            }
                            if (jSONObject == null && jSONObject.has("isVip") && c.SH().SL() != null) {
                                c.SH().SL().setVip(false);
                            }
                        } catch (Throwable th) {
                            th = th;
                            nVarOu = this.bIS.Ou();
                            if (nVarOu != null) {
                                if (TextUtils.equals("couponOfAlbum", strOptString)) {
                                    nVarOu.j(false, strOptString, Long.valueOf(jOptLong2), Long.valueOf(jOptLong));
                                } else if (TextUtils.equals("inviteQuora", strOptString)) {
                                    nVarOu.j(strOptString);
                                } else {
                                    nVarOu.j(false, strOptString, Long.valueOf(j));
                                }
                            }
                            if (jSONObject != null && jSONObject.has("isVip") && c.SH().SL() != null) {
                                c.SH().SL().setVip(false);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        long j3 = jOptLong2;
                        jOptLong2 = jOptLong3;
                        j = j3;
                        nVarOu = this.bIS.Ou();
                        if (nVarOu != null) {
                            if (TextUtils.equals("couponOfAlbum", strOptString)) {
                                nVarOu.j(false, strOptString, Long.valueOf(jOptLong2), Long.valueOf(jOptLong));
                            } else if (TextUtils.equals("inviteQuora", strOptString)) {
                                nVarOu.j(strOptString);
                            } else {
                                nVarOu.j(false, strOptString, Long.valueOf(j));
                            }
                        }
                        if (jSONObject != null) {
                            c.SH().SL().setVip(false);
                        }
                        throw th;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    j = 0;
                } catch (Throwable th3) {
                    th = th3;
                    j = 0;
                }
            } catch (JSONException e4) {
                e = e4;
                jOptLong = 0;
                j = 0;
                e.printStackTrace();
                nVarOu2 = this.bIS.Ou();
                if (nVarOu2 != null) {
                    if (TextUtils.equals("couponOfAlbum", strOptString)) {
                        nVarOu2.j(false, strOptString, Long.valueOf(jOptLong2), Long.valueOf(jOptLong));
                    } else if (TextUtils.equals("inviteQuora", strOptString)) {
                        nVarOu2.j(strOptString);
                    } else {
                        nVarOu2.j(false, strOptString, Long.valueOf(j));
                    }
                }
                if (jSONObject == null) {
                }
            } catch (Throwable th4) {
                th = th4;
                jOptLong = 0;
                j = 0;
                nVarOu = this.bIS.Ou();
                if (nVarOu != null) {
                    if (TextUtils.equals("couponOfAlbum", strOptString)) {
                        nVarOu.j(false, strOptString, Long.valueOf(jOptLong2), Long.valueOf(jOptLong));
                    } else if (TextUtils.equals("inviteQuora", strOptString)) {
                        nVarOu.j(strOptString);
                    } else {
                        nVarOu.j(false, strOptString, Long.valueOf(j));
                    }
                }
                if (jSONObject != null) {
                    c.SH().SL().setVip(false);
                }
                throw th;
            }
        } catch (JSONException e5) {
            e = e5;
            jSONObject = null;
        } catch (Throwable th5) {
            th = th5;
            jSONObject = null;
        }
    }

    @JavascriptInterface
    public void startRecord(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startRecord IN");
        NZ().startRecord(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startRecord OUT");
    }

    @JavascriptInterface
    public void stopRecord(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord IN");
        NZ().stopRecord(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord OUT");
    }

    @JavascriptInterface
    public void pauseRecord(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord IN");
        NZ().pauseRecord(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord OUT");
    }

    @JavascriptInterface
    public void resumeRecord(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord IN:" + str + Constants.COLON_SEPARATOR + str2);
        NZ().resumeRecord(str2, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord OUT");
    }

    @JavascriptInterface
    public void playVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "playVoice IN:" + str2);
        NZ().playVoice(str2, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "playVoice OUT");
    }

    @JavascriptInterface
    public void pauseVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice IN");
        NZ().pauseVoice(str2, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice OUT");
    }

    @JavascriptInterface
    public void resumeVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeVoice IN");
        NZ().resumeVoice(str2, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeVoice OUT");
    }

    @JavascriptInterface
    public void stopVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopVoice IN");
        NZ().stopVoice(str2, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopVoice OUT");
    }

    @JavascriptInterface
    public void uploadVoice(String str, String str2, String str3, String str4) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "uploadVoice IN:" + str + Constants.COLON_SEPARATOR + str2 + Constants.COLON_SEPARATOR + str3 + Constants.COLON_SEPARATOR + str4);
        NZ().uploadVoice(str2, str3, str4, str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "uploadVoice OUT");
    }

    @JavascriptInterface
    public void browse(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "browse IN");
        NX().browse(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "browse OUT");
    }

    @JavascriptInterface
    public void getUploadProgress(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getUploadProgress IN");
        if (this.bIS != null) {
            NZ().getUploadProgress(str2, str);
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getUploadProgress OUT");
    }

    @JavascriptInterface
    public void login(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "login IN" + str);
        NX().login(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "login OUT");
    }

    @JavascriptInterface
    public void getNetworkStatus(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getNetworkStatus IN");
        NX().getNetworkStatus(str);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getNetworkStatus OUT");
    }

    @JavascriptInterface
    public void saveImage(final String str) {
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.6
            @Override // java.lang.Runnable
            public void run() {
                JSInterface.this.NX().saveImage(str);
            }
        });
    }

    @JavascriptInterface
    public void addRecordText(String str, String str2) {
        try {
            String strDecode = URLDecoder.decode(str2, "UTF-8");
            if (this.bIS != null) {
                this.bIS.gs(strDecode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void addRecordPaper(String str) {
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            if (this.bIS != null) {
                this.bIS.gs(strDecode);
            }
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void config(String str, String str2) {
        Ob().config(str, str2);
    }

    @JavascriptInterface
    public void chooseImage(String str) {
        this.bIS.jV(1);
    }

    @JavascriptInterface
    public void onShare(String str) {
        Ob().onShare(str);
    }

    @JavascriptInterface
    public void onShare() {
        Ob().onShare();
    }

    @JavascriptInterface
    public void copy(String str) {
        try {
            ((ClipboardManager) this.mContext.getSystemService("clipboard")).setText(URLDecoder.decode(str, "UTF-8").trim());
            gp("已复制到剪贴板");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void aliVeriFace(String str, String str2) {
        try {
            NX().aliVeriFace(new JSONObject(URLDecoder.decode(str2, "utf-8")).optString("accessToken"), str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void sendGift(final String str, final String str2) {
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.7
            @Override // java.lang.Runnable
            public void run() {
                JSInterface.this.NX().sendGift(str, str2);
            }
        });
    }

    @JavascriptInterface
    public void getUserListenData(String str) {
        NX().getUserListenData(str);
    }

    private void runOnUiThread(Runnable runnable) {
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a = this.bIS;
        if (interfaceC0208a == null || interfaceC0208a.getActivity() == null) {
            return;
        }
        this.bIS.getActivity().runOnUiThread(runnable);
    }

    public void gp(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g.fA(str);
    }

    public void X(final String str, final String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doJsCallback IN");
        if (TextUtils.isEmpty(str2) || "undefined".equals(str2)) {
            return;
        }
        com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a = this.bIS;
        if (interfaceC0208a != null && interfaceC0208a.getWebView() != null) {
            this.bIS.getWebView().post(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface.8
                @Override // java.lang.Runnable
                public void run() {
                    String str3 = "javascript:window.nativeCallBack." + str2 + "('" + str + "')";
                    com.ximalaya.ting.android.xmutil.d.d(JSInterface.TAG, str3);
                    if (JSInterface.this.bIS == null || !JSInterface.this.bIS.IX() || JSInterface.this.bIS.getWebView() == null) {
                        return;
                    }
                    JSInterface.this.bIS.getWebView().loadUrl(str3);
                }
            });
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doJsCallback OUT");
    }

    public void clear() {
        com.ximalaya.ting.android.host.fragment.web.a.b bVar = this.bIV;
        if (bVar != null) {
            bVar.destroy();
        }
        this.bIT = null;
        this.bIU = null;
        this.bIV = null;
        this.bIW = null;
        this.bIX = null;
        this.bIS = null;
        this.mActivity = null;
    }
}
