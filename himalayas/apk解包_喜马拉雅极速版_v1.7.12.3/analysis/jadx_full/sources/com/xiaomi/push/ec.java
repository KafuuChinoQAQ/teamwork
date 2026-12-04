package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ec extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4606a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f268a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.ag f269a;

    public ec(Context context) {
        this.f4606a = context;
        this.f268a = context.getSharedPreferences("mipush_extra", 0);
        this.f269a = com.xiaomi.push.service.ag.a(context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private List<ho> a(File file) {
        FileLock fileLockLock;
        RandomAccessFile randomAccessFile;
        dk dkVarM195a = dl.a().m195a();
        String strA = dkVarM195a == null ? "" : dkVarM195a.a();
        FileInputStream fileInputStream = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (dq.f4594a) {
            try {
                try {
                    File file2 = new File(this.f4606a.getExternalFilesDir(null), "push_cdata.lock");
                    y.m595a(file2);
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file);
                            while (fileInputStream2.read(bArr) == 4) {
                                try {
                                    int iA = ac.a(bArr);
                                    byte[] bArr2 = new byte[iA];
                                    if (fileInputStream2.read(bArr2) != iA) {
                                        break;
                                    }
                                    byte[] bArrA = dp.a(strA, bArr2);
                                    if (bArrA != null && bArrA.length != 0) {
                                        ho hoVar = new ho();
                                        iq.a(hoVar, bArrA);
                                        arrayList.add(hoVar);
                                    }
                                } catch (Exception unused) {
                                    fileInputStream = fileInputStream2;
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    y.a(fileInputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream = fileInputStream2;
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    y.a(fileInputStream);
                                    y.a(randomAccessFile);
                                    throw th;
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused4) {
                                }
                            }
                            y.a(fileInputStream2);
                        } catch (Exception unused5) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception unused6) {
                        fileLockLock = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileLockLock = null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Exception unused7) {
                fileLockLock = null;
                randomAccessFile = null;
            } catch (Throwable th5) {
                th = th5;
                fileLockLock = null;
                randomAccessFile = null;
            }
            y.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a() {
        SharedPreferences.Editor editorEdit = this.f268a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m202a() {
        if (as.d(this.f4606a)) {
            return false;
        }
        if (!as.f(this.f4606a) || c()) {
            return (as.g(this.f4606a) && !b()) || as.h(this.f4606a);
        }
        return true;
    }

    private boolean b() {
        if (!this.f269a.a(hl.Upload3GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f268a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f269a.a(hl.Upload3GFrequency.a(), 432000)));
    }

    private boolean c() {
        if (!this.f269a.a(hl.Upload4GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f268a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f269a.a(hl.Upload4GFrequency.a(), 259200)));
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 1;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f4606a.getExternalFilesDir(null), "push_cdata.data");
        if (!as.c(this.f4606a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m202a() && file.exists()) {
            List<ho> listA = a(file);
            if (!ad.a(listA)) {
                int size = listA.size();
                if (size > 4000) {
                    listA = listA.subList(size - 4000, size);
                }
                hz hzVar = new hz();
                hzVar.a(listA);
                byte[] bArrA = y.a(iq.a(hzVar));
                Cif cif = new Cif("-1", false);
                cif.c(hq.DataCollection.f511a);
                cif.a(bArrA);
                dk dkVarM195a = dl.a().m195a();
                if (dkVarM195a != null) {
                    dkVarM195a.a(cif, hg.Notification, null);
                }
                a();
            }
            file.delete();
            this.f268a.edit().remove("ltapn").commit();
        }
    }
}
