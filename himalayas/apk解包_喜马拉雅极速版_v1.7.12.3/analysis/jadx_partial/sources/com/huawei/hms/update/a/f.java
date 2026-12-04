package com.huawei.hms.update.a;

import android.content.Context;
import android.os.Environment;
import com.huawei.hms.update.provider.UpdateProvider;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.huawei.hms.update.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2899a;
    private com.huawei.hms.update.a.a.b c;
    private File d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.huawei.hms.update.b.d f2900b = new com.huawei.hms.update.b.b();
    private final c e = new c();

    public f(Context context) {
        this.f2899a = context.getApplicationContext();
    }

    private synchronized void b(com.huawei.hms.update.a.a.b bVar) {
        this.c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(int i, int i2, int i3) {
        if (this.c != null) {
            this.c.a(i, i2, i3, this.d);
        }
    }

    @Override // com.huawei.hms.update.a.a.a
    public Context a() {
        return this.f2899a;
    }

    @Override // com.huawei.hms.update.a.a.a
    public void b() {
        com.huawei.hms.support.log.a.b("OtaUpdateDownload", "Enter cancel.");
        b(null);
        this.f2900b.b();
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar) {
        throw new IllegalStateException("Not supported.");
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar, com.huawei.hms.update.a.a.c cVar) {
        com.huawei.hms.c.a.a(bVar, "callback must not be null.");
        com.huawei.hms.support.log.a.b("OtaUpdateDownload", "Enter downloadPackage.");
        b(bVar);
        if (cVar == null || !cVar.a()) {
            com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In downloadPackage, Invalid update info.");
            a(2201, 0, 0);
            return;
        }
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In downloadPackage, Invalid external storage for downloading file.");
            a(2204, 0, 0);
            return;
        }
        this.d = UpdateProvider.getLocalFile(this.f2899a, "hms/HwMobileService.apk");
        File file = this.d;
        if (file == null) {
            com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In downloadPackage, Failed to get local file for downloading.");
            a(2204, 0, 0);
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || !(parentFile.mkdirs() || parentFile.isDirectory())) {
            com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In downloadPackage, Failed to create directory for downloading file.");
            a(2201, 0, 0);
        } else if (parentFile.getUsableSpace() < cVar.c * 3) {
            com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In downloadPackage, No space for downloading file.");
            a(2203, 0, 0);
        } else {
            try {
                a(cVar);
            } catch (com.huawei.hms.update.b.a unused) {
                com.huawei.hms.support.log.a.c("OtaUpdateDownload", "In downloadPackage, Canceled to download the update file.");
                a(2101, 0, 0);
            }
        }
    }

    private static boolean a(String str, File file) throws Throwable {
        byte[] bArrA = com.huawei.hms.c.f.a(file);
        if (bArrA != null) {
            return com.huawei.hms.c.b.b(bArrA, true).equalsIgnoreCase(str);
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void a(com.huawei.hms.update.a.a.c cVar) throws com.huawei.hms.update.b.a {
        com.huawei.hms.support.log.a.b("OtaUpdateDownload", "Enter downloadPackage.");
        h hVarA = null;
        try {
            try {
                this.e.a(a());
                if (this.e.b(cVar.f2890b, cVar.c, cVar.d)) {
                    if (this.e.b() == this.e.a()) {
                        if (a(cVar.d, this.d)) {
                            a(2000, 0, 0);
                        } else {
                            this.e.a(cVar.f2890b, cVar.c, cVar.d);
                            hVarA = a(this.d, cVar.c);
                        }
                    }
                    hVarA = a(this.d, cVar.c);
                    hVarA.a(this.e.b());
                } else {
                    this.e.a(cVar.f2890b, cVar.c, cVar.d);
                    hVarA = a(this.d, cVar.c);
                }
                int iA = this.f2900b.a(cVar.f2890b, hVarA, this.e.b(), this.e.a());
                if (iA != 200 && iA != 206) {
                    com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In DownloadHelper.downloadPackage, Download the package, HTTP code: " + iA);
                    a(2201, 0, 0);
                } else if (!a(cVar.d, this.d)) {
                    a(2202, 0, 0);
                } else {
                    a(2000, 0, 0);
                }
            } catch (IOException e) {
                com.huawei.hms.support.log.a.d("OtaUpdateDownload", "In DownloadHelper.downloadPackage, Failed to download." + e.getMessage());
                a(2201, 0, 0);
            }
        } finally {
            this.f2900b.a();
            com.huawei.hms.c.c.a((OutputStream) null);
        }
    }

    private h a(File file, int i) throws IOException {
        return new g(this, file, i, i);
    }
}
