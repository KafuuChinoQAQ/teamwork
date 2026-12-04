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
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class j implements TTRewardVideoAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f1547b;
    private final AdSlot c;
    private TTRewardVideoAd.RewardAdInteractionListener d;
    private com.bytedance.sdk.openadsdk.downloadnew.core.a e;
    private boolean g;
    private String h;
    private TTAppDownloadListener i;
    private String j;
    private String l;
    private boolean f = true;
    private AtomicBoolean k = new AtomicBoolean(false);

    j(Context context, k kVar, AdSlot adSlot) {
        this.f1546a = context;
        this.f1547b = kVar;
        this.c = adSlot;
        if (getInteractionType() == 4) {
            this.e = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1546a, this.f1547b, "rewarded_video");
        }
        this.g = false;
        this.l = com.bytedance.sdk.openadsdk.utils.j.a(this.f1547b.hashCode() + this.f1547b.aa().toString());
    }

    public void a(String str) {
        if (this.k.get()) {
            return;
        }
        this.g = true;
        this.h = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setRewardAdInteractionListener(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.d = rewardAdInteractionListener;
        a(0);
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.e;
        if (aVar != null) {
            aVar.a(tTAppDownloadListener);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public int getInteractionType() {
        k kVar = this.f1547b;
        if (kVar == null) {
            return -1;
        }
        return kVar.y();
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void setShowDownLoadBar(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public int getRewardVideoAdType() {
        k kVar = this.f1547b;
        if (kVar == null) {
            return -1;
        }
        if (kVar.o() && this.f1547b.c() == 1) {
            return 2;
        }
        return (this.f1547b.o() && this.f1547b.c() == 0) ? 1 : 0;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void showRewardVideoAd(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            t.e("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            t.e("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
            throw new IllegalStateException("不能在子线程调用 TTRewardVideoAd.showRewardVideoAd");
        }
        if (this.k.get()) {
            return;
        }
        this.k.set(true);
        k kVar = this.f1547b;
        if (kVar == null || kVar.w() == null) {
            return;
        }
        Context contextA = activity == null ? this.f1546a : activity;
        if (contextA == null) {
            contextA = n.a();
        }
        if (this.f1547b.u() != null) {
            intent = new Intent(contextA, (Class<?>) TTRewardExpressVideoActivity.class);
        } else {
            intent = new Intent(contextA, (Class<?>) TTRewardVideoActivity.class);
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        intent.putExtra("reward_name", this.c.getRewardName());
        intent.putExtra("reward_amount", this.c.getRewardAmount());
        intent.putExtra("media_extra", this.c.getMediaExtra());
        intent.putExtra("user_id", this.c.getUserID());
        intent.putExtra("show_download_bar", this.f);
        intent.putExtra("orientation", this.c.getOrientation());
        if (!TextUtils.isEmpty(this.j)) {
            intent.putExtra("rit_scene", this.j);
        }
        if (this.g) {
            intent.putExtra("video_cache_url", this.h);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.f1547b.aa().toString());
            intent.putExtra("multi_process_meta_md5", this.l);
        } else {
            com.bytedance.sdk.openadsdk.core.t.a().g();
            com.bytedance.sdk.openadsdk.core.t.a().a(this.f1547b);
            com.bytedance.sdk.openadsdk.core.t.a().a(this.d);
            com.bytedance.sdk.openadsdk.core.t.a().a(this.e);
            this.d = null;
        }
        com.bytedance.sdk.openadsdk.utils.b.a(contextA, intent, new com.bytedance.sdk.openadsdk.utils.b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.j.1
            @Override // com.bytedance.sdk.openadsdk.utils.b.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.b.a
            public void a(Throwable th) {
                t.c("TTRewardVideoAdImpl", "show reward video error: ", th);
            }
        });
        if (TextUtils.isEmpty(this.f1547b.M())) {
            return;
        }
        try {
            String strOptString = new JSONObject(this.f1547b.M()).optString("rit", null);
            AdSlot adSlotB = g.a(this.f1546a).b(strOptString);
            g.a(this.f1546a).a(strOptString);
            if (adSlotB != null) {
                if (this.g && !TextUtils.isEmpty(this.h)) {
                    g.a(this.f1546a).b(adSlotB);
                } else {
                    g.a(this.f1546a).a(adSlotB);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1547b;
        if (kVar != null) {
            return kVar.U();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd
    public void showRewardVideoAd(Activity activity, TTAdConstant.RitScenes ritScenes, String str) {
        if (ritScenes == null) {
            t.e("TTRewardVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        if (ritScenes == TTAdConstant.RitScenes.CUSTOMIZE_SCENES) {
            this.j = str;
        } else {
            this.j = ritScenes.getScenesName();
        }
        showRewardVideoAd(activity);
    }

    private void a(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.j.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a aVarA = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(j.this.f1546a);
                    int i2 = i;
                    if (i2 != 0) {
                        if (i2 == 3 && j.this.i != null) {
                            com.bytedance.sdk.openadsdk.multipro.aidl.b.e eVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.e(j.this.i);
                            IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(aVarA.a(3));
                            if (iListenerManagerAsInterface != null) {
                                try {
                                    iListenerManagerAsInterface.registerTTAppDownloadListener(j.this.l, eVar);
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
                    if (j.this.d != null) {
                        t.b("MultiProcess", "start registerRewardVideoListener ! ");
                        com.bytedance.sdk.openadsdk.multipro.aidl.b.d dVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.d(j.this.d);
                        IListenerManager iListenerManagerAsInterface2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.f.asInterface(aVarA.a(0));
                        if (iListenerManagerAsInterface2 != null) {
                            try {
                                iListenerManagerAsInterface2.registerRewardVideoListener(j.this.l, dVar);
                                t.b("MultiProcess", "end registerRewardVideoListener ! ");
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
