package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f1963a = false;

    public static void a(boolean z) {
        f1963a = z;
    }

    public static boolean a(final Context context, final com.bytedance.sdk.openadsdk.core.e.k kVar, final int i, TTNativeAd tTNativeAd, TTNativeExpressAd tTNativeExpressAd, final String str, com.bytedance.sdk.openadsdk.downloadnew.core.a aVar, final boolean z) {
        String strB;
        if (context == null || kVar == null || i == -1) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.e.f fVarL = kVar.L();
        if (fVarL != null) {
            strB = fVarL.a();
            if (!TextUtils.isEmpty(strB)) {
                Uri uri = Uri.parse(fVarL.a());
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                if (ah.a(context, intent)) {
                    if (n.h().b()) {
                        ah.a(kVar, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    com.bytedance.sdk.openadsdk.utils.b.a(context, intent, new com.bytedance.sdk.openadsdk.utils.b.a() { // from class: com.bytedance.sdk.openadsdk.core.y.1
                        @Override // com.bytedance.sdk.openadsdk.utils.b.a
                        public void a() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.utils.b.a
                        public void a(Throwable th) {
                            if (n.h().b()) {
                                return;
                            }
                            y.a(context, kVar.B(), kVar, i, str, z);
                            com.bytedance.sdk.openadsdk.utils.t.c("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", th);
                        }
                    });
                    com.bytedance.sdk.openadsdk.c.d.p(context, kVar, str, "open_url_app", null);
                    com.bytedance.sdk.openadsdk.c.k.a().a(kVar, str);
                    return true;
                }
            }
            if (fVarL.c() != 2 || kVar.N() == 5 || kVar.N() == 15) {
                if (fVarL.c() == 1) {
                    strB = fVarL.b();
                } else {
                    strB = kVar.B();
                }
            } else if (aVar != null) {
                boolean zK = aVar.k();
                if (!zK && aVar.i() && aVar.a(z)) {
                    zK = true;
                }
                if (!zK && aVar.b(z)) {
                    zK = true;
                }
                boolean z2 = (zK || !aVar.j()) ? zK : true;
                com.bytedance.sdk.openadsdk.c.d.p(context, kVar, str, "open_fallback_url", null);
                return z2;
            }
            com.bytedance.sdk.openadsdk.c.d.p(context, kVar, str, "open_fallback_url", null);
        } else {
            strB = kVar.B();
        }
        if (TextUtils.isEmpty(strB) && !kVar.o()) {
            return false;
        }
        if (kVar.y() == 2) {
            if (!com.bytedance.sdk.openadsdk.utils.w.a(strB)) {
                return false;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(Uri.parse(strB));
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.utils.b.a(context, intent2, null);
            } catch (Exception unused) {
                return false;
            }
        } else {
            com.bytedance.sdk.openadsdk.utils.b.a(context, a(context, strB, kVar, i, tTNativeAd, tTNativeExpressAd, str, z), null);
            f1963a = false;
        }
        return true;
    }

    public static boolean a(Context context, String str, com.bytedance.sdk.openadsdk.core.e.k kVar, int i, String str2, boolean z) {
        try {
            context.startActivity(a(context, str, kVar, i, (TTNativeAd) null, (TTNativeExpressAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent a(Context context, String str, com.bytedance.sdk.openadsdk.core.e.k kVar, int i, TTNativeAd tTNativeAd, TTNativeExpressAd tTNativeExpressAd, String str2, boolean z) {
        Intent intent;
        if (kVar.o() && (tTNativeAd != null || tTNativeExpressAd != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", a(kVar, z));
            if (kVar.w() != null && !TextUtils.isEmpty(kVar.w().h())) {
                String strH = kVar.w().h();
                if (strH.contains("?")) {
                    str = strH + "&orientation=portrait";
                } else {
                    str = strH + "?orientation=portrait";
                }
            }
        } else {
            intent = ((tTNativeAd instanceof TTDrawFeedAd) || kVar.N() != 5 || f1963a) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageActivity.class);
        }
        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
        intent.putExtra("web_title", kVar.G());
        intent.putExtra("sdk_version", 2802);
        intent.putExtra("adid", kVar.J());
        intent.putExtra("log_extra", kVar.M());
        com.bytedance.sdk.openadsdk.multipro.b.a videoModel = null;
        intent.putExtra("icon_url", kVar.z() == null ? null : kVar.z().a());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, kVar.aa().toString());
        } else {
            t.a().g();
            t.a().a(kVar);
        }
        if (kVar.N() == 5) {
            if (tTNativeAd != null) {
                videoModel = tTNativeAd instanceof com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0075a ? ((com.bytedance.sdk.openadsdk.multipro.b.a.InterfaceC0075a) tTNativeAd).a() : null;
                if (videoModel != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, videoModel.a().toString());
                }
            }
            if (tTNativeExpressAd != null && (videoModel = tTNativeExpressAd.getVideoModel()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, videoModel.a().toString());
            }
            if (videoModel != null) {
                intent.putExtra("video_is_auto_play", videoModel.d);
                com.bytedance.sdk.openadsdk.utils.t.c("videoDataModel", "videoDataModel=" + videoModel.a().toString());
            }
        }
        return intent;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.e.k kVar, boolean z) {
        return z && kVar != null && kVar.y() == 4 && kVar.o();
    }
}
