package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class i implements TTFullScreenVideoAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f1542b;
    private final AdSlot c;
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener d;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a e;
    private boolean g;
    private String h;
    private TTAppDownloadListener i;
    private String j;
    private String m;
    private boolean f = true;
    private AtomicBoolean k = new AtomicBoolean(false);
    private boolean l = false;

    i(Context context, k kVar, AdSlot adSlot) {
        this.f1541a = context;
        this.f1542b = kVar;
        this.c = adSlot;
        if (getInteractionType() == 4) {
            this.e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1541a, this.f1542b, "fullscreen_interstitial_ad");
        }
        this.g = false;
        this.m = com.bytedance.sdk.openadsdk.utils.j.a(this.f1542b.hashCode() + this.f1542b.aa().toString());
    }

    public void a(boolean z) {
        this.l = z;
    }

    public void a(String str) {
        if (this.k.get()) {
            return;
        }
        this.g = true;
        this.h = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setFullScreenVideoAdInteractionListener(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.d = fullScreenVideoAdInteractionListener;
        a(1);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public int getInteractionType() {
        k kVar = this.f1542b;
        if (kVar == null) {
            return -1;
        }
        return kVar.y();
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            t.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            t.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("不能在子线程调用 TTFullScreenVideoAd.showFullScreenVideoAd");
        }
        if (this.k.get()) {
            return;
        }
        this.k.set(true);
        k kVar = this.f1542b;
        if (kVar == null || kVar.w() == null) {
            return;
        }
        Context contextA = activity == null ? this.f1541a : activity;
        if (contextA == null) {
            contextA = n.a();
        }
        if (this.f1542b.u() != null) {
            intent = new Intent(contextA, (Class<?>) TTFullScreenExpressVideoActivity.class);
        } else {
            intent = new Intent(contextA, (Class<?>) TTFullScreenVideoActivity.class);
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        intent.putExtra("show_download_bar", this.f);
        intent.putExtra("orientation", this.c.getOrientation());
        intent.putExtra("is_verity_playable", this.l);
        if (!TextUtils.isEmpty(this.j)) {
            intent.putExtra("rit_scene", this.j);
        }
        if (this.g) {
            intent.putExtra("video_cache_url", this.h);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.f1542b.aa().toString());
            intent.putExtra("multi_process_meta_md5", this.m);
        } else {
            com.bytedance.sdk.openadsdk.core.t.a().g();
            com.bytedance.sdk.openadsdk.core.t.a().a(this.f1542b);
            com.bytedance.sdk.openadsdk.core.t.a().a(this.d);
            com.bytedance.sdk.openadsdk.core.t.a().a(this.e);
            this.d = null;
        }
        com.bytedance.sdk.openadsdk.utils.b.a(contextA, intent, new com.bytedance.sdk.openadsdk.utils.b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.i.1
            @Override // com.bytedance.sdk.openadsdk.utils.b.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.b.a
            public void a(Throwable th) {
                t.c("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
            }
        });
        if (TextUtils.isEmpty(this.f1542b.M())) {
            return;
        }
        try {
            String strOptString = new JSONObject(this.f1542b.M()).optString("rit", null);
            AdSlot adSlotB = c.a(this.f1541a).b(strOptString);
            c.a(this.f1541a).a(strOptString);
            if (adSlotB != null) {
                if (this.g && !TextUtils.isEmpty(this.h)) {
                    c.a(this.f1541a).b(adSlotB);
                } else {
                    c.a(this.f1541a).a(adSlotB);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void showFullScreenVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str) {
        if (ritScenes == null) {
            t.e("TTFullScreenVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        if (ritScenes == TTAdConstant.RitScenes.CUSTOMIZE_SCENES) {
            this.j = str;
        } else {
            this.j = ritScenes.getScenesName();
        }
        showFullScreenVideoAd(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public void setShowDownLoadBar(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1542b;
        if (kVar != null) {
            return kVar.U();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd
    public int getFullVideoAdType() {
        k kVar = this.f1542b;
        if (kVar == null) {
            return -1;
        }
        if (kVar.o() && this.f1542b.c() == 1) {
            return 2;
        }
        return (this.f1542b.o() && this.f1542b.c() == 0) ? 1 : 0;
    }

    private void a(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.i.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a aVarA = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(i.this.f1541a);
                    int i2 = i;
                    if (i2 != 1) {
                        if (i2 == 3 && i.this.i != null) {
                            com.bytedance.sdk.openadsdk.multipro.aidl.b.e eVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.e(i.this.i);
                            IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(aVarA.a(3));
                            if (iListenerManagerAsInterface != null) {
                                try {
                                    iListenerManagerAsInterface.registerTTAppDownloadListener(i.this.m, eVar);
                                    return;
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (i.this.d != null) {
                        t.b("MultiProcess", "start registerFullScreenVideoListener ! ");
                        com.bytedance.sdk.openadsdk.multipro.aidl.b.c cVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.c(i.this.d);
                        IListenerManager iListenerManagerAsInterface2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.e.asInterface(aVarA.a(1));
                        if (iListenerManagerAsInterface2 != null) {
                            try {
                                iListenerManagerAsInterface2.registerFullVideoListener(i.this.m, cVar);
                                t.b("MultiProcess", "end registerFullScreenVideoListener ! ");
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }).start();
        }
    }
}
