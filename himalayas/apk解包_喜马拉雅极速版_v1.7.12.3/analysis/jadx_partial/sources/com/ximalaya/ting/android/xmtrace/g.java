package com.ximalaya.ting.android.xmtrace;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.xmtrace.model.ConfigDataModel;
import com.ximalaya.ting.android.xmtrace.model.ConfigInfo;
import com.ximalaya.ting.android.xmtrace.model.ConfigModel;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.android.xmtrace.model.Global;
import com.ximalaya.ting.android.xmtrace.model.SampleTraceData;
import com.ximalaya.ting.android.xmtrace.model.UploadEvent;
import com.ximalaya.ting.android.xmtrace.view.TraceSettingDialog;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static long sessionId;
    private Gson aSf;
    private Handler bpn;
    private AtomicBoolean bqG;
    private boolean cEs;
    private ThreadPoolExecutor cZa;
    private long cZe;
    private Context context;
    private b daA;
    private Handler daB;
    private com.ximalaya.ting.android.xmtrace.f daC;
    private boolean daD;
    private boolean daE;
    private AtomicIntegerArray daF;
    private boolean daG;
    private boolean daH;
    private CopyOnWriteArrayList<Event> daI;
    private ConcurrentMap<String, Event> daJ;
    private Timer daK;
    private int daL;
    private boolean daM;
    private long daN;
    private boolean daO;
    private String daP;
    private int daQ;
    private long daR;
    private i daS;
    private e daT;
    private f daU;
    private boolean daV;
    private boolean daW;
    private a daX;
    private ConfigDataModel daz;
    private String deviceToken;
    private double latitude;
    private double longitude;
    private final Object object;

    public interface a {
        void c(int i, Object... objArr);
    }

    private static class c {
        public static g dbb = new g();
    }

    public interface e {
        void fL(boolean z);
    }

    public interface f {
        void c(UploadEvent uploadEvent);
    }

    public interface i {
        void a(String str, String str2, String str3, int i);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("XMTraceApi.java", g.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.xmtrace.view.TraceSettingDialog", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 2128);
    }

    static /* synthetic */ int k(g gVar) {
        int i2 = gVar.daQ;
        gVar.daQ = i2 + 1;
        return i2;
    }

    static /* synthetic */ int o(g gVar) {
        int i2 = gVar.daQ;
        gVar.daQ = i2 - 1;
        return i2;
    }

    static {
        ajc$preClinit();
        sessionId = com.ximalaya.ting.android.d.a.currentTimeMillis();
    }

    private g() {
        this.cEs = false;
        this.daD = true;
        this.daE = false;
        this.daF = new AtomicIntegerArray(2);
        this.daG = false;
        this.object = new Object();
        this.bqG = new AtomicBoolean(false);
        this.daH = true;
        this.daJ = new ConcurrentHashMap();
        this.daK = null;
        this.daL = 0;
        this.aSf = new Gson();
        this.daM = false;
        this.daN = -1L;
        this.daO = false;
        this.daP = null;
        this.daQ = 0;
        this.daR = 0L;
    }

    public void a(Context context, com.ximalaya.ting.android.xmtrace.f fVar) {
        this.context = context;
        this.daC = fVar;
        this.deviceToken = fVar.getDeviceToken();
        this.daH = true;
        this.bpn = new Handler(Looper.getMainLooper());
        boolean zYT = YT();
        this.daD = zYT;
        if (!zYT) {
            this.bqG.set(true);
            this.daD = false;
            return;
        }
        fVar.fF(fVar.asB().YR());
        if (!fVar.ast()) {
            this.daD = false;
            this.bqG.set(true);
        } else {
            init(context);
        }
    }

    public static g asD() {
        return c.dbb;
    }

    public boolean asE() {
        return this.daG;
    }

    protected void init(Context context) {
        com.ximalaya.ting.android.xmtrace.c.f.d("XMTraceApi", "init start");
        HandlerThread handlerThread = new HandlerThread("xm_trace_event_thread");
        handlerThread.setPriority(10);
        handlerThread.start();
        this.daA = new b(handlerThread.getLooper());
        a(this.daC);
        asT();
        asM();
        a(new ConfigInfo.OsInfo(ConfigInfo.TYPE_NATIVE, this.daC.getAppVersion(), null));
        PluginAgent.initScreenValue(context);
        this.daD = true;
        com.ximalaya.ting.android.d.a.sync();
        asN();
        if (!this.daC.aso()) {
            this.daM = com.ximalaya.ting.android.xmtrace.f.f(context, "clear_db_cache", false);
            if (!this.daM) {
                b bVar = this.daA;
                bVar.sendMessage(bVar.obtainMessage(51));
            }
        } else {
            com.ximalaya.ting.android.xmtrace.f.e(context, "clear_db_cache", false);
        }
        this.bqG.set(true);
        com.ximalaya.ting.android.xmtrace.c.f.d("XMTraceApi", "init finish");
    }

    public void q(boolean z, boolean z2) {
        if (asF()) {
            if (z && z2) {
                if ((!this.daD || !this.daC.ast()) && (!this.daD || !this.daC.ast())) {
                    this.daC.fF(true);
                    fI(true);
                }
                this.daD = true;
            } else if (!z) {
                if (this.daD && this.daC.ast()) {
                    this.daC.fF(false);
                    fI(false);
                }
                this.daD = false;
            }
            if (this.daD) {
                return;
            }
            asI();
        }
    }

    public boolean asF() {
        return this.bqG.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fH(boolean z) {
        this.daD = z;
        com.ximalaya.ting.android.xmtrace.f.w(this.context, z);
        if (z) {
            init(this.context);
        }
    }

    boolean asG() {
        com.ximalaya.ting.android.xmtrace.f fVar;
        return (this.daD && (fVar = this.daC) != null && fVar.ast()) || this.cEs;
    }

    public int asH() {
        return this.daC.asx();
    }

    public void f(String str, String str2, Map<String, Object> map) {
        com.ximalaya.ting.android.xmtrace.f fVar = this.daC;
        if (fVar != null) {
            fVar.asB().d(str, str2, map);
        }
    }

    public Context getContext() {
        return this.context;
    }

    public void nj(int i2) {
        com.ximalaya.ting.android.xmtrace.f fVar = this.daC;
        if (fVar == null || !fVar.nf(i2) || i2 == this.daC.asx()) {
            return;
        }
        this.daC.N(getContext(), i2);
        com.ximalaya.ting.android.xmtrace.a.a.fH(this.context).atj();
    }

    private boolean YT() {
        return this.daC.asB().YQ();
    }

    private void a(com.ximalaya.ting.android.xmtrace.f fVar) {
        int iYS;
        if (fVar != null && (iYS = fVar.asB().YS()) >= 30) {
            fVar.ng(iYS);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(ConfigDataModel configDataModel) {
        this.daz = configDataModel;
        if (this.daI != null && this.daI.size() > 0) {
            for (Event event : this.daI) {
                if (asG() && asJ() != null) {
                    asJ().sendMessage(this.daA.obtainMessage(4, event));
                }
                return;
            }
            this.daI.clear();
        }
        if (this.daX != null) {
            this.daX.c(3, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d(ConfigInfo.VersionInfo versionInfo) {
        boolean z = false;
        if (versionInfo != null) {
            if (!TextUtils.isEmpty(versionInfo.versionValue)) {
                if (!versionInfo.equals(this.daC.getConfigVersion())) {
                    this.daC.c(versionInfo);
                    return true;
                }
                if (this.daF.get(0) == 1 && this.daz == null) {
                    z = true;
                }
                return z;
            }
        }
        return false;
    }

    private synchronized void a(Event event) {
        if (this.daI == null) {
            this.daI = new CopyOnWriteArrayList<>();
        }
        if (this.daI.size() >= 150) {
            return;
        }
        this.daI.add(event);
    }

    private void asI() {
        CopyOnWriteArrayList<Event> copyOnWriteArrayList = this.daI;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
    }

    public b asJ() {
        return this.daA;
    }

    Handler asK() {
        return this.daB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final ConfigInfo.VersionInfo versionInfo) {
        com.ximalaya.ting.android.xmtrace.c.f.d("XmTraceApi", "下载配置文件开始 ----------");
        if (!com.ximalaya.ting.android.xmtrace.c.e.isNetworkAvailable(this.context)) {
            h.ata().atd();
            return;
        }
        Handler handler = this.bpn;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.g.1
                @Override // java.lang.Runnable
                public void run() {
                    String downloadUrl = g.this.daC.getDownloadUrl();
                    if (TextUtils.isEmpty(downloadUrl)) {
                        return;
                    }
                    versionInfo.setBundle("mainApp");
                    com.ximalaya.ting.android.xmtrace.a.a(new com.ximalaya.ting.android.xmtrace.a.b(versionInfo, downloadUrl, g.this.daC.getConfigFileName(), false));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StaticFieldLeak"})
    public void a(ConfigInfo.OsInfo... osInfoArr) {
        if (osInfoArr == null || osInfoArr.length <= 0) {
            h.ata().atd();
        } else {
            com.ximalaya.ting.android.xmtrace.a.a(this.daC.getAppVersion(), this.daC.getDeviceToken(), this.daC.aaI(), Arrays.asList(osInfoArr));
        }
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public com.ximalaya.ting.android.xmtrace.f asL() {
        return this.daC;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ximalaya.ting.android.xmtrace.g$2] */
    @SuppressLint({"StaticFieldLeak"})
    private void asM() {
        this.daE = false;
        new AsyncTask<Void, Void, Void>() { // from class: com.ximalaya.ting.android.xmtrace.g.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                ConfigDataModel configDataModelA = com.ximalaya.ting.android.xmtrace.a.a(g.this.daC, g.this.context);
                g.this.daF.addAndGet(0, 1);
                if (g.this.asJ() == null) {
                    return null;
                }
                if (g.this.daF.get(1) == 2 && configDataModelA == null) {
                    g gVar = g.this;
                    gVar.e(gVar.daC.getConfigVersion());
                }
                g.this.asJ().sendMessage(g.this.asJ().obtainMessage(1, configDataModelA));
                return null;
            }
        }.execute(new Void[0]);
    }

    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    if (!(message.obj instanceof ConfigDataModel)) {
                        g.this.daE = true;
                    } else {
                        g.this.a(((ConfigDataModel) message.obj).initLogicPages());
                        g.this.daE = true;
                    }
                    break;
                case 2:
                    if (message.obj instanceof ConfigDataModel) {
                        g.this.a(((ConfigDataModel) message.obj).initLogicPages());
                        break;
                    }
                    break;
                case 4:
                    if (message.obj instanceof Event) {
                        g.this.b((Event) message.obj);
                        break;
                    }
                    break;
                case 5:
                    if (message.obj instanceof UploadEvent) {
                        g.this.a((UploadEvent) message.obj);
                        break;
                    }
                    break;
                case 8:
                    if (message.arg1 != 9 && com.ximalaya.ting.android.d.a.currentTimeMillis() - g.this.cZe >= 120000 && com.ximalaya.ting.android.xmtrace.a.a.fH(g.this.context).getCount() > 0) {
                        g.this.e(false, 0);
                    }
                    break;
                case 48:
                    if (message.obj instanceof com.ximalaya.ting.android.xmtrace.a.b) {
                        com.ximalaya.ting.android.xmtrace.a.b bVar = (com.ximalaya.ting.android.xmtrace.a.b) message.obj;
                        if (bVar.errorCode == 0) {
                            if (!bVar.cZB) {
                                g.this.daC.setConfigVersion(bVar.cZE);
                                g.this.daC.a(g.this.getContext(), bVar.cZE);
                            } else {
                                com.ximalaya.ting.android.xmtrace.d.asl().a(bVar.cZE);
                            }
                            h.ata().atc();
                        } else {
                            if (!bVar.cZB) {
                                h.ata().atd();
                                h.ata().nk(2);
                            }
                            HashMap map = new HashMap();
                            map.put(com.umeng.commonsdk.proguard.e.w, bVar.cZE.getBundle());
                            map.put("result", bVar.errorCode + "");
                            map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, bVar.cZE.bundleVersion);
                            map.put("errMsg", bVar.cZC);
                            g.this.daC.asB().d("download", "traceConfig", map);
                        }
                        break;
                    }
                    break;
                case 49:
                    Object[] objArr = (Object[]) message.obj;
                    if (objArr.length == 3) {
                        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                        ConfigInfo.OsInfo osInfo = (ConfigInfo.OsInfo) objArr[1];
                        ConfigInfo.VersionInfos versionInfos = null;
                        if (zBooleanValue && objArr[2] != null) {
                            versionInfos = (ConfigInfo.VersionInfos) objArr[2];
                        }
                        if (!zBooleanValue && osInfo.type == ConfigInfo.TYPE_NATIVE) {
                            h.ata().atd();
                            h.ata().nk(1);
                        }
                        if (versionInfos != null && versionInfos.data != null) {
                            h.ata().atc();
                            for (ConfigInfo.VersionInfo versionInfo : versionInfos.data) {
                                if (versionInfo.type == ConfigInfo.TYPE_NATIVE) {
                                    g.this.daF.set(1, 2);
                                    if (!TextUtils.isEmpty(versionInfo.versionValue) && g.this.d(versionInfo)) {
                                        g.this.e(versionInfo);
                                    }
                                } else if (versionInfo.type == ConfigInfo.TYPE_RN) {
                                    com.ximalaya.ting.android.xmtrace.d.asl().a(versionInfo.getBundle(), versionInfo);
                                }
                            }
                            com.ximalaya.ting.android.xmtrace.d.asl().asm();
                            break;
                        }
                    }
                    break;
                case 50:
                    g.this.e(false, 0);
                    break;
                case 51:
                    try {
                        g.this.asR();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                    break;
            }
        }
    }

    static class h {
        static h dbf = new h();
        private Timer dbd;
        private int dbc = 0;
        private int dbe = 0;

        h() {
        }

        static h ata() {
            return dbf;
        }

        public void nk(int i) {
            this.dbc = i;
            if (g.asD().asJ() == null) {
                return;
            }
            g.asD().asJ().post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.g.h.1
                @Override // java.lang.Runnable
                public void run() {
                    long jAtf = h.this.atf();
                    if (jAtf == 0) {
                        return;
                    }
                    if (h.this.dbd != null) {
                        h.this.dbd.cancel();
                        h.this.dbd = null;
                    }
                    Timer timer = new Timer();
                    timer.schedule(new TimerTask() { // from class: com.ximalaya.ting.android.xmtrace.g.h.1.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            if (com.ximalaya.ting.android.xmtrace.c.e.isNetworkAvailable(g.asD().getContext())) {
                                if (h.this.dbc == 1) {
                                    g.asD().a(new ConfigInfo.OsInfo(ConfigInfo.TYPE_NATIVE, g.asD().asL().getAppVersion(), null));
                                } else {
                                    g.asD().e(g.asD().asL().getConfigVersion());
                                }
                            }
                        }
                    }, jAtf);
                    h.this.dbd = timer;
                }
            });
        }

        int atb() {
            return this.dbe;
        }

        void atc() {
            ate();
            Timer timer = this.dbd;
            if (timer != null) {
                timer.cancel();
                this.dbd = null;
            }
        }

        void atd() {
            this.dbe++;
        }

        void ate() {
            this.dbe = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long atf() {
            int i = this.dbe;
            if (i <= 0) {
                return 0L;
            }
            if (i == 1) {
                return 120000L;
            }
            if (i == 2) {
                return 240000L;
            }
            return i == 3 ? 480000L : 1200000L;
        }
    }

    class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && com.ximalaya.ting.android.xmtrace.c.e.isNetworkAvailable(context) && h.ata().atb() > 0) {
                g.this.a(new ConfigInfo.OsInfo(ConfigInfo.TYPE_NATIVE, g.this.daC.getAppVersion(), null));
            }
        }
    }

    public void R(Map<String, Object> map) {
        com.ximalaya.ting.android.xmtrace.f fVar = this.daC;
        if (fVar != null) {
            fVar.asB().d("trace", "paramErr", map);
        }
    }

    private void asN() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.context.registerReceiver(new d(), intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Event event) {
        if (this.daz == null || !this.daE) {
            a(event);
            com.ximalaya.ting.android.xmtrace.c.f.w("XmTraceApi", "配置文件还未就绪-----viewId：" + event.getViewId());
            if (event.getEventType() == 1) {
                ConfigModel.ExposureEvent exposureEvent = event.exposureEvent;
            }
            Map<String, String> map = event.logTag;
            return;
        }
        try {
            c(event);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void c(Event event) throws Exception {
        event.setCid(this.daC.asr());
        UploadEvent uploadEvent = null;
        if (event.getEventType() == 0) {
            event.findViewTraceConfigAndPackData(this.daz);
            if (event.logTag != null && event.trackEvent == null) {
                HashMap map = new HashMap();
                for (Map.Entry<String, String> entry : event.logTag.entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
                map.put("step", "find_null " + this.daC.getConfigVersion());
                map.put("viewId", event.getViewId());
                map.put("time", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
                this.daC.asB().d("clickEvent", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, map);
            }
            if (event.trackEvent == null) {
                return;
            }
            uploadEvent = new UploadEvent(event.trackEvent.name, event.getClientTime(), event.trackEvent.dataId, event.trackEvent.metaId, event.getProperties(), false, sessionId, event.greses, event.getSeq(), event.getCid());
            if (event.logTag != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry2 : event.logTag.entrySet()) {
                    map2.put(entry2.getKey(), entry2.getValue());
                }
                map2.put("step", "realEvent");
                map2.put("viewId", event.getViewId());
                map2.put("time", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
                this.daC.asB().d("clickEvent", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, map2);
            }
        } else {
            if (event.getEventType() == 1) {
                if (event.exposureEvent.isShowPage()) {
                    AutoTraceHelper.IDataProvider dataProvider = event.getDataProvider();
                    if (dataProvider != null && event.getPageAppendData() == null && event.exposureEvent.isShowPage()) {
                        Object data = dataProvider.getData();
                        if (data != null) {
                            event.setPageAppendData(data);
                        } else {
                            d(event);
                            asO();
                        }
                    }
                } else {
                    Event eventMM = mM(event.getPageObjStringValue());
                    if (eventMM != null) {
                        eventMM.findPageEventConfigAndParseValue(this.daz);
                        if (eventMM.exposureEvent.name != null) {
                            a(new UploadEvent(eventMM.exposureEvent.name, eventMM.getClientTime(), eventMM.exposureEvent.dataId, eventMM.exposureEvent.metaId, eventMM.getProperties(), false, sessionId, eventMM.greses, eventMM.getSeq(), eventMM.getCid()));
                        }
                    }
                }
                event.findPageEventConfigAndParseValue(this.daz);
                if (event.exposureEvent.isNeedWaiting()) {
                    return;
                }
                if (event.exposureEvent != null && event.exposureEvent.name != null) {
                    if ((event.exposureEvent.attrs == null || event.exposureEvent.attrs.size() <= 0) && event.getDataProvider() != null) {
                        mM(event.getPageObjStringValue());
                    }
                    uploadEvent = new UploadEvent(event.exposureEvent.name, event.getClientTime(), event.exposureEvent.dataId, event.exposureEvent.metaId, event.getProperties(), false, sessionId, event.greses, event.getSeq(), event.getCid());
                }
                return;
            }
            if (event.getEventType() == 2) {
                event.findAndParseScrollEvent(this.daz);
                if (event.trackEvent != null) {
                    uploadEvent = new UploadEvent(event.trackEvent.name, event.getClientTime(), event.trackEvent.dataId, event.trackEvent.metaId, event.getProperties(), false, sessionId, event.greses, event.getSeq(), event.getCid());
                }
            } else if (event.getEventType() == 3) {
                event.findAndParseDialogTraceEvent(this.daz);
                if (event.trackEvent != null) {
                    uploadEvent = new UploadEvent(event.trackEvent.name, event.getClientTime(), event.trackEvent.dataId, event.trackEvent.metaId, event.getProperties(), false, sessionId, event.greses, event.getSeq(), event.getCid());
                }
            } else if (event.getEventType() == 4) {
                event.findAndParseDialogViewEvent(this.daz);
                if (event.dialogExposure != null) {
                    uploadEvent = new UploadEvent(event.dialogExposure.name, event.getClientTime(), event.dialogExposure.dataId, event.dialogExposure.metaId, event.getProperties(), false, sessionId, event.greses, event.getSeq(), event.getCid());
                }
            }
        }
        if (uploadEvent != null) {
            a(uploadEvent);
        }
    }

    private void d(Event event) {
        if (event == null) {
            return;
        }
        this.daJ.put(event.getPageObjStringValue(), event);
    }

    private void asO() {
        if (this.daK == null) {
            this.daK = new Timer();
            this.daK.schedule(new TimerTask() { // from class: com.ximalaya.ting.android.xmtrace.g.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    g.this.asP();
                    if (g.this.daJ.size() == 0) {
                        g.this.daK.cancel();
                        g.this.daK = null;
                    }
                }
            }, 1500L, 3500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asP() {
        if (this.daJ.size() == 0) {
            return;
        }
        for (Map.Entry<String, Event> entry : this.daJ.entrySet()) {
            Event value = entry.getValue();
            AutoTraceHelper.IDataProvider dataProvider = value.getDataProvider();
            if (dataProvider == null) {
                e(value);
                mM(entry.getKey());
            } else {
                Object data = dataProvider.getData();
                if (data != null) {
                    value.setPageAppendData(data);
                    e(value);
                    mM(entry.getKey());
                }
            }
        }
    }

    private void e(Event event) {
        if (asJ() == null) {
            return;
        }
        asJ().sendMessage(asJ().obtainMessage(4, event));
    }

    public Event mM(String str) {
        return this.daJ.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Global asQ() {
        Global global = new Global();
        String strEo = com.ximalaya.ting.android.xmtrace.c.a.eo(this.context);
        String strEp = com.ximalaya.ting.android.xmtrace.c.a.ep(this.context);
        String imei = com.ximalaya.ting.android.xmtrace.c.a.getIMEI(this.context);
        String strFJ = com.ximalaya.ting.android.xmtrace.c.a.fJ(this.context);
        long jCurrentTimeMillis = com.ximalaya.ting.android.d.a.currentTimeMillis();
        global.setDeviceName("android");
        global.setDeviceType(com.ximalaya.ting.android.xmtrace.c.a.deviceType);
        global.setManufacturer(com.ximalaya.ting.android.xmtrace.c.a.manufacturer);
        global.setOs(com.ximalaya.ting.android.xmtrace.c.a.os);
        global.setMacAddress(com.ximalaya.ting.android.xmtrace.c.a.macAddress);
        global.setVersion(this.daC.getAppVersion());
        global.setDeviceId(getDeviceToken());
        global.setChannel(this.daC.getChannel());
        global.setCarrierOperator(strEo);
        global.setNetworkMode(strEp);
        global.setImei(imei);
        global.setIp(strFJ);
        global.setWidth(com.ximalaya.ting.android.xmtrace.c.a.fI(this.context)[0]);
        global.setHeight(com.ximalaya.ting.android.xmtrace.c.a.fI(this.context)[1]);
        global.setLatitude(this.latitude);
        global.setLongitude(this.longitude);
        global.setClientSendTime(jCurrentTimeMillis);
        global.setUid(this.daC.asB().getUid());
        global.setAppId(this.daC.asA());
        global.setExt(this.daC.asB().YU());
        if (this.daC.asB() != null) {
            global.setClientAb(this.daC.asB().YO());
            global.setServerAb(this.daC.asB().YP());
        }
        return global;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(UploadEvent uploadEvent) {
        String json = this.aSf.toJson(uploadEvent);
        if (this.cEs) {
            this.daB.sendMessage(this.daB.obtainMessage(3, json));
            return;
        }
        if (this.daW) {
            b(uploadEvent);
        }
        if (this.daV && this.daU != null) {
            this.daU.c(uploadEvent);
        }
        if (!this.daC.aso()) {
            this.daC.asB().l("vtTrack", uploadEvent.serviceId, json);
            return;
        }
        if (this.daC.isNewUser() && this.daL < 10) {
            this.daL++;
            uploadEvent.setUploadAtOnce(true);
        }
        com.ximalaya.ting.android.xmtrace.a.a aVarFH = com.ximalaya.ting.android.xmtrace.a.a.fH(this.context);
        long jMP = aVarFH.mP(json);
        if (jMP < 0) {
            HashMap map = new HashMap();
            map.put("step", "save_fail");
            map.put("viewId", uploadEvent.getDataId() + "");
            map.put("time", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
            this.daC.asB().d("clickEvent", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, map);
            h(0L, json);
        }
        if (jMP < 0 || this.daN <= 0) {
            long count = aVarFH.getCount();
            if (count >= this.daC.asv()) {
                e(true, (int) count);
            } else if (uploadEvent.isUploadAtOnce()) {
                h(jMP, json);
            }
        } else if (jMP - this.daN >= this.daC.asv()) {
            e(true, (int) (jMP - this.daN));
        } else if (uploadEvent.isUploadAtOnce()) {
            h(jMP, json);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asR() throws Exception {
        com.ximalaya.ting.android.xmtrace.a.a aVarFH = com.ximalaya.ting.android.xmtrace.a.a.fH(this.context);
        a(aVarFH);
        aVarFH.atj();
        com.ximalaya.ting.android.xmtrace.f.e(this.context, "clear_db_cache", true);
    }

    private void a(com.ximalaya.ting.android.xmtrace.a.a aVar) {
        List<String> listNr = aVar.nr(200);
        int size = listNr.size();
        if (size <= 0) {
            return;
        }
        Gson gson = new Gson();
        for (String str : listNr) {
            this.daC.asB().l("vtTrack", ((UploadEvent) gson.fromJson(str, UploadEvent.class)).serviceId, str);
        }
        listNr.clear();
        if (aVar.nq(size) && size > 200) {
            a(aVar);
        }
    }

    private void asS() {
        if (this.cZa == null) {
            synchronized (this.object) {
                if (this.cZa == null) {
                    this.cZa = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.ximalaya.ting.android.xmtrace.g.4
                        @Override // java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            return new Thread(runnable, "上传埋点数据线程");
                        }
                    });
                }
            }
        }
    }

    private void b(UploadEvent uploadEvent) {
        asS();
        this.cZa.execute(new l(uploadEvent));
    }

    private void h(long j2, String str) {
        asS();
        this.cZa.execute(new k(j2, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z, int i2) {
        asS();
        if (com.ximalaya.ting.android.xmtrace.c.e.isNetworkAvailable(this.context)) {
            BlockingQueue<Runnable> queue = this.cZa.getQueue();
            if (queue == null || queue.size() < 1) {
                this.cZa.execute(new m(z, i2));
            }
        }
    }

    private class l implements Runnable {
        UploadEvent dbp;

        l(UploadEvent uploadEvent) {
            this.dbp = uploadEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.ximalaya.ting.android.xmtrace.c.d.a(g.this.daC.asp(), new Gson().toJson(this.dbp), g.this.daC.asB());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private class k implements Runnable {
        String content;
        long dbo;

        k(long j, String str) {
            this.dbo = j;
            this.content = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strA;
            StringBuilder sb = new StringBuilder(new Gson().toJson(g.this.asQ()) + '\n');
            sb.append(this.content);
            byte[] bArrEncrypt = com.ximalaya.ting.android.xmtrace.c.b.encrypt(sb.toString(), "68qa7thy&#");
            if (bArrEncrypt == null || bArrEncrypt.length == 0) {
                return;
            }
            try {
                strA = com.ximalaya.ting.android.xmtrace.c.d.a(bArrEncrypt, g.this.daC.asz(), g.this.daC.asB());
            } catch (IOException e) {
                e.printStackTrace();
                strA = null;
            }
            if (!TextUtils.isEmpty(strA) && this.dbo > 0) {
                com.ximalaya.ting.android.xmtrace.a.a.fH(g.this.context).bs(this.dbo);
            }
            g.this.mN(strA);
        }
    }

    private class m implements Runnable {
        int count;
        boolean dbq;

        m(boolean z, int i) {
            this.dbq = z;
            this.count = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ximalaya.ting.android.xmtrace.a.c cVarBt;
            com.ximalaya.ting.android.xmtrace.a.a aVarFH = com.ximalaya.ting.android.xmtrace.a.a.fH(g.this.context);
            if (!this.dbq || this.count <= 0) {
                cVarBt = aVarFH.bt(g.this.daC.asu());
            } else if (aVarFH.getCount() < g.this.daC.asv()) {
                return;
            } else {
                cVarBt = aVarFH.bt(Math.min(g.this.daC.asu(), this.count));
            }
            if (cVarBt == null || TextUtils.isEmpty(cVarBt.atk())) {
                return;
            }
            String strAtk = cVarBt.atk();
            int id = cVarBt.getId();
            StringBuilder sb = new StringBuilder(new Gson().toJson(g.this.asQ()) + '\n');
            sb.append(strAtk);
            byte[] bArrEncrypt = com.ximalaya.ting.android.xmtrace.c.b.encrypt(sb.toString(), "68qa7thy&#");
            String strA = null;
            if (bArrEncrypt == null || bArrEncrypt.length == 0) {
                return;
            }
            try {
                strA = com.ximalaya.ting.android.xmtrace.c.d.a(bArrEncrypt, g.this.daC.asz(), g.this.daC.asB());
                g.this.cZe = com.ximalaya.ting.android.d.a.currentTimeMillis();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (!TextUtils.isEmpty(strA) && aVarFH.np(id)) {
                g.this.daN = id;
            }
            g.this.mN(strA);
        }
    }

    private void asT() {
        Context context = this.context;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ximalaya.ting.android.xmtrace.g.5
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    if (g.this.daQ < 0) {
                        g.this.daQ = 0;
                    }
                    g.k(g.this);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    j jVarNm;
                    if (g.this.daO) {
                        return;
                    }
                    g.this.daO = true;
                    g.this.daR = com.ximalaya.ting.android.d.a.currentTimeMillis();
                    com.ximalaya.ting.android.xmtrace.c.f.d("XMTraceApi", "应用进入前台------");
                    boolean zW = com.ximalaya.ting.android.xmtrace.c.e.W(activity);
                    if (g.this.daH) {
                        g.this.daH = false;
                        jVarNm = new j().nm(6);
                    } else {
                        jVarNm = new j().nm(7);
                    }
                    if (zW) {
                        jVarNm.bj("isLockExposed", "true").ath();
                    } else {
                        jVarNm.ath();
                    }
                    g.this.daP = null;
                    if (!g.this.asG() || g.this.asJ() == null) {
                        return;
                    }
                    g.this.asJ().sendMessage(g.this.daA.obtainMessage(8, 9, 0));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    g.o(g.this);
                    if (g.this.daQ <= 0) {
                        g.this.daO = false;
                        if (g.this.asG() && g.this.asJ() != null) {
                            g.this.asJ().sendMessage(g.this.daA.obtainMessage(8, 16, 0));
                        }
                        boolean zAsU = g.this.asU();
                        if (zAsU) {
                            g.this.daP = "background";
                        } else {
                            g.this.daP = "lockScreen";
                        }
                        long jCurrentTimeMillis = com.ximalaya.ting.android.d.a.currentTimeMillis() - g.this.daR;
                        g.this.daR = 0L;
                        if (jCurrentTimeMillis > 0) {
                            double d2 = jCurrentTimeMillis;
                            Double.isNaN(d2);
                            long jCeil = (long) Math.ceil(d2 / 1000.0d);
                            new j().nl(10548).mO("background").bj("durationTime", "" + jCeil).ath();
                        }
                        com.ximalaya.ting.android.xmtrace.c.f.d("XMTraceApi", "应用进入后台------" + String.valueOf(zAsU));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mN(String str) {
        SampleTraceData sampleTraceData;
        com.ximalaya.ting.android.xmtrace.c.f.d("XMTraceApi", "上传数据回调： " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Boolean boolValueOf = jSONObject.has("enable") ? Boolean.valueOf(jSONObject.optBoolean("enable")) : null;
            if (jSONObject.has("sampling")) {
                sampleTraceData = new SampleTraceData(jSONObject.optJSONObject("sampling"), this.deviceToken == null ? 0 : this.deviceToken.hashCode());
            } else {
                sampleTraceData = null;
            }
            boolean z = sampleTraceData == null ? true : sampleTraceData.inSamplingRange;
            boolean zBooleanValue = boolValueOf == null ? true : boolValueOf.booleanValue();
            if (zBooleanValue && z) {
                if ((!this.daD || !this.daC.ast()) && (!this.daD || !this.daC.ast())) {
                    this.daC.fF(true);
                    fI(true);
                }
                this.daD = true;
            } else if (!zBooleanValue || !z) {
                if (this.daD && this.daC.ast()) {
                    this.daC.fF(false);
                    fI(false);
                }
                this.daD = zBooleanValue;
            }
            String strOptString = jSONObject.optString("configVersion");
            this.daC.ng(jSONObject.optInt("pushSize"));
            ConfigInfo.VersionInfo versionInfo = new ConfigInfo.VersionInfo(null, strOptString, jSONObject.optInt("cid"));
            if (d(versionInfo)) {
                e(versionInfo);
            }
            if (asG()) {
                return;
            }
            asI();
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void fI(final boolean z) {
        this.bpn.post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.g.6
            @Override // java.lang.Runnable
            public void run() {
                g.this.fH(z);
            }
        });
    }

    public void clearCache(Context context) {
        if (context == null) {
            return;
        }
        com.ximalaya.ting.android.xmtrace.d.asl().clearCache(context);
        com.ximalaya.ting.android.xmtrace.f fVar = this.daC;
        if (fVar != null) {
            fVar.clearCache(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean asU() {
        try {
            return ((PowerManager) this.context.getSystemService("power")).isScreenOn();
        } catch (Exception unused) {
            return true;
        }
    }

    public static class j {
        private static ConcurrentMap<String, C0296g> dbk = new ConcurrentHashMap();
        private static C0296g dbn;
        private Map<String, String> dbi;
        private String dbj;
        private boolean dbl;
        private int dbm;
        private List<ConfigModel.GRes> gres;
        private int metaId;
        private String serviceId;

        public j() {
            this(-1, null);
        }

        public j(int i, String str) {
            this.dbl = false;
            this.dbm = 6;
            this.dbi = new HashMap();
            this.metaId = i;
            this.serviceId = str;
        }

        public j mO(String str) {
            this.serviceId = str;
            return this;
        }

        public j nl(int i) {
            this.metaId = i;
            return this;
        }

        public static String atg() {
            return Event.getSrcModuleStr();
        }

        public j nm(int i) {
            this.serviceId = "startUp";
            this.metaId = 1050;
            this.dbm = i;
            if (i == 6) {
                this.dbi.put("fromBack", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            } else if (i == 7) {
                this.dbi.put("fromBack", "1");
            }
            return this;
        }

        public j J(int i, String str) {
            return a(i, str, null);
        }

        public j a(int i, String str, Map<String, String> map) {
            this.serviceId = com.umeng.analytics.pro.b.au;
            this.metaId = i;
            this.dbj = str;
            this.dbi.put("currPage", str);
            if (map != null) {
                this.dbi.putAll(map);
            }
            Event.setExternalCurrPage(str);
            return this;
        }

        public j nn(int i) {
            return a(i, null);
        }

        public j a(int i, Map<String, String> map) {
            this.serviceId = com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_PAGE_EXIT;
            this.metaId = i;
            this.dbi.put("currPage", ati());
            if (map != null && map.size() > 0) {
                this.dbi.putAll(map);
            }
            return this;
        }

        public j no(int i) {
            return b(i, null, null);
        }

        public j K(int i, String str) {
            return b(i, str, null);
        }

        public j b(int i, String str, Map<String, String> map) {
            this.serviceId = com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK;
            this.metaId = i;
            if (map != null) {
                this.dbi.putAll(map);
            }
            if (str != null) {
                this.dbi.put("currModule", str);
                Event.setSrcModuleStr(str);
            }
            return this;
        }

        public j bj(String str, String str2) {
            this.dbi.put(str, str2);
            return this;
        }

        public void ath() {
            if (TextUtils.isEmpty(this.serviceId)) {
                if (com.ximalaya.ting.android.xmtrace.c.e.fK(g.asD().getContext())) {
                    throw new NullPointerException("埋点创建失败 serviceId 不能为空！");
                }
                return;
            }
            if (this.metaId <= 0) {
                if (com.ximalaya.ting.android.xmtrace.c.e.fK(g.asD().getContext())) {
                    throw new NullPointerException("埋点创建失败 metaId 不能是小于等于0 的数字！");
                }
                return;
            }
            if (com.umeng.analytics.pro.b.au.equals(this.serviceId)) {
                this.dbi.put("pageShowNum", "1");
                String strAtg = atg();
                if (strAtg != null) {
                    this.dbi.put("prevModule", strAtg);
                }
                this.dbi.put("prevPage", getPrePage());
                C0296g c0296g = new C0296g(this.dbj, SystemClock.elapsedRealtime());
                dbk.put(this.dbj, c0296g);
                dbn = c0296g;
            } else if (com.ximalaya.ting.android.host.xdcs.a.b.SERVICE_ID_PAGE_EXIT.equals(this.serviceId)) {
                if (TextUtils.isEmpty(this.dbj)) {
                    this.dbj = ati();
                }
                String str = this.dbj;
                if (str == null) {
                    return;
                }
                C0296g c0296gRemove = dbk.remove(str);
                if (c0296gRemove != null) {
                    double dElapsedRealtime = SystemClock.elapsedRealtime() - c0296gRemove.time;
                    Double.isNaN(dElapsedRealtime);
                    long jCeil = (long) Math.ceil(dElapsedRealtime / 1000.0d);
                    this.dbi.put("durationTime", jCeil + "");
                } else {
                    this.dbi.put("durationTime", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                }
            }
            if (TextUtils.isEmpty(this.dbi.get("currPage"))) {
                this.dbi.put("currPage", ati());
            }
            UploadEvent uploadEvent = new UploadEvent(this.serviceId, com.ximalaya.ting.android.d.a.currentTimeMillis(), 0, this.metaId, this.dbi, true, g.sessionId, this.gres, PluginAgent.getSeq(), 0);
            if (g.asD() == null || !g.asD().asG() || g.asD().asJ() == null) {
                return;
            }
            if ("startUp".equals(uploadEvent.serviceId) && this.dbm == 6) {
                uploadEvent.setUploadAtOnce(true);
            }
            if (this.dbl) {
                uploadEvent.setUploadAtOnce(true);
            }
            g.asD().asJ().sendMessage(g.asD().asJ().obtainMessage(5, uploadEvent));
        }

        private String ati() {
            C0296g c0296g = dbn;
            if (c0296g != null) {
                return c0296g.pageName;
            }
            return null;
        }

        private String getPrePage() {
            C0296g c0296g = dbn;
            if (c0296g == null) {
                return "";
            }
            Event.setExternalPrePageStr(c0296g.pageName);
            return dbn.pageName;
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.xmtrace.g$g, reason: collision with other inner class name */
    private static class C0296g {
        public String pageName;
        public long time;

        public C0296g(String str, long j) {
            this.pageName = str;
            this.time = j;
        }
    }

    public i asV() {
        return this.daS;
    }

    public boolean asW() {
        return this.daV;
    }

    public void fJ(boolean z) {
        if (this.daW != z) {
            this.daW = z;
            com.ximalaya.ting.android.xmtrace.f.e(this.context, "upload_debug", z);
        }
        if (z) {
            com.ximalaya.ting.android.xmtrace.a.mI(this.daC.asq());
        }
    }

    public boolean asX() {
        return this.daW;
    }

    public void fK(boolean z) {
        if (z != this.daV) {
            this.daV = z;
            e eVar = this.daT;
            if (eVar != null) {
                eVar.fL(z);
            }
            com.ximalaya.ting.android.xmtrace.f.e(this.context, "dev_debug", z);
        }
    }

    public void V(Activity activity) {
        if (activity instanceof FragmentActivity) {
            TraceSettingDialog traceSettingDialog = new TraceSettingDialog();
            android.support.v4.app.j supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, traceSettingDialog, supportFragmentManager, "trace_menu_dialog");
            try {
                traceSettingDialog.a(supportFragmentManager, "trace_menu_dialog");
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        }
    }

    public a asY() {
        return this.daX;
    }
}
