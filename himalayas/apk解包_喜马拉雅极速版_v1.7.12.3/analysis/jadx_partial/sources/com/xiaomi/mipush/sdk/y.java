package com.xiaomi.mipush.sdk;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f4469a;

    y(x xVar) {
        this.f4469a = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() {
        File file;
        IOException e;
        File file2 = null;
        try {
            ArrayList<File> arrayListA = u.a(this.f4469a.f101a).a();
            if (arrayListA != null && arrayListA.size() >= 1) {
                HashMap<String, String> mapA = ak.a(this.f4469a.f101a, "C100000");
                int i = 0;
                while (i < arrayListA.size()) {
                    File file3 = arrayListA.get(i);
                    String strA = u.a(this.f4469a.f101a).a(file3);
                    file = new File(this.f4469a.f101a.getFilesDir() + "/crash/" + file3.getName() + ".zip");
                    try {
                        com.xiaomi.push.y.a(file, file3);
                        if (file.exists()) {
                            com.xiaomi.push.as.a("https://api.xmpush.xiaomi.com/upload/crash_log?file=" + file.getName(), mapA, file, "file");
                            file3.renameTo(new File(this.f4469a.f101a.getFilesDir() + "/crash", strA + Constants.COLON_SEPARATOR + com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT));
                            this.f4469a.b();
                        } else {
                            com.xiaomi.channel.commonutils.logger.b.m17a("zip crash file failed");
                        }
                        i++;
                        file2 = file;
                    } catch (IOException e2) {
                        e = e2;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        file2 = file;
                        if (file2 != null) {
                            com.xiaomi.channel.commonutils.logger.b.m17a("delete zip crash file failed");
                        }
                        synchronized (x.f4468a) {
                            x.f4468a.notifyAll();
                            return;
                        }
                    } catch (Throwable unused) {
                        file2 = file;
                        if (file2 != null) {
                            com.xiaomi.channel.commonutils.logger.b.m17a("delete zip crash file failed");
                        }
                        synchronized (x.f4468a) {
                            x.f4468a.notifyAll();
                            return;
                        }
                    }
                }
                if (file2 != null && file2.exists() && !file2.delete()) {
                    com.xiaomi.channel.commonutils.logger.b.m17a("delete zip crash file failed");
                }
                synchronized (x.f4468a) {
                    x.f4468a.notifyAll();
                }
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("no crash file to upload");
        } catch (IOException e3) {
            file = null;
            e = e3;
        } catch (Throwable unused2) {
        }
    }
}
