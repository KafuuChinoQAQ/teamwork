package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTDownloadEventLogger;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.ss.android.a.a.a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f1997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f1998b = Executors.newCachedThreadPool();

    public b(Context context) {
        this.f1997a = new WeakReference<>(context);
    }

    @Override // com.ss.android.a.a.a.d
    public void a(com.ss.android.a.a.c.d dVar) {
        t.b("LibEventLogger", "onV3Event: " + String.valueOf(dVar));
        a(dVar, true);
    }

    @Override // com.ss.android.a.a.a.d
    public void b(com.ss.android.a.a.c.d dVar) {
        t.b("LibEventLogger", "onEvent: " + String.valueOf(dVar));
        a(dVar, false);
        d(dVar);
    }

    private void d(com.ss.android.a.a.c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f1998b.execute(a.a(dVar));
    }

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.ss.android.a.a.c.d f1999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.downloadnew.a.b.a f2000b;
        private k c;

        public static a a(com.ss.android.a.a.c.d dVar) {
            return new a(dVar);
        }

        private a(com.ss.android.a.a.c.d dVar) {
            this.f1999a = dVar;
            com.ss.android.a.a.c.d dVar2 = this.f1999a;
            if (dVar2 == null || dVar2.d() == null) {
                return;
            }
            String strOptString = this.f1999a.d().optString("ad_extra_data");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                this.f2000b = com.bytedance.sdk.openadsdk.downloadnew.a.b.a.a(new JSONObject(strOptString).optJSONObject("open_ad_sdk_download_extra"));
                this.f2000b.b(this.f1999a.b());
                if (this.f2000b != null) {
                    this.c = this.f2000b.f2039a;
                }
            } catch (Exception unused) {
            }
        }

        private Context a() {
            return n.a();
        }

        private boolean a(String str) {
            return !TextUtils.isEmpty(str) && ("embeded_ad".equals(this.f1999a.a()) || "draw_ad".equals(this.f1999a.a()) || "draw_ad_landingpage".equals(this.f1999a.a()) || "banner_ad".equals(this.f1999a.a()) || "banner_call".equals(this.f1999a.a()) || "banner_ad_landingpage".equals(this.f1999a.a()) || "feed_call".equals(this.f1999a.a()) || "embeded_ad_landingpage".equals(this.f1999a.a()) || "interaction".equals(this.f1999a.a()) || "interaction_call".equals(this.f1999a.a()) || "interaction_landingpage".equals(this.f1999a.a()) || "slide_banner_ad".equals(this.f1999a.a()) || "splash_ad".equals(this.f1999a.a()) || "fullscreen_interstitial_ad".equals(this.f1999a.a()) || "splash_ad_landingpage".equals(this.f1999a.a()) || "rewarded_video".equals(this.f1999a.a()) || "rewarded_video_landingpage".equals(this.f1999a.a()) || "openad_sdk_download_complete_tag".equals(this.f1999a.a()) || "download_notificaion".equals(this.f1999a.a()));
        }

        /* JADX WARN: Code duplicated, block: B:31:0x007a  */
        /* JADX WARN: Code duplicated, block: B:97:0x0193  */
        @Override // java.lang.Runnable
        public void run() {
            String strOptString;
            int iOptInt;
            int i;
            try {
                if (this.f1999a == null) {
                }
                String strA = this.f1999a.a();
                if (this.f2000b != null && !TextUtils.isEmpty(this.f2000b.f2040b)) {
                    strA = this.f2000b.f2040b;
                }
                HashMap map = new HashMap();
                if (com.bytedance.sdk.openadsdk.downloadnew.a.d.a(strA, this.f1999a.b(), this.c, map)) {
                    return;
                }
                byte b2 = 2;
                int iOptInt2 = 0;
                if ("exit_warn".equals(this.f1999a.a())) {
                    String strB = this.f1999a.b();
                    int iHashCode = strB.hashCode();
                    if (iHashCode != -777330315) {
                        if (iHashCode != -5666332) {
                            if (iHashCode == 3529469 && strB.equals(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW)) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                        } else if (!strB.equals("click_install")) {
                            b2 = -1;
                        }
                    } else if (strB.equals("click_exit")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                    switch (b2) {
                        case 0:
                            com.bytedance.sdk.openadsdk.c.d.c(a(), this.c, "back_install", map);
                            break;
                        case 1:
                            com.bytedance.sdk.openadsdk.c.d.c(a(), this.c, "back_install_0", map);
                            break;
                        case 2:
                            com.bytedance.sdk.openadsdk.c.d.c(a(), this.c, "back_install_1", map);
                            break;
                        default:
                            break;
                    }
                }
                if ("delay_install".equals(this.f1999a.a()) && "start_install".equals(this.f1999a.b())) {
                    com.bytedance.sdk.openadsdk.c.d.a(a(), this.c);
                    return;
                }
                if (this.f2000b != null && this.c != null && !TextUtils.isEmpty(this.f1999a.a()) && !TextUtils.isEmpty(this.f1999a.b())) {
                    String str = this.f2000b.f2040b;
                    if (a(this.f1999a.a())) {
                        String strB2 = this.f1999a.b();
                        switch (strB2.hashCode()) {
                            case -1297985154:
                                if (!strB2.equals("click_continue")) {
                                    b2 = -1;
                                }
                                break;
                            case -910764296:
                                if (!strB2.equals("deeplink_url_app")) {
                                    b2 = -1;
                                } else {
                                    b2 = 11;
                                }
                                break;
                            case -777040223:
                                if (!strB2.equals("click_open")) {
                                    b2 = -1;
                                } else {
                                    b2 = 7;
                                }
                                break;
                            case -541464848:
                                if (!strB2.equals("deeplink_open_fail_for_packagename_no_match")) {
                                    b2 = -1;
                                } else {
                                    b2 = 10;
                                }
                                break;
                            case -5666332:
                                if (!strB2.equals("click_install")) {
                                    b2 = -1;
                                } else {
                                    b2 = 5;
                                }
                                break;
                            case 156934100:
                                if (!strB2.equals("download_failed")) {
                                    b2 = -1;
                                } else {
                                    b2 = 4;
                                }
                                break;
                            case 164468778:
                                if (!strB2.equals("download_finish")) {
                                    b2 = -1;
                                } else {
                                    b2 = 3;
                                }
                                break;
                            case 317063772:
                                if (!strB2.equals("open_url_app")) {
                                    b2 = -1;
                                } else {
                                    b2 = 8;
                                }
                                break;
                            case 863509447:
                                if (!strB2.equals("deeplink_open_success")) {
                                    b2 = -1;
                                } else {
                                    b2 = 12;
                                }
                                break;
                            case 1373499319:
                                if (!strB2.equals("install_finish")) {
                                    b2 = -1;
                                } else {
                                    b2 = 6;
                                }
                                break;
                            case 1682049151:
                                if (!strB2.equals("click_pause")) {
                                    b2 = -1;
                                } else {
                                    b2 = 1;
                                }
                                break;
                            case 1685366507:
                                if (!strB2.equals("click_start")) {
                                    b2 = -1;
                                } else {
                                    b2 = 0;
                                }
                                break;
                            case 1831646103:
                                if (!strB2.equals("deeplink_url_true")) {
                                    b2 = -1;
                                } else {
                                    b2 = 9;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        switch (b2) {
                            case 0:
                                com.bytedance.sdk.openadsdk.c.d.a(a(), this.c, str, this.f1999a.b(), ah.a(map));
                                break;
                            case 1:
                                com.bytedance.sdk.openadsdk.c.d.a(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 2:
                                com.bytedance.sdk.openadsdk.c.d.b(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 3:
                                com.bytedance.sdk.openadsdk.c.d.c(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 4:
                                JSONObject jSONObjectE = b.e(this.f1999a);
                                if (jSONObjectE != null) {
                                    iOptInt = jSONObjectE.optInt("fail_status", -1);
                                    strOptString = jSONObjectE.optString("fail_msg", "unknown");
                                } else {
                                    strOptString = "unknown";
                                    iOptInt = -1;
                                }
                                com.bytedance.sdk.openadsdk.c.d.a(a(), this.c, str, this.f1999a.b(), iOptInt, strOptString, map);
                                break;
                            case 5:
                                com.bytedance.sdk.openadsdk.c.d.d(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 6:
                                JSONObject jSONObjectE2 = b.e(this.f1999a);
                                if (jSONObjectE2 != null) {
                                    int iOptInt3 = jSONObjectE2.optInt("scene", -1);
                                    iOptInt2 = jSONObjectE2.optInt("hijack", 0);
                                    i = iOptInt3;
                                } else {
                                    i = -1;
                                }
                                map.put("hijack", Integer.valueOf(iOptInt2));
                                com.bytedance.sdk.openadsdk.c.d.a(a(), this.c, str, this.f1999a.b(), i, map);
                                if (b()) {
                                    com.bytedance.sdk.openadsdk.c.d.q(a(), this.c, str, "auto_control", map);
                                }
                                break;
                            case 7:
                                com.bytedance.sdk.openadsdk.c.d.q(a(), this.c, str, ah.f(this.c), map);
                                break;
                            case 8:
                                com.bytedance.sdk.openadsdk.c.d.p(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 9:
                                com.bytedance.sdk.openadsdk.c.d.e(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 10:
                                com.bytedance.sdk.openadsdk.c.d.f(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 11:
                                com.bytedance.sdk.openadsdk.c.d.g(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            case 12:
                                com.bytedance.sdk.openadsdk.c.d.i(a(), this.c, str, this.f1999a.b(), map);
                                break;
                            default:
                                break;
                        }
                    }
                }
            } catch (Throwable th) {
                t.a("LibEventLogger", "upload event log error", th);
            }
        }

        private boolean b() {
            com.bytedance.sdk.openadsdk.core.e.b bVarK;
            try {
                if (a() != null && this.c != null && this.c.k() && this.c.y() == 4) {
                    com.bytedance.sdk.openadsdk.core.e.f fVarL = this.c.L();
                    if ((fVarL == null || TextUtils.isEmpty(fVarL.a())) && (bVarK = this.c.K()) != null && !TextUtils.isEmpty(bVarK.d())) {
                        ah.a(a(), bVarK.d());
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject e(com.ss.android.a.a.c.d dVar) {
        JSONObject jSONObjectD;
        if (dVar == null || (jSONObjectD = dVar.d()) == null) {
            return null;
        }
        String strOptString = jSONObjectD.optString("ad_extra_data");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void a(com.ss.android.a.a.c.d dVar, boolean z) {
        TTDownloadEventLogger tTDownloadEventLoggerL = com.bytedance.sdk.openadsdk.core.h.b().l();
        if (tTDownloadEventLoggerL == null || dVar == null) {
            return;
        }
        if (tTDownloadEventLoggerL.shouldFilterOpenSdkLog() && f(dVar)) {
            return;
        }
        if (z) {
            tTDownloadEventLoggerL.onV3Event(dVar);
        } else {
            tTDownloadEventLoggerL.onEvent(dVar);
        }
    }

    private boolean f(com.ss.android.a.a.c.d dVar) {
        dVar.c();
        if (dVar == null) {
            return false;
        }
        String string = dVar.toString();
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return string.contains("open_ad_sdk_download_extra");
    }
}
