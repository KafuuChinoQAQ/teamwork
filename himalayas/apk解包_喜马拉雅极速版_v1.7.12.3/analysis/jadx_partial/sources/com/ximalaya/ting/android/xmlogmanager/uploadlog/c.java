package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.configurecenter.base.IVFetch;
import com.ximalaya.ting.android.firework.model.FireworkData;
import com.ximalaya.ting.android.xmlog.XmLogger;
import com.ximalaya.ting.android.xmlog.action.IUploadHandler;
import com.ximalaya.ting.android.xmlog.manager.FileUtil;
import com.ximalaya.ting.android.xmlog.manager.Util;
import com.ximalaya.ting.android.xmlog.manager.Xlog;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.ac;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends e implements IUploadHandler {
    private static String TAG = "LogUploadHandler";
    private static int cYT = 10;
    private static int cYW = 56320;
    private String cYP;
    private String cYQ;
    private String cYR;
    private a cYS;
    private b cYU;
    private int cYV = 0;
    private ComponentName cYX;
    private Context context;
    private String processName;
    private String url;

    public c(Context context, String str, b bVar, boolean z) throws Throwable {
        this.cYU = bVar;
        this.context = context;
        this.processName = Util.getProcessName(context);
        this.url = str;
        String strFA = fA(context);
        this.cYP = strFA + "/xlog_" + this.processName;
        this.cYQ = strFA + "/xloggo/xlog_" + this.processName;
        this.cYR = strFA + "/xloggo/tmp_xlog_" + this.processName;
        if (!z || Build.VERSION.SDK_INT < 21) {
            return;
        }
        this.cYX = new ComponentName(context, (Class<?>) UploadService.class);
        arV();
    }

    @Override // com.ximalaya.ting.android.xmlog.action.IUploadHandler
    public String getCacheDir() {
        return this.cYP;
    }

    @Override // com.ximalaya.ting.android.xmlog.action.IUploadHandler
    public String getFileDir() {
        return this.cYQ;
    }

    @Override // com.ximalaya.ting.android.xmlog.action.IUploadHandler
    public boolean canUpdate() {
        return arY();
    }

    @TargetApi(21)
    private void arV() throws Throwable {
        JobInfo.Builder builder = new JobInfo.Builder(IVFetch.TYPE_ITEM, this.cYX);
        builder.setMinimumLatency(900000L);
        builder.setOverrideDeadline(FireworkData.GLOBAL_INTERVAL);
        builder.setRequiredNetworkType(1);
        JobScheduler jobScheduler = (JobScheduler) this.context.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            return;
        }
        jobScheduler.schedule(builder.build());
    }

    private static String fA(Context context) {
        return context.getFilesDir().getPath();
    }

    @Override // com.ximalaya.ting.android.xmlog.action.IUploadHandler
    public synchronized void uploadFileList(List<File> list) {
        if (list != null) {
            if (list.size() > 0) {
                if (this.cYU == null) {
                    return;
                }
                if (this.cYS == null) {
                    synchronized (c.class) {
                        if (this.cYS == null) {
                            arW();
                        }
                    }
                }
                this.cYS.sendMessage(this.cYS.obtainMessage(8, list));
            }
        }
    }

    private void arW() {
        HandlerThread handlerThread = new HandlerThread("XmLog日志上传线程");
        handlerThread.setPriority(10);
        handlerThread.start();
        this.cYS = new a(handlerThread.getLooper());
    }

    private x arX() {
        b bVar = this.cYU;
        x xVarLF = bVar != null ? bVar.LF() : null;
        if (xVarLF != null) {
            return xVarLF.aDk().b(30L, TimeUnit.SECONDS).d(60L, TimeUnit.SECONDS).c(20L, TimeUnit.SECONDS).aDl();
        }
        return new x.a().b(30L, TimeUnit.SECONDS).d(60L, TimeUnit.SECONDS).c(20L, TimeUnit.SECONDS).aDl();
    }

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 8) {
                if (message.obj != null) {
                    try {
                        c.this.j((List) message.obj, 0);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (message.what == 9) {
                try {
                    ArrayList<File> canUploadFiles = FileUtil.getCanUploadFiles(c.this.cYQ);
                    if (canUploadFiles == null || canUploadFiles.size() <= 0) {
                        ArrayList<File> allFile = FileUtil.getAllFile(c.this.cYR);
                        if (allFile != null && allFile.size() > 0) {
                            c.this.j(allFile, 0);
                        }
                    } else {
                        c.this.j(canUploadFiles, 0);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private boolean arY() {
        if (this.cYV <= 0 || this.cZe <= 0) {
            return canUpload();
        }
        return this.cZe + ((long) (this.cYV * 1000)) <= System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void j(List<File> list, int i) throws Exception {
        boolean z;
        Global globalYI;
        boolean z2;
        if (XmLogger.isNotSend()) {
            return;
        }
        v vVarOt = v.ot("application/octet-stream");
        w.a aVar = new w.a();
        aVar.a(w.dLp);
        int i2 = i;
        int i3 = i2;
        int i4 = 0;
        long length = 0;
        long length2 = 0;
        while (true) {
            z = true;
            if (i2 >= list.size()) {
                break;
            }
            File file = list.get(i2);
            if (file.exists() && file.isFile()) {
                length += file.length();
                int i5 = cYT;
                if (i2 == i5) {
                    i3 = i5;
                } else if (file.length() > 163840) {
                    file.delete();
                } else if (length2 + file.length() < cYW || i4 < 1) {
                    aVar.a("file", file.getName(), ab.a(vVarOt, file));
                    length2 += file.length();
                    i4++;
                }
            }
            i2++;
        }
        if (i4 == 0 || (globalYI = this.cYU.YI()) == null) {
            return;
        }
        String strCreateJsonStr = globalYI.createJsonStr();
        if (!TextUtils.isEmpty(strCreateJsonStr)) {
            aVar.bx("g", com.ximalaya.ting.android.xmlogmanager.uploadlog.a.bg(strCreateJsonStr, "shfkdlkjf&sdf#13"));
        }
        long j = length - length2;
        StringBuilder sb = new StringBuilder();
        if (j <= 0) {
            j = 0;
        }
        sb.append(j);
        sb.append("");
        aVar.bx("pending", sb.toString());
        aa aaVarADB = new aa.a().ox(this.url).bz("Content-Type", "text/html; charset=utf-8;").b(aVar.aCV()).aDB();
        try {
            try {
                try {
                    try {
                        ase();
                        x xVarArX = arX();
                        this.cZe = System.currentTimeMillis();
                        ac acVarACb = xVarArX.g(aaVarADB).aCb();
                        if ("true".equals(acVarACb.bB("xlog.send", null))) {
                            XmLogger.setNotSend(true);
                        } else {
                            XmLogger.setNotSend(false);
                        }
                        String strBB = acVarACb.bB("xlog.write", null);
                        if (strBB != null && !"__null__".equals(strBB)) {
                            XmLogger.setCloseTypes(Arrays.asList(strBB.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                        }
                        String strBB2 = acVarACb.bB("xlog.nextDelay", null);
                        if (strBB2 != null) {
                            try {
                                this.cYV = Integer.valueOf(strBB2).intValue();
                            } catch (Exception unused) {
                            }
                        }
                        if (acVarACb.isSuccessful()) {
                            this.cZf = 0;
                            JSONObject jSONObject = new JSONObject(acVarACb.aDE().string());
                            String string = jSONObject.getString("msg");
                            if (this.cYV <= 0) {
                                this.cYV = jSONObject.optInt("nextDelay", 0);
                            }
                            for (String str : string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                for (File file2 : list) {
                                    if (str.equals(file2.getName()) && file2.exists()) {
                                        file2.delete();
                                    }
                                }
                            }
                            if (i3 < list.size() && i3 > 0 && this.cYV <= 0) {
                                j(list, i3);
                            }
                            if (this.cYV > 0 && this.cYV < 10) {
                                this.cYV += this.cYV + 10;
                            }
                            z = false;
                        } else {
                            this.cYV = 0;
                            this.cZf++;
                            b(i4, acVarACb.aDE() == null ? acVarACb.message() : acVarACb.aDE().toString(), globalYI.getNetworkMode(), "fail-1");
                        }
                        if (!z) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        if (z2) {
                            Xlog.checkLogDir();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    this.cYV = 0;
                    this.cZf++;
                    b(i4, e.getMessage(), globalYI.getNetworkMode(), "fail-3");
                }
            } catch (IOException e2) {
                this.cYV = 0;
                this.cZf++;
                b(i4, e2.getMessage(), globalYI.getNetworkMode(), "fail-2");
            }
            Xlog.checkLogDir();
        } catch (Throwable th2) {
            th = th2;
            z2 = true;
        }
    }

    private void b(int i, String str, String str2, String str3) {
        XmLogger.syncLog(XmLogger.Builder.buildLog("xmlog", "uploadFile").put("log", "日志上传失败，本次日志个数：" + i).put("tag", "n").put("msg", f.mG(str)).put("type", str3).put("net", str2).put("speed", arZ()));
    }

    private String arZ() {
        int linkSpeed;
        try {
            WifiInfo connectionInfo = ((WifiManager) this.context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
            int iCalculateSignalLevel = 0;
            if (connectionInfo.getBSSID() != null) {
                iCalculateSignalLevel = WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 5);
                linkSpeed = connectionInfo.getLinkSpeed();
            } else {
                linkSpeed = 0;
            }
            return iCalculateSignalLevel + Constants.COLON_SEPARATOR + linkSpeed;
        } catch (Exception unused) {
            return null;
        }
    }
}
