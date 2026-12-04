package com.ss.android.downloadlib.a.d;

import android.os.AsyncTask;
import android.os.Environment;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.j.d;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends AsyncTask<c, Void, String> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(c... cVarArr) throws Throwable {
        if (cVarArr == null || cVarArr.length < 1) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        c cVar = cVarArr[0];
        a();
        b();
        long jB = 0;
        try {
            jB = d.b(externalStorageDirectory.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jB > cVar.ED()) {
            f.bq(k.a()).e(cVar.g());
        }
        return null;
    }

    private void a() throws Throwable {
        List<c> listA = com.ss.android.socialbase.appdownloader.c.Da().a(k.a());
        if (listA == null || listA.size() <= 0) {
            return;
        }
        for (int i = 0; i < listA.size(); i++) {
            c cVar = listA.get(i);
            File file = new File(cVar.l(), cVar.m());
            long jLastModified = file.lastModified();
            if (file.isFile() && file.exists() && System.currentTimeMillis() - jLastModified >= 604800000) {
                a(file);
                f.bq(k.a()).b(cVar.g());
                f.bq(k.a()).i(cVar.g());
            }
        }
    }

    private void b() throws Throwable {
        List<c> listA = f.bq(k.a()).a("application/vnd.android.package-archive");
        if (listA == null || listA.isEmpty()) {
            return;
        }
        for (int i = 0; i < listA.size(); i++) {
            c cVar = listA.get(i);
            if (cVar != null) {
                String str = cVar.k() + File.separator + cVar.h();
                File file = new File(str);
                if (file.exists()) {
                    boolean z = true;
                    if (System.currentTimeMillis() - file.lastModified() < 604800000 && !h.c(k.a(), str)) {
                        z = false;
                    }
                    if (z) {
                        a(file);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void a(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write("1".getBytes());
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            fileOutputStream = null;
            e = e5;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
        file.delete();
    }
}
