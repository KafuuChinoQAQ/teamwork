package com.ximalaya.ting.android.opensdk.player;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.advertis.AdvertisList;
import com.ximalaya.ting.android.opensdk.model.configure.ConfigWrapItem;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher;
import com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher;
import com.ximalaya.ting.android.opensdk.player.service.IXmCommonBusinessDispatcher;
import com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback;
import com.ximalaya.ting.android.opensdk.player.service.IXmFlvDataCallback;
import com.ximalaya.ting.android.opensdk.player.service.IXmPlayHistoryListener;
import com.ximalaya.ting.android.opensdk.player.service.IXmPlayer;
import com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack;
import com.ximalaya.ting.android.opensdk.util.f;
import com.ximalaya.ting.android.opensdk.util.i;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.b.d;
import com.ximalaya.ting.android.player.p;
import com.ximalaya.ting.android.routeservice.base.IXmDataChangedCallback;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a cKF;
    private static Config cKL;
    private boolean bXg;
    private PlayableModel bvj;
    private IXmPlayer cKG;
    private Context cKH;
    private d cKR;
    private InterfaceC0275a cKT;
    private com.ximalaya.ting.android.opensdk.player.service.b cKV;
    private IXmDataCallback cLc;
    private List<Track> cLe;
    private static byte[] cfI = new byte[0];
    private static int cKK = 20;
    private static int cLf = 1;
    private boolean cbK = false;
    private boolean cKI = false;
    private List<com.ximalaya.ting.android.opensdk.player.service.c> cKM = new CopyOnWriteArrayList();
    private List<com.ximalaya.ting.android.opensdk.player.service.a> cKN = new CopyOnWriteArrayList();
    private List<com.ximalaya.ting.android.opensdk.player.a.b> cKO = new CopyOnWriteArrayList();
    private List<IXmDataChangedCallback> cKP = new CopyOnWriteArrayList();
    private Set<b> cKQ = new HashSet();
    private ServiceConnection cbM = new ServiceConnection() { // from class: com.ximalaya.ting.android.opensdk.player.a.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "onServiceDisconnected");
            a.this.cbK = false;
            a.this.cKH.unbindService(a.this.cbM);
            a.this.cKI = false;
            f.apC();
            if (f.cSh || com.ximalaya.ting.android.opensdk.util.c.fl(a.this.cKH)) {
                a.this.init(true);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "onServiceConnected progress:" + Process.myPid());
                a.this.cbK = true;
                a.this.cKI = true;
                a.this.cKG = IXmPlayer.Stub.H(iBinder);
                a.this.cKG.a(a.this.cKX);
                a.this.cKG.a(a.this.cKW);
                a.this.cKG.a(a.this.cKZ);
                a.this.cKG.fb(a.this.cLh);
                a.this.cKG.a(a.this.cKY);
                a.this.cKG.fi(a.this.cLi);
                if (a.this.cKR != null) {
                    a.this.cKG.a(a.this.cLa);
                }
                if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(a.this.cKH)) {
                    a.this.cKG.mh(a.cLf);
                    a.this.cKG.a(a.this.cKU);
                    a.this.cKG.a(a.this.cLd);
                }
                a.this.akX();
                a.this.aln();
                com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "onServiceConnected123");
                for (InterfaceC0275a interfaceC0275a : a.this.cKS) {
                    if (interfaceC0275a != null) {
                        interfaceC0275a.onConnected();
                    }
                }
                if (a.this.cKT != null) {
                    a.this.cKT.onConnected();
                }
                a.this.bvj = a.this.cKG.me(a.this.cKG.amO());
                boolean z = a.this.bXg;
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    z = m.fr(a.this.cKH).getBoolean("check_ad_content", true) && a.this.bXg;
                }
                a.this.cKG.eZ(z);
                if (!a.this.cKG.isPlaying() && !a.this.cKG.alP()) {
                    a.this.cKG.and();
                }
                f.fo(a.this.cKH);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private Set<InterfaceC0275a> cKS = new HashSet();
    private IXmCommonBusinessDispatcher.Stub cKU = new IXmCommonBusinessDispatcher.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.2
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmCommonBusinessDispatcher
        public String k(Track track) throws RemoteException {
            if (a.this.cKV != null) {
                return a.this.cKV.k(track);
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmCommonBusinessDispatcher
        public void l(Track track) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(19);
            messageObtainMessage.obj = track;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmCommonBusinessDispatcher
        public void Ko() throws RemoteException {
            a.this.cKJ.removeCallbacksAndMessages(null);
            a.this.cKJ.obtainMessage(20).sendToTarget();
        }
    };
    private IXmAdsEventDispatcher.Stub cKW = new IXmAdsEventDispatcher.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.3
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void a(Advertis advertis, int i) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(16);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = advertis;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void Ne() throws RemoteException {
            a.this.cKJ.obtainMessage(12).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void a(AdvertisList advertisList) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(13);
            messageObtainMessage.obj = advertisList;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void bM(int i, int i2) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(18);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = i2;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void Nh() throws RemoteException {
            a.this.cKJ.obtainMessage(17).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void Ng() throws RemoteException {
            a.this.cKJ.obtainMessage(15).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmAdsEventDispatcher
        public void Nf() throws RemoteException {
            a.this.cKJ.obtainMessage(14).sendToTarget();
        }
    };
    private IXmPlayerEventDispatcher.Stub cKX = new IXmPlayerEventDispatcher.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.4
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Kl() throws RemoteException {
            a.this.cKJ.obtainMessage(5).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Kj() throws RemoteException {
            a.this.cKJ.obtainMessage(3).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Kh() throws RemoteException {
            a.this.cKJ.obtainMessage(1).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void bK(int i, int i2) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(7);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = i2;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Ki() throws RemoteException {
            a.this.cKJ.obtainMessage(2).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Kk() throws RemoteException {
            a.this.cKJ.obtainMessage(4).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void c(XmPlayerException xmPlayerException) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(10);
            messageObtainMessage.obj = xmPlayerException;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void jp(int i) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(9);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Km() throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(6);
            messageObtainMessage.obj = true;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void Kn() throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(6);
            messageObtainMessage.obj = false;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayerEventDispatcher
        public void b(Track track, Track track2) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(8);
            messageObtainMessage.obj = new Object[]{track, track2};
            messageObtainMessage.sendToTarget();
        }
    };
    private IMixPlayerEventDispatcher cKY = new IMixPlayerEventDispatcher.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.5
        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void LT() throws RemoteException {
            a.this.cKJ.obtainMessage(24).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void LU() throws RemoteException {
            a.this.cKJ.obtainMessage(25).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void LV() throws RemoteException {
            a.this.cKJ.obtainMessage(26).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void jM(int i) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(29);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void LW() throws RemoteException {
            a.this.cKJ.obtainMessage(27).sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void f(String str, int i, String str2) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(28);
            Bundle bundle = new Bundle();
            bundle.putString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str);
            bundle.putString("msg", str2);
            bundle.putInt("code", i);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void a(double d, boolean z) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(30);
            Bundle bundle = new Bundle();
            bundle.putDouble(com.ximalaya.ting.android.hybridview.e.a.KEY, d);
            bundle.putBoolean("isPlaying", z);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IMixPlayerEventDispatcher
        public void k(double d) throws RemoteException {
            Message messageObtainMessage = a.this.cKJ.obtainMessage(31);
            Bundle bundle = new Bundle();
            bundle.putDouble(com.ximalaya.ting.android.hybridview.e.a.KEY, d);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    };
    private IXmPlayHistoryListener.Stub cKZ = new IXmPlayHistoryListener.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.6
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmPlayHistoryListener
        public void alW() throws RemoteException {
            a.this.cKJ.obtainMessage(21).sendToTarget();
        }
    };
    private IXmFlvDataCallback.Stub cLa = new IXmFlvDataCallback.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.7
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmFlvDataCallback
        public void d(int i, byte[] bArr) throws RemoteException {
            a.this.cKJ.obtainMessage(22, i, 0, bArr).sendToTarget();
        }
    };
    com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a cJX = new com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a() { // from class: com.ximalaya.ting.android.opensdk.player.a.8
        @Override // com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a
        public void a(boolean z, Config config) {
            a.this.setHttpConfig(config);
        }
    };
    private boolean cLb = false;
    private IXmDataCallback.Stub cLd = new IXmDataCallback.Stub() { // from class: com.ximalaya.ting.android.opensdk.player.a.9
        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback
        public void a(List<Track> list, boolean z, boolean z2) throws RemoteException {
            if (a.this.cLc != null) {
                a.this.cLc.a(list, z, z2);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.service.IXmDataCallback
        public void c(int i, String str, boolean z) throws RemoteException {
            if (a.this.cLc != null) {
                a.this.cLc.c(i, str, z);
            }
        }
    };
    private int cLg = 0;
    private boolean cLh = false;
    private boolean cLi = false;
    private c cKJ = new c(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.player.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0275a {
        void onConnected();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void Zf();
    }

    public void a(InterfaceC0275a interfaceC0275a) {
        this.cKS.add(interfaceC0275a);
    }

    public void b(InterfaceC0275a interfaceC0275a) {
        this.cKS.remove(interfaceC0275a);
    }

    public void a(com.ximalaya.ting.android.opensdk.player.service.b bVar) {
        this.cKV = bVar;
    }

    public static a eS(Context context) {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            Context context2 = (context != null || cKF == null) ? context : cKF.cKH;
            if (context2 != null && !com.ximalaya.ting.android.opensdk.util.c.isMainProcess(context2)) {
                Thread.dumpStack();
                throw new RuntimeException("only main process can use this method");
            }
        }
        if (cKF == null) {
            synchronized (cfI) {
                if (cKF == null) {
                    cKF = new a(context);
                }
            }
        }
        return cKF;
    }

    public void setHttpConfig(Config config) {
        cKL = config;
        if (akY()) {
            try {
                akX();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void akX() throws RemoteException {
        IXmPlayer iXmPlayer = this.cKG;
        if (iXmPlayer != null) {
            iXmPlayer.c(cKL);
        }
    }

    private boolean akY() {
        IXmPlayer iXmPlayer;
        return this.cbK && (iXmPlayer = this.cKG) != null && iXmPlayer.asBinder() != null && this.cKG.asBinder().isBinderAlive();
    }

    private boolean VN() {
        IXmPlayer iXmPlayer;
        if (this.cbK && (iXmPlayer = this.cKG) != null && iXmPlayer.asBinder() != null && this.cKG.asBinder().isBinderAlive()) {
            return true;
        }
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "checkConnectionStatus disconnected");
        init(true);
        return false;
    }

    private a(Context context) {
        this.cKH = context.getApplicationContext();
    }

    public boolean isConnected() {
        return this.cbK;
    }

    public void b(com.ximalaya.ting.android.opensdk.player.service.c cVar) {
        if (cVar == null || this.cKM.contains(cVar)) {
            return;
        }
        this.cKM.add(cVar);
        try {
            if (VN()) {
                this.cKX.jp(this.cKG.anb());
                if (this.cKG.isPlaying()) {
                    this.cKX.bK(this.cKG.amP(), this.cKG.getDuration());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(com.ximalaya.ting.android.opensdk.player.service.c cVar) {
        List<com.ximalaya.ting.android.opensdk.player.service.c> list;
        if (cVar == null || (list = this.cKM) == null) {
            return;
        }
        list.remove(cVar);
    }

    public void a(com.ximalaya.ting.android.opensdk.player.a.b bVar) {
        if (bVar == null || this.cKO.contains(bVar)) {
            return;
        }
        this.cKO.add(bVar);
    }

    public void b(com.ximalaya.ting.android.opensdk.player.a.b bVar) {
        List<com.ximalaya.ting.android.opensdk.player.a.b> list;
        if (bVar == null || (list = this.cKO) == null) {
            return;
        }
        list.remove(bVar);
    }

    public void c(IXmDataChangedCallback iXmDataChangedCallback) {
        if (iXmDataChangedCallback == null || this.cKP.contains(iXmDataChangedCallback)) {
            return;
        }
        this.cKP.add(iXmDataChangedCallback);
    }

    public void d(IXmDataChangedCallback iXmDataChangedCallback) {
        List<IXmDataChangedCallback> list;
        if (iXmDataChangedCallback == null || (list = this.cKP) == null) {
            return;
        }
        list.remove(iXmDataChangedCallback);
    }

    public void eS(boolean z) {
        this.cLb = z;
    }

    public void init(boolean z) {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.a(this.cJX);
        }
        if (this.cLb) {
            return;
        }
        try {
            boolean z2 = false;
            if (Build.VERSION.SDK_INT >= 26) {
                if (!z && !com.ximalaya.ting.android.opensdk.util.c.fl(this.cKH)) {
                    return;
                }
                this.cKH.startForegroundService(XmPlayerService.s(this.cKH, true));
                z2 = true;
            } else {
                this.cKH.startService(XmPlayerService.s(this.cKH, false));
            }
            if (!this.cKI) {
                this.cKI = this.cKH.bindService(XmPlayerService.s(this.cKH, z2), this.cbM, 1);
            }
            com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "Bind ret " + this.cKI);
        } catch (Exception e) {
            e.printStackTrace();
        }
        b(f.cOB);
    }

    public static void akZ() {
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "unBind release");
        if (cKF != null) {
            if (cKF.cKI || (cKF.cKG != null && cKF.cKG.asBinder() != null && cKF.cKG.asBinder().isBinderAlive())) {
                cKF.cKH.unbindService(cKF.cbM);
                cKF.cKI = false;
            }
            cKF.cKM.clear();
            cKF.cKO.clear();
            cKF.cKP.clear();
            cKF.cKS.clear();
            cKF.cKT = null;
            cKF.bvj = null;
            cKF.cbK = false;
            cKF.cKG = null;
            cKF = null;
        }
    }

    public static void release() {
        com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "release");
        if (cKF != null) {
            cKF.pause();
            cKF.stop();
            if (cKF.cKI || (cKF.cKG != null && cKF.cKG.asBinder() != null && cKF.cKG.asBinder().isBinderAlive())) {
                cKF.cKH.unbindService(cKF.cbM);
                cKF.cKI = false;
            }
            cKF.cKH.stopService(XmPlayerService.s(cKF.cKH, false));
            cKF.cKM.clear();
            cKF.cKO.clear();
            cKF.cKP.clear();
            cKF.cKS.clear();
            cKF.cKT = null;
            cKF.bvj = null;
            cKF.cbK = false;
            cKF.cKG = null;
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.b(cKF.cJX);
            }
        }
    }

    public void ala() {
        this.bvj = null;
    }

    public void a(b bVar) {
        this.cKQ.add(bVar);
    }

    public boolean alb() {
        if (!VN()) {
            return false;
        }
        try {
            return this.cKG.alb();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alc() {
        if (!akY()) {
            return true;
        }
        try {
            return this.cKG.alc();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public void ald() {
        if (akY()) {
            try {
                this.cKG.ald();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void el(boolean z) {
        if (akY()) {
            try {
                this.cKG.el(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ek(boolean z) {
        if (akY()) {
            try {
                this.cKG.ek(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void c(HistoryModel historyModel) {
        if (akY()) {
            try {
                this.cKG.c(historyModel);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void cT(boolean z) {
        if (akY()) {
            try {
                this.cKG.cT(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(Radio radio) {
        if (akY()) {
            try {
                this.cKG.a(radio);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Track as(long j) {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.as(j);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Radio at(long j) {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.at(j);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<HistoryModel> getTrackList() {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.getTrackList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int JW() {
        if (!akY()) {
            return 0;
        }
        try {
            return this.cKG.JW();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<Radio> JX() {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.JX();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void JZ() {
        if (akY()) {
            try {
                this.cKG.JZ();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void A(Track track) {
        if (akY()) {
            try {
                this.cKG.A(track);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ale() {
        if (isConnected()) {
            try {
                this.cKG.anc();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void alf() {
        if (akY()) {
            try {
                this.cKG.alf();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void JY() {
        if (akY()) {
            try {
                this.cKG.JY();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int au(long j) {
        if (!akY()) {
            return 0;
        }
        try {
            return this.cKG.au(j);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void e(long j, int i) {
        if (akY()) {
            try {
                this.cKG.e(j, i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(IXmDataCallback iXmDataCallback) {
        this.cLc = iXmDataCallback;
    }

    public int alg() {
        if (!akY()) {
            return 7;
        }
        try {
            return this.cKG.alg();
        } catch (Exception e) {
            e.printStackTrace();
            return 7;
        }
    }

    public int getCurrentIndex() {
        if (!akY()) {
            return -1;
        }
        try {
            return this.cKG.amO();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private PlayableModel B(Track track) {
        if (!VN()) {
            return null;
        }
        int iAmQ = -1;
        try {
            iAmQ = this.cKG.amQ();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (track != null) {
            if (iAmQ == 2) {
                return PlayableModel.KIND_SCHEDULE.equals(track.getKind()) ? i.T(track) : track;
            }
            if (iAmQ == 3) {
                if (PlayableModel.KIND_RADIO.equals(track.getKind())) {
                    return i.S(track);
                }
                if (PlayableModel.KIND_SCHEDULE.equals(track.getKind())) {
                    return i.T(track);
                }
            }
        }
        return null;
    }

    public PlayableModel alh() {
        return eU(true);
    }

    public Track eT(boolean z) {
        if (!akY()) {
            return null;
        }
        PlayableModel playableModel = this.bvj;
        if (playableModel != null && z) {
            return (Track) playableModel;
        }
        try {
            return this.cKG.me(this.cKG.amO());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public PlayableModel eU(boolean z) {
        if (!akY()) {
            return null;
        }
        PlayableModel playableModel = this.bvj;
        if (playableModel != null && z) {
            return B((Track) playableModel);
        }
        try {
            Track trackMe = this.cKG.me(this.cKG.amO());
            this.bvj = trackMe;
            return B(trackMe);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean ali() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.ali();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void play() {
        if (VN()) {
            try {
                if (this.cLg == 3) {
                    android.support.v4.content.c.N(this.cKH).f(new Intent("com.ximalaya.ting.android.action.ACTION_PLAY_VIDEO_AD"));
                } else {
                    this.cKG.amL();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int alj() {
        if (!akY()) {
            return 0;
        }
        try {
            return this.cKG.amP();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void play(int i) {
        if (VN()) {
            try {
                this.cKG.mp(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void pause() {
        if (VN()) {
            try {
                if (this.cLg == 2) {
                    android.support.v4.content.c.N(this.cKH).f(new Intent("com.ximalaya.ting.android.action.ACTION_PAUSE_VIDEO_AD"));
                } else {
                    this.cKG.amM();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void stop() {
        if (VN()) {
            try {
                this.cKG.amN();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void alk() {
        if (VN()) {
            try {
                this.cKG.amJ();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void all() {
        if (VN()) {
            try {
                this.cKG.amK();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(com.ximalaya.ting.android.opensdk.player.service.f.a aVar) {
        if (VN()) {
            try {
                this.cKG.lj(aVar.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ak(float f) {
        k(f, 0.0f, 1.0f);
    }

    public void k(float f, float f2, float f3) {
        if (VN()) {
            try {
                com.ximalaya.ting.android.xmutil.d.log("setSoundTouchAllParams1 tempo:" + f + " pitch:" + f2 + " rate:" + f3);
                this.cKG.k(f, f2, f3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public com.ximalaya.ting.android.opensdk.player.service.f.a alm() {
        if (!akY()) {
            return com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST;
        }
        try {
            return com.ximalaya.ting.android.opensdk.player.service.f.a.valueOf(this.cKG.amR());
        } catch (Exception e) {
            e.printStackTrace();
            return com.ximalaya.ting.android.opensdk.player.service.f.a.PLAY_MODEL_LIST;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aln() throws RemoteException {
        IXmPlayer iXmPlayer;
        if (VN() && (iXmPlayer = this.cKG) != null) {
            iXmPlayer.setPageSize(cKK);
        }
    }

    public List<Track> alo() {
        if (!akY()) {
            return null;
        }
        this.cLe = new ArrayList();
        int i = 0;
        while (true) {
            try {
                List<Track> listMs = this.cKG.ms(i);
                if (listMs == null) {
                    return this.cLe;
                }
                this.cLe.addAll(listMs);
                if (listMs.size() < 30) {
                    return this.cLe;
                }
                i++;
            } catch (Exception e) {
                e.printStackTrace();
                return this.cLe;
            }
        }
    }

    public int alp() {
        if (!akY()) {
            return 0;
        }
        try {
            return this.cKG.alp();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public Track me(int i) {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.me(i);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean g(List<Schedule> list, int i) {
        if (!VN() || list == null) {
            return false;
        }
        try {
            this.cKG.a((Map) null, i.aE(list));
            if (i == -1) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (com.ximalaya.ting.android.opensdk.util.c.lE(list.get(i2).getStartTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + list.get(i2).getEndTime()) == 0) {
                        i = i2;
                        break;
                    }
                }
            }
            this.cKG.mp(i);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean d(Radio radio) {
        if (!VN() || radio == null) {
            return false;
        }
        com.ximalaya.ting.android.opensdk.model.track.a aVar = new com.ximalaya.ting.android.opensdk.model.track.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(i.a(radio, true));
        aVar.setTracks(arrayList);
        aVar.setTotalCount(1);
        aVar.setTotalPage(1);
        a(aVar, 0);
        return true;
    }

    public void h(List<Track> list, int i) {
        if (VN()) {
            if (list == null || list.size() == 0) {
                com.ximalaya.ting.android.xmutil.d.i("XmPlayerServiceManager", "Empty TrackList");
            } else {
                a((Map<String, String>) null, list, i, true);
            }
        }
    }

    public void a(com.ximalaya.ting.android.opensdk.model.track.a aVar, int i) {
        if (!VN() || aVar == null || aVar.getTracks() == null || aVar.getTracks().size() == 0) {
            return;
        }
        a(aVar.getParams(), aVar.getTracks(), i, true);
    }

    public void i(List<Track> list, int i) {
        if (!VN() || list == null || list.size() == 0) {
            return;
        }
        a((Map<String, String>) null, list, i, false);
    }

    public void b(com.ximalaya.ting.android.opensdk.model.track.a aVar, int i) {
        if (!VN() || aVar == null || aVar.getTracks() == null || aVar.getTracks().size() == 0) {
            return;
        }
        a(aVar.getParams(), aVar.getTracks(), i, false);
    }

    private void a(Map<String, String> map, List<Track> list, int i, boolean z) {
        if (VN() && list != null) {
            try {
                int size = list.size();
                if (size < 30) {
                    this.cKG.a(map, list);
                } else {
                    for (int i2 = 0; i2 < size / 30; i2++) {
                        if (i2 == 0) {
                            this.cKG.a(map, list.subList(i2 * 30, (i2 + 1) * 30));
                        } else {
                            this.cKG.aA(list.subList(i2 * 30, (i2 + 1) * 30));
                        }
                    }
                    int i3 = size % 30;
                    if (i3 != 0) {
                        int i4 = 30 * (size / 30);
                        this.cKG.aA(list.subList(i4, i3 + i4));
                    }
                }
                if (this.cKQ != null) {
                    Iterator<b> it = this.cKQ.iterator();
                    while (it.hasNext()) {
                        it.next().Zf();
                    }
                }
                if (z) {
                    this.cKG.mp(i);
                } else {
                    this.cKG.mq(i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public com.ximalaya.ting.android.opensdk.model.track.a getCommonTrackList() {
        if (!akY()) {
            return null;
        }
        try {
            com.ximalaya.ting.android.opensdk.model.track.a aVar = new com.ximalaya.ting.android.opensdk.model.track.a();
            aVar.setParams(this.cKG.amS());
            aVar.setTracks(alo());
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean alq() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.alq();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isPlaying() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cLg == 2 || this.cKG.isPlaying() || this.cKG.alL();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alr() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.alr();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public boolean als() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.als();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public int getDuration() {
        if (!akY()) {
            return 0;
        }
        try {
            return this.cKG.getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void seekTo(int i) {
        if (VN()) {
            try {
                if (this.cLg != 1 && this.cLg != 2 && this.cLg != 3) {
                    this.cKG.mr(i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void alt() {
        if (akY()) {
            try {
                this.cKG.alt();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static long alu() {
        return p.alu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alv() {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().Kl();
        }
    }

    public void C(Track track) {
        if (akY()) {
            try {
                if (this.cKG.F(track)) {
                    this.bvj = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PlayableModel playableModel, PlayableModel playableModel2) {
        this.bvj = playableModel2;
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().a(playableModel, playableModel2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alw() {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().Kj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alx() {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().Kh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cl(int i, int i2) {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().bK(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aly() {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().Ki();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alz() {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().Kk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(XmPlayerException xmPlayerException) {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().a(xmPlayerException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mf(int i) {
        Iterator<com.ximalaya.ting.android.opensdk.player.service.c> it = this.cKM.iterator();
        while (it.hasNext()) {
            it.next().jp(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eV(boolean z) {
        for (com.ximalaya.ting.android.opensdk.player.service.c cVar : this.cKM) {
            if (z) {
                cVar.Km();
            } else {
                cVar.Kn();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alA() {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().Ne();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AdvertisList advertisList) {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().a(advertisList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alB() {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().Nf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alC() {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().Ng();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Advertis advertis, int i) {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().a(advertis, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alD() {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().Nh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cm(int i, int i2) {
        Iterator<com.ximalaya.ting.android.opensdk.player.a.b> it = this.cKO.iterator();
        while (it.hasNext()) {
            it.next().bM(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alE() {
        Iterator<IXmDataChangedCallback> it = this.cKP.iterator();
        while (it.hasNext()) {
            it.next().onDataChanged();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    a.this.alx();
                    break;
                case 2:
                    a.this.aly();
                    break;
                case 3:
                    a.this.alw();
                    break;
                case 4:
                    a.this.alz();
                    break;
                case 5:
                    a.this.alv();
                    break;
                case 6:
                    if (message.obj instanceof Boolean) {
                        a.this.eV(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 7:
                    a.this.cl(message.arg1, message.arg2);
                    break;
                case 8:
                    Object[] objArr = (Object[]) message.obj;
                    a.this.b((PlayableModel) objArr[0], (PlayableModel) objArr[1]);
                    break;
                case 9:
                    a.this.mf(message.arg1);
                    break;
                case 10:
                    a.this.b((XmPlayerException) message.obj);
                    break;
                case 12:
                    a.this.alA();
                    break;
                case 13:
                    a.this.b((AdvertisList) message.obj);
                    break;
                case 14:
                    a.this.alB();
                    break;
                case 15:
                    a.this.alC();
                    break;
                case 16:
                    a.this.b((Advertis) message.obj, message.arg1);
                    break;
                case 17:
                    a.this.alD();
                    break;
                case 18:
                    a.this.cm(message.arg1, message.arg2);
                    break;
                case 19:
                    a.this.D((Track) message.obj);
                    break;
                case 20:
                    a.this.alF();
                    break;
                case 21:
                    a.this.alE();
                    break;
                case 22:
                    if (message.obj instanceof byte[]) {
                        a.this.c(message.arg1, (byte[]) message.obj);
                    }
                    break;
                case 24:
                    a.this.alG();
                    break;
                case 25:
                    a.this.alH();
                    break;
                case 26:
                    a.this.alI();
                    break;
                case 27:
                    a.this.alJ();
                    break;
                case 28:
                    Bundle data = message.getData();
                    if (data != null) {
                        a.this.g(data.getString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL), data.getInt("code"), data.getString("msg"));
                    }
                    break;
                case 29:
                    a.this.jM(message.arg1);
                    break;
                case 30:
                    Bundle data2 = message.getData();
                    if (data2 != null) {
                        a.this.b(data2.getDouble(com.ximalaya.ting.android.hybridview.e.a.KEY), data2.getBoolean("isPlaying", false));
                    }
                    break;
                case 31:
                    Bundle data3 = message.getData();
                    if (data3 != null) {
                        a.this.p(data3.getDouble(com.ximalaya.ting.android.hybridview.e.a.KEY));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, byte[] bArr) {
        d dVar = this.cKR;
        if (dVar != null) {
            dVar.d(i, bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alF() {
        com.ximalaya.ting.android.opensdk.player.service.b bVar = this.cKV;
        if (bVar != null) {
            bVar.Ko();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Track track) {
        com.ximalaya.ting.android.opensdk.player.service.b bVar = this.cKV;
        if (bVar != null) {
            bVar.l(track);
        }
    }

    public void a(com.ximalaya.ting.android.opensdk.player.service.a aVar) {
        if (aVar == null || this.cKN.contains(aVar)) {
            return;
        }
        this.cKN.add(aVar);
    }

    public void b(com.ximalaya.ting.android.opensdk.player.service.a aVar) {
        if (aVar != null) {
            this.cKN.remove(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alG() {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.LT();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alH() {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.LU();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alI() {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.LV();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void alJ() {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.LW();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(double d, boolean z) {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.a(d, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(double d) {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.k(d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jM(int i) {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.jM(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str, int i, String str2) {
        for (com.ximalaya.ting.android.opensdk.player.service.a aVar : this.cKN) {
            if (aVar != null) {
                aVar.f(str, i, str2);
            }
        }
    }

    public Map<String, Object> q(double d) {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.q(d);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public long r(double d) {
        if (!akY()) {
            return 0L;
        }
        try {
            return this.cKG.r(d);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public MixTrack alK() {
        if (!akY()) {
            return null;
        }
        try {
            return this.cKG.alK();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean alL() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.alL();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void alM() {
        if (akY()) {
            try {
                this.cKG.anj();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void alN() {
        if (akY()) {
            try {
                this.cKG.ank();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void alO() {
        if (akY()) {
            try {
                this.cKG.alO();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void mg(int i) {
        if (akY()) {
            try {
                this.cKG.mg(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void eW(boolean z) {
        if (akY()) {
            try {
                this.cKG.eW(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(RecordModel recordModel) {
        if (akY()) {
            try {
                this.cKG.a(recordModel);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int aN(long j) {
        if (!akY()) {
            return -1;
        }
        try {
            String strLl = this.cKG.ll(String.valueOf(j));
            if (TextUtils.isEmpty(strLl)) {
                return -1;
            }
            com.ximalaya.ting.android.xmutil.d.log("XmPlayerManager HistoryPos result:" + strLl);
            return Integer.parseInt(strLl);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void h(long j, int i) {
        if (akY()) {
            try {
                this.cKG.i(j, i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Track bc(long j) {
        if (!akY() || j <= 0) {
            return null;
        }
        try {
            Track trackAs = this.cKG.as(j);
            if (trackAs != null) {
                return trackAs;
            }
            String strLm = this.cKG.lm(String.valueOf(j));
            if (TextUtils.isEmpty(strLm)) {
                return null;
            }
            com.ximalaya.ting.android.xmutil.d.log("History getLastPlayTrackInAlbum:" + strLm);
            return (Track) new Gson().fromJson(strLm, Track.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void mh(int i) {
        if (cKF != null) {
            a aVar = cKF;
            cLf = i;
            if (cKF.akY()) {
                try {
                    cKF.cKG.mh(i);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        cLf = i;
    }

    public void eX(boolean z) {
        if (akY()) {
            try {
                this.cKG.eX(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void lc(String str) {
        if (akY()) {
            try {
                this.cKG.lc(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void M(Map<String, String> map) {
        if (akY()) {
            try {
                this.cKG.M(map);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void bd(long j) {
        if (VN()) {
            try {
                this.cKG.bd(j);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean alP() {
        if (!akY()) {
            return false;
        }
        try {
            if (this.cLg == 2) {
                return true;
            }
            return this.cKG.alP();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alQ() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.amW();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alR() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.amX();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alS() {
        if (!akY()) {
            return false;
        }
        try {
            return this.cKG.alS();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alT() {
        if (!VN()) {
            return false;
        }
        try {
            if (this.cLg != 2 && this.cLg != 3) {
                return this.cKG.alT();
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Map<String, String> alU() {
        if (!VN()) {
            return null;
        }
        try {
            return this.cKG.amS();
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void az(List<Track> list) {
        if (VN()) {
            try {
                this.cKG.aA(list);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void eY(boolean z) {
        if (VN()) {
            try {
                this.cKG.eY(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void eZ(boolean z) {
        this.bXg = z;
        if (akY()) {
            try {
                this.cKG.eZ(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void mi(int i) {
        if (VN()) {
            try {
                this.cKG.mi(i);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void ej(boolean z) {
        if (VN()) {
            try {
                this.cKG.ej(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void fa(boolean z) {
        if (VN()) {
            try {
                this.cKG.fa(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void fb(boolean z) {
        this.cLh = z;
        if (akY()) {
            try {
                this.cKG.fb(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void fc(boolean z) {
        this.cLi = z;
        if (akY()) {
            try {
                this.cKG.fi(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void n(boolean z, boolean z2) {
        if (akY()) {
            try {
                this.cKG.p(z, z2);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(ConfigWrapItem configWrapItem) {
        if (akY()) {
            try {
                this.cKG.a(configWrapItem);
            } catch (RemoteException e) {
                e.printStackTrace();
            } catch (Exception unused) {
            }
        }
    }
}
