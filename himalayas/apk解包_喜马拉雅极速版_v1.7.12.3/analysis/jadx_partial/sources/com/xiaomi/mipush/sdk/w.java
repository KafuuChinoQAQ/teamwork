package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dh;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4467a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f99a;

    w(Context context, boolean z) {
        this.f4467a = context;
        this.f99a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file;
        String absolutePath;
        try {
            HashMap<String, String> mapA = ak.a(this.f4467a, "");
            if (this.f99a) {
                absolutePath = this.f4467a.getFilesDir().getAbsolutePath();
            } else {
                absolutePath = this.f4467a.getExternalFilesDir(null).getAbsolutePath() + dh.f257a;
            }
            File logFile = Logger.getLogFile(absolutePath);
            if (logFile == null) {
                com.xiaomi.channel.commonutils.logger.b.m17a("log file null");
                return;
            }
            file = new File(absolutePath, this.f4467a.getPackageName() + ".zip");
            try {
                com.xiaomi.push.y.a(file, logFile);
                if (file.exists()) {
                    com.xiaomi.push.as.a((this.f99a ? "https://api.xmpush.xiaomi.com/upload/xmsf_log?file=" : "https://api.xmpush.xiaomi.com/upload/app_log?file=") + file.getName(), mapA, file, "file");
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m17a("zip log file failed");
                }
            } catch (Throwable th) {
                th = th;
                com.xiaomi.channel.commonutils.logger.b.a(th);
            }
            if (file == null || !file.exists()) {
                return;
            }
            file.delete();
        } catch (Throwable th2) {
            th = th2;
            file = null;
        }
    }
}
