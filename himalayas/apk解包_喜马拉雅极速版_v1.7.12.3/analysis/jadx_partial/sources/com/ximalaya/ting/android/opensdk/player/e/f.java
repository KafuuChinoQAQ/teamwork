package com.ximalaya.ting.android.opensdk.player.e;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements Handler.Callback, b, c {
    private static f cRh;
    private WeakReference<Context> arR;
    private Handler mHandler;
    private List<d> cRg = new ArrayList();
    private volatile boolean cRi = false;
    private volatile boolean cRj = false;
    private List<b> cRk = new ArrayList();
    private HandlerThread bPL = new HandlerThread("PlayStatisticsUploaderManager", 10);

    private f() {
        this.bPL.start();
        this.mHandler = new Handler(this.bPL.getLooper(), this);
    }

    public static f apk() {
        if (cRh == null) {
            synchronized (f.class) {
                if (cRh == null) {
                    cRh = new f();
                }
            }
        }
        return cRh;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.b
    public d g(final int i, Object obj) {
        com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", "newUploader invoked, uploaderType: " + i);
        Iterator<b> it = this.cRk.iterator();
        while (it.hasNext()) {
            final d dVarG = it.next().g(i, obj);
            if (dVarG != null) {
                com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", "uploader is not null");
                this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.e.f.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", "run in newUploader invoked, uploaderType: " + i);
                        dVarG.mF(i);
                        f.this.cRg.add(dVarG);
                        f.this.apo();
                    }
                });
                dVarG.a(this);
                return dVarG;
            }
            com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", "uploader is null");
        }
        return null;
    }

    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.a(this.bPL);
        this.cRk.add(bVar);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.b
    public void a(HandlerThread handlerThread) {
        Iterator<b> it = this.cRk.iterator();
        while (it.hasNext()) {
            it.next().a(handlerThread);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.c
    public void a(d dVar) {
        com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", "onUploadInvoke invoked");
        b(dVar);
    }

    public void b(final d dVar) {
        this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.e.f.2
            @Override // java.lang.Runnable
            public void run() {
                f.this.cRg.remove(dVar);
                f.this.apo();
            }
        });
    }

    public void init(Context context) {
        this.arR = new WeakReference<>(context);
        apl();
    }

    private void apl() {
        if (this.cRg.size() > 0) {
            if (this.cRi || this.cRj) {
                this.mHandler.removeMessages(1);
                this.mHandler.sendEmptyMessageDelayed(1, 5000L);
            }
        }
    }

    public void apm() {
        this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.e.f.3
            @Override // java.lang.Runnable
            public void run() {
                f.this.apn();
            }
        });
    }

    private String fg(Context context) {
        return "uploaders_" + getProcessName(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void apn() {
        Context context;
        WeakReference<Context> weakReference = this.arR;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(fg(context), 0);
        String string = sharedPreferences.getString("uploaders", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int i2 = jSONObject.getInt("uploaderType");
                if (i2 != 7) {
                    com.ximalaya.ting.android.opensdk.model.history.a aVar = (com.ximalaya.ting.android.opensdk.model.history.a) new Gson().fromJson(jSONObject.getString("xmPlayRecord"), com.ximalaya.ting.android.opensdk.model.history.a.class);
                    d dVarG = null;
                    Iterator<b> it = this.cRk.iterator();
                    while (it.hasNext() && (dVarG = it.next().g(i2, aVar)) == null) {
                    }
                    if (dVarG != null) {
                        dVarG.apg();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sharedPreferences.edit().putString("uploaders", "").apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void apo() {
        Context context;
        WeakReference<Context> weakReference = this.arR;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(fg(context), 0);
            String json = null;
            try {
                json = new Gson().toJson(this.cRg);
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.ximalaya.ting.android.xmutil.d.i("PlayStatisticsUploaderManager", json);
            if (json == null) {
                return;
            }
            sharedPreferences.edit().putString("uploaders", json).apply();
            apl();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        apo();
        return true;
    }

    public void fy(boolean z) {
        this.cRj = z;
        apl();
    }

    private static String getProcessName(Context context) {
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = null;
        try {
            runningAppProcesses = activityManager.getRunningAppProcesses();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (runningAppProcesses == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }
}
