package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.coloros.mcssdk.mode.Message;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static com.bytedance.sdk.openadsdk.core.e.a a(JSONObject jSONObject, AdSlot adSlot) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.e.a aVar = new com.bytedance.sdk.openadsdk.core.e.a();
            aVar.a(jSONObject.optString("request_id"));
            aVar.a(jSONObject.optInt("ret"));
            aVar.b(jSONObject.optString(Message.MESSAGE));
            if (aVar.b() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    com.bytedance.sdk.openadsdk.core.e.k kVarB = b(jSONArrayOptJSONArray.optJSONObject(i), adSlot);
                    if (kVarB != null && a(kVarB)) {
                        aVar.a(kVarB);
                    }
                }
            }
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.e.k a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return b(jSONObject, null);
    }

    public static com.bytedance.sdk.openadsdk.core.e.k b(JSONObject jSONObject, AdSlot adSlot) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.k kVar = new com.bytedance.sdk.openadsdk.core.e.k();
        kVar.i(jSONObject.optInt("interaction_type"));
        kVar.c(jSONObject.optString("target_url"));
        kVar.h(jSONObject.optString("ad_id"));
        kVar.b(jSONObject.optString("source"));
        kVar.l(jSONObject.optInt("dislike_control", 0));
        kVar.h(jSONObject.optInt("play_bar_show_time", -200));
        kVar.a(jSONObject.optBoolean("is_playable"));
        kVar.b(jSONObject.optInt("playable_type", 0));
        kVar.a(jSONObject.optString("playable_style"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
        kVar.b(jSONObject.optBoolean("screenshot", false));
        kVar.f(jSONObject.optInt("play_bar_style", 0));
        kVar.j(jSONObject.optString("market_url", ""));
        kVar.d(jSONObject.optInt("video_adaptation", 0));
        kVar.c(jSONObject.optInt("feed_video_opentype", 0));
        if (jSONObjectOptJSONObject != null) {
            com.bytedance.sdk.openadsdk.core.e.j jVar = new com.bytedance.sdk.openadsdk.core.e.j();
            jVar.a(jSONObjectOptJSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
            jVar.b(jSONObjectOptJSONObject.optInt("height"));
            jVar.a(jSONObjectOptJSONObject.optInt("width"));
            kVar.a(jVar);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject2 != null) {
            com.bytedance.sdk.openadsdk.core.e.j jVar2 = new com.bytedance.sdk.openadsdk.core.e.j();
            jVar2.a(jSONObjectOptJSONObject2.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
            jVar2.b(jSONObjectOptJSONObject2.optInt("height"));
            jVar2.a(jSONObjectOptJSONObject2.optInt("width"));
            kVar.b(jVar2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                com.bytedance.sdk.openadsdk.core.e.j jVar3 = new com.bytedance.sdk.openadsdk.core.e.j();
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                jVar3.a(jSONObjectOptJSONObject3.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                jVar3.b(jSONObjectOptJSONObject3.optInt("height"));
                jVar3.a(jSONObjectOptJSONObject3.optInt("width"));
                kVar.c(jVar3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                kVar.E().add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                kVar.F().add(jSONArrayOptJSONArray3.optString(i3));
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject4 != null) {
            com.bytedance.sdk.openadsdk.core.e.d dVar = new com.bytedance.sdk.openadsdk.core.e.d();
            dVar.f1654a = jSONObjectOptJSONObject4.optBoolean("click_upper_content_area", true);
            dVar.f1655b = jSONObjectOptJSONObject4.optBoolean("click_upper_non_content_area", true);
            dVar.c = jSONObjectOptJSONObject4.optBoolean("click_lower_content_area", true);
            dVar.d = jSONObjectOptJSONObject4.optBoolean("click_lower_non_content_area", true);
            dVar.e = jSONObjectOptJSONObject4.optBoolean("click_button_area", true);
            dVar.f = jSONObjectOptJSONObject4.optBoolean("click_video_area", true);
            kVar.a(dVar);
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject5 != null) {
            kVar.a(b(jSONObjectOptJSONObject5));
        } else {
            kVar.a(adSlot);
        }
        kVar.g(jSONObject.optInt("intercept_flag", 0));
        kVar.d(jSONObject.optString(Oauth2AccessToken.KEY_PHONE_NUM));
        kVar.e(jSONObject.optString(Message.TITLE));
        kVar.f(jSONObject.optString(Message.DESCRIPTION));
        kVar.g(jSONObject.optString("button_text"));
        kVar.e(jSONObject.optInt("ad_logo", 1));
        kVar.i(jSONObject.optString("ext"));
        kVar.j(jSONObject.optInt("image_mode"));
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("app");
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("deep_link");
        kVar.a(d(jSONObjectOptJSONObject6));
        kVar.a(f(jSONObjectOptJSONObject7));
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                FilterWord filterWordC = c(jSONArrayOptJSONArray4.optJSONObject(i4));
                if (filterWordC != null && filterWordC.isValid()) {
                    kVar.a(filterWordC);
                }
            }
        }
        kVar.k(jSONObject.optInt("count_down"));
        kVar.a(jSONObject.optLong("expiration_time"));
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject8 != null) {
            kVar.a(g(jSONObjectOptJSONObject8));
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject9 != null) {
            kVar.a(e(jSONObjectOptJSONObject9));
        }
        kVar.a(h(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject10 != null) {
            com.bytedance.sdk.openadsdk.core.e.k.a aVar = new com.bytedance.sdk.openadsdk.core.e.k.a();
            aVar.b(jSONObjectOptJSONObject10.optString("id"));
            aVar.c(jSONObjectOptJSONObject10.optString("md5"));
            aVar.d(jSONObjectOptJSONObject10.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
            aVar.e(jSONObjectOptJSONObject10.optString("data"));
            aVar.f(jSONObjectOptJSONObject10.optString("diff_data"));
            aVar.g(jSONObjectOptJSONObject10.optString("dynamic_creative"));
            aVar.a(jSONObjectOptJSONObject10.optString(com.ximalaya.ting.android.hybridview.e.a.cHK));
            kVar.a(aVar);
        }
        kVar.a(jSONObject.optInt("if_block_lp", 0));
        return kVar;
    }

    private static AdSlot b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        int iOptInt5 = jSONObject.optInt("mOrientation", 2);
        int iOptInt6 = jSONObject.optInt("mNativeAdType", 0);
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setOrientation(iOptInt5).setNativeAdType(iOptInt6).setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay", false)).build();
    }

    private static FilterWord c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordC = c(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordC != null && filterWordC.isValid()) {
                        filterWord.addOption(filterWordC);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.e.b d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.b bVar = new com.bytedance.sdk.openadsdk.core.e.b();
        bVar.c(jSONObject.optString(ConstantCucc.APP_NAME));
        bVar.d(jSONObject.optString("package_name"));
        bVar.b(jSONObject.optString("download_url"));
        bVar.a(jSONObject.optInt("score", 4));
        bVar.b(jSONObject.optInt("comment_num", 6870));
        bVar.c(jSONObject.optInt("app_size", 0));
        bVar.a(jSONObject.optString("quick_app_url", ""));
        return bVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.g e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.g gVar = new com.bytedance.sdk.openadsdk.core.e.g();
        gVar.d(jSONObject.optInt("auto_open", 1));
        gVar.e(jSONObject.optInt("download_mode", 0));
        gVar.c(jSONObject.optInt("support_multiple", 0));
        gVar.f(jSONObject.optInt("auto_control", 0));
        gVar.b(jSONObject.optInt("download_type", -1));
        gVar.a(jSONObject.optInt("if_suspend_download", 1));
        return gVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.f f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.f fVar = new com.bytedance.sdk.openadsdk.core.e.f();
        fVar.a(jSONObject.optString("deeplink_url"));
        fVar.b(jSONObject.optString("fallback_url"));
        fVar.a(jSONObject.optInt("fallback_type"));
        return fVar;
    }

    private static com.bytedance.sdk.openadsdk.core.e.r g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.e.r rVar = new com.bytedance.sdk.openadsdk.core.e.r();
        rVar.a(jSONObject.optInt("cover_height"));
        rVar.b(jSONObject.optInt("cover_width"));
        rVar.a(jSONObject.optString(com.umeng.commonsdk.proguard.e.y));
        rVar.a(jSONObject.optLong("size"));
        rVar.a(jSONObject.optDouble("video_duration"));
        rVar.b(jSONObject.optString("cover_url"));
        rVar.c(jSONObject.optString("video_url"));
        rVar.d(jSONObject.optString("endcard"));
        rVar.e(jSONObject.optString("playable_download_url"));
        rVar.f(jSONObject.optString("file_hash"));
        return rVar;
    }

    private static Map<String, Object> h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    private static boolean a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        boolean z = kVar != null;
        if (TextUtils.isEmpty(kVar.J()) || kVar.J().length() <= 1 || !a(kVar.L())) {
            return false;
        }
        switch (kVar.y()) {
            case 2:
            case 3:
                if (TextUtils.isEmpty(kVar.B())) {
                    z = false;
                }
                break;
            case 4:
                if (!a(kVar.K())) {
                    z = false;
                }
                break;
            case 5:
                if (TextUtils.isEmpty(kVar.D())) {
                    z = false;
                }
                break;
        }
        if (!z) {
            return z;
        }
        int iN = kVar.N();
        switch (iN) {
            case 2:
            case 3:
            case 4:
                if (a(kVar.C())) {
                    return z;
                }
                return false;
            case 5:
                if (a(kVar.w())) {
                    return z;
                }
                return false;
            default:
                switch (iN) {
                    case 15:
                        if (a(kVar.w())) {
                            return false;
                        }
                        return z;
                    case 16:
                        if (a(kVar.C())) {
                            return false;
                        }
                        return z;
                    default:
                        return z;
                }
        }
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.f fVar) {
        if (fVar == null) {
            return true;
        }
        if (TextUtils.isEmpty(fVar.a()) || TextUtils.isEmpty(fVar.b())) {
            return false;
        }
        return fVar.c() == 1 || fVar.c() == 2;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.r rVar) {
        return (rVar == null || TextUtils.isEmpty(rVar.g()) || TextUtils.isEmpty(rVar.f())) ? false : true;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.b bVar) {
        return (bVar == null || TextUtils.isEmpty(bVar.b())) ? false : true;
    }

    private static boolean a(List<com.bytedance.sdk.openadsdk.core.e.j> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (com.bytedance.sdk.openadsdk.core.e.j jVar : list) {
            if (jVar == null || TextUtils.isEmpty(jVar.a())) {
                return false;
            }
        }
        return true;
    }
}
