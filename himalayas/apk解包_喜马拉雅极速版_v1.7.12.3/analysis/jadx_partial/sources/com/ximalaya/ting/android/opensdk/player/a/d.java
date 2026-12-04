package com.ximalaya.ting.android.opensdk.player.a;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.util.j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static volatile d cLw;
    private Runnable Gu;
    private Context cKH;
    private e cLB;
    private com.ximalaya.ting.android.opensdk.player.a.a cLC;
    private String cLE;
    private Handler cLI;
    private AdvertisList cLK;
    private long cLL;
    private com.ximalaya.ting.android.opensdk.player.a.b cLx;
    private com.ximalaya.ting.android.opensdk.player.a.c cLz;
    private long lastRequestTime;
    private static byte[] cfI = new byte[0];
    public static boolean cLF = false;
    public static boolean cLh = false;
    private List<String> cLy = new CopyOnWriteArrayList();
    private boolean cLA = false;
    private boolean cLD = false;
    private a cLG = new a() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.1
        @Override // com.ximalaya.ting.android.opensdk.player.a.d.a
        public boolean ams() throws Throwable {
            int duration;
            if (d.this.cLB != null && d.this.cLB.cMc != null && d.this.cLB.cMc.getAdvertisList() != null) {
                for (int i = 0; i < d.this.cLB.cMc.getAdvertisList().size(); i++) {
                    final Advertis advertis = d.this.cLB.cMc.getAdvertisList().get(i);
                    if (advertis.getSoundType() == 14 && !TextUtils.isEmpty(advertis.getSoundUrl()) && new File(d.this.lf(advertis.getSoundUrl())).exists() && advertis.getAnchorTimeRange() != null && (duration = XmPlayerService.anZ().getDuration() / 1000) == duration && duration == advertis.getAnchorTimeRange().getFrom() && d.this.cLL + 2000 < System.currentTimeMillis() && !advertis.getAnchorTimeRange().isPlaying()) {
                        d.this.cLA = true;
                        d.this.cLB.playIndex = i;
                        d.this.cLB.cMd = new InterfaceC0277d() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.1.1
                            @Override // com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d
                            public void fe(boolean z) throws Throwable {
                                if (XmPlayerService.anZ() != null) {
                                    XmPlayerService.anZ().anW();
                                }
                                advertis.getAnchorTimeRange().setPlaying(false);
                            }
                        };
                        advertis.getAnchorTimeRange().setPlaying(true);
                        d dVar = d.this;
                        dVar.a(dVar.cLB, i);
                        if (d.this.cLC != null) {
                            d.this.cLC.a(d.this.cLB);
                        }
                        d.this.amn();
                        return false;
                    }
                }
            }
            return true;
        }
    };
    private b cLH = new b() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.7
        @Override // com.ximalaya.ting.android.opensdk.player.a.d.b
        public boolean cp(int i, int i2) throws Throwable {
            int i3;
            if (d.this.cLB != null && d.this.cLB.cMc != null && d.this.cLB.cMc.getAdvertisList() != null) {
                for (int i4 = 0; i4 < d.this.cLB.cMc.getAdvertisList().size(); i4++) {
                    final Advertis advertis = d.this.cLB.cMc.getAdvertisList().get(i4);
                    if (advertis.getSoundType() == 14 && !TextUtils.isEmpty(advertis.getSoundUrl()) && new File(d.this.lf(advertis.getSoundUrl())).exists() && advertis.getAnchorTimeRange() != null && (i3 = i / 1000) != i2 / 1000) {
                        if (i3 == advertis.getAnchorTimeRange().getFrom() && d.this.cLL + 2000 < System.currentTimeMillis() && !advertis.getAnchorTimeRange().isPlaying()) {
                            d.this.cLA = true;
                            d.this.cLB.playIndex = i4;
                            final InterfaceC0277d interfaceC0277d = d.this.cLB.cMd;
                            d.this.cLB.cMd = new InterfaceC0277d() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.7.1
                                @Override // com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d
                                public void fe(boolean z) {
                                    interfaceC0277d.fe(z);
                                    advertis.getAnchorTimeRange().setPlaying(false);
                                    d.this.cLB.cMd = interfaceC0277d;
                                }
                            };
                            advertis.getAnchorTimeRange().setPlaying(true);
                            d dVar = d.this;
                            dVar.a(dVar.cLB, i4);
                            if (d.this.cLC != null) {
                                d.this.cLC.a(d.this.cLB);
                            }
                            d.this.amn();
                            return true;
                        }
                        if (i3 >= advertis.getAnchorTimeRange().getFrom() - 2 && i3 < advertis.getAnchorTimeRange().getFrom()) {
                            d.this.amm();
                        }
                    }
                }
            }
            return false;
        }
    };
    private long cLJ = -1;
    private Map<String, List<com.ximalaya.ting.android.opensdk.b.c<String>>> bNJ = new ConcurrentHashMap();

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        boolean ams();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        boolean cp(int i, int i2);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
        boolean amt();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.player.a.d$d, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0277d {
        void fe(boolean z);
    }

    private int mj(int i) {
        if (i == 3 || i == 2) {
            return 2;
        }
        return i;
    }

    public static d eU(Context context) {
        if (cLw == null) {
            synchronized (cfI) {
                if (cLw == null) {
                    cLw = new d(context);
                    eV(context);
                }
            }
        }
        return cLw;
    }

    private static void eV(Context context) {
        String str;
        if (context == null) {
            return;
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str = Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + "/files/ads";
        } else {
            str = context.getFilesDir().getPath() + "/ads";
        }
        try {
            com.ximalaya.ting.android.opensdk.util.e.I(new File(str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void ld(String str) {
        com.ximalaya.ting.android.xmutil.d.logToSd("XmAdsManager ==  2 " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.cLC = (com.ximalaya.ting.android.opensdk.player.a.a) Class.forName(str).getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            com.ximalaya.ting.android.xmutil.d.logToSd("XmAdsManager ==  3 " + this.cLC);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(com.ximalaya.ting.android.opensdk.player.a.a aVar) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("XmAdsManager -==  1 " + aVar);
        this.cLC = aVar;
    }

    public com.ximalaya.ting.android.opensdk.player.a.c amd() {
        return this.cLz;
    }

    public void release() {
        com.ximalaya.ting.android.opensdk.player.a.c cVar = this.cLz;
        if (cVar != null) {
            cVar.amc();
        }
        e eVar = this.cLB;
        if (eVar != null) {
            eVar.cancel = true;
        }
        this.cLA = false;
        this.cLz = null;
        this.cLB = null;
        this.cLx = null;
    }

    public boolean ame() {
        com.ximalaya.ting.android.opensdk.player.a.c cVar = this.cLz;
        return cVar != null && cVar.isPlaying();
    }

    public void amf() {
        if (this.cLz != null) {
            com.ximalaya.ting.android.xmutil.d.logToSd("playAd 0:" + System.currentTimeMillis());
            this.cLz.ama();
            Advertis advertis = this.cLz.getAdvertis();
            if (advertis != null) {
                advertis.setAdSoundTime(this.cLz.getDuration());
                com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
                if (bVar != null) {
                    bVar.a(advertis, 0);
                }
            }
        }
    }

    public void amg() {
        com.ximalaya.ting.android.opensdk.player.a.c cVar = this.cLz;
        if (cVar != null) {
            cVar.amb();
        }
    }

    public boolean amh() {
        return this.cLA;
    }

    public void c(com.ximalaya.ting.android.opensdk.player.a.b bVar) {
        this.cLx = bVar;
    }

    public void cn(int i, int i2) {
        e eVar = this.cLB;
        if (eVar != null) {
            eVar.cMh = true;
            eVar.breakPoint = i;
            eVar.adDuration = i2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class e {
        public int adDuration;
        public int breakPoint;
        public AdvertisList cMc;
        public InterfaceC0277d cMd;
        public InterfaceC0277d cMe;
        public c cMf;
        public boolean cancel;
        public Track track;
        public int playIndex = 0;
        public boolean cMg = false;
        public boolean cMh = false;

        public e() {
        }
    }

    private void ami() {
        if (XmPlayerService.anZ() != null) {
            XmPlayerService.anZ().a(this.cLH);
        }
    }

    private void amj() {
        if (XmPlayerService.anZ() != null) {
            XmPlayerService.anZ().a(this.cLG);
        }
    }

    private void amk() {
        if (XmPlayerService.anZ() != null) {
            amn();
            XmPlayerService.anZ().a((b) null);
        }
    }

    private void aml() {
        if (XmPlayerService.anZ() != null) {
            XmPlayerService.anZ().a((a) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void amm() {
        if (this.cLI == null) {
            this.cLI = new Handler(Looper.getMainLooper());
            this.Gu = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.8
                private int cLV;

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    int iAmP = XmPlayerService.anZ().amP();
                    if (this.cLV != iAmP) {
                        this.cLV = iAmP;
                        if (d.this.cLH != null && d.this.cLH.cp(iAmP, XmPlayerService.anZ().getDuration())) {
                            XmPlayerService.anZ().aor();
                        }
                    }
                    if (d.this.cLI != null) {
                        d.this.cLI.removeCallbacks(d.this.Gu);
                        d.this.cLI.postDelayed(d.this.Gu, 200L);
                    }
                }
            };
            this.cLI.postDelayed(this.Gu, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void amn() {
        Handler handler = this.cLI;
        if (handler != null) {
            handler.removeCallbacks(this.Gu);
            this.Gu = null;
            this.cLI = null;
        }
    }

    public void a(Track track, int i, InterfaceC0277d interfaceC0277d, boolean z) {
        com.ximalaya.ting.android.xmutil.d.logToSd("playAds " + System.currentTimeMillis());
        if (!z) {
            amo();
            this.cLA = true;
        }
        e eVar = new e();
        eVar.track = track;
        eVar.cMd = interfaceC0277d;
        this.cLB = eVar;
        this.cLD = z;
        amk();
        aml();
        a(this.cLB, i, z);
    }

    public synchronized void amo() {
        com.ximalaya.ting.android.xmutil.d.logToSd("stopCurrentAdPlay = " + Log.getStackTraceString(new Throwable()) + "  " + System.currentTimeMillis());
        if (this.cLB != null) {
            if (!this.cLB.cMg && ((this.cLz != null && this.cLz.alY()) || (this.cLB.cMh && this.cLB.adDuration > 0))) {
                if (!this.cLB.cMh) {
                    this.cLB.breakPoint = this.cLz.alX();
                    this.cLB.adDuration = this.cLz.getDuration();
                }
                this.cLB.cMg = true;
                this.cLC.a(this.cLB);
            }
            this.cLB.cancel = true;
            this.cLB.cMd = null;
            this.cLB.cMe = null;
            this.cLB.cMf = null;
            this.cLB.playIndex = 0;
            if (XmPlayerService.anZ() != null) {
                XmPlayerService.anZ().a((c) null);
            }
            amk();
            aml();
        }
        if (this.cLz != null) {
            this.cLz.amc();
        }
        this.cLA = false;
    }

    private d(Context context) {
        this.cKH = context.getApplicationContext();
        amp();
    }

    private void amp() {
        File file = new File(com.ximalaya.ting.android.opensdk.util.e.aJ(this.cKH, ""));
        if (!file.exists()) {
            file.mkdirs();
        }
        String[] list = file.list();
        if (list == null || list.length == 0) {
            return;
        }
        this.cLy.clear();
        this.cLy.addAll(Arrays.asList(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean le(String str) {
        File file = new File(com.ximalaya.ting.android.opensdk.util.e.aJ(this.cKH, str));
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    public synchronized void a(PlayableModel playableModel, int i) {
        com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 0:" + System.currentTimeMillis());
        int iMj = mj(i);
        if (this.cLC != null && playableModel != null && XmPlayerService.anZ() != null) {
            com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 1:" + System.currentTimeMillis());
            if (this.cLJ == playableModel.getDataId()) {
                return;
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 2:" + System.currentTimeMillis());
            if ("track".equals(playableModel.getKind())) {
                com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 3:" + System.currentTimeMillis());
                this.cLJ = playableModel.getDataId();
                this.cLK = null;
                this.lastRequestTime = System.currentTimeMillis();
                HashMap map = new HashMap();
                map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + playableModel.getDataId());
                map.put("mode", XmPlayerService.anZ().aog() ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "1");
                map.put("playMethod", String.valueOf(iMj));
                map.put(Advertis.FIELD_DURING_PLAY, Bugly.SDK_IS_DEV);
                final long j = this.cLJ;
                this.cLC.c(map, new com.ximalaya.ting.android.opensdk.b.c<AdvertisList>() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.9
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(AdvertisList advertisList) throws Throwable {
                        com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 4:" + System.currentTimeMillis());
                        if (d.this.cLJ != j) {
                            return;
                        }
                        d.this.cLK = advertisList;
                        if (advertisList == null || advertisList.getAdvertisList() == null || advertisList.getAdvertisList().size() <= 0) {
                            return;
                        }
                        String soundUrl = advertisList.getAdvertisList().get(0).getSoundUrl();
                        if (TextUtils.isEmpty(soundUrl)) {
                            return;
                        }
                        if (d.this.cLy.contains(com.ximalaya.ting.android.opensdk.util.d.lG(soundUrl) + d.lg(soundUrl))) {
                            return;
                        }
                        d.this.lh(soundUrl);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i2, String str) throws Throwable {
                        com.ximalaya.ting.android.xmutil.d.logToSd("onlyGetAdsInfo 5:" + System.currentTimeMillis());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lf(String str) {
        return com.ximalaya.ting.android.opensdk.util.e.aJ(this.cKH, com.ximalaya.ting.android.opensdk.util.d.lG(str) + lg(str));
    }

    private synchronized void a(final e eVar, int i, boolean z) {
        int iMj = mj(i);
        if (this.cLx != null && !z) {
            this.cLx.Ne();
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 0:" + System.currentTimeMillis());
        if (this.cLC == null) {
            this.cLA = false;
            a(true, eVar, true);
            com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 1:" + System.currentTimeMillis());
            return;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 2:" + System.currentTimeMillis());
        if (eVar.track.getDataId() == this.cLJ && this.cLK != null && System.currentTimeMillis() - this.lastRequestTime < 40000) {
            a(this.cLK, eVar);
            this.cLK = null;
            this.cLJ = -1L;
            com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 3:" + System.currentTimeMillis());
            return;
        }
        HashMap map = new HashMap();
        if ("track".equals(eVar.track.getKind())) {
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, "" + eVar.track.getDataId());
        } else {
            map.put("radioId", "" + eVar.track.getRadioId());
            map.put("scheduleId", "" + eVar.track.getDataId());
        }
        if (XmPlayerService.anZ() != null) {
            map.put("mode", XmPlayerService.anZ().aog() ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : "1");
        } else {
            map.put("mode", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        }
        map.put("playMethod", String.valueOf(iMj));
        map.put(Advertis.FIELD_DURING_PLAY, z + "");
        this.cLC.hB(this.cLE);
        com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 4:" + System.currentTimeMillis());
        this.cLE = this.cLC.c(map, new com.ximalaya.ting.android.opensdk.b.c<AdvertisList>() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.10
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AdvertisList advertisList) throws Throwable {
                com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 5:" + System.currentTimeMillis());
                d.this.a(advertisList, eVar);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i2, String str) throws Throwable {
                com.ximalaya.ting.android.xmutil.d.logToSd("getAdsInfoAndPlay 6:" + System.currentTimeMillis());
                if (eVar == d.this.cLB) {
                    d.this.cLA = false;
                }
                d.this.a(true, eVar, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdvertisList advertisList, e eVar) throws Throwable {
        boolean zA = a(eVar.cancel, eVar, false);
        com.ximalaya.ting.android.xmutil.d.logToSd("dataReceiver 1:" + System.currentTimeMillis());
        if (zA) {
            com.ximalaya.ting.android.xmutil.d.logToSd("dataReceiver 2:" + System.currentTimeMillis());
            return;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("dataReceiver 3:" + System.currentTimeMillis());
        com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
        if (bVar != null) {
            bVar.a(advertisList);
        }
        if (advertisList == null || advertisList.getRet() != 0 || advertisList.getAdvertisList() == null || advertisList.getAdvertisList().size() == 0 || advertisList.getAdvertisList().get(0) == null) {
            this.cLA = false;
            a(true, eVar, true);
            com.ximalaya.ting.android.xmutil.d.logToSd("dataReceiver 4:" + System.currentTimeMillis());
            return;
        }
        eVar.cMc = advertisList;
        Advertis advertis = advertisList.getAdvertisList().get(0);
        if (advertis.getSoundType() == 14 && advertis.getAnchorTimeRange() != null && advertis.getAnchorTimeRange().getFrom() != 0) {
            for (Advertis advertis2 : advertisList.getAdvertisList()) {
                if (advertis2.getSoundType() == 14 && !TextUtils.isEmpty(advertis2.getSoundUrl())) {
                    ami();
                    amj();
                    lh(advertis2.getSoundUrl());
                }
            }
            this.cLA = false;
            a(true, eVar, true);
            return;
        }
        boolean z = (advertis.getSoundType() == 11 || advertis.getSoundType() == 1011) ? false : true;
        if (!advertis.isDuringPlay()) {
            b(eVar);
            if (!cLF && ((advertis.getSoundType() == 11 || advertis.getSoundType() == 1011) && TextUtils.isEmpty(advertis.getSoundUrl()))) {
                co(0, 0);
            }
            if (!cLF && ((advertis.getSoundType() == 11 || advertis.getSoundType() == 1011) && !TextUtils.isEmpty(advertis.getSoundUrl()))) {
                z = true;
            }
        } else {
            com.ximalaya.ting.android.opensdk.player.a.b bVar2 = this.cLx;
            if (bVar2 != null) {
                bVar2.Nh();
            }
            this.cLA = false;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("dataReceiver 5:" + System.currentTimeMillis());
        if (z) {
            this.cLC.a(eVar);
        }
    }

    public void fd(boolean z) {
        e eVar = this.cLB;
        if (eVar != null) {
            if (eVar.cMd != null) {
                this.cLB.cMd.fe(z);
            }
            amo();
            com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
            if (bVar != null) {
                bVar.Nh();
            }
        }
    }

    public void co(int i, int i2) {
        e eVar = this.cLB;
        if (eVar != null) {
            if (eVar.cMe != null) {
                this.cLB.cMe.fe(true);
            }
            this.cLA = false;
            if (c(this.cLB) < 0) {
                if (i2 != 0) {
                    e eVar2 = this.cLB;
                    eVar2.adDuration = i2;
                    eVar2.breakPoint = i;
                    eVar2.cMh = true;
                }
                amo();
            } else {
                e eVar3 = this.cLB;
                eVar3.cMd = eVar3.cMe;
                this.cLB.cMe = null;
            }
            com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
            if (bVar != null) {
                bVar.Nh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(boolean z, e eVar, boolean z2) {
        com.ximalaya.ting.android.xmutil.d.logToSd("exitPlayAds cancel:" + z + " task:" + eVar.track.toString() + " result:" + z2 + "  time:" + System.currentTimeMillis());
        if (!z) {
            return false;
        }
        if (eVar != null && eVar == this.cLB) {
            if (this.cLx != null) {
                com.ximalaya.ting.android.xmutil.d.logToSd("exitPlayAds 0");
                this.cLx.Nh();
            }
            if (eVar.cMd != null) {
                com.ximalaya.ting.android.xmutil.d.logToSd("exitPlayAds 1");
                eVar.cMd.fe(z2);
            }
        }
        return true;
    }

    private void b(final e eVar) throws Throwable {
        boolean z;
        boolean z2;
        Advertis advertis;
        com.ximalaya.ting.android.xmutil.d.logToSd("downloadAndPlayAds 0:" + System.currentTimeMillis());
        if (a(eVar.cancel, eVar, false)) {
            com.ximalaya.ting.android.xmutil.d.logToSd("downloadAndPlayAds 1:" + System.currentTimeMillis());
            return;
        }
        final int iC = c(eVar);
        boolean z3 = !TextUtils.isEmpty(eVar.cMc.getAdvertisList().get(0).getSoundUrl());
        if (iC > 0) {
            z = !TextUtils.isEmpty(eVar.cMc.getAdvertisList().get(0).getSoundUrl());
            z2 = true;
        } else if (iC == 0) {
            z2 = false;
            z = false;
        } else {
            z = z3;
            z2 = true;
        }
        if (iC >= 0 && (advertis = eVar.cMc.getAdvertisList().get(iC)) != null) {
            final String soundUrl = advertis.getSoundUrl();
            final String strLf = lf(soundUrl);
            eVar.cMf = new c() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.11
                @Override // com.ximalaya.ting.android.opensdk.player.a.d.c
                public boolean amt() throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("口播冠名广告 回调  ==  onPlayStart" + eVar.cancel + "   " + new File(strLf).exists());
                    if (!new File(strLf).exists() || eVar.cancel) {
                        return false;
                    }
                    if (XmPlayerService.anZ() != null) {
                        XmPlayerService.anZ().aor();
                        XmPlayerService.anZ().a((c) null);
                    }
                    d.this.cLA = true;
                    d.this.a(eVar, strLf, true, iC);
                    if (d.this.cLC != null) {
                        e eVar2 = eVar;
                        eVar2.playIndex = iC;
                        eVar2.cMg = false;
                        d.this.cLC.a(eVar);
                    }
                    return true;
                }
            };
            if (!new File(strLf).exists()) {
                final boolean z4 = z2;
                final boolean z5 = z;
                final com.ximalaya.ting.android.opensdk.b.c<String> cVar = new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.12
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str) {
                        if (d.this.cLy.size() > 15) {
                            d dVar = d.this;
                            dVar.le((String) dVar.cLy.remove(0));
                        }
                        d.this.cLy.add(str);
                        if ((iC == 0 || (z4 && !z5)) && !eVar.cancel) {
                            if (XmPlayerService.anZ() != null) {
                                XmPlayerService.anZ().a(eVar.cMf);
                            }
                            d.this.cLA = false;
                            d.this.a(true, eVar, true);
                        }
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                        if (iC == 0 || (z4 && !z5)) {
                            d.this.cLA = false;
                            d.this.a(true, eVar, true);
                        }
                    }
                };
                j.execute(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.13
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        d.this.b(soundUrl, (com.ximalaya.ting.android.opensdk.b.c<String>) cVar);
                    }
                });
                if (iC == 0) {
                    return;
                }
                if (z2 && !z) {
                    return;
                }
            } else if (iC == 0 || (z2 && !z)) {
                if (XmPlayerService.anZ() != null) {
                    XmPlayerService.anZ().a(eVar.cMf);
                }
                this.cLA = false;
                a(true, eVar, true);
                return;
            }
        }
        if (z2) {
            Advertis advertis2 = eVar.cMc.getAdvertisList().get(0);
            boolean z6 = (advertis2.getSoundType() == 11 || advertis2.getSoundType() == 1011) && !TextUtils.isEmpty(advertis2.getDynamicImage()) && cLF;
            if (z6) {
                eVar.cMe = eVar.cMd;
                eVar.cMd = null;
            }
            if (!z && !z6) {
                this.cLA = false;
                if (iC >= 0 && XmPlayerService.anZ() != null) {
                    XmPlayerService.anZ().a(eVar.cMf);
                }
                a(true, eVar, true);
                com.ximalaya.ting.android.xmutil.d.logToSd("downloadAndPlayAds 2:" + System.currentTimeMillis());
                return;
            }
            if (z && !z6) {
                b(eVar, iC);
            }
            if (!z6 || iC < 0 || XmPlayerService.anZ() == null) {
                return;
            }
            XmPlayerService.anZ().a(eVar.cMf);
        }
    }

    private int c(e eVar) {
        if (eVar == null || eVar.cMc == null || eVar.cMc.getAdvertisList() == null || eVar.cMc.getAdvertisList().size() == 0) {
            return -1;
        }
        List<Advertis> advertisList = eVar.cMc.getAdvertisList();
        for (int i = 0; i < advertisList.size(); i++) {
            Advertis advertis = advertisList.get(i);
            if (advertis != null && advertis.isWordOfMouth() && !TextUtils.isEmpty(advertis.getSoundUrl())) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lg(String str) {
        if (TextUtils.isEmpty(str) || !str.contains(".")) {
            return null;
        }
        return str.substring(str.lastIndexOf("."), str.length());
    }

    private void a(e eVar, boolean z, int i) throws Throwable {
        a(eVar, z, i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, int i) throws Throwable {
        a(eVar, false, -1, i);
    }

    private void a(final e eVar, final boolean z, final int i, int i2) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 0:" + System.currentTimeMillis());
        if (a(eVar.cancel, eVar, false)) {
            com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
            if (bVar != null) {
                bVar.Ng();
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 1:" + System.currentTimeMillis());
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a.c cVar = this.cLz;
        if (cVar != null) {
            cVar.amc();
        } else {
            this.cLz = new com.ximalaya.ting.android.opensdk.player.a.c();
        }
        this.cLz.a(new com.ximalaya.ting.android.opensdk.player.a.c.a() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.14
            @Override // com.ximalaya.ting.android.opensdk.player.a.c.a
            public void onComplete() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.a.c.a
            public void onPause() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.a.c.a
            public void onStart() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.a.c.a
            public void onStop() {
            }

            @Override // com.ximalaya.ting.android.opensdk.player.a.c.a
            public boolean b(Exception exc, int i3, int i4) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.14.1
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.b(eVar, z, i);
                    }
                });
                return false;
            }
        });
        this.cLz.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) throws Throwable {
                com.ximalaya.ting.android.xmutil.d.logToSd("playAd CompletionListener:" + System.currentTimeMillis());
                d.this.b(eVar, z, i);
                if (eVar.cMg || eVar != d.this.cLB) {
                    return;
                }
                eVar.breakPoint = mediaPlayer.getDuration();
                eVar.adDuration = mediaPlayer.getDuration();
                eVar.cMg = true;
                d.this.cLC.a(eVar);
            }
        });
        Advertis advertis = eVar.cMc.getAdvertisList().get(i2);
        if (z && eVar.cMc.getAdvertisList().size() > i) {
            advertis.setSoundUrl(eVar.cMc.getAdvertisList().get(i).getSoundUrl());
            advertis.setWordOfMouth(true);
        }
        String strLf = lf(advertis.getSoundUrl());
        if (new File(strLf).exists()) {
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null && xmPlayerServiceAnZ.aod()) {
                xmPlayerServiceAnZ.fu(false);
                this.cLA = false;
                a(true, eVar, true);
                com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 2:" + System.currentTimeMillis());
                return;
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal getAdsInfo: == adid=" + advertis.getAdid() + ";soundUrl=" + advertis.getSoundUrl());
            try {
                this.cLz.a(strLf, advertis);
                com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 3:" + System.currentTimeMillis());
                amf();
                return;
            } catch (Exception e2) {
                com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 4:" + System.currentTimeMillis());
                e2.printStackTrace();
                com.ximalaya.ting.android.opensdk.player.a.b bVar2 = this.cLx;
                if (bVar2 != null) {
                    bVar2.bM(0, 0);
                }
                this.cLA = false;
                a(true, eVar, true);
                return;
            }
        }
        this.cLA = false;
        a(true, eVar, true);
        com.ximalaya.ting.android.xmutil.d.logToSd("playAdsInternal 5:" + System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar, boolean z, int i) {
        if (eVar == this.cLB) {
            this.cLz.setOnCompletionListener(null);
            if (!z && i >= 0 && XmPlayerService.anZ() != null) {
                XmPlayerService.anZ().a(eVar.cMf);
            }
            this.cLA = false;
            a(true, eVar, true);
        }
    }

    private void b(final e eVar, final int i) throws Throwable {
        if (a(eVar.cancel, eVar, false)) {
            com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile 0:" + System.currentTimeMillis());
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
        if (bVar != null) {
            bVar.Nf();
        }
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile doInBackground 1:" + System.currentTimeMillis());
                if (eVar.cancel) {
                    return;
                }
                String soundUrl = eVar.cMc.getAdvertisList().get(0).getSoundUrl();
                String strLf = d.this.lf(soundUrl);
                if (new File(strLf).exists()) {
                    d.this.a(eVar, strLf, false, i);
                } else {
                    d.this.b(soundUrl, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.3.1
                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        public void onSuccess(String str) throws Throwable {
                            d.this.a(eVar, str, false, i);
                        }

                        @Override // com.ximalaya.ting.android.opensdk.b.c
                        public void onError(int i2, String str) throws Throwable {
                            d.this.a(eVar, (String) null, false, i);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, com.ximalaya.ting.android.opensdk.b.c<String> cVar) throws Throwable {
        List<com.ximalaya.ting.android.opensdk.b.c<String>> list = this.bNJ.get(str);
        if (list != null && list.size() > 0) {
            list.add(cVar);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(cVar);
        this.bNJ.put(str, copyOnWriteArrayList);
        a(str, lf(str), (e) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final e eVar, final String str, final boolean z, final int i) throws Throwable {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            b(eVar, str, z, i);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.4
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    d.this.b(eVar, str, z, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar, String str, boolean z, int i) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile onPostExecute 0:" + System.currentTimeMillis());
        if (a(eVar.cancel, eVar, false)) {
            com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile onPostExecute 1:" + System.currentTimeMillis());
            com.ximalaya.ting.android.opensdk.player.a.b bVar = this.cLx;
            if (bVar != null) {
                bVar.Ng();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.cLA = false;
            com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile onPostExecute 2:" + System.currentTimeMillis());
            a(true, eVar, true);
            com.ximalaya.ting.android.opensdk.player.a.b bVar2 = this.cLx;
            if (bVar2 != null) {
                bVar2.Ng();
                return;
            }
            return;
        }
        if (this.cLy.size() > 15) {
            le(this.cLy.remove(0));
        }
        this.cLy.add(str);
        com.ximalaya.ting.android.xmutil.d.logToSd("downloadAdsFile onPostExecute 3:" + System.currentTimeMillis());
        a(eVar, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(final String str) {
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.5
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String strAJ = com.ximalaya.ting.android.opensdk.util.e.aJ(d.this.cKH, com.ximalaya.ting.android.opensdk.util.d.lG(str) + d.lg(str));
                if (new File(strAJ).exists()) {
                    return;
                }
                List list = (List) d.this.bNJ.get(str);
                com.ximalaya.ting.android.opensdk.b.c<String> cVar = new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.5.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str2) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str2) {
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        if (d.this.cLy.size() > 15) {
                            d.this.le((String) d.this.cLy.remove(0));
                        }
                        d.this.cLy.add(str2);
                    }
                };
                if (list != null && list.size() > 0) {
                    list.add(cVar);
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(cVar);
                d.this.bNJ.put(str, copyOnWriteArrayList);
                d.this.a(str, strAJ, (e) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int a(String str, String str2, e eVar) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                HttpURLConnection httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.e.a(com.ximalaya.ting.android.opensdk.util.e.aK(this.cKH, str), com.ximalaya.ting.android.opensdk.httputil.e.cKo, "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.opensdk.player.a.d.6
                    @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                    public void e(HttpURLConnection httpURLConnection) {
                        httpURLConnection.setConnectTimeout(2000);
                        httpURLConnection.setReadTimeout(1000);
                    }
                });
                httpURLConnectionA.connect();
                int responseCode = httpURLConnectionA.getResponseCode();
                int contentLength = httpURLConnectionA.getContentLength();
                if (responseCode != 200) {
                    List<com.ximalaya.ting.android.opensdk.b.c<String>> list = this.bNJ.get(str);
                    if (list != null && list.size() > 0) {
                        Iterator<com.ximalaya.ting.android.opensdk.b.c<String>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(0, "请求错误");
                        }
                    }
                    this.bNJ.remove(str);
                    return -1;
                }
                InputStream inputStream = httpURLConnectionA.getInputStream();
                byte[] bArr = new byte[8192];
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str2), false);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i <= 0) {
                            fileOutputStream2.flush();
                            if (contentLength != 0 && fileOutputStream2.getChannel().size() != contentLength) {
                                List<com.ximalaya.ting.android.opensdk.b.c<String>> list2 = this.bNJ.get(str);
                                if (list2 != null && list2.size() > 0) {
                                    Iterator<com.ximalaya.ting.android.opensdk.b.c<String>> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().onError(0, "下载的内容错误");
                                    }
                                }
                                this.bNJ.remove(str);
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                                return -1;
                            }
                            List<com.ximalaya.ting.android.opensdk.b.c<String>> list3 = this.bNJ.get(str);
                            if (list3 != null && list3.size() > 0) {
                                Iterator<com.ximalaya.ting.android.opensdk.b.c<String>> it3 = list3.iterator();
                                while (it3.hasNext()) {
                                    it3.next().onSuccess(str2);
                                }
                            }
                            this.bNJ.remove(str);
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            return 0;
                        }
                        if (eVar != null && eVar.cancel) {
                            List<com.ximalaya.ting.android.opensdk.b.c<String>> list4 = this.bNJ.get(str);
                            if (list4 != null && list4.size() > 0) {
                                Iterator<com.ximalaya.ting.android.opensdk.b.c<String>> it4 = list4.iterator();
                                while (it4.hasNext()) {
                                    it4.next().onError(0, "错误了==去取消请求");
                                }
                            }
                            this.bNJ.remove(str);
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            return -1;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (Exception e5) {
                        e = e5;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        List<com.ximalaya.ting.android.opensdk.b.c<String>> list5 = this.bNJ.get(str);
                        if (list5 != null && list5.size() > 0) {
                            Iterator<com.ximalaya.ting.android.opensdk.b.c<String>> it5 = list5.iterator();
                            while (it5.hasNext()) {
                                it5.next().onError(0, "错误了==" + e.getMessage());
                            }
                        }
                        this.bNJ.remove(str);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        return -1;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    public int amq() {
        com.ximalaya.ting.android.opensdk.player.a.c cVar = this.cLz;
        if (cVar != null) {
            return cVar.getStatus();
        }
        return 0;
    }

    public boolean amr() {
        return this.cLD;
    }

    public void Qr() {
        this.cLL = System.currentTimeMillis();
    }
}
