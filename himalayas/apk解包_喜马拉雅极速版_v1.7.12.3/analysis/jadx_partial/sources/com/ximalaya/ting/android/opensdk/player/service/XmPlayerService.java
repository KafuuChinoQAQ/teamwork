package com.ximalaya.ting.android.opensdk.player.service;

import android.R;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.configure.ConfigWrapItem;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;
import com.ximalaya.ting.android.opensdk.model.token.AccessToken;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.model.xdcs.CdnConfigModel;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack;
import com.ximalaya.ting.android.opensdk.util.OnPlayErrorRetryUtilForPlayProcess;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.MediadataCrytoUtil;
import com.ximalaya.ting.android.player.k;
import com.ximalaya.ting.android.player.o;
import com.ximalaya.ting.android.player.p;
import com.ximalaya.ting.android.player.t;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.player.v;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public class XmPlayerService extends Service {
    private static final Set<c> cPr = new CopyOnWriteArraySet();
    private static Service mService;
    private Notification Ge;
    private NotificationManager Gs;
    private Context cKH;
    public Config cKo;
    private com.ximalaya.ting.android.opensdk.player.a.d.a cLG;
    private com.ximalaya.ting.android.opensdk.player.a.d.b cLH;
    private com.ximalaya.ting.android.opensdk.player.a.d.c cMf;
    private PlayableModel cNL;
    private u.f cOA;
    private Handler cPA;
    private Runnable cPB;
    private SharedPreferences cPa;
    private SharedPreferences cPb;
    private a cPc;
    private i cPd;
    protected f cPe;
    private g cPf;
    private h cPg;
    private com.ximalaya.ting.android.opensdk.player.e.i cPh;
    private int cPi;
    private com.ximalaya.ting.android.opensdk.player.a.d cPj;
    private IXmCommonBusinessDispatcher cPk;
    private com.ximalaya.ting.android.opensdk.player.d.a cPl;
    private com.ximalaya.ting.android.player.c.b cPm;
    private k cPn;
    private com.ximalaya.ting.android.player.b.d cPo;
    private com.ximalaya.ting.android.routeservice.service.c.c cPq;
    private BroadcastReceiver clA;
    private int cli;
    private String mAppSecret;
    private RemoteCallbackList<IXmPlayerEventDispatcher> cOT = new d();
    private RemoteCallbackList<IMixPlayerEventDispatcher> cOU = new d();
    private RemoteCallbackList<IXmCustomDataCallBack> cOV = new d();
    private RemoteCallbackList<IXmAdsEventDispatcher> cOW = new d();
    private RemoteCallbackList<IXmMainDataSupportDataCallback> cOX = new d();
    private RemoteCallbackList<IXmPlayHistoryListener> cOY = new d();
    private RemoteCallbackList<IXmFlvDataCallback> cOZ = new d();
    private boolean cOF = false;
    private boolean bMR = false;
    private int c = 0;
    private boolean cPp = false;
    private c cOB = new c() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.1
        private long cPC;

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kl() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onSoundPrepared XmPlayerService 192:" + System.currentTimeMillis());
            XmPlayerService xmPlayerService = XmPlayerService.this;
            xmPlayerService.cPi = xmPlayerService.cPd.getDuration();
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).Kl();
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Kl();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void a(PlayableModel playableModel, PlayableModel playableModel2) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onSoundSwitch XmPlayerService 221:" + System.currentTimeMillis());
            XmPlayerService.this.cPz = false;
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", com.ximalaya.ting.android.player.e.downloadedSize + "");
            m.fr(XmPlayerService.this.cKH).av("downloadedSize", "" + com.ximalaya.ting.android.player.e.downloadedSize);
            com.ximalaya.ting.android.player.e.downloadedSize = 0L;
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).a(playableModel, playableModel2);
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    IXmPlayerEventDispatcher iXmPlayerEventDispatcher = (IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i);
                    if (playableModel != null) {
                        try {
                            playableModel.setPlayedDuration(i.cjd);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    iXmPlayerEventDispatcher.b((Track) playableModel, (Track) playableModel2);
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
            if (playableModel != null && (playableModel instanceof Track)) {
                XmPlayerService.this.cPh.a((Track) playableModel, XmPlayerService.this.cPd.anH());
            }
            if (XmPlayerService.this.cPh != null) {
                XmPlayerService.this.cPh.Yq();
            }
            XmPlayerService.this.c(playableModel, playableModel2);
            if (playableModel2 != null) {
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() == null || com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.cPe, XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH));
                }
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kj() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onPlayStop XmPlayerService 271:" + System.currentTimeMillis());
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).Kj();
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Kj();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
            XmPlayerService.this.cPh.a((Track) XmPlayerService.this.cPe.anp(), XmPlayerService.this.cPd.anH());
            XmPlayerService.this.cPh.Kj();
            XmPlayerService.this.cPl.amc();
            com.ximalaya.ting.android.opensdk.player.e.f.apk().fy(false);
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kh() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onPlayStart XmPlayerService 294:" + System.currentTimeMillis());
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoy();
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "MixPlayerService clearPlayInfo");
            XmPlayerService.this.aoo();
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "startForegroundService");
            XmPlayerService.this.aon();
            XmPlayerService.this.YZ();
            if (XmPlayerService.this.cMf == null || !XmPlayerService.this.cMf.amt()) {
                boolean z = false;
                if (XmPlayerService.this.cPz) {
                    XmPlayerService.this.cPz = false;
                    XmPlayerService.this.fs(false);
                    return;
                }
                XmPlayerService.this.aom();
                synchronized (XmPlayerService.class) {
                    Iterator it = XmPlayerService.cPr.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).Kh();
                    }
                    int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Kh();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    XmPlayerService.this.cOT.finishBroadcast();
                }
                if (XmPlayerService.this.cPq != null) {
                    XmPlayerService.this.cPq.Kc();
                }
                boolean zEY = com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH);
                if (XmPlayerService.this.cPe.anp() != null && XmPlayerService.this.cPe.anp().getKind() != null && (PlayableModel.KIND_LIVE_FLV.equals(XmPlayerService.this.cPe.anp().getKind()) || PlayableModel.KIND_KSONG_FLV.equals(XmPlayerService.this.cPe.anp().getKind()))) {
                    z = true;
                }
                if (XmPlayerService.this.cPp) {
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.cPe, XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY);
                }
                com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY, z, false);
                Track track = (Track) XmPlayerService.this.cPe.anp();
                int iAnH = XmPlayerService.this.cPd.anH();
                XmPlayerService.this.cPh.a(track, XmPlayerService.this.cPd.alq(), iAnH, XmPlayerService.this.amT(), XmPlayerService.this.cPx);
                XmPlayerService.this.cPh.w(iAnH, XmPlayerService.this.cPd.anU());
                XmPlayerService.this.cPl.ama();
                XmPlayerService.this.L(track);
                com.ximalaya.ting.android.opensdk.player.e.f.apk().fy(true);
                OnPlayErrorRetryUtilForPlayProcess.Ze();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void bK(int i, int i2) throws Throwable {
            int iFj;
            com.ximalaya.ting.android.xmutil.d.logToSd("onPlayProgress XmPlayerService 336:" + System.currentTimeMillis());
            synchronized (XmPlayerService.class) {
                PlayableModel playableModelAnp = XmPlayerService.this.cPe.anp();
                PlayableModel playableModelAnI = XmPlayerService.this.cPd.anI();
                if (playableModelAnp != null && playableModelAnI != null) {
                    if (playableModelAnp.equals(playableModelAnI)) {
                        Track track = (Track) playableModelAnp;
                        if (i > 0 && i < i2 - 1000) {
                            track.setLastPlayedMills(i);
                            if (track.needSaveHistory()) {
                                XmPlayerService.this.j(playableModelAnp.getDataId(), i);
                            }
                        } else if (i >= i2 - 1000) {
                            track.setLastPlayedMills(0);
                            if (track.needSaveHistory()) {
                                XmPlayerService.this.j(playableModelAnp.getDataId(), 0);
                            }
                        }
                        Iterator it = XmPlayerService.cPr.iterator();
                        while (it.hasNext()) {
                            ((c) it.next()).bK(i, i2);
                        }
                        int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                        for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                            try {
                                ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i3)).bK(i, i2);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOT.finishBroadcast();
                    }
                    if (XmPlayerService.this.cPl != null) {
                        XmPlayerService.this.cPl.amH();
                    }
                    XmPlayerService.this.cPh.cv(i, i2);
                    if (XmPlayerService.this.cPd != null) {
                        XmPlayerService.this.cPh.f(i, i2, XmPlayerService.this.cPd.anU());
                    }
                    XmPlayerService.this.aoj();
                    if (XmPlayerService.this.cLH != null && XmPlayerService.this.cLH.cp(i, i2) && XmPlayerService.this.cPg != null) {
                        XmPlayerService.this.cPd.fr(false);
                    }
                    if (i2 > 20000 && i2 - i < 20000 && "track".equals(playableModelAnp.getKind())) {
                        if (this.cPC == playableModelAnp.getDataId()) {
                            return;
                        }
                        this.cPC = playableModelAnp.getDataId();
                        if ((XmPlayerService.this.aoh().alm() == f.a.PLAY_MODEL_LIST || XmPlayerService.this.aoh().alm() == f.a.PLAY_MODEL_LIST_LOOP) && (iFj = XmPlayerService.this.aoh().fj(false)) >= 0) {
                            XmPlayerService.this.cPj.a(XmPlayerService.this.aoh().mx(iFj), 1);
                        }
                    }
                }
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Ki() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onPlayPause XmPlayerService 393:" + System.currentTimeMillis());
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).Ki();
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Ki();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("xmplayerservice onPlayPause" + new Date());
            com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH), false);
            XmPlayerService.this.cPl.amb();
            com.ximalaya.ting.android.opensdk.player.e.f.apk().fy(false);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kk() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onSoundPlayComplete XmPlayerService 417:" + System.currentTimeMillis());
            synchronized (XmPlayerService.class) {
                PlayableModel playableModelAnp = XmPlayerService.this.cPe.anp();
                PlayableModel playableModelAnI = XmPlayerService.this.cPd.anI();
                if (playableModelAnp != null && playableModelAnI != null && playableModelAnp.equals(playableModelAnI)) {
                    Track track = (Track) playableModelAnp;
                    track.setLastPlayedMills(0);
                    if (track.needSaveHistory()) {
                        XmPlayerService.this.j(playableModelAnp.getDataId(), 0);
                    }
                }
                if (XmPlayerService.this.cLG == null || XmPlayerService.this.cLG.ams()) {
                    XmPlayerService.this.anW();
                }
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public boolean a(XmPlayerException xmPlayerException) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("onError XmPlayerService 475:" + System.currentTimeMillis());
            if (!OnPlayErrorRetryUtilForPlayProcess.d(xmPlayerException)) {
                synchronized (XmPlayerService.class) {
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH), false);
                    Iterator it = XmPlayerService.cPr.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).a(xmPlayerException);
                    }
                    int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).c(xmPlayerException);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    XmPlayerService.this.cOT.finishBroadcast();
                }
                XmPlayerService.this.cPl.amc();
            }
            return false;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void jp(int i) {
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).jp(i);
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i2)).jp(i);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
                XmPlayerService.this.cPh.y(i, XmPlayerService.this.cPd.getDuration(), XmPlayerService.this.cPd.anH());
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Km() {
            XmPlayerService.this.aol();
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).Km();
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Km();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.service.c
        public void Kn() {
            synchronized (XmPlayerService.class) {
                Iterator it = XmPlayerService.cPr.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).Kn();
                }
                int iBeginBroadcast = XmPlayerService.this.cOT.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmPlayerEventDispatcher) XmPlayerService.this.cOT.getBroadcastItem(i)).Kn();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOT.finishBroadcast();
            }
        }
    };
    private com.ximalaya.ting.android.opensdk.player.a.b cPs = new com.ximalaya.ting.android.opensdk.player.a.b() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.5
        private byte[] cPF = new byte[0];

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void a(Advertis advertis, int i) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onStartPlayAds XmPlayerService 556:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                if (com.ximalaya.ting.android.opensdk.util.c.apz()) {
                    XmPlayerService.this.aoo();
                }
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC()) {
                    com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().pause();
                }
                if (XmPlayerService.this.cPz) {
                    XmPlayerService.this.cPz = false;
                    XmPlayerService.this.fs(false);
                    return;
                }
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i2)).a(advertis, i);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void Ne() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onStartGetAdsInfo XmPlayerService 580:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i)).Ne();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void a(AdvertisList advertisList) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onGetAdsInfo XmPlayerService 598:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                XmPlayerService.this.aol();
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i)).a(advertisList);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void bM(int i, int i2) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onError XmPlayerService 618:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i3)).bM(i, i2);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void Nh() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onCompletePlayAds XmPlayerService 636:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i)).Nh();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
                if (XmPlayerService.this.cPj != null) {
                    XmPlayerService.this.cPj.Qr();
                }
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void Ng() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onAdsStopBuffering XmPlayerService 654:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i)).Ng();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.ximalaya.ting.android.opensdk.player.a.b
        public void Nf() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("mAdsListener onAdsStartBuffering XmPlayerService 672:" + System.currentTimeMillis());
            synchronized (this.cPF) {
                int iBeginBroadcast = XmPlayerService.this.cOW.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        ((IXmAdsEventDispatcher) XmPlayerService.this.cOW.getBroadcastItem(i)).Nf();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                XmPlayerService.this.cOW.finishBroadcast();
            }
        }
    };
    private IXmDataChangedCallback cPt = new IXmDataChangedCallback() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.6
        @Override // com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback
        public void onDataChanged() {
            int iBeginBroadcast = XmPlayerService.this.cOY.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                try {
                    ((IXmPlayHistoryListener) XmPlayerService.this.cOY.getBroadcastItem(i)).alW();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            XmPlayerService.this.cOY.finishBroadcast();
        }
    };
    private int cMQ = 1;
    private long cPu = -813934592;
    private String cPv = "__xm__";
    public boolean cPw = false;
    private int cPx = 1;
    private long cPy = 0;
    private boolean cPz = false;
    private i.a cOH = new i.a() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.4
        @Override // com.ximalaya.ting.android.opensdk.player.service.i.a
        public void kE(int i) {
            if (XmPlayerService.this.cPh != null) {
                XmPlayerService.this.cPh.kE(i);
            }
        }
    };

    public void anW() throws Throwable {
        boolean z;
        i iVar;
        if (this.cPy == -1) {
            this.cPy = 0L;
            z = false;
        } else {
            z = true;
        }
        int iFj = this.cPe.fj(false);
        Iterator<c> it = cPr.iterator();
        while (it.hasNext()) {
            it.next().Kk();
        }
        int iBeginBroadcast = this.cOT.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IXmPlayerEventDispatcher) this.cOT.getBroadcastItem(i)).Kk();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.cOT.finishBroadcast();
        com.ximalaya.ting.android.opensdk.player.b.c.fc(this.cKH).a(this.Gs, this.Ge, this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(this.cKH), false);
        Track track = (Track) this.cNL;
        com.ximalaya.ting.android.opensdk.player.e.i iVar2 = this.cPh;
        if (iVar2 != null && track != null && (iVar = this.cPd) != null) {
            iVar2.a(track, iVar.anH());
        }
        if (track != null && track.isAudition()) {
            c cVar = this.cOB;
            if (cVar != null) {
                cVar.a(this.cNL, null);
                return;
            }
            return;
        }
        if (iFj >= 0) {
            c(iFj, z, 1);
            return;
        }
        if (f.a.PLAY_MODEL_SINGLE.equals(this.cPe.alm())) {
            this.cPe.b(f.a.PLAY_MODEL_LIST);
        }
        c cVar2 = this.cOB;
        if (cVar2 != null) {
            cVar2.a(this.cNL, null);
        }
    }

    public static final Intent s(Context context, boolean z) {
        Intent intent = new Intent(context, (Class<?>) XmPlayerService.class);
        intent.putExtra("set_notification_anyway", z);
        return intent;
    }

    @Override // android.app.Service
    @SuppressLint({"NewApi"})
    public void onCreate() {
        super.onCreate();
        anX();
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "---onCreate");
    }

    private void anX() {
        mService = this;
        try {
            v.fw(this.cKH);
        } catch (Exception e) {
            e.printStackTrace();
        }
        m.fs(this);
        if (this.cPn == null) {
            this.cPn = new k() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.7
                @Override // com.ximalaya.ting.android.player.k
                public String lq(String str) {
                    PlayableModel playableModelAof;
                    if (TextUtils.isEmpty(str) || (playableModelAof = XmPlayerService.this.aof()) == null) {
                        return null;
                    }
                    Track track = (Track) playableModelAof;
                    if (!track.isPaid()) {
                        Track trackBb = com.ximalaya.ting.android.opensdk.b.b.bb(track.getDataId());
                        if (trackBb != null) {
                            String strK = XmPlayerService.this.K(trackBb);
                            if (!TextUtils.isEmpty(strK)) {
                                XmPlayerService.this.cPd.ln(strK);
                                return strK;
                            }
                        }
                        return null;
                    }
                    if (!track.isPaid() || !str.contains("is_charge")) {
                        return null;
                    }
                    String strZ = com.ximalaya.ting.android.opensdk.b.b.z(track);
                    if (!TextUtils.isEmpty(strZ)) {
                        XmPlayerService.this.cPd.ln(strZ);
                    }
                    return strZ;
                }
            };
            t.a(this.cPn);
            if (this.cPo == null) {
                this.cPo = new com.ximalaya.ting.android.player.b.d() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.8
                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // com.ximalaya.ting.android.player.b.d
                    public void d(int i, byte[] bArr) {
                        synchronized (XmPlayerService.class) {
                            if (XmPlayerService.this.cOZ != null) {
                                int iBeginBroadcast = XmPlayerService.this.cOZ.beginBroadcast();
                                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                                    try {
                                        ((IXmFlvDataCallback) XmPlayerService.this.cOZ.getBroadcastItem(i2)).d(i, bArr);
                                    } catch (RemoteException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                XmPlayerService.this.cOZ.finishBroadcast();
                            }
                        }
                    }
                };
            }
        }
        com.ximalaya.ting.android.opensdk.player.e.h.app().init(this);
        t.mh(com.ximalaya.ting.android.opensdk.b.b.akP());
        if (this.cKH == null) {
            this.cKH = getApplicationContext();
        }
        if (this.cPg == null) {
            this.cPg = h.fe(this.cKH);
        }
        if (this.cPd == null) {
            this.cPd = new i(this.cKH);
            this.cPd.d(this.cOB);
            this.cPd.a(this.cOA);
            this.cPd.a(this.cOH);
        }
        if (this.cPe == null) {
            this.cPe = new f();
        }
        if (this.cPc == null) {
            this.cPc = new a();
        }
        if (this.cPa == null) {
            this.cPa = getSharedPreferences("play_history_record", 0);
        }
        if (this.cPb == null) {
            this.cPb = getSharedPreferences("play_track_history_record", 0);
        }
        if (this.cPf == null) {
            this.cPf = new g(this.cKH);
        }
        this.cPh = com.ximalaya.ting.android.opensdk.player.e.i.apu();
        this.cPh.setContext(this);
        this.cPj = com.ximalaya.ting.android.opensdk.player.a.d.eU(this.cKH);
        this.cPj.c(this.cPs);
        this.Gs = (NotificationManager) this.cKH.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        if (this.cPl == null) {
            try {
                this.cPl = new com.ximalaya.ting.android.opensdk.player.d.a(this);
                this.cPl.amG();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        anY();
        if (this.cPm == null) {
            this.cPm = new com.ximalaya.ting.android.opensdk.model.xdcs.b();
            t.a(this.cPm);
        }
        YZ();
        OnPlayErrorRetryUtilForPlayProcess.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YZ() {
        if (this.clA == null) {
            this.clA = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.9
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                        com.ximalaya.ting.android.opensdk.player.b.c.fc(context).a(XmPlayerService.this.Gs, XmPlayerService.this.cli);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            try {
                registerReceiver(this.clA, intentFilter);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void Za() {
        BroadcastReceiver broadcastReceiver = this.clA;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.clA = null;
        }
    }

    private void anY() {
        if (this.cPq == null) {
            this.cPq = (com.ximalaya.ting.android.routeservice.service.c.c) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.c.class);
            if (this.cPq != null) {
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                    this.cPq.cU(false);
                }
                IXmDataChangedCallback iXmDataChangedCallback = this.cPt;
                if (iXmDataChangedCallback != null) {
                    this.cPq.a(iXmDataChangedCallback);
                }
            }
        }
    }

    public static XmPlayerService anZ() {
        return (XmPlayerService) mService;
    }

    public a aoa() {
        return this.cPc;
    }

    public void setVolume(float f, float f2) {
        i iVar = this.cPd;
        if (iVar == null) {
            return;
        }
        iVar.setVolume(f, f2);
    }

    public boolean isPlaying() {
        i iVar = this.cPd;
        boolean z = iVar != null && iVar.anP() == 3;
        com.ximalaya.ting.android.opensdk.player.a.d dVar = this.cPj;
        return z || (dVar != null ? dVar.ame() : false);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        anX();
        boolean z = false;
        if (intent != null && intent.getBooleanExtra("set_notification_anyway", false)) {
            z = true;
        }
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "---onStartCommand " + z);
        if (z || com.ximalaya.ting.android.opensdk.util.c.fl(this)) {
            aoo();
        }
        com.ximalaya.ting.android.opensdk.b.b.akO();
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        anX();
        com.ximalaya.ting.android.opensdk.b.b.akO();
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "onBind " + this.cPc.hashCode());
        return this.cPc;
    }

    public void aob() {
        if (this.Gs != null) {
            stopForeground(true);
            this.Gs.cancel(this.cli);
            com.ximalaya.ting.android.xmutil.d.log("process closeNotification mNotificationId:" + this.cli);
        }
    }

    @Override // android.app.Service
    public void onDestroy() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "---onDestroy");
        super.onDestroy();
        this.cPf.anx();
        com.ximalaya.ting.android.opensdk.player.e.h.app().release();
        aob();
        amN();
        com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().onDestroy();
        stopForeground(true);
        this.cPl.release();
        this.cPd.release();
        this.cPh.release();
        this.cPj.release();
        com.ximalaya.ting.android.opensdk.player.b.c.release();
        mService = null;
        this.cOT.kill();
        this.cOU.kill();
        this.cOV.kill();
        this.cOZ.kill();
        this.cOY.kill();
        this.cOW.kill();
        t.release();
        this.cPn = null;
        com.ximalaya.ting.android.opensdk.util.e.release();
        o.release();
        MediadataCrytoUtil.release();
        com.ximalaya.ting.android.opensdk.player.b.release();
        SharedPreferences sharedPreferences = this.cKH.getSharedPreferences("plugin_share_file", 4);
        if (sharedPreferences != null && sharedPreferences.getBoolean("need_exit_process_play", false)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("need_exit_process_play", false);
            com.ximalaya.ting.android.xmutil.d.i("ApplicationManager", "kill process play : plugin_share_file " + editorEdit.commit());
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
        com.ximalaya.ting.android.routeservice.service.c.c cVar = this.cPq;
        if (cVar != null) {
            cVar.release();
            this.cPq.b(this.cPt);
        }
        g gVar = this.cPf;
        if (gVar != null) {
            gVar.release();
            this.cPf = null;
        }
        Za();
        OnPlayErrorRetryUtilForPlayProcess.unregister(this);
    }

    private String H(Track track) {
        com.ximalaya.ting.android.routeservice.service.a.a aVar = (com.ximalaya.ting.android.routeservice.service.a.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.a.a.class);
        if (aVar == null || track == null) {
            return null;
        }
        return aVar.aM(track.getDataId());
    }

    private String I(Track track) {
        com.ximalaya.ting.android.routeservice.service.e.a aVar = (com.ximalaya.ting.android.routeservice.service.e.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.e.a.class);
        if (aVar == null || track == null) {
            return null;
        }
        return aVar.mv(track.weikeTrackId);
    }

    protected String J(Track track) {
        return b(track, true);
    }

    protected String b(Track track, boolean z) throws Throwable {
        if (z && (track.isAudition() || !track.canPlayTrack())) {
            return "";
        }
        String downloadedSaveFilePath = track.getDownloadedSaveFilePath();
        if (TextUtils.isEmpty(downloadedSaveFilePath)) {
            IXmCommonBusinessDispatcher iXmCommonBusinessDispatcher = this.cPk;
            if (iXmCommonBusinessDispatcher == null) {
                downloadedSaveFilePath = H(track);
            } else {
                try {
                    downloadedSaveFilePath = iXmCommonBusinessDispatcher.k(track);
                } catch (RemoteException unused) {
                    downloadedSaveFilePath = H(track);
                }
            }
        }
        if (track.isWeikeTrack && track.isWeikeSimplePlay) {
            downloadedSaveFilePath = I(track);
        }
        if (TextUtils.isEmpty(downloadedSaveFilePath)) {
            return null;
        }
        try {
            if (!new File(downloadedSaveFilePath).exists()) {
                return null;
            }
            if (downloadedSaveFilePath.contains(".xm")) {
                try {
                    this.cPk.l(track);
                    return "null";
                } catch (Throwable unused2) {
                    downloadedSaveFilePath = "";
                }
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("XmPlayerService:method=getTrackUrl:path=" + downloadedSaveFilePath);
            return downloadedSaveFilePath;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    protected String K(Track track) {
        String playUrl64M4a;
        String strJ = J(track);
        if (!TextUtils.isEmpty(strJ)) {
            return strJ;
        }
        boolean zFP = com.ximalaya.ting.android.xmutil.f.fP(this.cKH);
        if (zFP) {
            zFP = !this.cPg.anz();
        }
        if (this.cPe.getPlaySource() != 2) {
            if (this.cPe.getPlaySource() != 3) {
                return strJ;
            }
            if (this.cPg.anA()) {
                if (zFP) {
                    String radioRate24TsUrl = track.getRadioRate24TsUrl();
                    return TextUtils.isEmpty(radioRate24TsUrl) ? track.getRadioRate64TsUrl() : radioRate24TsUrl;
                }
                String radioRate64TsUrl = track.getRadioRate64TsUrl();
                return TextUtils.isEmpty(radioRate64TsUrl) ? track.getRadioRate24TsUrl() : radioRate64TsUrl;
            }
            if (zFP) {
                String radioRate24AacUrl = track.getRadioRate24AacUrl();
                return TextUtils.isEmpty(radioRate24AacUrl) ? track.getRadioRate64AacUrl() : radioRate24AacUrl;
            }
            String radioRate64AacUrl = track.getRadioRate64AacUrl();
            return TextUtils.isEmpty(radioRate64AacUrl) ? track.getRadioRate24AacUrl() : radioRate64AacUrl;
        }
        if (zFP) {
            if (TextUtils.isEmpty(track.getPlayPathHq())) {
                playUrl64M4a = track.getPlayUrl24M4a();
            } else {
                playUrl64M4a = track.getPlayUrl64M4a();
            }
            if (!TextUtils.isEmpty(playUrl64M4a)) {
                return playUrl64M4a;
            }
            String playUrl24M4a = track.getPlayUrl24M4a();
            if (!TextUtils.isEmpty(playUrl24M4a)) {
                return playUrl24M4a;
            }
            String playUrl64M4a2 = track.getPlayUrl64M4a();
            if (!TextUtils.isEmpty(playUrl64M4a2)) {
                return playUrl64M4a2;
            }
            String playPathHq = track.getPlayPathHq();
            if (!TextUtils.isEmpty(playPathHq)) {
                return playPathHq;
            }
            String playUrl32 = track.getPlayUrl32();
            return TextUtils.isEmpty(playUrl32) ? track.getPlayUrl64() : playUrl32;
        }
        String playPathHq2 = track.getPlayPathHq();
        if (!TextUtils.isEmpty(playPathHq2)) {
            return playPathHq2;
        }
        String playUrl64M4a3 = track.getPlayUrl64M4a();
        if (!TextUtils.isEmpty(playUrl64M4a3)) {
            return playUrl64M4a3;
        }
        String playUrl24M4a2 = track.getPlayUrl24M4a();
        if (!TextUtils.isEmpty(playUrl24M4a2)) {
            return playUrl24M4a2;
        }
        String playUrl64 = track.getPlayUrl64();
        return TextUtils.isEmpty(playUrl64) ? track.getPlayUrl32() : playUrl64;
    }

    private String g(Radio radio) {
        boolean zFP = com.ximalaya.ting.android.xmutil.f.fP(this.cKH);
        if (zFP) {
            zFP = !this.cPg.anz();
        }
        if (this.cPg.anA()) {
            if (zFP) {
                String rate24TsUrl = radio.getRate24TsUrl();
                return TextUtils.isEmpty(rate24TsUrl) ? radio.getRate64TsUrl() : rate24TsUrl;
            }
            String rate64TsUrl = radio.getRate64TsUrl();
            return TextUtils.isEmpty(rate64TsUrl) ? radio.getRate24TsUrl() : rate64TsUrl;
        }
        if (zFP) {
            String rate24AacUrl = radio.getRate24AacUrl();
            return TextUtils.isEmpty(rate24AacUrl) ? radio.getRate64AacUrl() : rate24AacUrl;
        }
        String rate24AacUrl2 = radio.getRate24AacUrl();
        return TextUtils.isEmpty(rate24AacUrl2) ? radio.getRate64AacUrl() : rate24AacUrl2;
    }

    private int bk(long j) {
        if (!this.cPg.any() || j <= 0) {
            return -1;
        }
        try {
            return this.cPa.getInt("" + j, -1);
        } catch (Exception unused) {
            return (int) this.cPa.getLong("" + j, -1L);
        }
    }

    @SuppressLint({"NewApi"})
    public void j(long j, int i) {
        if (j <= 0) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.cPa.edit();
        editorEdit.putInt("" + j, i);
        if (Build.VERSION.SDK_INT >= 9) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
    }

    public String lo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            for (int i = 0; i < strArrSplit.length; i++) {
                strArrSplit[i] = String.valueOf(bk(Long.valueOf(strArrSplit[i]).longValue()));
            }
            return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, strArrSplit);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(Track track) {
        if (track == null || !"track".equals(track.getKind()) || track.getAlbum() == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.cPb.edit();
        Map<String, ?> all = this.cPb.getAll();
        if (all != null && all.size() > 500) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (System.currentTimeMillis() - Long.parseLong(value.toString().split(this.cPv)[1]) > this.cPu) {
                        editorEdit.remove(entry.getKey());
                    }
                }
            }
        }
        if (track.getAlbum() == null) {
            return;
        }
        try {
            editorEdit.putString("" + track.getAlbum().getAlbumId(), new com.google.gson.f().yT().yU().toJson(track) + this.cPv + System.currentTimeMillis());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 9) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lp(String str) {
        try {
            String string = this.cPb.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return string.split(this.cPv)[0];
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final Track track, final boolean z) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("playTrack 13:" + System.currentTimeMillis());
        final String strB = b(track, false);
        if (track.isAntiLeech()) {
            c cVar = this.cOB;
            if (cVar != null) {
                cVar.Km();
            }
            com.ximalaya.ting.android.opensdk.b.b.updateTrackForPlay(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.10
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str) throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("playTrack 14:" + System.currentTimeMillis());
                    if (XmPlayerService.this.cOB != null) {
                        XmPlayerService.this.cOB.Kn();
                    }
                    if (TextUtils.isEmpty(str)) {
                        XmPlayerService.this.a(strB, track, z);
                    } else if (!track.isAuthorized() || TextUtils.isEmpty(strB)) {
                        XmPlayerService.this.a(str, track, z);
                    } else {
                        XmPlayerService.this.a(strB, track, z);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) throws Throwable {
                    com.ximalaya.ting.android.xmutil.d.logToSd("playTrack 15:" + System.currentTimeMillis());
                    if (XmPlayerService.this.cOB != null) {
                        XmPlayerService.this.cOB.Kn();
                    }
                    track.setPlayInfoErrorResponseInfo(new com.ximalaya.ting.android.opensdk.model.track.b(i, str));
                    if (i != 726) {
                        XmPlayerService.this.a(strB, track, z);
                        com.ximalaya.ting.android.player.a.d.bd("get_paid_url_fail", "code:" + i + " message:" + str);
                    } else {
                        track.setAuthorized(false);
                        XmPlayerService.this.a((String) null, track, z);
                        XmPlayerService.this.cOB.a(track, null);
                    }
                    com.ximalaya.ting.android.xmutil.d.log("playTrack updateTrackForPlay error code:" + i + " msg:" + str);
                }
            }, track);
            return;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("playTrack 16:" + System.currentTimeMillis());
        if (TextUtils.isEmpty(strB)) {
            strB = K(track);
        }
        if (TextUtils.isEmpty(strB) && (track.getType() != 4 || !track.isVideo())) {
            j.execute(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.11
                @Override // java.lang.Runnable
                public void run() {
                    final Track trackBb = com.ximalaya.ting.android.opensdk.b.b.bb(track.getDataId());
                    track.updateBaseInfoByTrack(trackBb);
                    if (trackBb != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.11.1
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                if (track.isAntiLeech()) {
                                    XmPlayerService.this.c(track, z);
                                } else {
                                    XmPlayerService.this.a(XmPlayerService.this.K(trackBb), trackBb, z);
                                }
                            }
                        });
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.11.2
                            @Override // java.lang.Runnable
                            public void run() {
                                XmPlayerService.this.a(strB, track, z);
                            }
                        });
                    }
                }
            });
        } else {
            a(strB, track, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Track track, boolean z) {
        boolean zV;
        int iBk = bk(track.getDataId());
        if (iBk < 0 || track.isAudition() || iBk > track.getDuration() * 1000) {
            iBk = 0;
        }
        if (TextUtils.isEmpty(str)) {
            str = K(track);
        }
        if (track.getType() == 4) {
            aob();
            if (track.isVideo()) {
                str = null;
            }
        }
        if (track.getType() == 5 && !TextUtils.isEmpty(str)) {
            str = str + "#ximalaya-taihe";
        }
        if (z) {
            zV = this.cPd.x(str, iBk);
        } else {
            zV = this.cPd.v(str, iBk);
        }
        if (zV) {
            return;
        }
        this.cNL = null;
    }

    public boolean amJ() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("playPre:" + Arrays.toString(Thread.currentThread().getStackTrace()) + ":playPre");
        int iAno = this.cPe.ano();
        if (iAno >= 0) {
            return c(iAno, true, 2);
        }
        return false;
    }

    public boolean amK() throws Throwable {
        int iFj = this.cPe.fj(true);
        com.ximalaya.ting.android.xmutil.d.logToSd("playNext index:" + iFj);
        if (iFj >= 0) {
            return c(iFj, true, 3);
        }
        return false;
    }

    public boolean fs(boolean z) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("pausePlay0:" + Arrays.toString(Thread.currentThread().getStackTrace()) + ":0pausePlay");
        if (z && com.ximalaya.ting.android.opensdk.player.b.c.amy()) {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "stopForegroundService");
            stopForeground(false);
        }
        if (this.cPj.amh()) {
            this.cPj.amg();
            c cVar = this.cOB;
            if (cVar != null) {
                cVar.Ki();
            }
            return true;
        }
        g gVar = this.cPf;
        if (gVar != null) {
            gVar.fn(true);
        }
        return this.cPd.pause();
    }

    public boolean amN() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("stopPlay:" + Arrays.toString(Thread.currentThread().getStackTrace()) + ":stopPlay");
        g gVar = this.cPf;
        if (gVar != null) {
            gVar.anx();
            this.cPf.fn(true);
        }
        this.cNL = null;
        return this.cPd.anO();
    }

    public void k(float f, float f2, float f3) {
        i iVar = this.cPd;
        if (iVar != null) {
            iVar.k(f, f2, f3);
        }
    }

    public void aoc() {
        this.cPf.anw();
    }

    public boolean ft(boolean z) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("startPlay:" + Arrays.toString(Thread.currentThread().getStackTrace()) + ":startPlay");
        this.cPf.anw();
        com.ximalaya.ting.android.opensdk.player.a.d dVar = this.cPj;
        if (dVar != null && dVar.amh()) {
            com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 0");
            int iAmq = this.cPj.amq();
            if (iAmq == 1 || iAmq == 3) {
                if (this.cPj.amd() != null) {
                    this.cPj.amf();
                    com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 1");
                    c cVar = this.cOB;
                    if (cVar != null) {
                        cVar.Kh();
                    }
                    return true;
                }
            } else {
                com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 2");
            }
            return false;
        }
        i iVar = this.cPd;
        if (iVar == null) {
            com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 3");
            return false;
        }
        if (z && iVar.anP() == 9) {
            com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 4");
            this.cPd.fp(true);
            return false;
        }
        boolean zFq = this.cPd.fq(true);
        com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 5 ret:" + zFq);
        if (zFq) {
            return zFq;
        }
        int iAmO = this.cPe.amO();
        com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 6 index:" + iAmO);
        if (iAmO < 0) {
            return zFq;
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("startPlay 7");
        return mp(iAmO);
    }

    public boolean amL() {
        return ft(false);
    }

    public boolean mp(int i) {
        return z(i, true);
    }

    public boolean z(int i, boolean z) {
        return c(i, z, 0);
    }

    @Deprecated
    public boolean e(Radio radio) {
        this.cPf.anw();
        if (this.cPg.anA() || radio == null) {
            return false;
        }
        try {
            if (radio.equals(this.cNL)) {
                return false;
            }
            this.cPd.anO();
            this.cPe.f(radio);
            this.cOB.a(this.cNL, radio);
            this.cPd.x(g(radio), 0);
            this.cNL = radio;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean c(int i, boolean z, int i2) throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("play 0:" + System.currentTimeMillis());
        aon();
        if (i >= 0 && i < this.cPe.anm()) {
            try {
                this.cPe.mv(i);
                Track track = (Track) this.cPe.mx(i);
                if (track == null) {
                    com.ximalaya.ting.android.xmutil.d.e("XmPlayerService", "Get current model return null, play fail");
                    this.cNL = null;
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 1:" + System.currentTimeMillis());
                    return false;
                }
                int iIndexOf = this.cPe.alo().indexOf(this.cNL);
                Track track2 = iIndexOf >= 0 ? this.cPe.alo().get(iIndexOf) : null;
                if (track2 == null) {
                    track2 = this.cNL;
                }
                if ((track2 instanceof Track) && ((Track) track2).getAlbum() != null) {
                    com.ximalaya.ting.android.xmutil.d.log("Test statistic track" + ((Track) track2).getAlbum().getRecSrc());
                }
                boolean z2 = this.cNL == null || !track.equals(this.cNL);
                if (this.cNL != null && track.equals(this.cNL) && track.isAuthorized() == ((Track) this.cNL).isAuthorized()) {
                    if (this.cNL != null && track.getAlbum() != null && ((Track) this.cNL).getAlbum() != null && track.getAlbum().getAlbumId() != ((Track) this.cNL).getAlbum().getAlbumId()) {
                        this.cOB.a(track2, track);
                    }
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 3:" + System.currentTimeMillis());
                    this.cNL = track;
                    if (z) {
                        if (this.cPj.amh()) {
                            int iAmq = this.cPj.amq();
                            if (iAmq == 1 || iAmq == 3) {
                                this.cPj.amf();
                            }
                            com.ximalaya.ting.android.xmutil.d.logToSd("play 4:" + System.currentTimeMillis());
                            return false;
                        }
                        boolean zFq = this.cPd.fq(true);
                        return !zFq ? a(this.cNL, z, i2, z2) : zFq;
                    }
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 5:" + System.currentTimeMillis());
                    return false;
                }
                this.cPd.fr(false);
                this.cOB.a(track2, track);
                this.cNL = track;
                com.ximalaya.ting.android.xmutil.d.logToSd("play 2:" + System.currentTimeMillis());
                return a(track, z, i2, z2);
            } catch (Exception e) {
                e.printStackTrace();
                this.cNL = null;
                com.ximalaya.ting.android.player.a.d.bd("play_info", "play(0):" + e.toString());
            }
        } else {
            com.ximalaya.ting.android.xmutil.d.e("XmPlayerService", "Index Out Of Bound, index:" + i + ", total:" + this.cPe.anm());
            this.cNL = null;
        }
        return false;
    }

    public void a(Map<String, String> map, List<Track> list) {
        this.cPe.a(map, list);
    }

    public int alp() {
        List<Track> listAlo = this.cPe.alo();
        if (listAlo == null) {
            return 0;
        }
        return listAlo.size();
    }

    public synchronized boolean aod() {
        return this.cPw;
    }

    public synchronized void fu(boolean z) {
        this.cPw = z;
    }

    private boolean a(PlayableModel playableModel, boolean z, int i, boolean z2) throws Exception {
        this.cPx = i;
        fu(false);
        if (z) {
            this.cPf.anw();
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("play 6_0 mPlayerControl.resetMediaPlayer:" + System.currentTimeMillis());
        this.cPd.anJ();
        if (playableModel instanceof Track) {
            final Track track = (Track) playableModel;
            if (z) {
                com.ximalaya.ting.android.xmutil.d.logToSd("play 6:" + System.currentTimeMillis());
                com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d interfaceC0277d = new com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.12
                    @Override // com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d
                    public void fe(boolean z3) throws Throwable {
                        com.ximalaya.ting.android.xmutil.d.logToSd("play 7:" + System.currentTimeMillis());
                        try {
                            if (!XmPlayerService.this.aod()) {
                                XmPlayerService.this.c(track, z3);
                            } else {
                                XmPlayerService.this.fu(false);
                                XmPlayerService.this.c(track, false);
                                if (XmPlayerService.this.cOB != null) {
                                    XmPlayerService.this.cOB.Ki();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            XmPlayerService.this.cNL = null;
                            com.ximalaya.ting.android.xmutil.d.logToSd("play 8:" + System.currentTimeMillis());
                            com.ximalaya.ting.android.player.a.d.bd("play_info", "playAdsCallback:" + e.toString());
                        }
                    }
                };
                if (this.cOF || PlayableModel.KIND_RADIO.equals(playableModel.getKind()) || 4 == track.getType() || PlayableModel.KIND_LIVE_FLV.equals(playableModel.getKind()) || !z2) {
                    this.cPj.amo();
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 11:" + System.currentTimeMillis());
                    interfaceC0277d.fe(true);
                } else {
                    if (aoa() != null) {
                        aoa().lastRequestTime = System.currentTimeMillis();
                    }
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 12:" + System.currentTimeMillis());
                    this.cPj.a(track, i, interfaceC0277d, false);
                }
            } else {
                com.ximalaya.ting.android.xmutil.d.logToSd("play 9:" + System.currentTimeMillis());
                try {
                    c(track, false);
                } catch (Exception e) {
                    com.ximalaya.ting.android.xmutil.d.logToSd("play 10:" + System.currentTimeMillis());
                    this.cNL = null;
                    e.printStackTrace();
                    com.ximalaya.ting.android.player.a.d.bd("play_info", "playTrack:" + e.toString());
                }
            }
            return true;
        }
        if (!(playableModel instanceof Radio)) {
            return false;
        }
        this.cPd.w(g((Radio) playableModel), 0);
        return true;
    }

    public com.ximalaya.ting.android.opensdk.player.a.d aoe() {
        return this.cPj;
    }

    class a extends IXmPlayer.Stub {
        private long lastRequestTime;

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(long j, int i, int i2, long j2) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(AccessToken accessToken) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmTokenInvalidForSDKCallBack iXmTokenInvalidForSDKCallBack) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(String str, int i, int i2, int i3, int i4, long j) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(boolean z, int i, int i2, long j) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int amU() throws RemoteException {
            return 20;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(String str, int i, long j) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void be(long j) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void lk(String str) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void o(int i, long j) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void s(String str, String str2, String str3) throws RemoteException {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void setNotificationType(int i) {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void setPageSize(int i) throws RemoteException {
        }

        a() {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void lc(String str) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.e.i.apu().cRI = str;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void M(Map map) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.e.i.apu().cRJ = map;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void k(float f, float f2, float f3) throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return;
            }
            XmPlayerService.anZ().k(f, f2, f3);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amN() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().amN();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amJ() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().amJ();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amK() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().amK();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean mq(int i) throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            boolean z = XmPlayerService.anZ().z(i, false);
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.Kc();
            }
            return z;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean mp(int i) throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().mp(i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amM() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().fs(true);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amL() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().amL();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmPlayerEventDispatcher iXmPlayerEventDispatcher) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "Process " + Binder.getCallingPid() + "has register PlayerListener");
            if (iXmPlayerEventDispatcher == null || XmPlayerService.this.cOT == null) {
                return;
            }
            XmPlayerService.this.cOT.register(iXmPlayerEventDispatcher, new d.a(Binder.getCallingPid(), Binder.getCallingUid()));
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(IXmPlayerEventDispatcher iXmPlayerEventDispatcher) throws RemoteException {
            if (iXmPlayerEventDispatcher == null || XmPlayerService.this.cOT == null) {
                return;
            }
            XmPlayerService.this.cOT.unregister(iXmPlayerEventDispatcher);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void lj(String str) throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                XmPlayerService.this.cPe.b(f.a.valueOf(str));
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public String amR() throws RemoteException {
            return XmPlayerService.this.cPe != null ? XmPlayerService.this.cPe.alm().toString() : "";
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(Map map, List<Track> list) throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return;
            }
            XmPlayerService.anZ().a((Map<String, String>) map, list);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void aA(List<Track> list) throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                XmPlayerService.this.cPe.aA(list);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int alg() throws RemoteException {
            if (XmPlayerService.this.cPj == null || XmPlayerService.this.cPd == null) {
                return 7;
            }
            if (XmPlayerService.this.cPj.amh()) {
                return 3;
            }
            return XmPlayerService.this.cPd.anP();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int amO() throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                return XmPlayerService.this.cPe.amO();
            }
            return -1;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Track me(int i) throws RemoteException {
            return (Track) XmPlayerService.this.cPe.mx(i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int amQ() throws RemoteException {
            return XmPlayerService.this.cPe.getPlaySource();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Radio getRadio() throws RemoteException {
            return XmPlayerService.this.cPe.getRadio();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean mr(int i) throws RemoteException {
            if (XmPlayerService.this.cPj.amh() || XmPlayerService.this.cPe.getPlaySource() == 3) {
                return false;
            }
            return XmPlayerService.this.cPd.mr(i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int getDuration() throws RemoteException {
            return XmPlayerService.this.cPd.getDuration();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alr() throws RemoteException {
            int iAmO;
            return XmPlayerService.this.cPe.anm() > 1 && (iAmO = XmPlayerService.this.cPe.amO()) > 0 && iAmO + (-1) >= 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean als() throws RemoteException {
            int iAnm = XmPlayerService.this.cPe.anm();
            if (iAnm <= 1) {
                return false;
            }
            return XmPlayerService.this.cPe.amO() + 1 < iAnm || XmPlayerService.this.cPe.alT();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void setAppSecret(String str) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "setAppSecret " + str);
            XmPlayerService.this.mAppSecret = str;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public List<Track> ms(int i) throws RemoteException {
            List<Track> listAlo = XmPlayerService.this.cPe.alo();
            if (listAlo == null || listAlo.size() < 30) {
                return listAlo;
            }
            int size = listAlo.size();
            int i2 = i * 30;
            int i3 = i2 + 30;
            if (size <= i2) {
                return null;
            }
            if (i3 > size) {
                i3 = i2 + (size % 30);
            }
            return listAlo.subList(i2, i3);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(int i, Notification notification) throws RemoteException {
            if (notification != null) {
                try {
                    if (XmPlayerService.mService != null) {
                        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "setNotification");
                        XmPlayerService.mService.startForeground(i, notification);
                        XmPlayerService.this.Ge = notification;
                        XmPlayerService.this.cli = i;
                        if (XmPlayerService.this.cKH == null || XmPlayerService.this.cPe == null || XmPlayerService.this.Gs == null) {
                            return;
                        }
                        boolean zEY = com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH);
                        com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.cPe, XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY);
                        com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY, false);
                    }
                } catch (Exception e) {
                    com.ximalaya.ting.android.player.a.d.bd("play_info", "setNotification:" + e.toString());
                }
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean e(Radio radio) throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().e(radio);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmAdsEventDispatcher iXmAdsEventDispatcher) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "Process " + Binder.getCallingPid() + "has register AdsListener");
            if (iXmAdsEventDispatcher != null) {
                XmPlayerService.this.cOW.register(iXmAdsEventDispatcher, new d.a(Binder.getCallingPid(), Binder.getCallingUid()));
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(IXmAdsEventDispatcher iXmAdsEventDispatcher) throws RemoteException {
            if (iXmAdsEventDispatcher != null) {
                XmPlayerService.this.cOW.unregister(iXmAdsEventDispatcher);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alq() throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                return XmPlayerService.this.cPd.alq();
            }
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void alt() throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                p.mf(XmPlayerService.this.cPd.amT());
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmCommonBusinessDispatcher iXmCommonBusinessDispatcher) throws RemoteException {
            XmPlayerService.this.cPk = iXmCommonBusinessDispatcher;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int alp() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return 0;
            }
            return XmPlayerService.anZ().alp();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Map<String, String> amS() throws RemoteException {
            return XmPlayerService.this.cPe.getParams();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean isPlaying() throws RemoteException {
            if (XmPlayerService.anZ() == null) {
                return false;
            }
            return XmPlayerService.anZ().isPlaying();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amh() throws RemoteException {
            if (XmPlayerService.this.cPj != null) {
                return XmPlayerService.this.cPj.amh();
            }
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ald() throws RemoteException {
            XmPlayerService.this.cPe.fk(false);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void alf() throws RemoteException {
            XmPlayerService.this.cPe.fl(false);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmDataCallback iXmDataCallback) throws RemoteException {
            XmPlayerService.this.cPe.a(iXmDataCallback);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alb() throws RemoteException {
            boolean zAlb = XmPlayerService.this.cPe.alb();
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.Kc();
            }
            return zAlb;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(String str, int i, String str2, Map map) throws RemoteException {
            Config config = new Config();
            config.cKe = str;
            config.cKf = i;
            config.cKh = str2;
            config.cKl = map;
            c(config);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void amV() throws Throwable {
            com.ximalaya.ting.android.xmutil.d.logToSd("requestSoundAd");
            if (amh() || XmPlayerService.this.cPj == null || !(XmPlayerService.this.cNL instanceof Track) || System.currentTimeMillis() - this.lastRequestTime <= 3000) {
                return;
            }
            this.lastRequestTime = System.currentTimeMillis();
            com.ximalaya.ting.android.xmutil.d.logToSd("requestSoundAd playAds");
            XmPlayerService.this.cPj.a((Track) XmPlayerService.this.cNL, 0, (com.ximalaya.ting.android.opensdk.player.a.d.InterfaceC0277d) null, true);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void bd(long j) throws RemoteException {
            XmPlayerService.this.cPy = j;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alP() throws RemoteException {
            if (XmPlayerService.this.cPj != null) {
                return XmPlayerService.this.cPj.ame();
            }
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amW() throws RemoteException {
            if (XmPlayerService.this.cPe == null) {
                return false;
            }
            XmPlayerService.this.cPe.anr();
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean amX() throws RemoteException {
            if (XmPlayerService.this.cPe == null) {
                return false;
            }
            XmPlayerService.this.cPe.anq();
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alS() throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                return XmPlayerService.this.cPd.alS() || alg() == 9;
            }
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(Config config) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.e("XmPlayerService", "代理 setProxyNew " + config);
            XmPlayerService xmPlayerService = XmPlayerService.this;
            xmPlayerService.cKo = config;
            xmPlayerService.cPd.d(config);
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().setHttpConfig(config);
            com.ximalaya.ting.android.opensdk.util.e.a(XmPlayerService.this, config);
            com.ximalaya.ting.android.opensdk.httputil.e.cKo = config;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void amY() throws RemoteException {
            String[] packagesForUid = XmPlayerService.this.getPackageManager().getPackagesForUid(getCallingUid());
            String str = (packagesForUid == null || packagesForUid.length <= 0) ? null : packagesForUid[0];
            if (TextUtils.isEmpty("com.ximalaya.ting.lite") || !"com.ximalaya.ting.lite".equals(str) || XmPlayerService.this.cPj == null) {
                return;
            }
            XmPlayerService.this.cPj.fd(isPlaying());
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void fh(boolean z) throws RemoteException {
            h.fe(XmPlayerService.this).fh(z);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alT() throws RemoteException {
            if (XmPlayerService.this.cPj != null && XmPlayerService.this.cPd != null) {
                if (XmPlayerService.this.cPd.anP() == 9) {
                    return true;
                }
                return (!XmPlayerService.this.cPj.amh() || XmPlayerService.this.cPj.amr() || XmPlayerService.this.cPj.amq() == 2) ? false : true;
            }
            return false;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void l(String str, long j) throws RemoteException {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (XmPlayerService.anZ() == null) {
                return;
            }
            if (!zIsEmpty) {
                try {
                    XmPlayerService.anZ().a((Map<String, String>) null, Arrays.asList((Track) new Gson().fromJson(str, Track.class)));
                    if (!XmPlayerService.anZ().mp(0)) {
                        zIsEmpty = true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.player.a.d.bd("play_info", "setPlayByTrack:" + e.toString());
                    zIsEmpty = true;
                }
            }
            if (zIsEmpty) {
                XmPlayerService.this.o("播放失败", j);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0051  */
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(String str, int i, long j) throws RemoteException {
            boolean z = true;
            boolean z2 = TextUtils.isEmpty(str) || i < 0;
            if (z2) {
                z = z2;
            } else {
                try {
                    com.ximalaya.ting.android.opensdk.model.track.a aVar = (com.ximalaya.ting.android.opensdk.model.track.a) new Gson().fromJson(str, new com.google.gson.c.a<com.ximalaya.ting.android.opensdk.model.track.a<Track>>() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.a.1
                    }.getType());
                    if (aVar.getTracks() == null || aVar.getTracks().size() == 0) {
                        z2 = true;
                    }
                    if (z2) {
                        z = z2;
                    } else {
                        XmPlayerService.anZ().a(aVar.getParams(), aVar.getTracks());
                        if (XmPlayerService.anZ().mp(i)) {
                            z = z2;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.player.a.d.bd("play_info", "setPlayByAlbumTracks:" + e.toString());
                }
            }
            if (z) {
                XmPlayerService.this.o("播放失败", j);
            } else {
                XmPlayerService.this.e("播放成功", 0, j);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmCustomDataCallBack iXmCustomDataCallBack) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "Process " + Binder.getCallingPid() + "has register CustomDataCallBack");
            if (iXmCustomDataCallBack != null) {
                XmPlayerService.this.cOV.register(iXmCustomDataCallBack, new d.a(Binder.getCallingPid(), Binder.getCallingUid()));
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(IXmCustomDataCallBack iXmCustomDataCallBack) throws RemoteException {
            if (iXmCustomDataCallBack != null) {
                XmPlayerService.this.cOV.unregister(iXmCustomDataCallBack);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean F(Track track) throws RemoteException {
            int iIndexOf;
            if (track == null || (iIndexOf = XmPlayerService.this.cPe.alo().indexOf(track)) < 0) {
                return false;
            }
            XmPlayerService.this.cPe.a(iIndexOf, track);
            if (XmPlayerService.this.cNL != null && track != null && XmPlayerService.this.cNL.getDataId() == track.getDataId()) {
                XmPlayerService.this.cNL = track;
            }
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.Kc();
            }
            com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.cPe, XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH));
            return true;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(long j, long j2, int i, long j3) throws RemoteException {
            new HashMap();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int amP() throws RemoteException {
            return XmPlayerService.this.cPd.anH();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alc() throws RemoteException {
            return XmPlayerService.this.cPe.alc();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void E(Track track) throws RemoteException {
            int iIndexOf = XmPlayerService.this.cPe.alo().indexOf(track);
            if (iIndexOf < 0) {
                return;
            }
            XmPlayerService.this.cPe.alo().get(iIndexOf).setDownloadedSaveFilePath(track.getDownloadedSaveFilePath());
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public String amT() throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                return XmPlayerService.this.cPd.amT();
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void setVolume(float f, float f2) throws RemoteException {
            XmPlayerService.this.cPd.setVolume(f, f2);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(long j, int i, int i2, long j2) throws RemoteException {
            new HashMap();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmMainDataSupportDataCallback iXmMainDataSupportDataCallback) throws RemoteException {
            if (iXmMainDataSupportDataCallback != null) {
                XmPlayerService.this.cOX.register(iXmMainDataSupportDataCallback, new d.a(Binder.getCallingPid(), Binder.getCallingUid()));
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(IXmMainDataSupportDataCallback iXmMainDataSupportDataCallback) throws RemoteException {
            if (iXmMainDataSupportDataCallback != null) {
                XmPlayerService.this.cOX.unregister(iXmMainDataSupportDataCallback);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(int i, int i2, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("pageId", i + "");
            map.put("pageSize", i2 + "");
            XmPlayerService.this.a(map, 100, j, "openSDK_getSubscribtAlbumList");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(int i, String str, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("device", "android");
            if (!TextUtils.isEmpty(str)) {
                map.put("timeline", str);
                map.put("sign", "1");
            } else {
                map.put("sign", "2");
            }
            map.put("size", i + "");
            XmPlayerService.this.a(map, 107, j, "openSDK_getAttentionAlbumList");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(long j, int i, int i2, String str, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put("page", i + "");
            if (i2 > 0) {
                map.put("pageSize", i2 + "");
            } else {
                map.put("pageSize", "20");
            }
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, j + "");
            map.put("isAsc", "true");
            map.put("device", "android");
            map.put("url_from", str);
            XmPlayerService.this.a(map, 101, j2, "openSDK_getAlbumData");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(String str, String str2, int i, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("device", "android");
            map.put(com.ximalaya.ting.android.hybridview.e.a.KEY, str2);
            map.put("pageId", i + "");
            map.put("pageSize", "20");
            if ("track".equals(str)) {
                XmPlayerService.this.a(map, 102, j, "openSDK_getRankList");
            } else if ("album".equals(str)) {
                XmPlayerService.this.a(map, 103, j, "openSDK_getRankAlbumList");
            } else if ("anchor".equals(str)) {
                XmPlayerService.this.a(map, 104, j, "openSDK_getRankAnchorList");
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(int i, int i2, int i3, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("page", "" + i2);
            map.put("per_page", "" + i3);
            map.put("condition", "hot");
            map.put("category_name", "all");
            map.put("tag_name", "");
            map.put("device", "android");
            if (i == 1) {
                XmPlayerService.this.a(map, 105, j, "openSDK_recommentTrack");
            } else if (i == 2) {
                map.put("status", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                XmPlayerService.this.a(map, 115, j, "openSDK_recommentAlbum");
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(int i, int i2, int i3, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("device", "android");
            map.put("pageId", "" + i2);
            map.put("pageSize", "" + i3);
            map.put("target", "main");
            if (i == 0) {
                map.put("rankingListId", "21");
                XmPlayerService.this.a(map, 132, j, "openSDK_getNewRankAlbum");
            } else if (i == 1) {
                map.put("rankingListId", "57");
                XmPlayerService.this.a(map, 133, j, "openSDK_getNewRankTrack");
            } else if (i == 2) {
                map.put("rankingListId", "50");
                XmPlayerService.this.a(map, 132, j, "openSDK_getNewRankAlbum");
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void bf(long j) throws RemoteException {
            XmPlayerService.this.a(new HashMap(), 106, j, "openSDK_getUserInfo");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ld(String str) throws RemoteException {
            XmPlayerService.this.cPj.ld(str);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void bg(long j) throws RemoteException {
            XmPlayerService.this.a(new HashMap(), 117, j, "opensdk_get_parse_device_info");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(int i, int i2, boolean z, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("pageId", "" + i);
            map.put("pageSize", "" + i2);
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, "" + z);
            XmPlayerService.this.a(map, 118, j, "opensdk_get_suggest_albums");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void d(int i, int i2, int i3, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put("categoryId", i3 + "");
            map.put("scale", "2");
            map.put("pageId", i + "");
            map.put("pageSize", i2 + "");
            XmPlayerService.this.a(map, 119, j, "opensdk_get_speciallisten");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(int i, int i2, long j, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put("id", j + "");
            map.put("page", i + "");
            map.put("count", i2 + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR, j2, "opensdk_get_subjectdetail");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(String str, boolean z, long j) throws RemoteException {
            long id;
            HashMap map = new HashMap();
            try {
                id = ((Album) new Gson().fromJson(str, Album.class)).getId();
            } catch (Exception e) {
                e.printStackTrace();
                id = 0;
            }
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, id + "");
            map.put("album", str);
            map.put("isSubscribed", z + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.THREAD_INIT_ERROR, j, "opensdk_subscribe_album");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(long j, long j2, boolean z, long j3) throws RemoteException {
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, j2 + "");
            map.put("asc", z + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.DOWNLOAD_HAS_COPY_TBS_ERROR, j3, "opensdk_get_tracklist_bytrackidatalbum");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void j(long j, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, j2, "opensdk_get_recommend_albumlist_by_trackid");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void k(long j, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, j + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, j2, "opensdk_get_recommend_albumlist_by_albumid");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void bh(long j) throws RemoteException {
            XmPlayerService.this.a(new HashMap(), TbsListener.ErrorCode.DOWNLOAD_THROWABLE, j, "opensdk_get_provinces");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(int i, long j, int i2, int i3, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put("radioType", i + "");
            if (i == 2) {
                map.put("provinceCode", j + "");
            }
            map.put("pageSize", i3 + "");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.PAGE_NUM, i2 + "");
            XmPlayerService.this.a(map, TbsListener.ErrorCode.PV_UPLOAD_ERROR, j2, "opensdk_get_radio_list");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void m(String str, long j) throws RemoteException {
            HashMap map = new HashMap();
            map.put(PlayableModel.KIND_RADIO, str);
            XmPlayerService.this.a(map, 127, j, "opensdk_get_radio_schedules");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(int i, int i2, long j) throws RemoteException {
            XmPlayerService.this.a(new HashMap(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, j, "opensdk_get_categories_list");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(long j, int i, int i2, int i3, long j2) throws RemoteException {
            HashMap map = new HashMap();
            map.put("id", j + "");
            map.put("page", i2 + "");
            map.put("count", i3 + "");
            if (i != 0) {
                map.put(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, i + "");
            }
            XmPlayerService.this.a(map, 129, j2, "opensdk_get_albums_by_category_id_and_tag");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void l(long j, long j2) {
            HashMap map = new HashMap();
            map.put("categoryId", j + "");
            XmPlayerService.this.a(map, 130, j2, "opensdk_get_tags_by_category_id");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void m(long j, long j2) {
            HashMap map = new HashMap();
            map.put("device", "android");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
            XmPlayerService.this.a(map, 131, j2, "openSDK_getTrackInfoDetail");
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Track bi(long j) {
            HashMap map = new HashMap();
            map.put("device", "android");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, j + "");
            try {
                Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
                if (clsAkS != null) {
                    return (Track) clsAkS.getMethod("getTrackInfoDetailSync", Map.class).invoke(null, map);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void fg(boolean z) throws RemoteException {
            XmPlayerService.this.cOF = z;
            if (XmPlayerService.this.cPd != null) {
                XmPlayerService.this.cPd.fg(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(CdnConfigModel cdnConfigModel) throws RemoteException {
            com.ximalaya.ting.android.player.a.d.b(cdnConfigModel);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void alO() throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                XmPlayerService.this.cPe.alO();
            }
            com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.cPe, XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH));
            if (XmPlayerService.this.cPj != null) {
                XmPlayerService.this.cPj.amo();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void mg(int i) throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                XmPlayerService.this.cPe.mg(i);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public String ll(String str) throws RemoteException {
            return XmPlayerService.this.lo(str);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void i(long j, int i) throws RemoteException {
            j(j, i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public String lm(String str) throws RemoteException {
            return XmPlayerService.this.lp(str);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void eW(boolean z) throws RemoteException {
            XmPlayerService.this.bMR = z;
            if (XmPlayerService.this.cPf != null) {
                XmPlayerService.this.cPf.eW(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(RecordModel recordModel) throws RemoteException {
            if (XmPlayerService.this.cPh != null) {
                XmPlayerService.this.cPh.a(recordModel);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean ali() throws RemoteException {
            if (XmPlayerService.this.cPd == null) {
                return XmPlayerService.this.cOF;
            }
            XmPlayerService xmPlayerService = XmPlayerService.this;
            xmPlayerService.cOF = xmPlayerService.cPd.ali();
            return XmPlayerService.this.cOF;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void mh(int i) throws RemoteException {
            com.ximalaya.ting.android.opensdk.a.a.environmentId = i;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void eX(boolean z) throws RemoteException {
            com.ximalaya.ting.android.opensdk.b.b.akO();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void el(boolean z) {
            com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
            if (aVar != null) {
                aVar.el(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ek(boolean z) {
            com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
            if (aVar != null) {
                aVar.ek(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(HistoryModel historyModel) {
            com.ximalaya.ting.android.routeservice.service.c.a aVar = (com.ximalaya.ting.android.routeservice.service.c.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.a.class);
            if (aVar != null) {
                aVar.c(historyModel);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void cT(boolean z) {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.cT(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(Radio radio) {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.a(radio);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Track as(long j) {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.as(j);
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Radio at(long j) {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.at(j);
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public List<HistoryModel> getTrackList() {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.getTrackList();
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public List<Radio> JX() {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.JX();
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void A(Track track) {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.j(track);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void j(long j, int i) {
            XmPlayerService.this.j(j, i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(Track track, int i, int i2) {
            XmPlayerService.this.cPh.a(track, i, i2);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void mt(int i) throws RemoteException {
            XmPlayerService.this.cPh.mt(i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void mu(int i) throws RemoteException {
            XmPlayerService.this.cPh.mu(i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Map<String, String> ana() {
            return XmPlayerService.this.cPh.ana();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void G(Track track) throws RemoteException {
            if (XmPlayerService.this.aoh() != null) {
                XmPlayerService.this.aoh().G(track);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void fa(boolean z) throws RemoteException {
            if (h.fe(XmPlayerService.this) != null) {
                h.fe(XmPlayerService.this).fo(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmFlvDataCallback iXmFlvDataCallback) throws RemoteException {
            if (iXmFlvDataCallback != null) {
                XmPlayerService.this.cOZ.register(iXmFlvDataCallback);
                t.a(XmPlayerService.this.cPo);
            } else {
                t.a((com.ximalaya.ting.android.player.b.d) null);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IXmPlayHistoryListener iXmPlayHistoryListener) {
            XmPlayerService.this.cOY.register(iXmPlayHistoryListener);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int anb() {
            if (XmPlayerService.this.cPd != null) {
                return XmPlayerService.this.cPd.anL();
            }
            return 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void cn(int i, int i2) throws RemoteException {
            if (XmPlayerService.this.cPj != null) {
                XmPlayerService.this.cPj.cn(i, i2);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void fb(boolean z) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.a.d.cLh = z;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void anc() throws RemoteException {
            XmPlayerService.this.aoo();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void fi(boolean z) throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                XmPlayerService.this.cPd.fi(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void and() throws RemoteException {
            if (XmPlayerService.this.cPf != null) {
                XmPlayerService.this.cPf.and();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void p(boolean z, boolean z2) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.isDebug = z;
            v.isDebug = z2;
            v.cVt = z2;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void JY() {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.JY();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void JZ() {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.JZ();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void eY(boolean z) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.a.d.cLF = z;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void alZ() throws RemoteException {
            if (XmPlayerService.this.cPd != null) {
                XmPlayerService.this.cPd.anJ();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void eZ(boolean z) throws RemoteException {
            try {
                Field declaredField = Class.forName("com.ximalaya.ting.android.host.manager.c.a").getDeclaredField("checkAdContent");
                declaredField.setAccessible(true);
                declaredField.set(null, Boolean.valueOf(z));
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    throw new RuntimeException("AdManager 类路径发生变化");
                }
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void co(int i, int i2) throws RemoteException {
            if (XmPlayerService.this.cPj != null) {
                XmPlayerService.this.cPj.co(i, i2);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int au(long j) {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.au(j);
            }
            return 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void e(long j, int i) {
            if (XmPlayerService.this.cPq != null) {
                XmPlayerService.this.cPq.e(j, i);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int JW() {
            if (XmPlayerService.this.cPq != null) {
                return XmPlayerService.this.cPq.JW();
            }
            return 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void aB(List<Track> list) throws RemoteException {
            if (XmPlayerService.this.cPe != null) {
                XmPlayerService.this.cPe.aB(list);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public long amZ() {
            return i.cjd;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ej(boolean z) throws RemoteException {
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.ej(z);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void mi(int i) throws RemoteException {
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.kv(i);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ane() throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().ff(XmPlayerService.this.getApplicationContext());
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().c(new com.ximalaya.ting.android.opensdk.player.service.a() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.a.2
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void LT() {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).LT();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                    try {
                        com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aox();
                        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "MixPlayerService savePlayInfo");
                        if (XmPlayerService.anZ() != null) {
                            XmPlayerService.anZ().aoo();
                        }
                        boolean zEY = com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH);
                        if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() == null || com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                            return;
                        }
                        com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA(), XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY);
                        com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, zEY, false, true);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void LU() {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).LU();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                    if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() == null || com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH), true);
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void LV() {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).LV();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void jM(int i) {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i2)).jM(i);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void LW() {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).LW();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                    if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() == null || com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH), true);
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void f(String str, int i, String str2) {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i2)).f(str, i, str2);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                    if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() == null || com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() == null) {
                        return;
                    }
                    com.ximalaya.ting.android.opensdk.player.b.c.fc(XmPlayerService.this.cKH).a(XmPlayerService.this.Gs, XmPlayerService.this.Ge, XmPlayerService.this.cli, com.ximalaya.ting.android.opensdk.player.b.b.eY(XmPlayerService.this.cKH), true);
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void a(double d, boolean z) {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).a(d, z);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                }

                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // com.ximalaya.ting.android.opensdk.player.service.a
                public void k(double d) {
                    synchronized (XmPlayerService.class) {
                        int iBeginBroadcast = XmPlayerService.this.cOU.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            try {
                                ((IMixPlayerEventDispatcher) XmPlayerService.this.cOU.getBroadcastItem(i)).k(d);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        XmPlayerService.this.cOU.finishBroadcast();
                    }
                }
            });
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void anf() throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().onDestroy();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void s(double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().z(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(double d, String str) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().b(d, str);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(Map map, double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().a(d, map);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Map<String, Object> q(double d) throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().B(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(double d, float f, float f2) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().b(d, f, f2);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(double d, boolean z) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().d(d, z);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(double d, float f) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().b(d, f);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void t(double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().C(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void u(double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().D(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void bj(long j) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().bl(j);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void c(double d, int i) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().e(d, i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void v(double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().E(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void d(double d, int i) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().f(d, i);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public long r(double d) throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().F(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public String w(double d) throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().G(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public List ani() throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoz();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public Map ang() throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().ang();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public int anh() throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoB();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void N(Map map) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().O(map);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public MixTrack alK() throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean x(double d) throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().H(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public boolean alL() throws RemoteException {
            return com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void anj() throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().start();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void ank() throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().pause();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void y(double d) throws RemoteException {
            com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().A(d);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(IMixPlayerEventDispatcher iMixPlayerEventDispatcher) throws RemoteException {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "Process " + Binder.getCallingPid() + "has register IMixPlayerEventDispatcher");
            if (iMixPlayerEventDispatcher == null || XmPlayerService.this.cOU == null) {
                return;
            }
            XmPlayerService.this.cOU.register(iMixPlayerEventDispatcher, new d.a(Binder.getCallingPid(), Binder.getCallingUid()));
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void b(IMixPlayerEventDispatcher iMixPlayerEventDispatcher) throws RemoteException {
            if (iMixPlayerEventDispatcher == null || XmPlayerService.this.cOU == null) {
                return;
            }
            XmPlayerService.this.cOU.unregister(iMixPlayerEventDispatcher);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayer
        public void a(ConfigWrapItem configWrapItem) throws RemoteException {
            if (configWrapItem != null) {
                configWrapItem.onHandleItem();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, String> map, final int i, final long j, String str) {
        com.ximalaya.ting.android.xmutil.d.e("XmPlayerService", "getRequestMData   type = " + i + "   ; urlKey = " + str);
        a("getStringByUrlForOpenSDK", map, new com.ximalaya.ting.android.opensdk.httputil.f<String>() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.2
            @Override // com.ximalaya.ting.android.opensdk.httputil.f
            public void onSuccess(String str2) {
                XmPlayerService.this.d(str2, i, j);
            }

            @Override // com.ximalaya.ting.android.opensdk.httputil.f
            public void onError(int i2, String str2) {
                XmPlayerService.this.n(str2, j);
            }
        }, str);
    }

    public static <T> void a(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.httputil.f<T> fVar, Object... objArr) {
        Class clsAkS = com.ximalaya.ting.android.opensdk.httputil.b.akS();
        if (clsAkS == null) {
            return;
        }
        Class<?>[] clsArr = new Class[objArr.length + 2];
        clsArr[0] = Map.class;
        clsArr[1] = com.ximalaya.ting.android.opensdk.httputil.f.class;
        for (int i = 2; i < clsArr.length; i++) {
            clsArr[i] = objArr[i - 2].getClass();
        }
        try {
            Method declaredMethod = clsAkS.getDeclaredMethod(str, clsArr);
            Object[] objArr2 = new Object[objArr.length + 2];
            objArr2[0] = map;
            objArr2[1] = fVar;
            for (int i2 = 2; i2 < objArr2.length; i2++) {
                objArr2[i2] = objArr[i2 - 2];
            }
            if (objArr2.length < 2) {
                return;
            }
            declaredMethod.invoke(null, objArr2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str, int i, long j) {
        RemoteCallbackList<IXmMainDataSupportDataCallback> remoteCallbackList = this.cOX;
        if (remoteCallbackList == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            try {
                ((IXmMainDataSupportDataCallback) this.cOX.getBroadcastItem(i2)).a(str, i, j);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        this.cOX.finishBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str, long j) {
        RemoteCallbackList<IXmMainDataSupportDataCallback> remoteCallbackList = this.cOX;
        if (remoteCallbackList == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IXmMainDataSupportDataCallback) this.cOX.getBroadcastItem(i)).k(str, j);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        this.cOX.finishBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, int i, long j) {
        d(str, i, j);
        RemoteCallbackList<IXmCustomDataCallBack> remoteCallbackList = this.cOV;
        if (remoteCallbackList == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            try {
                ((IXmCustomDataCallBack) this.cOV.getBroadcastItem(i2)).u(str, i);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        this.cOV.finishBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, long j) {
        n(str, j);
        RemoteCallbackList<IXmCustomDataCallBack> remoteCallbackList = this.cOV;
        if (remoteCallbackList == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IXmCustomDataCallBack) this.cOV.getBroadcastItem(i)).onError(str);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        this.cOV.finishBroadcast();
    }

    public PlayableModel aof() {
        return this.cPe.anp();
    }

    public boolean aog() {
        return this.cPd.alq();
    }

    public f aoh() {
        return this.cPe;
    }

    public i aoi() {
        return this.cPd;
    }

    public String amT() {
        i iVar = this.cPd;
        if (iVar != null) {
            return iVar.amT();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aoj() throws Throwable {
        long jCurrentTimeMillis = this.cPy - System.currentTimeMillis();
        if (this.cPy <= 0 || jCurrentTimeMillis > 0) {
            return;
        }
        this.cPy = 0L;
        try {
            if (aoa().alg() == 3) {
                fs(false);
            } else {
                this.cPz = true;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public Handler aok() {
        if (this.cPA == null) {
            this.cPA = new Handler(Looper.getMainLooper());
        }
        return this.cPA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aol() {
        if (this.cPy <= 0) {
            return;
        }
        if (this.cPB == null) {
            this.cPB = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.service.XmPlayerService.3
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    XmPlayerService.this.aoj();
                    XmPlayerService.this.aok().postDelayed(XmPlayerService.this.cPB, 500L);
                }
            };
        }
        aok().postDelayed(this.cPB, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aom() {
        if (aok() == null || this.cPB == null) {
            return;
        }
        aok().removeCallbacks(this.cPB);
    }

    public void Ko() {
        try {
            if (this.cPk != null) {
                this.cPk.Ko();
            }
        } catch (RemoteException e) {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "close app " + e.toString());
        }
        try {
            com.ximalaya.ting.android.opensdk.player.a.akZ();
            com.ximalaya.ting.android.opensdk.player.b.akZ();
            stopSelf();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (mService == null || com.ximalaya.ting.android.opensdk.util.c.aI(this, "com.ximalaya.ting.lite")) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "close app use stopself");
        try {
            stopSelf();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void aon() {
        try {
            if (mService == null) {
                return;
            }
            Notification notificationAmx = com.ximalaya.ting.android.opensdk.player.b.c.fc(this).amx();
            if (notificationAmx != null) {
                mService.startForeground(R.attr.id, notificationAmx);
            } else if (this.Ge != null) {
                mService.startForeground(R.attr.id, this.Ge);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e7 A[Catch: Exception -> 0x0112, TryCatch #1 {Exception -> 0x0112, blocks: (B:16:0x0051, B:18:0x0055, B:20:0x006c, B:22:0x0070, B:24:0x0074, B:26:0x0080, B:28:0x008a, B:29:0x00bc, B:30:0x00e7, B:34:0x00f9, B:38:0x0107), top: B:46:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:37:0x0106  */
    public void aoo() {
        boolean z;
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "call setNotification " + this.cPp);
        if (this.cPp) {
            aon();
            return;
        }
        boolean z2 = true;
        this.cPp = true;
        Class<?> cls = null;
        try {
            cls = Class.forName("com.ximalaya.ting.android.host.activity.MainActivity");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (cls == null) {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "setNotification but clazz == null");
            return;
        }
        Notification notificationA = com.ximalaya.ting.android.opensdk.player.b.c.fc(mService.getApplicationContext()).a(mService.getApplicationContext(), cls, this.cMQ);
        if (notificationA != null) {
            try {
                if (mService != null) {
                    com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "setNotification");
                    mService.startForeground(R.attr.id, notificationA);
                    this.Ge = notificationA;
                    this.cli = R.attr.id;
                    if (this.cKH != null && this.cPe != null && this.Gs != null) {
                        boolean zEY = com.ximalaya.ting.android.opensdk.player.b.b.eY(this.cKH);
                        if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() != null && com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() != null) {
                            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "init MixPlayTrack Notification");
                            com.ximalaya.ting.android.opensdk.player.b.c.fc(this.cKH).a(com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA(), this.Gs, this.Ge, this.cli, zEY);
                            com.ximalaya.ting.android.opensdk.player.b.c.fc(this.cKH).a(this.Gs, this.Ge, this.cli, zEY, true);
                        } else {
                            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", "init Common Track Notification");
                            com.ximalaya.ting.android.opensdk.player.b.c.fc(this.cKH).a(this.cPe, this.Gs, this.Ge, this.cli, zEY);
                            com.ximalaya.ting.android.opensdk.player.b.c.fc(this.cKH).a(this.Gs, this.Ge, this.cli, zEY, false);
                        }
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("notification == null ? ");
                    if (notificationA == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(" mService == null ? ");
                    if (mService == null) {
                        z2 = false;
                    }
                    sb.append(z2);
                    com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", sb.toString());
                }
            } catch (Exception e2) {
                com.ximalaya.ting.android.player.a.d.bd("play_info", "setNotification:" + e2.toString());
            }
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("notification == null ? ");
            if (notificationA == null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append(" mService == null ? ");
            if (mService == null) {
                z2 = false;
            }
            sb2.append(z2);
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerService", sb2.toString());
        }
    }

    public PlayableModel aop() {
        f fVar = this.cPe;
        if (fVar != null) {
            return fVar.anp();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(PlayableModel playableModel, PlayableModel playableModel2) {
        if (playableModel2 == null || this.cPq == null) {
            return;
        }
        if (playableModel != null && PlayableModel.KIND_SCHEDULE.equalsIgnoreCase(playableModel.getKind()) && playableModel.getDataId() > 0) {
            this.cPq.e(playableModel.getDataId(), System.currentTimeMillis());
        }
        if ("track".equalsIgnoreCase(playableModel2.getKind())) {
            Track track = (Track) playableModel2;
            if (track.getAlbum() == null || track.getType() == 4 || track.getType() == 6 || track.getPlaySource() == 31) {
                return;
            }
            this.cPq.j(track);
            return;
        }
        if (PlayableModel.KIND_SCHEDULE.equalsIgnoreCase(playableModel2.getKind())) {
            this.cPq.b(m(playableModel2));
        } else if (PlayableModel.KIND_RADIO.equalsIgnoreCase(playableModel2.getKind())) {
            Radio radioS = com.ximalaya.ting.android.opensdk.util.i.S((Track) playableModel2);
            if (radioS.isActivityLive()) {
                return;
            }
            this.cPq.b(radioS);
        }
    }

    private Radio m(PlayableModel playableModel) {
        Schedule scheduleT = com.ximalaya.ting.android.opensdk.util.i.T((Track) playableModel);
        Radio radio = new Radio();
        radio.setDataId(scheduleT.getRadioId());
        radio.setKind(PlayableModel.KIND_SCHEDULE);
        radio.setRadioName(scheduleT.getRadioName());
        radio.setProgramName(scheduleT.getRelatedProgram().getProgramName());
        radio.setScheduleID(scheduleT.getDataId());
        radio.setCoverUrlSmall(scheduleT.getRelatedProgram().getBackPicUrl());
        radio.setCoverUrlLarge(scheduleT.getRelatedProgram().getBackPicUrl());
        radio.setUpdateAt(System.currentTimeMillis());
        radio.setRate24AacUrl(scheduleT.getRelatedProgram().getRate24AacUrl());
        radio.setRate24TsUrl(scheduleT.getRelatedProgram().getRate24AacUrl());
        radio.setRate64AacUrl(scheduleT.getRelatedProgram().getRate64AacUrl());
        radio.setRate64TsUrl(scheduleT.getRelatedProgram().getRate64TsUrl());
        radio.setRadioPlayCount(scheduleT.getRadioPlayCount());
        radio.setProgramId(scheduleT.getRelatedProgram().getProgramId());
        return radio;
    }

    public void seekTo(int i) {
        if (aoa() != null) {
            try {
                aoa().mr(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int getDuration() {
        if (aoa() == null) {
            return 0;
        }
        try {
            return aoa().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int amP() {
        if (aoa() == null) {
            return 0;
        }
        try {
            return aoa().amP();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public f.a aoq() {
        if (aoh() != null) {
            try {
                return aoh().alm();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f.a.PLAY_MODEL_LIST;
    }

    public void cs(int i, int i2) {
        c cVar = this.cOB;
        if (cVar != null) {
            cVar.bK(i, i2);
        }
    }

    public void a(com.ximalaya.ting.android.opensdk.player.a.d.c cVar) {
        this.cMf = cVar;
    }

    public void a(com.ximalaya.ting.android.opensdk.player.a.d.b bVar) {
        this.cLH = bVar;
    }

    public void a(com.ximalaya.ting.android.opensdk.player.a.d.a aVar) {
        this.cLG = aVar;
    }

    public void aor() throws Throwable {
        if (this.cPd != null) {
            com.ximalaya.ting.android.xmutil.d.logToSd("playPauseNoNotif:" + Arrays.toString(Thread.currentThread().getStackTrace()) + ":playPauseNoNotif");
            this.cPd.fr(false);
        }
    }

    public static void e(c cVar) {
        if (cVar != null) {
            cPr.add(cVar);
        }
    }
}
