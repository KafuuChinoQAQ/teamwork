package com.huawei.hms.update.a;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.huawei.hms.update.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.huawei.hms.update.b.d f2898b = new com.huawei.hms.update.b.b();
    private com.huawei.hms.update.a.a.b c;
    private String d;
    private com.huawei.hms.update.a.a.c e;

    public e(Context context) {
        this.f2897a = context.getApplicationContext();
    }

    private synchronized void b(com.huawei.hms.update.a.a.b bVar) {
        this.c = bVar;
    }

    private synchronized void a(int i) {
        if (this.c != null) {
            this.c.a(i, this.e);
        }
    }

    @Override // com.huawei.hms.update.a.a.a
    public Context a() {
        return this.f2897a;
    }

    @Override // com.huawei.hms.update.a.a.a
    public void b() {
        com.huawei.hms.support.log.a.b("OtaUpdateCheck", "Enter cancel.");
        b(null);
        this.f2898b.b();
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar) throws Throwable {
        com.huawei.hms.c.a.a(bVar, "callback must not be null.");
        com.huawei.hms.support.log.a.b("OtaUpdateCheck", "Enter checkUpdate.");
        b(bVar);
        this.e = new com.huawei.hms.update.a.a.c();
        this.e.a(this.f2897a);
        if (this.e.a() && this.e.f2889a >= 20502300) {
            a(1000);
            return;
        }
        try {
            c();
        } catch (com.huawei.hms.update.b.a unused) {
            com.huawei.hms.support.log.a.c("OtaUpdateCheck", "In checkUpdate, Canceled to download the update file.");
            a(1101);
        }
    }

    @Override // com.huawei.hms.update.a.a.a
    public void a(com.huawei.hms.update.a.a.b bVar, com.huawei.hms.update.a.a.c cVar) {
        throw new IllegalStateException("Not supported.");
    }

    private void c() throws Throwable {
        com.huawei.hms.support.log.a.b("OtaUpdateCheck", "Enter checkUpdate.");
        try {
            int iD = d();
            if (iD != 200) {
                com.huawei.hms.support.log.a.d("OtaUpdateCheck", "In CheckUpdateHelper.checkUpdate, Check whether has a new version, HTTP code: " + iD);
                a(1201);
                return;
            }
            if (this.d == null) {
                a(1202);
                return;
            }
            int iE = e();
            if (iE != 200) {
                com.huawei.hms.support.log.a.d("OtaUpdateCheck", "In CheckUpdateHelper.checkUpdate, Request the update-info of the new version, HTTP code: " + iE);
                a(1201);
                return;
            }
            if (this.e != null && this.e.f2889a >= 20502300) {
                this.e.b(this.f2897a);
                a(1000);
                return;
            }
            a(1203);
        } catch (IOException e) {
            com.huawei.hms.support.log.a.d("OtaUpdateCheck", "In CheckUpdateHelper.checkUpdate, Failed to check update." + e.getMessage());
            a(1201);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private int d() throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        a aVar = new a(this.f2897a);
        if (com.huawei.hms.support.log.a.a()) {
            com.huawei.hms.support.log.a.a("OtaUpdateCheck", "In doCheckUpdate, Check update params: " + aVar.toString());
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(aVar.a().toString().getBytes(Charset.defaultCharset()));
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    int iA = this.f2898b.a("https://query.hicloud.com/hwid/v2/CheckEx.action", byteArrayInputStream, byteArrayOutputStream);
                    if (iA == 200) {
                        String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                        if (com.huawei.hms.support.log.a.a()) {
                            com.huawei.hms.support.log.a.a("OtaUpdateCheck", "In CheckUpdateHelper.doCheckUpdate, Check update response: " + str);
                        }
                        this.d = b.a(str).a();
                    }
                    com.huawei.hms.c.c.a((OutputStream) byteArrayOutputStream);
                    com.huawei.hms.c.c.a((InputStream) byteArrayInputStream);
                    this.f2898b.a();
                    return iA;
                } catch (Throwable th2) {
                    th = th2;
                    com.huawei.hms.c.c.a((OutputStream) byteArrayOutputStream);
                    com.huawei.hms.c.c.a((InputStream) byteArrayInputStream);
                    this.f2898b.a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private int e() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                int iA = this.f2898b.a(this.d + "full/filelist.xml", byteArrayOutputStream);
                if (iA == 200) {
                    String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                    if (com.huawei.hms.support.log.a.a()) {
                        com.huawei.hms.support.log.a.a("OtaUpdateCheck", "In doGetFilelist, Check update response: " + str);
                    }
                    d dVarA = d.a(str);
                    this.e = new com.huawei.hms.update.a.a.c(dVarA.d(), this.d + "full/" + dVarA.a(), dVarA.b(), dVarA.c());
                }
                com.huawei.hms.c.c.a((OutputStream) byteArrayOutputStream);
                this.f2898b.a();
                return iA;
            } catch (Throwable th2) {
                th = th2;
                com.huawei.hms.c.c.a((OutputStream) byteArrayOutputStream);
                this.f2898b.a();
                throw th;
            }
        } catch (Throwable th3) {
            byteArrayOutputStream = null;
            th = th3;
        }
    }
}
