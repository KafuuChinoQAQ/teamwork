package com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.ximalaya.ting.android.opensdk.player.a.d;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.b.c;
import com.ximalaya.ting.android.opensdk.util.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a {
    private static com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a cQF;
    private PhoneStateListener bMS;
    private BroadcastReceiver bMT;
    private BroadcastReceiver cQA;
    private WeakReference<Context> cQo;
    private m cQp;
    private long cQr;
    private long cQu;
    private long cQv;
    private boolean cQx;
    private String cQy;
    private Handler cQz;
    private String mTitle;
    private Map<Double, com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a> cQj = new ConcurrentHashMap();
    private Map<Double, String> cQk = new ConcurrentHashMap();
    private Map<Double, Map<String, Object>> cQl = new ConcurrentHashMap();
    private Map<Double, a> cQm = new ConcurrentHashMap();
    private List<com.ximalaya.ting.android.opensdk.player.service.a> cQn = new CopyOnWriteArrayList();
    private boolean cQq = true;
    private long cQs = 0;
    private long cQt = 0;
    private boolean bKn = true;
    private boolean cQw = false;
    private boolean cQB = false;
    private boolean cQC = false;
    private boolean cQD = false;
    private boolean cQE = true;

    public static com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a aoD() {
        if (cQF == null) {
            synchronized (b.class) {
                if (cQF == null) {
                    cQF = new b();
                }
            }
        }
        return cQF;
    }

    private b() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void ff(Context context) {
        this.cQo = new WeakReference<>(context);
        if (this.cQz == null) {
            this.cQz = new HandlerC0280b(Looper.getMainLooper());
        }
        aoG();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void onDestroy() {
        Log.w("MixPlayerService", "onDestroy: ");
        stop();
        aoK();
        this.cQj.clear();
        this.cQn.clear();
        this.cQm.clear();
        this.cQk.clear();
        this.cQl.clear();
        this.cQw = false;
        aoN();
        this.cQz = null;
        cQF = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aoE() {
        WeakReference<Context> weakReference = this.cQo;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void aox() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.mTitle)) {
            map.put(Message.TITLE, this.mTitle);
        }
        if (!TextUtils.isEmpty(this.cQy)) {
            map.put("coverImage", this.cQy);
        }
        if (aoE()) {
            if (this.cQp == null) {
                this.cQp = new m(XmPlayerService.anZ().getApplicationContext(), "mix_player");
            }
            this.cQp.o("mix_info", map);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void aoy() {
        if (XmPlayerService.anZ() != null) {
            Map<Double, String> map = this.cQk;
            if (map != null) {
                map.clear();
                this.cQl.clear();
            }
            if (this.cQp == null) {
                this.cQp = new m(XmPlayerService.anZ().getApplicationContext(), "mix_player");
            }
            this.cQp.jW("mix_info");
        }
    }

    private Map<String, String> aoF() {
        return new m(XmPlayerService.anZ().getApplicationContext(), "mix_player").lC("mix_info");
    }

    private void aoG() {
        if (this.cQD) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    b.this.cQD = true;
                    b.this.aoJ();
                    if (b.this.aoE()) {
                        b.this.Px();
                        ((Context) b.this.cQo.get()).registerReceiver(b.this.bMT, new IntentFilter());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Px() {
        if (this.bMS == null) {
            this.bMS = new PhoneStateListener() { // from class: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.2
                @Override // android.telephony.PhoneStateListener
                public void onCallStateChanged(int i, String str) {
                    super.onCallStateChanged(i, str);
                    switch (i) {
                        case 0:
                            b.this.anv();
                            break;
                        case 1:
                            b.this.Py();
                            break;
                        case 2:
                            b.this.Py();
                            break;
                    }
                }
            };
        }
        if (this.bMT == null) {
            this.bMT = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.NEW_OUTGOING_CALL")) {
                        b.this.Py();
                        return;
                    }
                    switch (((TelephonyManager) context.getSystemService("phone")).getCallState()) {
                        case 0:
                            b.this.anv();
                            break;
                        case 1:
                            b.this.Py();
                            break;
                        case 2:
                            b.this.Py();
                            break;
                    }
                }
            };
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.cQo.get().getSystemService("phone");
            if (telephonyManager != null) {
                telephonyManager.listen(this.bMS, 32);
            }
            TelephonyManager telephonyManager2 = (TelephonyManager) this.cQo.get().getSystemService("phone1");
            if (telephonyManager2 != null) {
                telephonyManager2.listen(this.bMS, 32);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            TelephonyManager telephonyManager3 = (TelephonyManager) this.cQo.get().getSystemService("phone2");
            if (telephonyManager3 != null) {
                telephonyManager3.listen(this.bMS, 32);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void anv() {
        if (this.cQC) {
            aoI();
        }
        this.cQC = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Py() {
        if (aoC()) {
            this.cQC = true;
            aoH();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aoH() {
        if (this.cQj.isEmpty()) {
            return;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                aVar.pause();
            }
        }
        fx(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aoI() {
        if (this.cQj.isEmpty() || this.cQk.isEmpty()) {
            return;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                aVar.start();
            }
        }
        aoP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aoJ() {
        if (this.cQA == null) {
            this.cQA = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.4
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (b.this.cQE) {
                        b.this.cQE = false;
                        return;
                    }
                    String action = intent.getAction();
                    if (TextUtils.equals(action, "android.intent.action.HEADSET_PLUG")) {
                        if (intent.hasExtra(XiaomiOAuthConstants.EXTRA_STATE_2)) {
                            int intExtra = intent.getIntExtra(XiaomiOAuthConstants.EXTRA_STATE_2, 0);
                            Log.i("MixPlayerService", "onReceive: state " + intExtra);
                            if (intExtra != 0) {
                                if (intExtra == 1 && b.this.cQB) {
                                    b.this.aoI();
                                    b.this.cQB = false;
                                    return;
                                }
                                return;
                            }
                            if (b.this.aoC()) {
                                b.this.aoH();
                                b.this.cQB = true;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        if (2 == BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(1)) {
                            Log.i("MixPlayerService", "onReceive: BluetoothProfile.STATE_CONNECTED");
                            if (b.this.cQB) {
                                b.this.aoI();
                                b.this.cQB = false;
                                return;
                            }
                            return;
                        }
                        Log.i("MixPlayerService", "onReceive: BluetoothProfile.STATE_CONNECTED -- no !!!");
                        if (b.this.aoC()) {
                            b.this.aoH();
                            b.this.cQB = true;
                        }
                    }
                }
            };
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        try {
            this.cQo.get().registerReceiver(this.cQA, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void aoK() {
        try {
            if (this.cQA != null && aoE()) {
                this.cQo.get().unregisterReceiver(this.cQA);
                this.cQA = null;
            }
            if (this.bMT != null && aoE()) {
                this.cQo.get().unregisterReceiver(this.bMT);
                this.bMT = null;
            }
            this.cQD = false;
            this.cQE = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a I(double d) {
        return this.cQj.get(Double.valueOf(d));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a z(double d) {
        if (!this.cQj.containsKey(Double.valueOf(d))) {
            Log.i("MixPlayerService", "createPlayerService: key " + d);
            com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVarAoY = c.aoY();
            aVarAoY.reset();
            aVarAoY.aoW();
            aVarAoY.mD(2000);
            a aVar = new a(d);
            this.cQm.put(Double.valueOf(d), aVar);
            aVarAoY.c(aVar);
            this.cQj.put(Double.valueOf(d), aVarAoY);
            return aVarAoY;
        }
        Log.i("MixPlayerService", "createPlayerService: already exist , can't create,  key " + d);
        return this.cQj.get(Double.valueOf(d));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void A(double d) {
        this.cQk.remove(Double.valueOf(d));
        this.cQl.remove(Double.valueOf(d));
        com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVarRemove = this.cQj.remove(Double.valueOf(d));
        if (aVarRemove != null) {
            Log.i("MixPlayerService", "releasePlayerService: key " + d);
            aVarRemove.reset();
            aVarRemove.b(this.cQm.get(Double.valueOf(d)));
        }
        if (this.cQj.isEmpty()) {
            Log.w("MixPlayerService", "releasePlayerService: hoops ,  all players has been released");
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void O(Map map) {
        if (map != null && !map.isEmpty()) {
            this.mTitle = (String) map.get(Message.TITLE);
            this.cQy = (String) map.get("coverImageUrl");
        }
        Log.i("MixPlayerService", "setMixPlayerConfig: mTitle" + this.mTitle + " mCoverImage " + this.cQy);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void c(com.ximalaya.ting.android.opensdk.player.service.a aVar) {
        if (aVar == null || this.cQn.contains(aVar)) {
            return;
        }
        this.cQn.add(aVar);
    }

    public void fv(boolean z) {
        this.cQq = z;
    }

    public void Pz() {
        WeakReference<Context> weakReference = this.cQo;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Log.i("MixPlayerService", "requestAudioFocus --- ");
        ((AudioManager) this.cQo.get().getSystemService("audio")).requestAudioFocus(this, 3, 1);
        fv(false);
    }

    public void PA() {
        WeakReference<Context> weakReference = this.cQo;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Log.i("MixPlayerService", "abandonAudioFocus ---  ");
        ((AudioManager) this.cQo.get().getSystemService("audio")).abandonAudioFocus(this);
        fv(true);
    }

    private void aoL() {
        if (d.eU(this.cQo.get()).ame()) {
            d.eU(this.cQo.get()).amg();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void b(double d, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.cQk.put(Double.valueOf(d), str);
        I(d).setDataSource(str);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void a(double d, Map<String, Object> map) {
        if (map != null) {
            if (map.containsKey(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)) {
                Object obj = map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                if ((obj instanceof String) && !TextUtils.isEmpty(obj.toString())) {
                    this.cQk.put(Double.valueOf(d), obj.toString());
                    I(d).setDataSource(obj.toString());
                }
            }
            this.cQl.put(Double.valueOf(d), map);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public Map<String, Object> B(double d) {
        return this.cQl.get(Double.valueOf(d));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void b(double d, float f, float f2) {
        I(d).setVolume(f, f2);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void d(double d, boolean z) {
        I(d).setLooping(z);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void b(double d, float f) {
        I(d).setSpeed(f);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void C(double d) {
        Log.i("MixPlayerService", "start: key " + d);
        aoL();
        if (this.cQq) {
            Pz();
        }
        aoM();
        com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVarI = I(d);
        if (aVarI.aoX() != 3) {
            aVarI.start();
            if (this.cQw) {
                return;
            }
            aoG();
            aoP();
            return;
        }
        Log.w("MixPlayerService", "start: already playing ");
    }

    private void aoM() {
        f fVarAoh;
        if (XmPlayerService.anZ() == null || (fVarAoh = XmPlayerService.anZ().aoh()) == null) {
            return;
        }
        fVarAoh.alO();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void D(double d) {
        Log.i("MixPlayerService", "pause: key " + d);
        I(d).pause();
        if (aoC()) {
            return;
        }
        fx(true);
    }

    private synchronized void aoN() {
        Log.i("MixPlayerService", "resetCountValue: ");
        this.cQs = 0L;
        this.cQt = 0L;
        this.cQv = 0L;
        this.cQr = 0L;
        this.cQu = 0L;
        this.cQx = false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void bl(long j) {
        Log.i("MixPlayerService", "stopDelay: " + j);
        aoN();
        if (j == -1) {
            this.cQx = true;
            this.cQs = -1L;
            return;
        }
        this.cQs = j;
        this.cQt = this.cQs;
        if (this.cQw) {
            this.cQr = System.currentTimeMillis();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void e(double d, int i) {
        Log.i("MixPlayerService", "seekTo: key " + d + " seek " + i);
        I(d).seekTo(i);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void E(double d) {
        Log.i("MixPlayerService", "stop: key " + d);
        I(d).stop();
        if (isStop()) {
            PA();
            aoQ();
            aoK();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void f(double d, int i) {
        I(d).setStartPosition(i);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public long F(double d) {
        return I(d).aou();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public List<Double> aoz() {
        Map<Double, com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a> map = this.cQj;
        if (map != null) {
            return new ArrayList(map.keySet());
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public String G(double d) {
        return this.cQk.get(Double.valueOf(d));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public int aoB() {
        if (this.cQs == 0 && this.cQt == 0) {
            return -2;
        }
        if (this.cQx) {
            return -1;
        }
        long j = this.cQs;
        return (int) (((j - this.cQt) / j) * 100.0f);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public Map<String, Long> ang() {
        HashMap map = new HashMap();
        long j = this.cQt;
        if (j < 0) {
            map.put("left", 0L);
        } else {
            map.put("left", Long.valueOf(j));
        }
        map.put("total", Long.valueOf(this.cQs));
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public MixTrack aoA() {
        MixTrack mixTrack = new MixTrack();
        Map<Double, String> map = this.cQk;
        if (map != null && map.isEmpty()) {
            Map<String, String> mapAoF = aoF();
            if (mapAoF == null || mapAoF.isEmpty()) {
                return null;
            }
            mixTrack.setTitle(mapAoF.get(Message.TITLE));
            mixTrack.setCoverUrl(mapAoF.get("coverImage"));
            return mixTrack;
        }
        mixTrack.setTitle(this.mTitle);
        mixTrack.setCoverUrl(this.cQy);
        mixTrack.aC(aoO());
        Set<Double> setKeySet = this.cQj.keySet();
        double[] dArr = new double[setKeySet.size()];
        int i = 0;
        Iterator<Double> it = setKeySet.iterator();
        while (it.hasNext()) {
            dArr[i] = it.next().doubleValue();
            i++;
        }
        mixTrack.a(dArr);
        return mixTrack;
    }

    private List<String> aoO() {
        Map<Double, String> map = this.cQk;
        if (map != null && map.isEmpty()) {
            Collection<String> collectionValues = this.cQk.values();
            return Arrays.asList(collectionValues.toArray(new String[collectionValues.size()]));
        }
        return Collections.EMPTY_LIST;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public boolean H(double d) {
        return I(d).isPlaying();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void pause() {
        fw(true);
    }

    public void fw(boolean z) {
        if (this.cQj.isEmpty()) {
            return;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                aVar.pause();
            }
        }
        fx(z);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public void start() {
        if (this.cQs > 0 && this.cQt == 0 && !this.cQx) {
            Log.w("MixPlayerService", "start: play has completed , mDelayStopMills > 0 && mRestDelayMills == 0 ");
            return;
        }
        aoL();
        if (this.cQq) {
            Pz();
        }
        if (this.cQj.isEmpty()) {
            return;
        }
        aoM();
        aoG();
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                aVar.start();
            }
        }
        aoP();
    }

    public void stop() {
        if (this.cQj.isEmpty()) {
            return;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                aVar.stop();
            }
        }
        PA();
        aoQ();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.a
    public boolean aoC() {
        if (this.cQj.isEmpty()) {
            return false;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null && aVar.isPlaying()) {
                return true;
            }
        }
        return false;
    }

    private boolean isStop() {
        if (this.cQj.isEmpty()) {
            return true;
        }
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null && aVar.aoX() != 7) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isComplete() {
        if (this.cQj.isEmpty()) {
            return false;
        }
        boolean z = false;
        for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : this.cQj.values()) {
            if (aVar != null) {
                z = aVar.aoX() == 8;
            }
        }
        return z;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        Log.w("MixPlayerService", "onAudioFocusChange: " + i);
        switch (i) {
            case -3:
            case -2:
            case -1:
                fv(true);
                if (!this.bKn) {
                    pause();
                }
                break;
            case 2:
            case 3:
                fv(false);
                start();
                break;
        }
    }

    private void aoP() {
        this.cQw = true;
        this.bKn = false;
        if (this.cQr == 0 && !this.bKn) {
            this.cQr = System.currentTimeMillis();
        }
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().LT();
        }
    }

    private void fx(boolean z) {
        this.cQu = System.currentTimeMillis();
        this.cQw = false;
        this.bKn = true;
        if (this.cQn.isEmpty() || !z) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().LU();
        }
    }

    private void aoQ() {
        this.cQw = false;
        this.bKn = true;
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().LV();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aoR() {
        this.cQw = false;
        this.bKn = true;
        Handler handler = this.cQz;
        if (handler != null) {
            handler.removeMessages(10);
        }
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().LW();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(double d, boolean z) {
        Log.d("MixPlayerService", "notifyMixStatusChanged: key " + d + " isPlaying " + z);
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().a(d, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(double d) {
        Log.d("MixPlayerService", "notifyMixComplete: --- key " + d);
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().k(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mB(int i) {
        Log.d("MixPlayerService", "notifyProgress: " + i + " mDelayStopMills " + this.cQs + " mRestDelayMills " + this.cQt);
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().jM(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str, int i, String str2) {
        if (this.cQn.isEmpty()) {
            return;
        }
        Iterator<com.ximalaya.ting.android.opensdk.player.service.a> it = this.cQn.iterator();
        while (it.hasNext()) {
            it.next().f(str, i, str2);
        }
    }

    class a implements com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b {
        double cQH;
        boolean cQI = false;
        int cQJ = 0;

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void Kn() {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void jp(int i) {
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void lw(String str) {
        }

        a(double d) {
            this.cQH = d;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void lx(String str) {
            Log.i("MixPlayerService", "onPlayPrepare: key " + this.cQH + " source " + str);
            if (b.this.cQj != null && b.this.cQj.size() <= 1 && b.this.cQz != null) {
                b.this.cQz.sendEmptyMessage(10);
            }
            if (this.cQI) {
                return;
            }
            b.this.e(this.cQH, true);
            this.cQI = true;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void ly(String str) {
            Log.i("MixPlayerService", "onPlayStart: key " + this.cQH + " source " + str);
            if (this.cQI) {
                return;
            }
            b.this.e(this.cQH, true);
            this.cQI = true;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void lz(String str) {
            Log.i("MixPlayerService", "onPlayPause: key " + this.cQH + " source " + str);
            if (this.cQI) {
                b.this.e(this.cQH, false);
                this.cQI = false;
            }
            this.cQJ = 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void lA(String str) {
            Log.i("MixPlayerService", "onPlayStop: key " + this.cQH + " source " + str);
            if (this.cQI) {
                b.this.e(this.cQH, false);
                this.cQI = false;
            }
            this.cQJ = 0;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void lB(String str) {
            Log.i("MixPlayerService", "onPlayComplete: key " + this.cQH + " source " + str);
            if (b.this.isComplete()) {
                b.this.aoR();
                b.this.PA();
            }
            if (this.cQI) {
                b.this.e(this.cQH, false);
                this.cQI = false;
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void bK(int i, int i2) {
            this.cQJ += 2000;
            int i3 = this.cQJ;
            if (i3 > 8000 && Math.abs(i3 - i2) < 4000) {
                this.cQJ = 0;
                com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar = (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a) b.this.cQj.get(Double.valueOf(this.cQH));
                if (aVar != null && aVar.isLooping()) {
                    b.this.J(this.cQH);
                }
            }
            if (b.this.cQz != null) {
                if (b.this.cQj != null && b.this.cQj.size() > 1) {
                    b.this.cQz.removeMessages(10);
                }
                if (b.this.aoC()) {
                    b.this.cQz.sendEmptyMessageDelayed(10, 1000L);
                }
            } else {
                Log.w("MixPlayerService", "onPlayProgress: mProgressHandle is null");
            }
            if (this.cQI) {
                return;
            }
            b.this.e(this.cQH, true);
            this.cQI = true;
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public void aoS() {
            Log.i("MixPlayerService", "onSeekComplete: key " + this.cQH);
        }

        @Override // com.ximalaya.ting.android.opensdk.player.simplePlayer.b.b
        public boolean I(int i, String str) {
            Log.i("MixPlayerService", "onPlayError: key " + this.cQH + " msg " + str + " source " + ((String) b.this.cQk.get(Double.valueOf(this.cQH))));
            if (b.this.cQk.get(Double.valueOf(this.cQH)) != null) {
                b bVar = b.this;
                bVar.h((String) bVar.cQk.get(Double.valueOf(this.cQH)), i, str);
            }
            if (!this.cQI) {
                return true;
            }
            b.this.e(this.cQH, false);
            this.cQI = false;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b$b, reason: collision with other inner class name */
    class HandlerC0280b extends Handler {
        HandlerC0280b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            if (message.what != 10) {
                return;
            }
            aoT();
        }

        private void aoT() {
            if (b.this.aoC()) {
                if (b.this.cQx) {
                    b.this.mB(-1);
                    return;
                } else {
                    aoU();
                    return;
                }
            }
            Log.w("MixPlayerService", "handleProgressUpdate: MyProgressHandle  progress update but not playing , send event again");
        }

        private void aoU() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (b.this.bKn) {
                b bVar = b.this;
                bVar.cQv = jCurrentTimeMillis - bVar.cQu;
                b.this.cQu = 0L;
                b.this.bKn = false;
            }
            long j = jCurrentTimeMillis - (b.this.cQr + b.this.cQv);
            b bVar2 = b.this;
            bVar2.cQt = bVar2.cQs - j;
            int iAoB = b.this.aoB();
            b bVar3 = b.this;
            if (iAoB >= 100) {
                iAoB = 100;
            }
            bVar3.mB(iAoB);
            if (b.this.cQt > 0 || b.this.cQs <= 0) {
                return;
            }
            Log.w("MixPlayerService", "checkStopPlayer: should stop " + b.this.cQs);
            b.this.cQt = 0L;
            if (!b.this.cQj.isEmpty()) {
                for (com.ximalaya.ting.android.opensdk.player.simplePlayer.b.a aVar : b.this.cQj.values()) {
                    if (aVar != null) {
                        aVar.stop();
                    }
                }
            }
            b.this.aoR();
            b.this.PA();
        }
    }
}
