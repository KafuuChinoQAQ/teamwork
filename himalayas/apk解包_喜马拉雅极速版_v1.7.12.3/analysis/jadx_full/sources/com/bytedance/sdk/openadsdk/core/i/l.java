package com.bytedance.sdk.openadsdk.core.i;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l implements e {
    private String B;
    private String C;
    private int D;
    private int E;
    private String c;
    private String e;
    private String h;
    private String x;
    private String y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, a> f1760a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, m> f1761b = new HashMap();
    private Set<String> d = new HashSet();
    private Set<String> f = Collections.synchronizedSet(new HashSet());
    private List<g> g = new CopyOnWriteArrayList();
    private int i = 1;
    private int j = 0;
    private int k = 1;
    private String l = "com.oppo.market";
    private int m = 0;
    private String n = "com.huawei.appmarket";
    private int o = 1;
    private int p = 30;
    private int q = 1;
    private int r = 30;
    private int s = 10;
    private int t = 1;
    private int u = 0;
    private int v = 5;
    private int w = 2;
    private int z = 1;
    private int A = 5;
    private int F = 0;
    private long G = 0;
    private Set<String> H = Collections.synchronizedSet(new HashSet());
    private Set<String> I = Collections.synchronizedSet(new HashSet());
    private int J = 0;
    private int K = 1;
    private long L = 10000;
    private int M = 50;
    private int N = 30;
    private int O = 5;
    private int P = 3600;

    private int a(boolean z) {
        return z ? 20 : 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a() {
        int i = 0;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            this.h = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "xpath", "");
            this.L = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "duration", 10000L);
            this.M = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max", 50);
            this.i = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_back_dialog", 1);
            this.j = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_progressbar", 0);
            this.k = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook", 1);
            this.l = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "download_config_hook_oppo_arg1", "com.oppo.market");
            this.m = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook_oppo_arg4", 0);
            this.n = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "download_config_hook_huawei_arg1", "com.huawei.appmarket");
            this.o = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_network", 1);
            this.p = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_size", 30);
            this.q = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_enable_install_again", 1);
            this.r = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_install_again_time", 30);
            this.s = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_install_again_time_next", 10);
            this.t = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_storage_internal", 1);
            this.u = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_switch", 0);
            this.v = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_time", 5);
            this.w = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_count", 2);
            this.N = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "pos_cache_time", 30);
            this.O = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "vbtt", 5);
            this.P = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_template", 3600);
            this.e = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "template_ids", (String) null);
            this.x = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_version", (String) null);
            this.y = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ab_test_param", (String) null);
            this.z = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "web_info_wifi_enable", 1);
            this.A = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "web_info_page_count", 5);
            this.B = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "pyload_h5", (String) null);
            this.C = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "playableLoadH5Url", (String) null);
            this.D = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_load_type", 1);
            this.E = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_check_type", 1);
            this.J = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "if_both_open", 0);
            this.K = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "support_tnc", 1);
            this.c = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "tpl_infos", (String) null);
            this.F = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "app_list_control", 0);
            this.G = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_time", 0L);
            this.H.clear();
            Set<String> setB = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "hit_app_list_data", (Set<String>) null);
            if (setB != null && !setB.isEmpty()) {
                Iterator<String> it = setB.iterator();
                while (it.hasNext()) {
                    this.H.add(it.next());
                }
            }
            this.I.clear();
            Set<String> setB2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "scheme_list_data", (Set<String>) null);
            if (setB2 != null && !setB2.isEmpty()) {
                Iterator<String> it2 = setB2.iterator();
                while (it2.hasNext()) {
                    this.I.add(it2.next());
                }
            }
            t(com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "push_config", (String) null));
            M();
            N();
            String strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ad_slot_conf", (String) null);
            if (!TextUtils.isEmpty(strB)) {
                try {
                    JSONArray jSONArray = new JSONArray(strB);
                    int length = jSONArray.length();
                    if (length > 0) {
                        this.f1760a.clear();
                        while (i < length) {
                            a aVarB = b(jSONArray.optJSONObject(i));
                            if (aVarB != null) {
                                this.f1760a.put(aVarB.f1731a, aVarB);
                            }
                            i++;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            com.bytedance.sdk.openadsdk.downloadnew.a.d.c();
            return;
        }
        ad adVarO = O();
        this.h = adVarO.b("xpath", "");
        this.L = adVarO.b("duration", 10000L);
        this.M = adVarO.b("max", 50);
        this.i = adVarO.b("download_config_back_dialog", 1);
        this.j = adVarO.b("download_config_progressbar", 0);
        this.k = adVarO.b("download_config_hook", 1);
        this.l = adVarO.b("download_config_hook_oppo_arg1", "com.oppo.market");
        this.m = adVarO.b("download_config_hook_oppo_arg4", 0);
        this.n = adVarO.b("download_config_hook_huawei_arg1", "com.huawei.appmarket");
        this.o = adVarO.b("download_config_dl_network", 1);
        this.p = adVarO.b("download_config_dl_size", 30);
        this.q = adVarO.b("download_config_enable_install_again", 1);
        this.r = adVarO.b("download_config_install_again_time", 30);
        this.s = adVarO.b("download_config_install_again_time_next", 10);
        this.t = adVarO.b("download_config_storage_internal", 1);
        this.u = adVarO.b("download_config_resume_notify_switch", 0);
        this.w = adVarO.b("download_config_resume_notify_count", 2);
        this.v = adVarO.b("download_config_resume_notify_time", 5);
        this.N = adVarO.b("pos_cache_time", 30);
        this.P = adVarO.b("fetch_template", 3600);
        this.x = adVarO.a("ab_test_version");
        this.y = adVarO.a("ab_test_param");
        this.O = adVarO.b("vbtt", 5);
        this.e = adVarO.b("template_ids", (String) null);
        this.z = adVarO.b("web_info_wifi_enable", 1);
        this.A = adVarO.b("web_info_page_count", 5);
        this.B = adVarO.b("pyload_h5", (String) null);
        this.C = adVarO.b("playableLoadH5Url", (String) null);
        this.D = adVarO.b("splash_load_type", 1);
        this.E = adVarO.b("splash_check_type", 1);
        this.J = adVarO.b("if_both_open", 0);
        this.K = adVarO.b("support_tnc", 1);
        this.c = adVarO.b("tpl_infos", (String) null);
        this.F = adVarO.b("app_list_control", 0);
        this.G = adVarO.b("hit_app_list_time", 0L);
        this.H.clear();
        Set<String> setB3 = adVarO.b("hit_app_list_data", (Set<String>) null);
        if (setB3 != null && !setB3.isEmpty()) {
            Iterator<String> it3 = setB3.iterator();
            while (it3.hasNext()) {
                this.H.add(it3.next());
            }
        }
        this.I.clear();
        Set<String> setB4 = adVarO.b("scheme_list_data", (Set<String>) null);
        if (setB4 != null && !setB4.isEmpty()) {
            Iterator<String> it4 = setB4.iterator();
            while (it4.hasNext()) {
                this.I.add(it4.next());
            }
        }
        t(adVarO.b("push_config", (String) null));
        M();
        N();
        String strB2 = adVarO.b("ad_slot_conf", (String) null);
        if (!TextUtils.isEmpty(strB2)) {
            try {
                JSONArray jSONArray2 = new JSONArray(strB2);
                int length2 = jSONArray2.length();
                if (length2 > 0) {
                    this.f1760a.clear();
                    while (i < length2) {
                        a aVarB2 = b(jSONArray2.optJSONObject(i));
                        if (aVarB2 != null) {
                            this.f1760a.put(aVarB2.f1731a, aVarB2);
                        }
                        i++;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        com.bytedance.sdk.openadsdk.downloadnew.a.d.c();
    }

    private void t(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                g gVar = new g();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                gVar.f1746a = jSONObjectOptJSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
                gVar.f1747b = jSONObjectOptJSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.cHJ);
                gVar.c = jSONObjectOptJSONObject.optString("package");
                gVar.d = jSONObjectOptJSONObject.optInt("wakeup_interval");
                this.g.add(gVar);
            }
            f.a().b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("code_id");
        int iOptInt = jSONObject.optInt("auto_play", 1);
        int iOptInt2 = jSONObject.optInt("voice_control", 1);
        int iOptInt3 = jSONObject.optInt("rv_preload", 2);
        int iOptInt4 = jSONObject.optInt("nv_preload", 1);
        int iOptInt5 = jSONObject.optInt("read_video_from_cache", 1);
        int iOptInt6 = jSONObject.optInt("proportion_watching", 100);
        int iOptInt7 = jSONObject.optInt("skip_time_displayed", 0);
        int iOptInt8 = jSONObject.optInt("video_skip_result", 2);
        int iOptInt9 = jSONObject.optInt("reg_creative_control", 1);
        int iOptInt10 = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt11 = jSONObject.optInt("rv_skip_time", -1);
        int iOptInt12 = jSONObject.optInt("endcard_close_time", -1);
        int iOptInt13 = jSONObject.optInt("playable_endcard_close_time", -1);
        int iOptInt14 = jSONObject.optInt("voice_control", 2);
        int iOptInt15 = jSONObject.optInt("if_show_win", 1);
        int iOptInt16 = jSONObject.optInt("sp_preload", 0);
        int iOptInt17 = jSONObject.optInt("stop_time", 1500);
        int iOptInt18 = jSONObject.optInt("native_playable_delay", 2);
        int iOptInt19 = jSONObject.optInt("time_out_control", -1);
        int iOptInt20 = jSONObject.optInt("playable_duration_time", 20);
        int iOptInt21 = jSONObject.optInt("playable_close_time", -1);
        int iOptInt22 = jSONObject.optInt("playable_reward_type", 0);
        int iOptInt23 = jSONObject.optInt("reward_is_callback", 0);
        return a.a().a(strOptString).n(iOptInt).o(iOptInt2).p(iOptInt3).q(iOptInt4).r(iOptInt5).s(iOptInt6).t(iOptInt7).u(iOptInt8).v(iOptInt9).m(iOptInt10).l(iOptInt11).j(iOptInt12).i(iOptInt14).k(iOptInt13).w(iOptInt15).f(iOptInt16).g(iOptInt17).h(iOptInt18).e(iOptInt19).a(iOptInt21).d(iOptInt20).b(iOptInt22).c(iOptInt23).a(jSONObject.optJSONArray("parent_tpl_ids"));
    }

    private static m c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("tpl_id", "");
        String strOptString2 = jSONObject.optString("md5", "");
        return m.a().a(strOptString).b(strOptString2).c(jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, ""));
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a(JSONObject jSONObject) {
        String string;
        this.h = jSONObject.optString("xpath");
        this.N = jSONObject.optInt("pos_cache_time", 30);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
        if (jSONObjectOptJSONObject != null) {
            this.L = jSONObjectOptJSONObject.optLong("duration") * 1000;
            this.M = jSONObjectOptJSONObject.optInt("max");
        }
        this.O = jSONObject.optInt("vbtt", 5);
        this.P = jSONObject.optInt("fetch_tpl_interval", 3600);
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.c();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
        String string2 = null;
        if (jSONObjectOptJSONObject2 != null) {
            this.x = jSONObjectOptJSONObject2.optString(com.ximalaya.ting.android.hybridview.e.a.cHK);
            this.y = jSONObjectOptJSONObject2.optString("param");
        } else {
            this.y = null;
            this.x = null;
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_version");
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_param");
            } else {
                ad adVarO = O();
                adVarO.b("ab_test_version");
                adVarO.b("ab_test_param");
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("web_info");
        if (jSONObjectOptJSONObject3 != null) {
            this.z = jSONObjectOptJSONObject3.optInt("web_info_wifi_enable", 1);
            this.A = jSONObjectOptJSONObject3.optInt("web_info_page_count", 5);
        }
        this.B = jSONObject.optString("pyload_h5");
        this.C = jSONObject.optString("pure_pyload_h5");
        this.D = d(jSONObject);
        t.e("splashLoad", "setting-》mSplashLoadType=" + this.D);
        this.E = e(jSONObject);
        t.e("splashLoad", "setting-》mSplashCheckType=" + this.E);
        this.J = jSONObject.optInt("if_both_open", 0);
        this.K = jSONObject.optInt("support_tnc", 1);
        this.F = jSONObject.optInt("al", 0);
        this.G = System.currentTimeMillis();
        this.H.clear();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spam_app_list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.H.add(strOptString);
                }
            }
        }
        this.I.clear();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("scheme_check_list");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.I.add(strOptString2);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("download_config");
        if (jSONObjectOptJSONObject4 != null) {
            this.i = jSONObjectOptJSONObject4.optInt("is_enable_back_dialog", 1);
            this.j = jSONObjectOptJSONObject4.optInt("landing_page_progressbar_visible", 0);
            this.k = jSONObjectOptJSONObject4.optInt("hook", 1);
            this.l = jSONObjectOptJSONObject4.optString("hook_oppo_arg1", "com.oppo.market");
            this.m = jSONObjectOptJSONObject4.optInt("hook_oppo_arg4", 0);
            this.n = jSONObjectOptJSONObject4.optString("hook_huawei_arg1", "com.huawei.appmarket");
            this.o = jSONObjectOptJSONObject4.optInt("dl_network", 1);
            this.p = jSONObjectOptJSONObject4.optInt("dl_size", 30);
            this.q = jSONObjectOptJSONObject4.optInt("is_enable_start_install_again", 1);
            this.r = jSONObjectOptJSONObject4.optInt("start_install_time", 30);
            this.s = jSONObjectOptJSONObject4.optInt("next_install_min_time", 10);
            this.t = jSONObjectOptJSONObject4.optInt("if_storage_internal", 1);
            this.u = jSONObjectOptJSONObject4.optInt("if_tips", 0);
            this.v = jSONObjectOptJSONObject4.optInt("min_failed_time", 5);
            this.w = jSONObjectOptJSONObject4.optInt("max_failes_count", 2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("tpl_ids");
        if (jSONArrayOptJSONArray3 != null) {
            this.e = jSONArrayOptJSONArray3.toString();
            M();
        }
        try {
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("push_config");
            if (jSONArrayOptJSONArray4 != null) {
                string = jSONArrayOptJSONArray4.toString();
                try {
                    int length3 = jSONArrayOptJSONArray4.length();
                    for (int i3 = 0; i3 < length3; i3++) {
                        g gVar = new g();
                        JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i3);
                        if (jSONObjectOptJSONObject5 != null) {
                            gVar.f1746a = jSONObjectOptJSONObject5.optString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
                            gVar.f1747b = jSONObjectOptJSONObject5.optString(com.ximalaya.ting.android.hybridview.e.a.cHJ);
                            gVar.c = jSONObjectOptJSONObject5.optString("package");
                            gVar.d = jSONObjectOptJSONObject5.optInt("wakeup_interval");
                            this.g.add(gVar);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                }
            } else {
                string = null;
            }
            f.a().b();
        } catch (Throwable th2) {
            th = th2;
            string = null;
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("ad_slot_conf_list");
        if (jSONArrayOptJSONArray5 != null) {
            string2 = jSONArrayOptJSONArray5.toString();
            int length4 = jSONArrayOptJSONArray5.length();
            if (length4 > 0) {
                this.f1760a.clear();
                for (int i4 = 0; i4 < length4; i4++) {
                    a aVarB = b(jSONArrayOptJSONArray5.optJSONObject(i4));
                    if (aVarB != null) {
                        this.f1760a.put(aVarB.f1731a, aVarB);
                    }
                }
            }
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("tpl_infos");
        if (jSONArrayOptJSONArray6 != null) {
            this.c = jSONArrayOptJSONArray6.toString();
            int length5 = jSONArrayOptJSONArray6.length();
            if (length5 > 0) {
                this.f1761b.clear();
                for (int i5 = 0; i5 < length5; i5++) {
                    m mVarC = c(jSONArrayOptJSONArray6.optJSONObject(i5));
                    if (mVarC != null) {
                        this.f1761b.put(mVarC.f1762a, mVarC);
                        a(mVarC);
                    }
                }
            }
        }
        com.bytedance.sdk.openadsdk.downloadnew.a.d.c();
        a(string2, string);
    }

    private int d(JSONObject jSONObject) {
        this.D = jSONObject.optInt("splash_load_type", 1);
        int i = this.D;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
                return i;
            default:
                return 1;
        }
    }

    private int e(JSONObject jSONObject) {
        this.E = jSONObject.optInt("splash_check_type", 1);
        int i = this.E;
        switch (i) {
            case 0:
            case 1:
                return i;
            default:
                return 1;
        }
    }

    private void M() {
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.e);
            int length = jSONArray.length();
            if (length > 0) {
                this.f.clear();
                for (int i = 0; i < length; i++) {
                    this.f.add((String) jSONArray.opt(i));
                }
            }
        } catch (Exception unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(this.f);
        } catch (Throwable unused2) {
        }
    }

    private void N() {
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.c);
            int length = jSONArray.length();
            if (length > 0) {
                this.f1761b.clear();
                for (int i = 0; i < length; i++) {
                    m mVarC = c(jSONArray.optJSONObject(i));
                    if (mVarC != null) {
                        this.f1761b.put(mVarC.f1762a, mVarC);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private void a(m mVar) {
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(mVar);
    }

    private void a(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "xpath", this.h);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "duration", Long.valueOf(this.L));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "max", Integer.valueOf(this.M));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_back_dialog", Integer.valueOf(this.i));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_progressbar", Integer.valueOf(this.j));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook", Integer.valueOf(this.k));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook_oppo_arg1", this.l);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook_oppo_arg4", Integer.valueOf(this.m));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_hook_huawei_arg1", this.n);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_network", Integer.valueOf(this.o));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_dl_size", Integer.valueOf(this.p));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_enable_install_again", Integer.valueOf(this.q));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_install_again_time", Integer.valueOf(this.r));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_install_again_time_next", Integer.valueOf(this.s));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_storage_internal", Integer.valueOf(this.t));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_switch", Integer.valueOf(this.u));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_time", Integer.valueOf(this.v));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "download_config_resume_notify_count", Integer.valueOf(this.w));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "pos_cache_time", Integer.valueOf(this.N));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "vbtt", Integer.valueOf(this.O));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "fetch_template", Integer.valueOf(this.P));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "web_info_wifi_enable", Integer.valueOf(this.z));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "web_info_page_count", Integer.valueOf(this.A));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_load_type", Integer.valueOf(this.D));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "splash_check_type", Integer.valueOf(this.E));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "if_both_open", Integer.valueOf(this.J));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "support_tnc", Integer.valueOf(this.K));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "pyload_h5", this.B);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "playableLoadH5Url", this.C);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "app_list_control", Integer.valueOf(this.F));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_time", Long.valueOf(this.G));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "hit_app_list_data", this.H);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "scheme_list_data", this.I);
            if (!TextUtils.isEmpty(this.x)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_version", this.x);
            }
            if (!TextUtils.isEmpty(this.y)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ab_test_param", this.y);
            }
            if (!TextUtils.isEmpty(str2)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "push_config", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "ad_slot_conf", str);
            }
            if (!TextUtils.isEmpty(this.e)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "template_ids", this.e);
            }
            if (TextUtils.isEmpty(this.c)) {
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sdk_settings", "tpl_infos", this.c);
            return;
        }
        ad adVarO = O();
        adVarO.a("xpath", this.h);
        adVarO.a("duration", this.L);
        adVarO.a("max", this.M);
        adVarO.a("download_config_back_dialog", this.i);
        adVarO.a("download_config_progressbar", this.j);
        adVarO.a("download_config_hook", this.k);
        adVarO.a("download_config_hook_oppo_arg1", this.l);
        adVarO.a("download_config_hook_oppo_arg4", this.m);
        adVarO.a("download_config_hook_huawei_arg1", this.n);
        adVarO.a("download_config_dl_network", this.o);
        adVarO.a("download_config_dl_size", this.p);
        adVarO.a("download_config_enable_install_again", this.q);
        adVarO.a("download_config_install_again_time", this.r);
        adVarO.a("download_config_install_again_time_next", this.s);
        adVarO.a("download_config_storage_internal", this.t);
        adVarO.a("download_config_resume_notify_switch", this.u);
        adVarO.a("download_config_resume_notify_time", this.v);
        adVarO.a("download_config_resume_notify_count", this.w);
        adVarO.a("pos_cache_time", this.N);
        adVarO.a("fetch_template", this.P);
        adVarO.a("web_info_wifi_enable", this.z);
        adVarO.a("web_info_page_count", this.A);
        adVarO.a("pyload_h5", this.B);
        adVarO.a("playableLoadH5Url", this.C);
        adVarO.a("splash_load_type", this.D);
        adVarO.a("splash_check_type", this.E);
        adVarO.a("if_both_open", this.J);
        adVarO.a("support_tnc", this.K);
        adVarO.a("app_list_control", this.F);
        adVarO.a("hit_app_list_time", this.G);
        adVarO.a("hit_app_list_data", this.H);
        adVarO.a("scheme_list_data", this.I);
        if (!TextUtils.isEmpty(this.x)) {
            adVarO.a("ab_test_version", this.x);
        }
        if (!TextUtils.isEmpty(this.y)) {
            adVarO.a("ab_test_param", this.y);
        }
        adVarO.a("vbtt", this.O);
        if (!TextUtils.isEmpty(str2)) {
            adVarO.a("push_config", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            adVarO.a("ad_slot_conf", str);
        }
        if (!TextUtils.isEmpty(this.e)) {
            adVarO.a("template_ids", this.e);
        }
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        adVarO.a("tpl_infos", this.c);
    }

    private ad O() {
        return ad.a("tt_sdk_settings", n.a());
    }

    public boolean b() {
        return this.J == 1;
    }

    public boolean c() {
        return this.K == 1;
    }

    public int d() {
        return this.o;
    }

    public int e() {
        return this.p * WXMediaMessage.DESCRIPTION_LENGTH_LIMIT * WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
    }

    public String f() {
        return this.x;
    }

    public String g() {
        return this.y;
    }

    public String h() {
        return this.h;
    }

    public long i() {
        return this.L;
    }

    public int j() {
        return this.M;
    }

    public int k() {
        return this.N;
    }

    public int l() {
        return this.P;
    }

    public int m() {
        return this.A;
    }

    public String n() {
        return this.B;
    }

    public String o() {
        return this.C;
    }

    public int p() {
        return this.D;
    }

    public int q() {
        return this.E;
    }

    public boolean r() {
        return p() != 0;
    }

    public boolean s() {
        return q() == 1;
    }

    public boolean t() {
        return this.z == 1;
    }

    public boolean u() {
        return this.i == 1;
    }

    public boolean v() {
        return this.j == 1;
    }

    public boolean w() {
        return this.k == 1;
    }

    public String x() {
        return this.l;
    }

    public int y() {
        return this.m;
    }

    public String z() {
        return this.n;
    }

    public int A() {
        return this.q;
    }

    public int B() {
        return this.r;
    }

    public int C() {
        return this.s;
    }

    public boolean D() {
        return this.t == 1;
    }

    public boolean E() {
        return this.u == 1;
    }

    public int F() {
        return this.v;
    }

    public int G() {
        return this.w;
    }

    public boolean a(int i) {
        return r(String.valueOf(i)).c == 1;
    }

    public boolean a(String str) {
        switch (n.h().r(String.valueOf(str)).e) {
            case 1:
                return w.d(n.a());
            case 2:
                return w.c(n.a()) != 0;
            case 3:
                return false;
            default:
                return false;
        }
    }

    public boolean b(String str) {
        return r(String.valueOf(str)).h == 1;
    }

    public int c(String str) {
        return r(String.valueOf(str)).t;
    }

    public boolean d(String str) {
        return str == null || n.h().r(String.valueOf(str)).p == 1;
    }

    public boolean e(String str) {
        return str == null || n.h().r(String.valueOf(str)).q == 0;
    }

    public int f(String str) {
        if (str == null) {
            return 1500;
        }
        return n.h().r(String.valueOf(str)).r;
    }

    public int g(String str) {
        return n.h().r(String.valueOf(str)).l;
    }

    public JSONArray h(String str) {
        try {
            a aVarR = n.h().r(String.valueOf(str));
            if (aVarR != null && aVarR.y != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = aVarR.y.iterator();
                while (it.hasNext()) {
                    p pVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(it.next());
                    if (pVarA != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", pVarA.b());
                        jSONObject.put("md5", pVarA.c());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean i(String str) {
        try {
            a aVarR = n.h().r(String.valueOf(str));
            return (aVarR == null || aVarR.y == null) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public int j(String str) {
        return r(String.valueOf(str)).i;
    }

    public int k(String str) {
        return r(str).k;
    }

    public int l(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().r(String.valueOf(str)).m;
    }

    public int a(String str, boolean z) {
        if (str == null) {
            return a(z);
        }
        a aVarR = n.h().r(String.valueOf(str));
        return aVarR.v != -1 ? aVarR.v : a(z);
    }

    public boolean m(String str) {
        return str == null || n.h().r(String.valueOf(str)).w != 1;
    }

    public boolean n(String str) {
        return r(String.valueOf(str)).x == 0;
    }

    public int o(String str) {
        if (str == null) {
            return 20;
        }
        return n.h().r(String.valueOf(str)).u;
    }

    public int p(String str) {
        if (str == null) {
            return -1;
        }
        return n.h().r(String.valueOf(str)).n;
    }

    public boolean b(int i) {
        return i != 0 && n.h().r(String.valueOf(i)).o == 1;
    }

    public boolean q(String str) {
        return str == null || n.h().r(String.valueOf(str)).f == 1;
    }

    public List<String> H() {
        if (this.G + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.H.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public List<String> I() {
        if (this.G + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.I.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public boolean J() {
        return this.F == 1;
    }

    public int c(int i) {
        return r(String.valueOf(i)).f1732b;
    }

    public int d(int i) {
        return r(String.valueOf(i)).j;
    }

    public int K() {
        return this.O;
    }

    public a r(String str) {
        a aVar = this.f1760a.get(str);
        return aVar == null ? u(str) : aVar;
    }

    private a u(String str) {
        return a.a().a(str).n(1).o(!this.d.contains(str) ? 1 : 0).p(2).q(1).r(1).s(100).t(0).v(1).m(3).l(-1).j(-1).i(2).k(-1).w(1).e(-1).a(-1).d(20).a((JSONArray) null);
    }

    public List<g> L() {
        return this.g;
    }

    public void s(String str) {
        this.d.add(str);
    }
}
