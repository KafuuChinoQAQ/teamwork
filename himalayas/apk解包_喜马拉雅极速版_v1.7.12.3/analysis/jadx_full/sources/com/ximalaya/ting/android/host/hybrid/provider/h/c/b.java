package com.ximalaya.ting.android.host.hybrid.provider.h.c;

import android.app.Activity;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.host.hybrid.provider.h.a {
    private static MediaRecorder bKm = null;
    private static Timer bKr = null;
    private static TimerTask bKs = null;
    private static Timer bKt = null;
    private static TimerTask bKu = null;
    private static final int bOt;
    public static final String bOu = "x";
    public static final String bOv = "m4a";
    public static final String bOw = "amr";
    private static com.ximalaya.ting.android.host.hybrid.provider.h.c bOx;
    private com.ximalaya.ting.android.framework.view.dialog.a bOy;
    private static WeakHashMap<p, a> bOa = new WeakHashMap<>();
    private static WeakHashMap<p, Boolean> bOr = new WeakHashMap<>();
    private static WeakHashMap<p, String> bOs = new WeakHashMap<>();
    protected static final String TAG = b.class.getSimpleName();

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    static {
        bOt = com.ximalaya.ting.android.opensdk.a.b.isDebug ? 300000 : 3600000;
        bOx = null;
        bKm = null;
    }

    private static class a extends com.ximalaya.ting.android.host.hybrid.provider.h.a.C0214a {
        private boolean bKn;
        private String bKo;
        private boolean bKq;
        private long bKv;
        private long bKx;
        private boolean bKy;
        private long bOD;
        private String bOE;
        private String bOF;
        private int bOG;
        private String bOH;
        private int bOj;
        private int bOl;
        private List<String> list;
        private int type;

        private a() {
            this.type = -1;
            this.bKx = 0L;
            this.bOG = 0;
            this.bOj = 0;
            this.bKn = false;
            this.bKq = false;
            this.bKy = false;
        }
    }

    private a g(p pVar) {
        a aVar = bOa.get(pVar);
        Iterator<a> it = bOa.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a next = it.next();
            if (next != aVar) {
                if (next.bOG != 1001) {
                    if (next.bOj == 2001) {
                        d(pVar, next, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                    }
                } else if (bOv.equals(h(pVar))) {
                    c(pVar, next, null);
                } else {
                    b(pVar, next, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        bOa.put(pVar, aVar2);
        return aVar2;
    }

    private void a(a aVar) {
        aVar.type = Message.MESSAGE_BASE;
        aVar.bOD = System.currentTimeMillis();
        aVar.bKx = 0L;
        aVar.bOE = bOu + String.valueOf(System.currentTimeMillis());
        com.ximalaya.ting.android.xmutil.d.d(TAG, "当前录音LocalId - " + aVar.bOE);
        aVar.bOj = 0;
        aVar.bOF = "";
        PZ();
    }

    protected void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar, Set<String> set) {
        a aVarG = g(pVar);
        aVarG.bNY = set;
        aVarG.bNX = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, boolean z) {
        if (bOv.equals(jSONObject.optString("resType"))) {
            bOs.put(pVar, bOv);
        } else {
            bOs.put(pVar, bOw);
        }
        final a aVarG = g(pVar);
        Activity topActivity = MainApplication.getTopActivity();
        if (!(android.support.v4.content.a.o(pVar.getActivityContext(), "android.permission.RECORD_AUDIO") == 0)) {
            if (topActivity instanceof IMainFunctionAction.d) {
                try {
                    com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(topActivity, (IMainFunctionAction.d) topActivity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.1
                        {
                            put("android.permission.RECORD_AUDIO", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_record));
                        }
                    }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.3
                        @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                        public void MW() {
                            b.this.a(pVar, aVar, false, aVarG);
                        }

                        @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
                        public void v(Map<String, Integer> map) {
                            aVar.b(z.g(-1L, "获取录音权限失败"));
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            a(pVar, aVar, z, aVarG);
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startRecord OUT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final boolean z, final a aVar2) {
        com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.b(new com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.4
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
            public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar3) {
                if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZs.bundleName.equals(aVar3.bundleName)) {
                    com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a(this);
                    try {
                        com.ximalaya.ting.android.xmutil.d.d(b.TAG, "startRecord IN");
                        if (com.ximalaya.ting.android.framework.g.k.KA()) {
                            b.this.b(pVar, aVar, z, aVar2);
                        } else {
                            com.ximalaya.ting.android.framework.g.g.fz("SD卡不可用或不可写，请检查SD卡是否已准备好！");
                            throw new FileNotFoundException("请检查SD卡是否已准备好！");
                        }
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                        aVar.b(z.g(-1L, "请检查SD卡是否已准备好"));
                    } catch (SecurityException e2) {
                        e2.printStackTrace();
                        aVar.b(z.g(-1L, "请检查麦克风权限是否打开"));
                    } catch (Exception e3) {
                        aVar.b(z.g(-1L, "Error:" + e3));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, boolean z, final a aVar2) throws Exception {
        if (!com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UM().UL().Un()) {
            com.ximalaya.ting.android.framework.g.g.fz("创建缓存目录失败，请检查SD卡是否已准备好！");
            throw new FileNotFoundException("请检查SD卡是否已准备好！");
        }
        if (z) {
            if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                aVar.b(z.g(-1L, "请先登录"));
            }
            Boolean bool = bOr.get(pVar);
            if (bool != null && bool.booleanValue()) {
                a(pVar, aVar, aVar2);
                return;
            }
            if (this.bOy == null) {
                this.bOy = new com.ximalaya.ting.android.framework.view.dialog.a(pVar.getActivityContext());
                this.bOy.D("当前页面请求录音功能");
                this.bOy.cY(false);
                this.bOy.b(com.ximalaya.ting.android.host.a.h.host_cancel, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.5
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        aVar.b(z.g(-1L, "用户取消"));
                    }
                });
                this.bOy.a(com.ximalaya.ting.android.host.a.h.host_confirm, new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.6
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        b.bOr.put(pVar, Boolean.TRUE);
                        b.this.a(pVar, aVar, aVar2);
                    }
                });
                this.bOy.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        b.this.bOy = null;
                    }
                });
                this.bOy.Ld();
                return;
            }
            return;
        }
        a(pVar, aVar, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar, a aVar2) {
        aVar2.bOG = CommonCode.StatusCode.API_CLIENT_EXPIRED;
        a(aVar2);
        a(pVar, aVar2, aVar);
        aVar.b(z.bp(a(pVar, aVar2.bOE, aVar2.bOD, 0L, aVar2.bKx, "recording", aVar2)));
        if (aVar2.bNX != null && aVar2.bNY.contains("onRecordStart")) {
            aVar2.bNX.b(z.bp(a(pVar, aVar2.bOE, aVar2.bOD, 0L, 0L, "recording", "onRecordStart", aVar2)));
        }
        if (aVar2.bNX == null || !aVar2.bNY.contains("onRecordStateChange")) {
            return;
        }
        aVar2.bNX.b(z.bp(a(pVar, aVar2.bOE, aVar2.bOD, 0L, 0L, "recording", "onRecordStateChange", aVar2)));
    }

    private void a(p pVar, a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStartRecord IN");
        MediaRecorder mediaRecorder = bKm;
        if (mediaRecorder == null) {
            bKm = new MediaRecorder();
        } else {
            mediaRecorder.reset();
        }
        bKm.setAudioSource(1);
        if (bOv.equals(h(pVar))) {
            bKm.setOutputFormat(2);
            bKm.setAudioEncoder(3);
            bKm.setAudioSamplingRate(16000);
            bKm.setAudioEncodingBitRate(64000);
        } else {
            bKm.setOutputFormat(3);
            bKm.setAudioEncoder(1);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        try {
            aVar.bKo = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UM().UL().Um() + strValueOf + "." + h(pVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(aVar.bKo)) {
            aVar2.b(z.g(-1L, "获得存储录音文件路径失败"));
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "当前录制文件 -" + strValueOf);
        bKm.setOutputFile(aVar.bKo);
        try {
            bKm.prepare();
            bKm.start();
            aVar.bKq = false;
            aVar.bKy = false;
            a(pVar, aVar);
            com.ximalaya.ting.android.xmutil.d.d(TAG, "doStartRecord OUT");
        } catch (IOException unused) {
            com.ximalaya.ting.android.xmutil.d.e(TAG, "prepare() failed");
            aVar2.b(z.g(-1L, "录音设备异常"));
        }
    }

    private void a(final p pVar, final a aVar) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallRecordingListener IN");
        OB();
        aVar.bKv = System.currentTimeMillis();
        bKr = new Timer();
        bKs = new TimerTask() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.8
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (b.this.c(aVar) > b.bOt) {
                    b.this.c(pVar, aVar, null);
                } else {
                    if (aVar.bNX == null || !aVar.bNY.contains("onRecordStateChange")) {
                        return;
                    }
                    aVar.bNX.b(z.bp(b.this.a(pVar, aVar.bOE, aVar.bOD, b.this.c(aVar), b.this.c(aVar), "recording", "onRecordStateChange", aVar)));
                }
            }
        };
        bKr.schedule(bKs, 100L, 1000L);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallRecordingListener OUT");
    }

    private void OB() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallRecordingListener IN");
        TimerTask timerTask = bKs;
        if (timerTask != null) {
            timerTask.cancel();
            bKs = null;
        }
        Timer timer = bKr;
        if (timer != null) {
            timer.cancel();
            bKr = null;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallRecordingListener OUT");
    }

    private void b(final p pVar, final a aVar) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener IN");
        OD();
        bKt = new Timer();
        bKu = new TimerTask() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.9
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.xmutil.d.d(b.TAG, "PlayCurrentTime: " + b.this.PY() + "  PlayDurationTime: " + b.this.OI());
                if (aVar.bNX == null || !aVar.bNY.contains("onPlayVoiceStateChange")) {
                    return;
                }
                aVar.bNX.b(z.bp(b.this.a(pVar, aVar.bOF, aVar.bOD, b.this.OI(), b.this.PY(), "playing", "onPlayVoiceStateChange", aVar)));
            }
        };
        bKt.schedule(bKu, 100L, 1000L);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener OUT");
    }

    private void OD() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener IN");
        TimerTask timerTask = bKu;
        if (timerTask != null) {
            timerTask.cancel();
            bKu = null;
        }
        Timer timer = bKt;
        if (timer != null) {
            timer.cancel();
            bKt = null;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener OUT");
    }

    private void b(p pVar, a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord IN");
        if (aVar.bOG == 1001) {
            aVar.bOG = 1002;
            aVar.bKn = true;
            b(aVar);
            aVar.bKq = true;
            a(aVar, aVar2);
            OB();
            a(pVar, aVar.list, aVar.bOE);
            try {
                aVar.bKx = gw(b(pVar, aVar.bOE));
            } catch (Exception e) {
                aVar.bKx = 0L;
                e.printStackTrace();
            }
            if (aVar2 != null) {
                aVar2.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "paused", aVar)));
            }
            if (aVar.bNX != null && aVar.bNY.contains("onRecordStateChange")) {
                aVar.bNX.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "paused", "onRecordStateChange", aVar)));
            }
            if (aVar.bNX != null && aVar.bNY.contains("onRecordPause")) {
                aVar.bNX.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "paused", "onRecordPause", aVar)));
            }
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord OUT");
            return;
        }
        aVar2.b(z.g(-1L, "请先开始录音"));
    }

    void c(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        if (bOv.equals(h(pVar))) {
            aVar.b(z.g(-1L, "m4a暂时不支持pause功能"));
        } else {
            b(pVar, g(pVar), aVar);
        }
    }

    public void d(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        if (bOv.equals(h(pVar))) {
            aVar.b(z.g(-1L, "m4a暂时不支持resume功能"));
            return;
        }
        a aVarG = g(pVar);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord IN");
        if (aVarG.bOG == 1002) {
            aVarG.bOG = CommonCode.StatusCode.API_CLIENT_EXPIRED;
            aVarG.bOj = 0;
            aVarG.bKq = false;
            PZ();
            a(pVar, aVarG, aVar);
            aVar.b(z.bp(a(pVar, aVarG.bOE, aVarG.bOD, aVarG.bKx, aVarG.bKx, "recording", aVarG)));
            if (aVarG.bNX != null && aVarG.bNY.contains("onRecordResume")) {
                aVarG.bNX.b(z.bp(a(pVar, aVarG.bOE, aVarG.bOD, aVarG.bKx, aVarG.bKx, "recording", "onRecordResume", aVarG)));
            }
            if (aVarG.bNX != null && aVarG.bNY.contains("onRecordStateChange")) {
                aVarG.bNX.b(z.bp(a(pVar, aVarG.bOE, aVarG.bOD, aVarG.bKx, aVarG.bKx, "recording", "onRecordStateChange", aVarG)));
            }
            com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord OUT");
            return;
        }
        aVar.b(z.g(-1L, "请先暂停录音"));
    }

    public void d(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        c(pVar, g(pVar), aVar);
    }

    public void c(p pVar, a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord IN");
        if (aVar.bOG != 1001 && aVar.bOG != 1002) {
            if (aVar2 != null) {
                aVar2.b(z.g(-1L, "请先开始录音"));
                return;
            }
            return;
        }
        aVar.bOG = 1003;
        aVar.bKy = false;
        OB();
        if (aVar.bKn) {
            if (!aVar.bKq) {
                b(aVar);
                a(aVar, aVar2);
                com.ximalaya.ting.android.xmutil.d.d(TAG, "is not in the Pause:" + aVar.list.size());
            }
            aVar.bKn = false;
            aVar.bKq = false;
        } else {
            b(aVar);
            if (aVar.bKo != null) {
                a(aVar, aVar2);
            }
        }
        a(pVar, aVar.list, aVar.bOE);
        try {
            aVar.bKx = gw(b(pVar, aVar.bOE));
        } catch (Exception e) {
            e.printStackTrace();
            aVar.bKx = 0L;
        }
        if (aVar2 != null) {
            aVar2.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "stopped", aVar)));
        }
        if (aVar.bNX != null && aVar.bNY.contains("onRecordEnd")) {
            aVar.bNX.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "stopped", "onRecordEnd", aVar)));
        }
        if (aVar.bNX != null && aVar.bNY.contains("onRecordStateChange")) {
            aVar.bNX.b(z.bp(a(pVar, aVar.bOE, aVar.bOD, aVar.bKx, aVar.bKx, "stopped", "onRecordStateChange", aVar)));
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord OUT");
    }

    public void a(a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStopRecord IN");
        try {
            aVar.bKy = false;
            if (bKm != null) {
                bKm.setOnErrorListener(null);
                bKm.stop();
                bKm.reset();
            }
            aVar.bKo = null;
        } catch (Exception e) {
            e.printStackTrace();
            if (aVar2 != null) {
                aVar2.b(z.g(-1L, "录音停止失败"));
            }
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStopRecord OUT");
    }

    private void b(a aVar) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "addVoicePieceToList IN");
        if (aVar.list == null) {
            aVar.list = new ArrayList();
        }
        if (!TextUtils.isEmpty(aVar.bKo)) {
            aVar.list.add(aVar.bKo);
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "addVoicePieceToList OUT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long c(a aVar) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "currentTime: " + System.currentTimeMillis() + " , mStartRecordTime" + aVar.bKv + ", mDurationUntilNow:" + aVar.bKx);
        return (System.currentTimeMillis() - aVar.bKv) + aVar.bKx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long PY() {
        int currentPosition;
        com.ximalaya.ting.android.host.hybrid.provider.h.c cVar = bOx;
        if (cVar == null || (currentPosition = cVar.getCurrentPosition()) < 0) {
            return 0L;
        }
        return currentPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long OI() {
        com.ximalaya.ting.android.host.hybrid.provider.h.c cVar = bOx;
        if (cVar == null) {
            return 0L;
        }
        long duration = cVar.getDuration();
        if (duration >= 0) {
            return duration;
        }
        return 0L;
    }

    public void a(p pVar, List list, String str) {
        File file;
        boolean z;
        com.ximalaya.ting.android.xmutil.d.d(TAG, "mergeAllFiles IN");
        FileOutputStream fileOutputStream = null;
        try {
            file = new File(b(pVar, str));
            try {
                com.ximalaya.ting.android.xmutil.d.d("PATH-1", "" + file.getAbsolutePath());
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            file = null;
        }
        if (file == null) {
            return;
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                z = false;
            } catch (IOException e4) {
                e4.printStackTrace();
                z = false;
            }
        } else {
            try {
                fileOutputStream = new FileOutputStream(file, true);
                z = true;
            } catch (IOException e5) {
                e5.printStackTrace();
                z = false;
            }
        }
        if (list == null || list.isEmpty()) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    return;
                }
            }
            return;
        }
        boolean z2 = true;
        for (int i = 0; i < list.size(); i++) {
            File file2 = new File((String) list.get(i));
            com.ximalaya.ting.android.xmutil.d.d(TAG, "list的长度:" + list.size() + "");
            if (!file2.exists()) {
                com.ximalaya.ting.android.xmutil.d.d(TAG, "注意：list中文件不存在 -" + list.get(i));
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    byte[] bArr = new byte[fileInputStream.available()];
                    int length = bArr.length;
                    if (!z && z2) {
                        while (fileInputStream.read(bArr) != -1) {
                            try {
                                fileOutputStream.write(bArr, 0, length);
                                z2 = false;
                            } catch (Exception e7) {
                                e = e7;
                                z2 = false;
                                e.printStackTrace();
                            }
                        }
                    } else {
                        while (fileInputStream.read(bArr) != -1) {
                            fileOutputStream.write(bArr, 6, length - 6);
                        }
                    }
                    fileOutputStream.flush();
                    fileInputStream.close();
                    System.out.println("合成文件长度：" + file.length());
                } catch (Exception e8) {
                    e = e8;
                }
            }
        }
        try {
            fileOutputStream.close();
        } catch (IOException e9) {
            e9.printStackTrace();
        }
        S(list);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "mergeAllFiles OUT");
    }

    private void S(List<String> list) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "deleteListRecord IN");
        for (int i = 0; i < list.size(); i++) {
            File file = new File(list.get(i));
            if (file.exists()) {
                com.ximalaya.ting.android.xmutil.d.d("PATH-2", "" + file.getAbsolutePath());
                file.delete();
            }
        }
        list.clear();
        com.ximalaya.ting.android.xmutil.d.d(TAG, "deleteListRecord OUT");
    }

    private long gw(String str) throws IOException {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getVoiceDuration IN");
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(str);
        mediaPlayer.prepare();
        long duration = mediaPlayer.getDuration();
        mediaPlayer.release();
        return duration;
    }

    void e(final p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        a aVarG = g(pVar);
        if (aVarG.bOj == 2001 || aVarG.bOj == 2002) {
            f(pVar, null);
        }
        aVarG.bOF = jSONObject.optString("localId");
        if (!TextUtils.isEmpty(aVarG.bOF)) {
            aVarG.bOj = 2001;
            com.ximalaya.ting.android.host.hybrid.provider.h.c cVar = bOx;
            if (cVar == null) {
                bOx = new com.ximalaya.ting.android.host.hybrid.provider.h.c();
            } else {
                cVar.reset();
            }
            aVarG.type = 4097;
            aVarG.bOD = System.currentTimeMillis();
            bOx.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.10
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    b.this.f(pVar, null);
                }
            });
            try {
                String str = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UM().UL().Um() + aVarG.bOF + "." + h(pVar);
                aVarG.bOH = str;
                bOx.setDataSource(str);
                bOx.prepare();
                bOx.start();
            } catch (Exception unused) {
                aVar.b(z.g(-1L, "播放失败"));
            }
            aVar.b(z.bp(a(pVar, aVarG.bOF, aVarG.bOD, OI(), PY(), "playing", aVarG)));
            if (aVarG.bNX != null && aVarG.bNY.contains("onPlayVoiceStart")) {
                aVarG.bNX.b(z.bp(a(pVar, aVarG.bOF, aVarG.bOD, OI(), PY(), "playing", "onPlayVoiceStart", aVarG)));
            }
            b(pVar, aVarG);
            com.ximalaya.ting.android.xmutil.d.d(TAG, "playVoice OUT");
            return;
        }
        aVar.b(z.g(-1L, "参数错误"));
    }

    private void d(p pVar, a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        if (aVar.bOj == 2001) {
            aVar.bOj = 2002;
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice IN");
            bOx.pause();
            aVar.bOl = bOx.getCurrentPosition();
            aVar.bKy = true;
            aVar2.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "paused", aVar)));
            if (aVar.bNX != null && aVar.bNY.contains("onPlayVoiceStateChange")) {
                aVar.bNX.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "paused", "onPlayVoiceStateChange", aVar)));
            }
            if (aVar.bNX != null && aVar.bNY.contains("onPlayVoicePause")) {
                aVar.bNX.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "paused", "onPlayVoicePause", aVar)));
            }
            OD();
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice OUT");
            return;
        }
        aVar2.b(z.g(-1L, "请先播放录音"));
    }

    void e(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        d(pVar, g(pVar), aVar);
    }

    public void f(final p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        a aVarG = g(pVar);
        if (aVarG.bOj == 2002) {
            if (!aVarG.bOH.equals(bOx.PW())) {
                try {
                    gS(aVarG.bOH);
                    bOx.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.c.b.2
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            b.this.f(pVar, null);
                        }
                    });
                    try {
                        bOx.seekTo(aVarG.bOl);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    aVar.b(z.ajr());
                    return;
                }
            }
            bOx.start();
            aVarG.bOj = 2001;
            com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeAudio IN");
            aVar.b(z.bp(a(pVar, aVarG.bOF, aVarG.bOD, OI(), PY(), "playing", aVarG)));
            if (aVarG.bNX != null && aVarG.bNY.contains("onPlayVoiceResume")) {
                aVarG.bNX.b(z.bp(a(pVar, aVarG.bOF, aVarG.bOD, OI(), PY(), "playing", "onPlayVoiceResume", aVarG)));
            }
            b(pVar, aVarG);
            com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeAudio OUT");
            return;
        }
        aVar.b(z.g(-1L, "请先暂停录音"));
    }

    private void gS(String str) throws Exception {
        com.ximalaya.ting.android.host.hybrid.provider.h.c cVar = bOx;
        if (cVar == null) {
            bOx = new com.ximalaya.ting.android.host.hybrid.provider.h.c();
        } else {
            cVar.reset();
        }
        bOx.setDataSource(str);
        bOx.prepare();
    }

    private void PZ() {
        OD();
        com.ximalaya.ting.android.host.hybrid.provider.h.c cVar = bOx;
        if (cVar != null) {
            cVar.stop();
            bOx.setOnCompletionListener(null);
            bOx.reset();
        }
    }

    void f(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        e(pVar, g(pVar), aVar);
    }

    private void e(p pVar, a aVar, com.ximalaya.ting.android.hybridview.e.d.a aVar2) {
        if (aVar.bOj != 2001 && aVar.bOj != 2002) {
            if (aVar2 != null) {
                aVar2.b(z.g(-1L, "请先开始播放"));
                return;
            }
            return;
        }
        aVar.bOj = 2003;
        if (aVar2 != null) {
            aVar2.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "stopped", aVar)));
        }
        if (aVar.bNX != null && aVar.bNY.contains("onPlayVoiceEnd")) {
            aVar.bNX.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "stopped", "onPlayVoiceEnd", aVar)));
        }
        if (aVar.bNX != null && aVar.bNY.contains("onPlayVoiceStateChange")) {
            aVar.bNX.b(z.bp(a(pVar, aVar.bOF, aVar.bOD, OI(), PY(), "stopped", "onPlayVoiceStateChange", aVar)));
        }
        PZ();
        aVar.bOF = null;
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopVoice OUT");
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        com.ximalaya.ting.android.framework.view.dialog.a aVar = this.bOy;
        if (aVar != null && aVar.isShowing()) {
            this.bOy.dismiss();
        }
        bOr.remove(pVar);
        e(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        com.ximalaya.ting.android.framework.view.dialog.a aVar = this.bOy;
        if (aVar != null && aVar.isShowing()) {
            this.bOy.dismiss();
        }
        e(pVar);
    }

    private void e(p pVar) {
        a aVarRemove = bOa.remove(pVar);
        if (aVarRemove != null) {
            if (aVarRemove.bOG != 1001) {
                if (aVarRemove.bOj == 2001 || aVarRemove.bOj == 2002) {
                    e(pVar, aVarRemove, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                }
            } else {
                c(pVar, aVarRemove, null);
            }
        }
        bOs.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(p pVar, String str, long j, long j2, long j3, String str2, String str3, a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", str);
            jSONObject.put("name", a(pVar, str));
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, aD(j));
            jSONObject.put("duration", j2);
            jSONObject.put("currentTime", j3);
            jSONObject.put("size", a(pVar, str, aVar));
            jSONObject.put("status", str2);
            jSONObject.put("eventType", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject a(p pVar, String str, long j, long j2, long j3, String str2, a aVar) {
        return a(pVar, str, j, j2, j3, str2, null, aVar);
    }

    private String a(p pVar, String str) {
        return str + "." + h(pVar);
    }

    private String aD(long j) {
        return new SimpleDateFormat("yyyyMMddhhmm").format(new Date(j));
    }

    private long a(p pVar, String str, a aVar) {
        long length = 0;
        if (aVar.type == 4096 || !str.startsWith(File.separator)) {
            try {
                File file = new File(b(pVar, str));
                if (file.exists() && file.isFile()) {
                    length = file.length();
                }
                if (aVar.bKo != null) {
                    try {
                        File file2 = new File(aVar.bKo);
                        if (file2.exists() && file2.isFile()) {
                            length += file2.length();
                        }
                    } catch (Exception unused) {
                        return length;
                    }
                }
            } catch (Exception unused2) {
                return 0L;
            }
        } else {
            String strA = a(pVar, str);
            if (strA != null) {
                File file3 = new File(strA);
                if (file3.exists() && file3.isFile()) {
                    length = file3.length();
                }
            }
        }
        return length / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
    }

    private String b(p pVar, String str) throws Exception {
        return com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UM().UL().Um() + str + "." + h(pVar);
    }

    private String h(p pVar) {
        return bOs.get(pVar) != null ? bOs.get(pVar) : bOw;
    }
}
