package com.ximalaya.ting.android.host.fragment.web.a;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.text.TextUtils;
import android.view.View;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.view.dialog.g;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.util.o;
import com.ximalaya.ting.android.host.util.u;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends c {
    protected static final String TAG = "b";
    private JSONObject bKA;
    private String bKB;
    private String bKC;
    MediaPlayer bKk;
    g bKl;
    private MediaRecorder bKm;
    private boolean bKn;
    private String bKo;
    private String bKp;
    private boolean bKq;
    private Timer bKr;
    private TimerTask bKs;
    private Timer bKt;
    private TimerTask bKu;
    private long bKv;
    private int bKw;
    private long bKx;
    private boolean bKy;
    private boolean bKz;
    private List<String> list;

    public b(Context context, com.ximalaya.ting.android.host.fragment.web.a.InterfaceC0208a interfaceC0208a) {
        super(context, interfaceC0208a);
        this.bKm = null;
        this.bKn = false;
        this.bKq = false;
        this.bKx = 0L;
        this.bKy = false;
        this.bKz = false;
    }

    public void audioPlay(final String str) {
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                System.out.println("audioPlay");
                com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(b.this.mContext);
                PlayableModel playableModelAlh = aVarES.alh();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (playableModelAlh != null) {
                    if (str.equals(playableModelAlh.getDataId() + "")) {
                        aVarES.play();
                        return;
                    }
                }
                try {
                    long j = Long.parseLong(str);
                    Track track = new Track();
                    track.setDataId(j);
                    track.setPlaySource(19);
                    com.ximalaya.ting.android.host.util.c.d.a(track, b.this.mContext, false, (View) null);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void audioPause() {
        runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.2
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.opensdk.player.a.eS(b.this.mContext).pause();
            }
        });
    }

    private void OA() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStartRecord IN");
        MediaRecorder mediaRecorder = this.bKm;
        if (mediaRecorder == null) {
            this.bKm = new MediaRecorder();
        } else {
            mediaRecorder.reset();
        }
        this.bKm.setAudioSource(1);
        this.bKm.setOutputFormat(3);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        try {
            this.bKo = i.UM().UL().Um() + strValueOf + "." + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.bKo == null) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "当前录制文件 -" + strValueOf);
        this.bKm.setOutputFile(this.bKo);
        this.bKm.setAudioEncoder(1);
        try {
            this.bKm.prepare();
        } catch (IOException unused) {
            com.ximalaya.ting.android.xmutil.d.e(TAG, "prepare() failed");
        }
        this.bKm.start();
        OC();
        this.bKq = false;
        this.bKy = false;
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStartRecord OUT");
    }

    private void OB() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallRecordingListener IN");
        TimerTask timerTask = this.bKs;
        if (timerTask != null) {
            timerTask.cancel();
            this.bKs = null;
        }
        Timer timer = this.bKr;
        if (timer != null) {
            timer.cancel();
            this.bKr = null;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallRecordingListener OUT");
    }

    private void OC() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallRecordingListener IN");
        OB();
        this.bKv = System.currentTimeMillis();
        this.bKr = new Timer();
        this.bKs = new TimerTask() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.3
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    b.this.ac(URLEncoder.encode("" + b.this.OH(), "UTF-8"), "recorder.onRecording");
                    if (b.this.OH() > 3600000) {
                        b.this.stopRecord("");
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        };
        this.bKr.schedule(this.bKs, 1000L, 1000L);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallRecordingListener OUT");
    }

    private void OD() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener IN");
        TimerTask timerTask = this.bKu;
        if (timerTask != null) {
            timerTask.cancel();
            this.bKu = null;
        }
        Timer timer = this.bKt;
        if (timer != null) {
            timer.cancel();
            this.bKt = null;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener OUT");
    }

    private void OE() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener IN");
        OD();
        this.bKt = new Timer();
        this.bKu = new TimerTask() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    b.this.ac(URLEncoder.encode("" + b.this.OI(), "UTF-8"), "recorder.onPlaying");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        };
        this.bKt.schedule(this.bKu, 1000L, 1000L);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener OUT");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startRecord(String str) {
        boolean zA;
        Activity topActivity = MainApplication.getTopActivity();
        if (topActivity instanceof IMainFunctionAction.d) {
            try {
                zA = i.UU().UF().a(topActivity, (IMainFunctionAction.d) topActivity, new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.5
                    {
                        put("android.permission.RECORD_AUDIO", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_record));
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                zA = false;
            }
        } else {
            zA = false;
        }
        if (zA) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "startRecord IN");
            if (!k.KA()) {
                gy("SD卡不可用或不可写，请检查SD卡是否已准备好！");
                return;
            }
            try {
                if (!i.UM().UL().Un()) {
                    gy("创建缓存目录失败，请检查SD卡是否已准备好！");
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.bKp = String.valueOf(System.currentTimeMillis());
            this.bKp = com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu + this.bKp;
            com.ximalaya.ting.android.xmutil.d.d(TAG, "当前录音LocalId - " + this.bKp);
            this.bKx = 0L;
            OA();
            try {
                X(URLEncoder.encode("", "UTF-8"), str);
                ac(URLEncoder.encode(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "UTF-8"), "recorder.onRecordStart");
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startRecord OUT");
    }

    public void OF() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStopRecord IN");
        try {
            this.bKy = false;
            if (this.bKm != null) {
                this.bKm.setOnErrorListener(null);
                this.bKm.stop();
                this.bKm.reset();
            }
            this.bKo = null;
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "doStopRecord OUT");
    }

    public void stopRecord(String str) {
        String str2;
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord IN");
        this.bKy = false;
        OB();
        try {
            str2 = i.UM().UL().Um() + this.bKp + "." + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw;
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        if (this.bKn) {
            if (!this.bKq) {
                OG();
                OF();
                com.ximalaya.ting.android.xmutil.d.d(TAG, "is not in the Pause:" + this.list.size());
            }
            this.bKn = false;
            this.bKq = false;
        } else {
            OG();
            if (this.bKo != null) {
                OF();
            }
        }
        try {
            X(URLEncoder.encode(this.bKp, "UTF-8"), str);
            if (str2 == null) {
                return;
            }
            ac(h("localId", this.bKp, "milliseconds", "" + gw(str2)), "recorder.onRecordEnd");
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        Q(this.list);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopRecord OUT");
    }

    private void OG() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "addVoicePieceToList IN");
        if (this.list == null) {
            this.list = new ArrayList();
        }
        if (!TextUtils.isEmpty(this.bKo)) {
            this.list.add(this.bKo);
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "addVoicePieceToList OUT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long OH() {
        return (System.currentTimeMillis() - this.bKv) + this.bKx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long OI() {
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public void Q(List list) {
        File file;
        boolean z;
        com.ximalaya.ting.android.xmutil.d.d(TAG, "mergeAllFiles IN");
        FileOutputStream fileOutputStream = null;
        try {
            file = new File(i.UM().UL().Um() + this.bKp + "." + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw);
        } catch (Exception e) {
            e.printStackTrace();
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
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                z = false;
            } catch (IOException e3) {
                e3.printStackTrace();
                z = false;
            }
        } else {
            try {
                fileOutputStream = new FileOutputStream(file, true);
                z = true;
            } catch (IOException e4) {
                e4.printStackTrace();
                z = false;
            }
        }
        if (list == null || list.isEmpty()) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                } catch (IOException e5) {
                    e5.printStackTrace();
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
                            } catch (Exception e6) {
                                e = e6;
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
                } catch (Exception e7) {
                    e = e7;
                }
            }
        }
        try {
            fileOutputStream.close();
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        OJ();
        com.ximalaya.ting.android.xmutil.d.d(TAG, "mergeAllFiles OUT");
    }

    private void OJ() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "deleteListRecord IN");
        for (int i = 0; i < this.list.size(); i++) {
            File file = new File(this.list.get(i));
            if (file.exists()) {
                file.delete();
            }
        }
        this.list.clear();
        com.ximalaya.ting.android.xmutil.d.d(TAG, "deleteListRecord OUT");
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    protected void runOnUiThread(Runnable runnable) {
        super.runOnUiThread(runnable);
    }

    public void pauseRecord(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord IN");
        this.bKn = true;
        this.bKx += gw(this.bKo);
        OG();
        this.bKq = true;
        OF();
        OB();
        try {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord call callback:" + this.bKp);
            X(URLEncoder.encode(this.bKp, "UTF-8"), str);
            ac(URLEncoder.encode("" + this.bKx, "UTF-8"), "recorder.onRecordPause");
            Q(this.list);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseRecord OUT");
    }

    private long gw(String str) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "getVoiceDuration IN");
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            if (TextUtils.isEmpty(str)) {
                com.ximalaya.ting.android.xmutil.d.d(TAG, "path非法 - " + str);
                com.ximalaya.ting.android.xmutil.d.d(TAG, "getVoiceDuration OUT#2");
                return System.currentTimeMillis() - this.bKv;
            }
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepare();
            com.ximalaya.ting.android.xmutil.d.d(TAG, "getVoiceDuration OUT#1");
            return mediaPlayer.getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmutil.d.d(TAG, "path非法 - " + str);
        }
    }

    public void resumeRecord(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord IN");
        if ("undefined".equals(str)) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "localId is undefined");
            str = this.bKp;
        }
        this.bKq = false;
        OA();
        try {
            X(URLEncoder.encode(str + "", "UTF-8"), str2);
            ac(URLEncoder.encode("" + this.bKx, "UTF-8"), "recorder.onRecordResume");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeRecord OUT");
    }

    public void playVoice(final String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "playVoice IN");
        if ("undefined".equals(str)) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "localId is undefined");
            str = this.bKp;
        }
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer == null) {
            this.bKk = new MediaPlayer();
        } else {
            mediaPlayer.reset();
        }
        this.bKk.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer2) {
                b.this.gx(str);
            }
        });
        try {
            this.bKk.setDataSource(i.UM().UL().Um() + str + "." + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw);
            this.bKk.prepare();
            this.bKk.start();
        } catch (Exception unused) {
            com.ximalaya.ting.android.xmutil.d.e(TAG, "播放失败");
        }
        try {
            X(URLEncoder.encode("" + str, "UTF-8"), str2);
            ac(h("localId", str, "milliseconds", this.bKk.getDuration() + ""), "recorder.onPlayStart");
            OE();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "playVoice OUT");
    }

    public void pauseVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice IN");
        this.bKk.pause();
        this.bKy = true;
        try {
            X(URLEncoder.encode("" + str, "UTF-8"), str2);
            ac(h("localId", str, "milliseconds", "" + OI()), "recorder.onPlayPause");
            OD();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseVoice OUT");
    }

    public void resumeVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeVoice IN");
        if (this.bKy) {
            this.bKk.start();
            try {
                X(URLEncoder.encode("" + str, "UTF-8"), str2);
                ac(h("localId", str, "milliseconds", "" + OI()), "recorder.onPlayResume");
                OE();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        } else {
            playVoice(str, str2);
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "resumeVoice OUT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gx(String str) {
        OD();
        try {
            String str2 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            if (this.bKk != null) {
                str2 = "" + this.bKk.getDuration();
            }
            ac(h("localId", str, "milliseconds", str2), "recorder.onPlayEnd");
        } catch (Exception e) {
            e.printStackTrace();
        }
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.bKk.reset();
        }
    }

    public void stopVoice(String str, String str2) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopVoice IN - " + str);
        gx(str);
        try {
            X(URLEncoder.encode(str, "UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.bKk.reset();
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopVoice OUT");
    }

    public void uploadVoice(String str, String str2, String str3, final String str4) {
        com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice IN - " + str);
        this.bKA = null;
        if ("undefined".equals(str)) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "localId is undefined");
            com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice OUT#1");
            return;
        }
        if (TextUtils.isEmpty(str2) || "undefined".equals(str2)) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "uploadUrl is null");
            com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice OUT#2");
            str2 = com.ximalaya.ting.android.host.util.b.e.aad().aao() + "dtres/audio/upload";
        }
        if (!com.ximalaya.ting.android.xmutil.f.fN(MainApplication.getMyApplicationContext())) {
            aa(str4, "网络连接异常");
            com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice OUT#3");
            return;
        }
        try {
            com.ximalaya.ting.android.xmutil.d.d("upload", "showProgress:" + str3);
            if ("1".equals(str3)) {
                runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.7
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                    static {
                        ajc$preClinit();
                    }

                    private static void ajc$preClinit() {
                        org.a.b.b.b bVar = new org.a.b.b.b("JSAudioModule.java", AnonymousClass7.class);
                        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.HorizontalProgressDialog", "", "", "", "void"), 678);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        bVar.bKl = new g(bVar.bIS.getActivity());
                        b.this.bKl.setIndeterminate(true);
                        b.this.bKl.setCancelable(false);
                        b.this.bKl.setTitle("声音上传中...");
                        g gVar = b.this.bKl;
                        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, gVar);
                        try {
                            gVar.show();
                            PluginAgent.aspectOf().afterDialogShow(aVarA);
                            b.this.bKz = false;
                            new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.7.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Thread.sleep(1000L);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                    if (!b.this.bKz) {
                                        b.this.bKz = true;
                                        return;
                                    }
                                    if (b.this.bKl != null) {
                                        b.this.bKl.cancel();
                                        b.this.bKl = null;
                                    }
                                    if (b.this.bKA != null) {
                                        b.this.j(str4, b.this.bKA);
                                    }
                                }
                            }, "uploadVoice").start();
                        } catch (Throwable th) {
                            PluginAgent.aspectOf().afterDialogShow(aVarA);
                            throw th;
                        }
                    }
                });
            }
            this.bKB = str;
            this.bKC = str2;
            j(str, str4, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice OUT");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.web.a.b$8, reason: invalid class name */
    class AnonymousClass8 implements Runnable {
        final /* synthetic */ String bIZ;
        final /* synthetic */ String bKH;
        final /* synthetic */ String bKI;

        AnonymousClass8(String str, String str2, String str3) {
            this.bKH = str;
            this.bIZ = str2;
            this.bKI = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String strA;
            try {
                str = i.UM().UL().Um() + this.bKH + "." + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw;
            } catch (Exception e) {
                e.printStackTrace();
                str = null;
            }
            if (str == null) {
                return;
            }
            File file = new File(str);
            if (!file.exists() || file.length() == 0) {
                b.this.k("5", this.bIZ, "文件异常");
            }
            try {
                String strM = u.m(this.bKI, "callerSource", "hotline");
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    strM = u.m(strM, "token", com.ximalaya.ting.android.host.manager.a.c.SH().SL().getUid() + "&" + com.ximalaya.ting.android.host.manager.a.c.SH().SL().getToken());
                }
                com.ximalaya.ting.android.xmutil.d.d("upload", "finalUrl:" + strM);
                strA = com.ximalaya.ting.android.host.manager.ab.a.a(strM, com.ximalaya.ting.android.host.model.u.c.TYPE_ADUIO, new com.ximalaya.ting.android.opensdk.b.d() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.8.1
                    @Override // com.ximalaya.ting.android.opensdk.b.d
                    public void onSuccess() {
                        com.ximalaya.ting.android.xmutil.d.d("upload", "onSuccess");
                        b.this.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.8.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (b.this.bKl != null) {
                                    if (!b.this.bKz) {
                                        b.this.bKz = true;
                                        return;
                                    }
                                    b.this.bKl.cancel();
                                    b.this.bKl = null;
                                    if (b.this.bKA != null) {
                                        b.this.j(AnonymousClass8.this.bIZ, b.this.bKA);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.d
                    public void f(long j, long j2) {
                        com.ximalaya.ting.android.xmutil.d.d("upload", "onProgress:" + j + "/" + j2);
                        b bVar = b.this;
                        double d = (double) j;
                        double d2 = (double) j2;
                        Double.isNaN(d);
                        Double.isNaN(d2);
                        bVar.bKw = (int) ((d / d2) * 100.0d);
                        com.ximalaya.ting.android.xmutil.d.d("upload", "mUploadPercent:" + b.this.bKw);
                        b.this.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.8.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (b.this.bKl != null) {
                                    b.this.bKl.setProgress(b.this.bKw);
                                }
                            }
                        });
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.d
                    public void onError(int i, String str2) {
                        com.ximalaya.ting.android.xmutil.d.d("upload", "onError:" + i + Constants.COLON_SEPARATOR + str2);
                        b.this.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.8.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                if (b.this.bKl != null) {
                                    if (!b.this.bKz) {
                                        b.this.bKz = true;
                                    } else {
                                        b.this.bKl.cancel();
                                        b.this.bKl = null;
                                    }
                                }
                            }
                        });
                    }
                }, str);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
                strA = null;
            }
            if (TextUtils.isEmpty(strA)) {
                b.this.aa(this.bIZ, "服务器返回异常");
                com.ximalaya.ting.android.xmutil.d.d("upload", "uploadVoice OUT#4");
                return;
            }
            com.ximalaya.ting.android.xmutil.d.d(b.TAG, "上传返回结果 - " + strA);
            JSONObject jSONObjectAb = b.this.ab(this.bIZ, strA);
            if (jSONObjectAb != null) {
                if (b.this.bKl != null && b.this.bKl.isShowing()) {
                    b.this.bKA = jSONObjectAb;
                } else {
                    b.this.j(this.bIZ, jSONObjectAb);
                    b.this.bKA = null;
                }
            }
        }
    }

    public void j(String str, String str2, String str3) {
        new Thread(new AnonymousClass8(str, str2, str3), "uploadVoice").start();
    }

    public void j(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ret", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            jSONObject2.put("msg", "上传成功");
            jSONObject2.put("data", jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d("upload", "ret:" + jSONObject2);
        try {
            X(URLEncoder.encode(jSONObject2.toString(), "UTF-8"), str);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    public void k(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ret", str);
            jSONObject.put("msg", str3);
            jSONObject.put("data", "");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        com.ximalaya.ting.android.xmutil.d.d("upload", "ret:" + jSONObject);
        try {
            X(URLEncoder.encode(jSONObject.toString(), "UTF-8"), str2);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    public void aa(String str, String str2) {
        k("4", str, str2);
    }

    public JSONObject ab(final String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int i = jSONObject.getInt("ret");
            String strOptString = jSONObject.optString("msg");
            if (i == 0) {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                if (jSONArray.length() > 0) {
                    return jSONArray.getJSONObject(0);
                }
            } else if (i == 50001) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("data"));
                HashMap map = new HashMap();
                map.put("captchaId", jSONObject2.optString("captchaId"));
                map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, jSONObject2.optString(com.ximalaya.ting.android.hybridview.e.a.cHK));
                map.put("captchaInfo", jSONObject2.optString("captchaInfo"));
                new o(new o.a() { // from class: com.ximalaya.ting.android.host.fragment.web.a.b.9
                    @Override // com.ximalaya.ting.android.host.util.o.a
                    public void p(int i2, String str3) {
                    }

                    @Override // com.ximalaya.ting.android.host.util.o.a
                    public void OK() {
                        b bVar = b.this;
                        bVar.j(bVar.bKB, str, b.this.bKC);
                    }

                    @Override // com.ximalaya.ting.android.host.util.o.a
                    public void o(int i2, String str3) {
                        b.this.aa(str, str3);
                    }
                }).I(map);
            } else {
                com.ximalaya.ting.android.framework.g.g.fz(strOptString);
                aa(str, strOptString);
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void getUploadProgress(String str, String str2) {
        try {
            X(h("localId", str, "progress", this.bKw + ""), str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.c
    public void destroy() {
        OF();
        MediaPlayer mediaPlayer = this.bKk;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.bKk.reset();
        }
        Timer timer = this.bKr;
        if (timer != null) {
            timer.cancel();
            this.bKr = null;
        }
        Timer timer2 = this.bKt;
        if (timer2 != null) {
            timer2.cancel();
            this.bKt = null;
        }
    }
}
