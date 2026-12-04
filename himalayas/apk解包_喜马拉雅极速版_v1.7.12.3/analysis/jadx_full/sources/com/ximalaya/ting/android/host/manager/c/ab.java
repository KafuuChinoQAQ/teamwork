package com.ximalaya.ting.android.host.manager.c;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.activity.WelComeActivity;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.view.ad.AdClickPercentView;
import com.ximalaya.ting.android.host.view.ad.PlayVideoView;
import com.ximalaya.ting.android.host.view.other.GifView;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class ab implements z {
    public static long bYL = 0;
    public static boolean bYM = true;
    public static long bYN = 0;
    public static boolean bYh = true;
    public static boolean bYi = false;
    private Timer aVd;
    private AdClickPercentView bYA;
    private ImageView bYB;
    private TextView bYC;
    private FrameLayout bYD;
    private RelativeLayout bYE;
    private List<Advertis> bYF;
    private boolean bYG;
    private float bYJ;
    private float bYK;
    private WeakReference<WelComeActivity> bYk;
    private Advertis bYl;
    private List<Advertis> bYn;
    private Handler bYo;
    private Runnable bYp;
    private ImageView bYq;
    private TextView bYr;
    private View bYs;
    private GifView bYt;
    private PlayVideoView bYu;
    private View bYv;
    private ViewGroup bYw;
    private View bYx;
    private View bYy;
    private ImageView bYz;
    private com.c.a.a.b.b mNativeADDataRef;
    public boolean bYj = false;
    private long bYm = 0;
    private int countDown = Math.round(3.0f);
    private boolean bYH = false;
    private boolean bYI = false;

    static /* synthetic */ int p(ab abVar) {
        int i = abVar.countDown;
        abVar.countDown = i - 1;
        return i;
    }

    public ab(WelComeActivity welComeActivity) {
        if (welComeActivity == null) {
            return;
        }
        this.bYE = (RelativeLayout) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_welcome_lay);
        this.bYB = (ImageView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_bottom_ad);
        this.bYk = new WeakReference<>(welComeActivity);
        this.bYq = (ImageView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_ad_img);
        this.bYw = (ViewGroup) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_splash_container);
        this.bYr = (TextView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_count_down_text);
        this.bYs = welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_count_down_click_view);
        this.bYt = (GifView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_ad_gif);
        this.bYu = (PlayVideoView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_ad_video);
        this.bYv = welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_wifi_loaded_tag);
        this.bYx = welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.main_ad_logo);
        this.bYy = welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_video_bg);
        this.bYz = (ImageView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_video_sound_control);
        this.bYA = (AdClickPercentView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_ad_click_percent_view);
        this.bYC = (TextView) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_ad_img_hint);
        this.bYD = (FrameLayout) welComeActivity.findViewById(com.ximalaya.ting.android.host.a.e.host_welcome_csj_ad_lay);
        AdClickPercentView adClickPercentView = this.bYA;
        if (adClickPercentView != null) {
            adClickPercentView.setClickPercentCallBack(new AdClickPercentView.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.1
                @Override // com.ximalaya.ting.android.host.view.ad.AdClickPercentView.a
                public void C(float f, float f2) {
                    ab.this.bYJ = f;
                    ab.this.bYK = f2;
                }
            });
        }
        View view = this.bYs;
        if (view != null) {
            view.setOnClickListener(new AnonymousClass11());
            AutoTraceHelper.d(this.bYs, "");
        }
        ImageView imageView = this.bYq;
        if (imageView != null) {
            imageView.setOnClickListener(new AnonymousClass14());
            AutoTraceHelper.d(this.bYq, this.bYl);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.ab$11, reason: invalid class name */
    class AnonymousClass11 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WelComeAdManager.java", AnonymousClass11.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.WelComeAdManager$2", "android.view.View", "v", "", "void"), 211);
        }

        AnonymousClass11() {
        }

        static final void a(AnonymousClass11 anonymousClass11, View view, org.a.a.a aVar) throws Throwable {
            WelComeActivity welComeActivity = (WelComeActivity) ab.this.bYk.get();
            if (ab.this.bYl != null && welComeActivity != null && !welComeActivity.isFinishing()) {
                int showType = ab.this.getShowType();
                if (ab.this.bYJ == 0.0f || ab.this.bYK == 0.0f) {
                    ab.this.bYK = 0.8981481f;
                    ab.this.bYK = 0.048681542f;
                }
                CommonRequestM.statOnlineAd(a.a(MainApplication.getMyApplicationContext(), ab.this.bYl, new com.ximalaya.ting.android.host.model.ad.d.a("tingClose", "loading").xy(ab.this.bYJ, ab.this.bYK).showType(showType).build()));
            }
            ab.this.TE();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ac(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.c.ab$14, reason: invalid class name */
    class AnonymousClass14 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WelComeAdManager.java", AnonymousClass14.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.ad.WelComeAdManager$3", "android.view.View", "v", "", "void"), 237);
        }

        AnonymousClass14() {
        }

        static final void a(AnonymousClass14 anonymousClass14, View view, org.a.a.a aVar) throws Throwable {
            WelComeActivity welComeActivity;
            if (ab.this.bYl == null || ab.this.bYl.getClickType() == 2 || (welComeActivity = (WelComeActivity) ab.this.bYk.get()) == null || welComeActivity.isFinishing()) {
                return;
            }
            ab abVar = ab.this;
            if (!abVar.i(abVar.bYl) && ab.this.TL() && welComeActivity.isFinishing()) {
                return;
            }
            if (ab.this.bYl.getAdtype() == 4 && ab.this.mNativeADDataRef != null && ab.this.bYH) {
                a.c(welComeActivity, ab.this.bYl, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", "loading").xy(ab.this.bYJ, ab.this.bYK).build());
                ab.this.mNativeADDataRef.onClicked(ab.this.bYq);
                ab.this.Tz();
                ab.this.Ty();
                ab.this.bYj = true;
                return;
            }
            ab abVar2 = ab.this;
            if (abVar2.i(abVar2.bYl)) {
                return;
            }
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent("adLaunch", "", "");
            ab.this.dY(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new ad(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public static String hE(String str) {
        com.ximalaya.ting.android.routeservice.service.d.a aVar;
        if (TextUtils.isEmpty(com.ximalaya.ting.android.framework.c.h.bto) && (aVar = (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class)) != null) {
            com.ximalaya.ting.android.framework.c.h.bto = aVar.JL();
        }
        return com.ximalaya.ting.android.framework.c.h.bto + File.separator + com.ximalaya.ting.android.player.n.jr(str);
    }

    public static void hF(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.framework.g.k.fB(hE(str));
    }

    public static File hG(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(hE(str));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public void Tv() {
        a.bXg = !com.ximalaya.ting.android.opensdk.a.b.isDebug;
        this.bYI = false;
        Tw();
    }

    private void Tw() {
        Tx();
        if (com.ximalaya.ting.android.xmutil.f.fN(MainApplication.getMyApplicationContext())) {
            TA();
        } else {
            com.ximalaya.ting.android.host.manager.p.a.l(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.15
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    ab.this.TG();
                }
            });
        }
    }

    private void Tx() {
        Ty();
        if (this.aVd == null) {
            this.aVd = new Timer();
        }
        this.aVd.schedule(new TimerTask() { // from class: com.ximalaya.ting.android.host.manager.c.ab.16
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.16.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        WelComeActivity welComeActivity = (WelComeActivity) ab.this.bYk.get();
                        if (welComeActivity == null || welComeActivity.isFinishing()) {
                            return;
                        }
                        if (ab.this.bYl == null) {
                            ab.this.TG();
                        } else {
                            ab.this.TE();
                        }
                    }
                });
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ty() {
        Timer timer = this.aVd;
        if (timer != null) {
            timer.cancel();
            this.aVd.purge();
            this.aVd = null;
        }
    }

    private void kk(int i) {
        Tz();
        this.countDown = i;
        if (this.bYo == null) {
            this.bYo = new Handler(Looper.getMainLooper());
        }
        if (this.bYp == null) {
            this.bYp = new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.17
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    if (ab.this.countDown <= 0) {
                        if (ab.this.bYr != null) {
                            ab.this.bYr.setText(ab.this.getString(com.ximalaya.ting.android.host.a.h.host_wel_ad_over) + 1);
                        }
                        ab.this.TE();
                        return;
                    }
                    if (ab.this.bYr != null) {
                        ab.this.bYr.setText(ab.this.getString(com.ximalaya.ting.android.host.a.h.host_wel_ad_over) + ab.this.countDown);
                        ab.this.bYr.setVisibility(0);
                    }
                    ab.p(ab.this);
                    if (ab.this.bYo != null) {
                        ab.this.bYo.postDelayed(this, 1000L);
                    }
                }
            };
        }
        this.bYo.post(this.bYp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getString(int i) {
        try {
            WelComeActivity welComeActivity = this.bYk.get();
            return welComeActivity != null ? welComeActivity.getString(i) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tz() {
        Runnable runnable;
        Handler handler = this.bYo;
        if (handler == null || (runnable = this.bYp) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab(List<Advertis> list) {
        String strEk = com.ximalaya.ting.android.host.util.a.c.ek(MainApplication.getMyApplicationContext());
        for (Advertis advertis : list) {
            if (advertis.getLoadedUrls() == null) {
                return;
            }
            Iterator<String> it = advertis.getLoadedUrls().iterator();
            while (it.hasNext()) {
                CommonRequestM.pingInmobi(it.next(), strEk);
            }
        }
    }

    private void TA() {
        a(this);
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.18
            @Override // java.lang.Runnable
            public void run() {
                ab.this.TD();
            }
        });
    }

    private static void a(ab abVar) {
        if (abVar == null) {
            return;
        }
        com.ximalaya.ting.android.host.util.k.log("WelCome loadAd  1");
        final WeakReference weakReference = new WeakReference(abVar);
        HashMap map = new HashMap();
        map.put("appid", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        map.put("device", "android");
        map.put("name", "loading");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext()));
        map.put("userAgent", com.ximalaya.ting.android.host.util.a.c.ek(MainApplication.getMyApplicationContext()));
        map.put("androidId", dj(MainApplication.getMyApplicationContext()));
        map.put("network", com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext()).getName());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(MainApplication.getMyApplicationContext()) + "");
        com.ximalaya.ting.android.host.util.k.log("WelCome loadAd  2");
        b.getWelcomeAd(map, new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.ab.19
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Advertis> list) throws Throwable {
                ab abVar2;
                com.ximalaya.ting.android.host.util.k.log("WelCome loadAd  3");
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (abVar2 = (ab) weakReference2.get()) == null) {
                    return;
                }
                if (list == null || list.size() <= 0) {
                    abVar2.TE();
                    return;
                }
                abVar2.e(list, (List<Advertis>) abVar2.TD());
                com.ximalaya.ting.android.host.util.a.g.a(list, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.19.1
                    @Override // com.ximalaya.ting.android.host.util.a.g.a
                    public void hs(String str) {
                        com.ximalaya.ting.android.opensdk.util.m.fr(MainApplication.getMyApplicationContext()).av("loadingAd_list", str);
                    }
                });
                abVar2.ab(list);
                if (abVar2.bYl == null) {
                    abVar2.c(list, false);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) throws Throwable {
                ab abVar2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 == null || (abVar2 = (ab) weakReference2.get()) == null) {
                    return;
                }
                abVar2.TE();
            }
        });
    }

    private static String dj(Context context) {
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("key_welcome_ad_adnroidid");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strLI = com.ximalaya.ting.android.opensdk.util.d.lI(com.ximalaya.ting.android.framework.g.u.getAndroidId(context));
        com.ximalaya.ting.android.opensdk.util.m.fr(context).av("key_welcome_ad_adnroidid", strLI);
        return strLI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(List<Advertis> list, List<Advertis> list2) {
        if (list2 != null && list != null) {
            for (Advertis advertis : list2) {
                if (advertis != null) {
                    boolean zA = false;
                    boolean z = false;
                    for (Advertis advertis2 : list) {
                        if (advertis2 != null && TextUtils.equals(advertis2.getImageUrl(), advertis.getImageUrl()) && !com.ximalaya.ting.android.host.util.a.j.jK(advertis.getImageUrl())) {
                            z = true;
                        }
                    }
                    if (!z && !f(advertis)) {
                        if (advertis.getImageUrl() != null) {
                            com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).ff(advertis.getImageUrl());
                        }
                        if (advertis.getBgCover() != null) {
                            com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).ff(advertis.getBgCover());
                        }
                        if (advertis.getDynamicCover() != null) {
                            hF(advertis.getDynamicCover());
                        }
                        if (advertis.getVideoCover() != null) {
                            hF(advertis.getVideoCover());
                        }
                    } else {
                        Iterator<Advertis> it = list.iterator();
                        while (it.hasNext() && !(zA = a(it.next(), advertis))) {
                        }
                        if (!zA) {
                            list.add(advertis);
                        }
                    }
                }
            }
        }
        this.bYn = list;
    }

    private boolean a(Advertis advertis, Advertis advertis2) {
        if (advertis == advertis2) {
            return true;
        }
        return advertis != null && advertis2 != null && advertis.getAdid() == advertis2.getAdid() && advertis.getAdtype() == advertis2.getAdtype() && com.ximalaya.ting.android.host.util.a.j.equals(advertis.getImageUrl(), advertis2.getImageUrl()) && TextUtils.equals(advertis.getBgCover(), advertis2.getBgCover()) && TextUtils.equals(advertis.getVideoCover(), advertis2.getVideoCover()) && TextUtils.equals(advertis.getDynamicCover(), advertis2.getDynamicCover());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<Advertis> list, boolean z) throws Throwable {
        for (int i = 0; i != list.size(); i++) {
            if (f(list.get(i))) {
                this.bYl = list.get(i);
                break;
            } else {
                if (list.get(i).getAdtype() == 6) {
                    this.bYl = list.get(i);
                    break;
                }
            }
        }
        Advertis advertis = this.bYl;
        if (advertis == null) {
            return;
        }
        if (advertis.getAdtype() == 10014) {
            com.ximalaya.ting.android.host.util.k.log("WelCome loadAd  4");
            this.bYj = true;
            WelComeActivity welComeActivity = this.bYk.get();
            if (welComeActivity == null || welComeActivity.isFinishing()) {
                return;
            }
            Ty();
            new af().a(this);
            return;
        }
        if (this.bYl.getAdtype() == 6 && !z) {
            h(this.bYl);
            this.bYl = null;
            return;
        }
        if (this.bYl.getAdtype() == 8) {
            this.bYj = true;
            Ty();
            View view = this.bYs;
            if (view != null) {
                view.setOnClickListener(null);
                AutoTraceHelper.d(this.bYs, "");
            }
            WelComeActivity welComeActivity2 = this.bYk.get();
            if (welComeActivity2 == null || welComeActivity2.isFinishing()) {
                return;
            }
            new ae().a(welComeActivity2, this);
            return;
        }
        if (this.bYl.getAdtype() == 4) {
            this.bYj = true;
            Ty();
            com.c.a.a.b.a aVar = new com.c.a.a.b.a(MainApplication.getMyApplicationContext(), "1105972338", "6010122294407761", new com.c.a.a.b.a.InterfaceC0081a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.20
                @Override // com.c.a.a.b.a.InterfaceC0081a
                public void a(com.c.a.b.a.a aVar2) throws Throwable {
                    ab.this.TE();
                }
            });
            aVar.a(com.c.a.a.a.a.Inner);
            aVar.ga(10);
            return;
        }
        File fileHG = hG((this.bYl.getShowstyle() == 5 || this.bYl.getShowstyle() == 6) ? this.bYl.getDynamicCover() : this.bYl.getVideoCover());
        if (fileHG != null) {
            E(fileHG);
        } else {
            hH(this.bYl.getImageUrl());
        }
    }

    private void hH(String str) {
        a(str, (com.ximalaya.ting.android.framework.a.a) null);
    }

    private void a(String str, final com.ximalaya.ting.android.framework.a.a aVar) {
        com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).a(str, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.2
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str2, Bitmap bitmap) throws Throwable {
                if (bitmap == null) {
                    com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).ff(str2);
                }
                if (bitmap == null || ab.this.bYl == null) {
                    ab.this.TE();
                    return;
                }
                ab abVar = ab.this;
                abVar.e(abVar.bYl.getShowstyle(), ab.this.bYq);
                WelComeActivity welComeActivity = (WelComeActivity) ab.this.bYk.get();
                if (welComeActivity != null && !welComeActivity.isFinishing()) {
                    ab abVar2 = ab.this;
                    abVar2.a(bitmap, abVar2.bYl);
                }
                com.ximalaya.ting.android.framework.a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onReady();
                }
                ab.this.TB();
            }
        }, !i(this.bYl));
    }

    private void dk(View view) {
        AdClickPercentView adClickPercentView;
        if (view == null || (adClickPercentView = this.bYA) == null || !(adClickPercentView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        ((RelativeLayout.LayoutParams) this.bYA.getLayoutParams()).addRule(6, view.getId());
        ((RelativeLayout.LayoutParams) this.bYA.getLayoutParams()).addRule(8, view.getId());
        ((RelativeLayout.LayoutParams) this.bYA.getLayoutParams()).addRule(5, view.getId());
        ((RelativeLayout.LayoutParams) this.bYA.getLayoutParams()).addRule(7, view.getId());
    }

    private void E(File file) throws Throwable {
        View view;
        GifView gifView;
        Advertis advertis = this.bYl;
        if (advertis == null) {
            return;
        }
        if (advertis.getShowstyle() == 5 || this.bYl.getShowstyle() == 6) {
            e(this.bYl.getShowstyle(), this.bYt);
            GifView gifView2 = this.bYt;
            if (gifView2 != null) {
                gifView2.setFullImageView(true);
                this.bYt.setGifSource(file, this.bYl.getShowstyle() == 6 && this.bYB != null && (gifView = this.bYt) != null && (gifView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) ? new v() { // from class: com.ximalaya.ting.android.host.manager.c.ab.3
                    @Override // com.ximalaya.ting.android.host.manager.c.v
                    public void bP(int i, int i2) {
                        ab abVar = ab.this;
                        abVar.b(i, i2, abVar.bYt);
                    }
                } : null);
                this.bYt.setVisibility(0);
            }
            View view2 = this.bYv;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (this.bYl.getShowstyle() == 5 && (view = this.bYv) != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.addRule(8, com.ximalaya.ting.android.host.a.e.host_ad_gif);
                this.bYv.setLayoutParams(layoutParams);
            }
            dk(this.bYt);
            if (this.bYl.getShowstyle() == 5) {
                TH();
            }
            TB();
            return;
        }
        if (this.bYl.getShowstyle() == 9 || this.bYl.getShowstyle() == 10) {
            PlayVideoView playVideoView = this.bYu;
            if (playVideoView != null) {
                playVideoView.setVisibility(0);
            }
            ImageView imageView = this.bYq;
            if (imageView != null) {
                imageView.setBackgroundColor(android.support.v4.content.a.m(MainApplication.getMyApplicationContext(), com.ximalaya.ting.android.host.a.b.host_white));
            }
            e(this.bYl.getShowstyle(), this.bYu);
            if (this.bYl.getShowstyle() == 10) {
                com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).a(this.bYq, this.bYl.getBgCover(), -1, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.4
                    @Override // com.ximalaya.ting.android.framework.c.h.a
                    public void e(String str, Bitmap bitmap) {
                        ab abVar = ab.this;
                        abVar.a(bitmap, abVar.bYl);
                    }
                });
            }
            PlayVideoView playVideoView2 = this.bYu;
            if (playVideoView2 != null) {
                playVideoView2.setDataSource(file.getAbsolutePath(), (this.bYl.getVolume() * 1.0f) / 100.0f);
                this.bYu.setPlayStartCallBack(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.5
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() throws Throwable {
                        if (ab.this.bYv != null) {
                            ab.this.bYv.setVisibility(0);
                            if (ab.this.bYl.getShowstyle() == 10) {
                                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ab.this.bYv.getLayoutParams();
                                layoutParams2.addRule(12, 0);
                                layoutParams2.addRule(8, com.ximalaya.ting.android.host.a.e.main_ad_video);
                                ab.this.bYv.setLayoutParams(layoutParams2);
                            }
                        }
                        ab.this.TB();
                    }
                });
            }
            if (this.bYl.getShowstyle() == 9) {
                dk(this.bYu);
            } else if (this.bYl.getShowstyle() == 10) {
                dk(this.bYq);
            }
            if (this.bYl.getShowstyle() == 9) {
                TH();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        int iCn = com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext());
        RelativeLayout relativeLayout = this.bYE;
        if (relativeLayout != null && relativeLayout.getHeight() > 10) {
            iCn = this.bYE.getHeight();
        }
        int iCm = com.ximalaya.ting.android.framework.g.b.cm(MainApplication.getMyApplicationContext());
        int i3 = (int) (((iCm * 1.0f) / i) * i2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        int iD = iCn - com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 55.0f);
        int iD2 = com.ximalaya.ting.android.framework.g.b.d(BaseApplication.getMyApplicationContext(), 240.0f);
        if (iD <= i3) {
            i3 = iD;
        }
        layoutParams.width = iCm;
        layoutParams.height = i3;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
        view.setLayoutParams(layoutParams);
        ImageView imageView = this.bYB;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                if (iCn - i3 > iD2) {
                    layoutParams2.height = iD2;
                } else {
                    layoutParams2.height = -1;
                    ((RelativeLayout.LayoutParams) layoutParams2).addRule(3, view.getId());
                }
                this.bYB.setLayoutParams(layoutParams2);
                this.bYB.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TB() throws Throwable {
        Ty();
        this.bYm = System.currentTimeMillis();
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || welComeActivity.isFinishing()) {
            return;
        }
        TC();
    }

    private void TC() throws Throwable {
        Advertis advertis;
        ImageView imageView;
        GifView gifView;
        if (this.bYm != 0 && (advertis = this.bYl) != null) {
            long loadingShowTime = (advertis.getLoadingShowTime() >= 1000 ? this.bYl.getLoadingShowTime() : 5000L) - (System.currentTimeMillis() - this.bYm);
            if (loadingShowTime > 500 && (imageView = this.bYq) != null) {
                if (imageView.getDrawable() != null || (((gifView = this.bYt) != null && gifView.agG()) || this.bYu != null)) {
                    kk(Math.round(loadingShowTime / 1000.0f));
                } else {
                    TE();
                }
                Log.e("load", "finishAfterNetwork");
                a.b(MainApplication.getMyApplicationContext(), this.bYl, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingShow", "loading").showType(getShowType()).build());
                return;
            }
            TE();
            return;
        }
        TE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getShowType() {
        GifView gifView = this.bYt;
        if (gifView != null && gifView.agG()) {
            return 1;
        }
        PlayVideoView playVideoView = this.bYu;
        return (playVideoView == null || !playVideoView.agG()) ? 0 : 2;
    }

    private Advertis ac(List<Advertis> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Advertis advertis : list) {
            if (!i(advertis) && advertis.getAdtype() != 6 && f(advertis)) {
                arrayList.add(advertis);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Advertis) arrayList.get(0);
    }

    private boolean f(Advertis advertis) {
        return !g(advertis) && advertis.getStartAt() <= System.currentTimeMillis();
    }

    private boolean g(Advertis advertis) {
        return advertis.getEndAt() < System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized List<Advertis> TD() {
        List<Advertis> list;
        if (this.bYF != null) {
            return this.bYF;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(MainApplication.getMyApplicationContext()).getString("loadingAd_list");
        if (TextUtils.isEmpty(string)) {
            list = null;
        } else {
            try {
                list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.ab.6
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
                list = null;
            }
        }
        this.bYF = list;
        return list;
    }

    private void dX(boolean z) {
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || welComeActivity.isFinishing()) {
            return;
        }
        final Intent intent = new Intent(welComeActivity, (Class<?>) MainActivity.class);
        intent.setFlags(67108864);
        if (welComeActivity.getIntent() != null && welComeActivity.getIntent().getData() != null) {
            intent.setData(welComeActivity.getIntent().getData());
        }
        if (welComeActivity.getIntent() != null && "com.ximalaya.ting.android.launch_from_widget".equals(welComeActivity.getIntent().getAction())) {
            intent.putExtra("show_recommend_sound", true);
        }
        if (welComeActivity.getIntent() != null && welComeActivity.getIntent().getAction() != null && welComeActivity.getIntent().getAction().contains("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_START_PLAY")) {
            intent.setAction("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_START_PLAY");
        }
        if (z && this.bYl != null) {
            a.a(MainApplication.getMyApplicationContext(), this.bYl, new a.InterfaceC0230a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.7
                @Override // com.ximalaya.ting.android.host.manager.c.a.InterfaceC0230a
                public boolean a(Advertis advertis, String str) {
                    Bundle bundle = new Bundle();
                    bundle.putString("extra_url", str);
                    if (advertis != null) {
                        if (advertis.getIsInternal() != -1) {
                            intent.putExtra("is_external_url", advertis.getIsInternal() == 0);
                        }
                        if (advertis.isShareFlag()) {
                            a.a(intent, advertis.getShareData(), advertis.getIsInternal() == -1);
                        }
                        if (advertis.getAdtype() == 6) {
                            intent.putExtra("is_external_url", true);
                        }
                        intent.putExtra("is_landscape", advertis.isLandScape());
                    }
                    intent.putExtra(com.ximalaya.ting.android.host.util.b.c.cnF, bundle);
                    intent.putExtra(com.ximalaya.ting.android.host.util.b.c.cnD, WebActivity.class);
                    return false;
                }
            }, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", "loading").xy(this.bYJ, this.bYK).build());
        }
        p(intent);
    }

    public void dY(boolean z) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("WelcomeActivity_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = WelComeActivity start MainActivity");
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || welComeActivity.isFinishing()) {
            return;
        }
        if (welComeActivity.bEl) {
            dX(z);
        } else {
            dZ(z);
        }
    }

    private void p(Intent intent) {
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || welComeActivity.isFinishing()) {
            return;
        }
        try {
            welComeActivity.startActivity(intent);
            if (!this.bYG) {
                TJ();
            }
        } catch (Exception e) {
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.VIEW");
            intent2.setData(Uri.parse("iting://open"));
            intent2.addFlags(268435456);
            try {
                MainApplication.getMyApplicationContext().startActivity(intent2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            e.printStackTrace();
        }
        com.ximalaya.ting.android.host.manager.p.a.Xs().post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.8
            @Override // java.lang.Runnable
            public void run() {
                WelComeActivity welComeActivity2 = (WelComeActivity) ab.this.bYk.get();
                if (welComeActivity2 == null || welComeActivity2.isFinishing()) {
                    return;
                }
                welComeActivity2.finish();
            }
        });
    }

    private void dZ(boolean z) {
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || welComeActivity.isFinishing()) {
            return;
        }
        if (z) {
            a.c(MainApplication.getMyApplicationContext(), this.bYl, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", "loading").xy(this.bYJ, this.bYK).build());
        }
        com.ximalaya.ting.android.host.manager.p.a.Xs().post(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.9
            @Override // java.lang.Runnable
            public void run() {
                WelComeActivity welComeActivity2 = (WelComeActivity) ab.this.bYk.get();
                if (welComeActivity2 != null) {
                    welComeActivity2.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TE() throws Throwable {
        PlayVideoView playVideoView = this.bYu;
        if (playVideoView != null) {
            playVideoView.release();
        }
        Tz();
        Ty();
        WelComeActivity welComeActivity = this.bYk.get();
        if (welComeActivity == null || TL() || welComeActivity.isFinishing()) {
            return;
        }
        dY(false);
    }

    private void TF() {
        if (this.bYn != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Advertis advertis : this.bYn) {
                if (advertis != null) {
                    if (!com.ximalaya.ting.android.host.util.a.j.jK(advertis.getImageUrl())) {
                        hashSet.add(advertis.getImageUrl());
                    }
                    if (!com.ximalaya.ting.android.host.util.a.j.jK(advertis.getBgCover())) {
                        hashSet.add(advertis.getBgCover());
                    }
                    if (!TextUtils.isEmpty(advertis.getDynamicCover())) {
                        arrayList.add(advertis.getDynamicCover());
                    }
                    if (!TextUtils.isEmpty(advertis.getVideoCover())) {
                        arrayList.add(advertis.getVideoCover());
                    }
                }
            }
            if (!com.ximalaya.ting.android.host.util.a.l.c(arrayList) || !com.ximalaya.ting.android.host.util.a.l.c(hashSet)) {
                a(hashSet, arrayList);
            }
            this.bYn.clear();
        }
    }

    private static void a(Set<String> set, List<String> list) {
        a(set, list, (com.ximalaya.ting.android.framework.a.a) null);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.ximalaya.ting.android.host.manager.c.ab$10] */
    private static void a(Set<String> set, final List<String> list, final com.ximalaya.ting.android.framework.a.a aVar) {
        final Context myApplicationContext = MainApplication.getMyApplicationContext();
        if (!com.ximalaya.ting.android.host.util.a.l.c(set)) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                com.ximalaya.ting.android.framework.c.h.bZ(myApplicationContext).fc(it.next());
            }
        }
        if (!com.ximalaya.ting.android.xmutil.f.fO(myApplicationContext) || com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.c.ab.10
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                ArrayList arrayListLD = com.ximalaya.ting.android.opensdk.util.m.fr(myApplicationContext).lD("gif_imgs");
                if (!com.ximalaya.ting.android.host.util.a.l.c(arrayListLD)) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        int iIndexOf = arrayListLD.indexOf(list.get(size));
                        if (iIndexOf > 0) {
                            Collections.swap(arrayListLD, 0, iIndexOf);
                        } else {
                            arrayListLD.add(0, list.get(size));
                        }
                    }
                } else {
                    arrayListLD = new ArrayList();
                    arrayListLD.addAll(list);
                }
                for (String str : list) {
                    String strHE = ab.hE(str);
                    if (!new File(strHE).exists()) {
                        String str2 = strHE + ".temp";
                        try {
                            okhttp3.ac acVarD = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(new okhttp3.aa.a().ox(com.ximalaya.ting.android.opensdk.util.e.aK(myApplicationContext, str)).aDB());
                            if (acVarD.isSuccessful()) {
                                InputStream inputStreamByteStream = acVarD.aDE().byteStream();
                                com.ximalaya.ting.android.framework.g.k.fB(str2);
                                if (com.ximalaya.ting.android.framework.g.k.c(inputStreamByteStream, str2)) {
                                    new File(str2).renameTo(new File(strHE));
                                }
                            } else {
                                com.ximalaya.ting.android.framework.g.k.fB(str2);
                            }
                        } catch (Exception e) {
                            com.ximalaya.ting.android.framework.g.k.fB(str2);
                            e.printStackTrace();
                        }
                    }
                }
                com.ximalaya.ting.android.framework.a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onReady();
                }
                ab.e(myApplicationContext, arrayListLD);
                return null;
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i, View view) {
        if (view != null) {
            if (i == 5 || i == 9) {
                if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.bottomMargin = 0;
                    view.setLayoutParams(marginLayoutParams);
                }
                View view2 = this.bYx;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            if (i == 10 && (view instanceof PlayVideoView)) {
                int iTK = TK() / 2;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iTK);
                layoutParams.topMargin = iTK / 2;
                view.setLayoutParams(layoutParams);
                return;
            }
            if (i == 34) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -1;
                view.setLayoutParams(layoutParams2);
                View view3 = this.bYx;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
                return;
            }
            if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams2.bottomMargin = com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext()) - TK();
                view.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TG() throws Throwable {
        List<Advertis> listTD = TD();
        if (listTD != null) {
            this.bYl = ac(listTD);
            Advertis advertis = this.bYl;
            if (advertis != null) {
                File fileHG = hG((advertis.getShowstyle() == 5 || this.bYl.getShowstyle() == 6) ? this.bYl.getDynamicCover() : this.bYl.getVideoCover());
                if (fileHG != null) {
                    E(fileHG);
                    TB();
                    return;
                }
                Bitmap bitmapFg = com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).fg(this.bYl.getImageUrl());
                if (bitmapFg != null) {
                    a(bitmapFg, this.bYl);
                    TB();
                    return;
                } else {
                    TE();
                    return;
                }
            }
            TE();
            return;
        }
        TE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap, final Advertis advertis) {
        if (bitmap == null || this.bYq == null || bitmap.getHeight() == 0 || advertis == null) {
            return;
        }
        boolean z = i(this.bYl) || this.bYl.getShowstyle() == 34 || this.bYl.getShowstyle() == 9 || this.bYl.getShowstyle() == 5;
        int cmpType = advertis.getCmpType();
        if (cmpType == -1 || cmpType == -2) {
            if (cmpType == -1) {
                if (!z) {
                    int iCm = com.ximalaya.ting.android.framework.g.b.cm(MainApplication.getMyApplicationContext());
                    ViewGroup.LayoutParams layoutParams = this.bYq.getLayoutParams();
                    layoutParams.width = iCm;
                    int width = (int) (((iCm * 1.0f) / bitmap.getWidth()) * bitmap.getHeight());
                    int iTK = TK();
                    if (width > iTK) {
                        width = iTK;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext()) - width;
                    }
                    this.bYq.setLayoutParams(layoutParams);
                    this.bYq.setScaleType(ImageView.ScaleType.FIT_XY);
                } else {
                    TH();
                }
            } else if (!z) {
                int iCm2 = com.ximalaya.ting.android.framework.g.b.cm(MainApplication.getMyApplicationContext());
                ViewGroup.LayoutParams layoutParams2 = this.bYq.getLayoutParams();
                layoutParams2.width = iCm2;
                int width2 = (int) (((iCm2 * 1.0f) / bitmap.getWidth()) * bitmap.getHeight());
                int iTK2 = TK();
                if (width2 > iTK2) {
                    width2 = iTK2;
                }
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext()) - width2;
                }
                this.bYq.setLayoutParams(layoutParams2);
                this.bYq.setScaleType(ImageView.ScaleType.MATRIX);
                float width3 = layoutParams2.width / bitmap.getWidth();
                Matrix matrix = new Matrix();
                matrix.setScale(width3, width3);
                matrix.postTranslate(0.0f, 0.0f);
                this.bYq.setImageMatrix(matrix);
            } else {
                TH();
            }
        } else if (!z) {
            b(bitmap.getWidth(), bitmap.getHeight(), this.bYq);
            this.bYq.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            TH();
        }
        this.bYq.setImageBitmap(bitmap);
        this.bYq.setVisibility(0);
        if (cmpType == -1 || cmpType == -2) {
            ViewGroup.LayoutParams layoutParams3 = this.bYq.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && this.bYB != null) {
                int i = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
                if (i > 0) {
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.bYB.getLayoutParams();
                    layoutParams4.height = i;
                    this.bYB.setLayoutParams(layoutParams4);
                    this.bYB.setVisibility(0);
                } else {
                    this.bYB.setVisibility(4);
                }
            }
        }
        if (advertis.getShowstyle() != 25 || this.bYC == null) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.ab.12
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.xmutil.d.log("WelComeAdManager : beginShow 1");
                if (ab.this.bYk == null || ab.this.bYk.get() == null || !com.ximalaya.ting.android.host.util.a.l.Q((Activity) ab.this.bYk.get())) {
                    return;
                }
                ab.this.bYC.setText(advertis.getFloatingLayerGuideCopy());
                com.ximalaya.ting.android.xmutil.d.log("WelComeAdManager : beginShow 2");
                float fD = com.ximalaya.ting.android.framework.g.b.d(MainApplication.getMyApplicationContext(), MainApplication.getMyApplicationContext().getResources().getDimension(com.ximalaya.ting.android.host.a.c.host_welcome_ad_hint));
                ab.this.bYC.setTranslationY(fD);
                ab.this.bYC.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ab.this.bYC, "translationY", fD, 0.0f);
                objectAnimatorOfFloat.setDuration(240L);
                objectAnimatorOfFloat.start();
            }
        }, 120L);
    }

    private void TH() {
        if (this.bYq == null) {
            return;
        }
        if (this.bYl.getShowstyle() == 9 || this.bYl.getShowstyle() == 34 || this.bYl.getShowstyle() == 5) {
            ViewGroup.LayoutParams layoutParams = this.bYq.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            }
            this.bYq.setLayoutParams(layoutParams);
        }
        this.bYq.setBackgroundColor(android.support.v4.content.a.m(BaseApplication.getMyApplicationContext(), com.ximalaya.ting.android.host.a.b.host_white));
        this.bYq.setScaleType(ImageView.ScaleType.FIT_XY);
    }

    private void h(final Advertis advertis) {
        a.a("B4336F8A7CC55493", 720, 1014, "2", new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.ab.13
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Advertis> list) throws Throwable {
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (Advertis advertis2 : list) {
                    advertis2.setLinkUrl(advertis.getLinkUrl());
                    advertis2.setAdid(advertis.getAdid());
                    advertis2.setShareFlag(advertis.isShareFlag());
                    advertis2.setShareData(advertis.getShareData());
                    advertis2.setStartAt(advertis.getStartAt());
                    advertis2.setEndAt(advertis.getEndAt());
                    advertis2.setAdtype(advertis.getAdtype());
                }
                ab.this.c(list, true);
                ab abVar = ab.this;
                abVar.e(list, (List<Advertis>) abVar.TD());
                com.ximalaya.ting.android.host.util.a.g.a(list, new com.ximalaya.ting.android.host.util.a.g.a() { // from class: com.ximalaya.ting.android.host.manager.c.ab.13.1
                    @Override // com.ximalaya.ting.android.host.util.a.g.a
                    public void hs(String str) {
                        com.ximalaya.ting.android.opensdk.util.m.fr(MainApplication.getMyApplicationContext()).av("loadingAd_list", str);
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) throws Throwable {
                ab.this.TE();
            }
        });
    }

    private void hc() throws Throwable {
        if (this.bYj) {
            TE();
        } else {
            this.bYj = true;
        }
    }

    public void onResume() throws Throwable {
        this.bYG = true;
        if (i(this.bYl)) {
            if (this.bYj) {
                hc();
            }
            this.bYj = true;
        }
    }

    public boolean i(Advertis advertis) {
        if (advertis != null) {
            return advertis.getAdtype() == 4 || advertis.getAdtype() == 8 || advertis.getAdtype() == 10014;
        }
        return false;
    }

    public void TI() {
        TF();
        Tz();
        GifView gifView = this.bYt;
        if (gifView != null) {
            gifView.release();
        }
        PlayVideoView playVideoView = this.bYu;
        if (playVideoView != null) {
            playVideoView.release();
        }
        Ty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Context context, List<String> list) {
        if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        long jFC = 0;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jFC += com.ximalaya.ting.android.framework.g.k.fC(it.next());
        }
        if (((jFC * 1.0f) / 1024.0f) / 1024.0f > 25.0f && list.size() > 1) {
            for (int size = list.size() - 1; size > 0; size--) {
                com.ximalaya.ting.android.framework.g.k.fB(list.get(size));
            }
            list = list.subList(0, 1);
        }
        com.ximalaya.ting.android.opensdk.util.m.fr(context).c("gif_imgs", new ArrayList<>(list));
    }

    public static void TJ() {
        bYL = System.currentTimeMillis();
    }

    public static void E(Activity activity) {
        bYN = System.currentTimeMillis();
        if (activity != null && activity.getClass() == WelComeActivity.class) {
            bYi = true;
        } else {
            bYi = false;
        }
    }

    public static void onActivityResume(Activity activity) {
        if (activity == null) {
            return;
        }
        if (activity.getClass() == MainActivity.class && System.currentTimeMillis() - bYN > 500 && System.currentTimeMillis() - bYL > com.ximalaya.ting.android.configurecenter.d.Hu().getInt("ximalaya_lite", "wakeTime", 600) * 1000 && com.ximalaya.ting.android.host.util.c.c.ez(BaseApplication.getMyApplicationContext()) != -1 && !F(activity) && bYh && bYM) {
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                CommonRequestM.mobileResume(null, null);
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            if (activity.getIntent() != null && activity.getIntent().getData() != null && activity.getIntent().getData().toString().contains("iting")) {
                intent.setData(activity.getIntent().getData());
            } else {
                intent.putExtra("isInit", false);
            }
            intent.addFlags(65536);
            intent.setComponent(new ComponentName(BaseApplication.getMyApplicationContext(), (Class<?>) WelComeActivity.class));
            try {
                if (!activity.isFinishing()) {
                    activity.startActivity(intent);
                    bYi = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        bYh = true;
        bYM = true;
    }

    private static boolean F(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return false;
        }
        if (intent.hasExtra("intentGame")) {
            return intent.getBooleanExtra("intentGame", false);
        }
        if (intent.hasExtra("login_from_oauth_sdk")) {
            return intent.getBooleanExtra("login_from_oauth_sdk", false);
        }
        return false;
    }

    private int TK() {
        return com.ximalaya.ting.android.framework.g.b.cn(MainApplication.getMyApplicationContext()) - com.ximalaya.ting.android.framework.g.b.d(MainApplication.getMyApplicationContext(), 120.0f);
    }

    public boolean TL() {
        if (this.bYI) {
            return true;
        }
        this.bYI = true;
        return false;
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public ViewGroup Tq() {
        ViewGroup viewGroup;
        Advertis advertis = this.bYl;
        if (advertis != null && ((advertis.getShowstyle() == 9 || this.bYl.getShowstyle() == 34) && (viewGroup = this.bYw) != null)) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = 0;
            }
            this.bYD.setLayoutParams(layoutParams);
        }
        return this.bYD;
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public View Tr() {
        return this.bYs;
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void setCountDownTime(int i) {
        if (i == 0) {
            Advertis advertis = this.bYl;
            i = advertis != null ? advertis.getLoadingShowTime() / 1000 : 5;
        }
        if (i == 0) {
            i = 5;
        }
        kk(i);
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void Ts() throws Throwable {
        TE();
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void z(int i, String str) throws Throwable {
        TE();
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void kj(int i) throws Throwable {
        Tz();
        a.c(MainApplication.getMyApplicationContext(), this.bYl, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingClick", "loading").xy(this.bYJ, this.bYK).ignoreTarget(true).build());
        if (i == 3 || i == 6) {
            TE();
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void onAdShow() {
        a.b(MainApplication.getMyApplicationContext(), this.bYl, com.ximalaya.ting.android.host.model.ad.d.newBuilder("tingShow", "loading").showType(getShowType()).build());
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void onAdSkip() throws Throwable {
        hc();
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public void Tt() {
        ImageView imageView = this.bYB;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.c.z
    public boolean Tu() {
        WeakReference<WelComeActivity> weakReference = this.bYk;
        return weakReference == null || weakReference.get() == null || !com.ximalaya.ting.android.host.util.a.l.Q(this.bYk.get());
    }
}
