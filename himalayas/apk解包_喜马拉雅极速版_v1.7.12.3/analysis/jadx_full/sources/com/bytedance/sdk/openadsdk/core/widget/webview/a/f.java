package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f1959a;

    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        Throwable th2;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = new File(b.e(), "temp_pkg_info.json");
                Long lValueOf = Long.valueOf(file.length());
                if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            fileInputStream.read(bArr);
                            o oVarA = o.a(new JSONObject(new String(bArr, "utf-8")));
                            if (oVarA != null) {
                                f1959a = oVarA;
                                t.b("Version", "old version read success: " + f1959a.b());
                            }
                            fileInputStream2 = fileInputStream;
                        } catch (Throwable th3) {
                            th2 = th3;
                            t.c("Version", "version init error", th2);
                            if (fileInputStream == null) {
                                return;
                            } else {
                                fileInputStream.close();
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } else {
                    t.b("Version", "version pkg json file does not exist");
                }
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th5) {
            fileInputStream = null;
            th = th5;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
    }

    public static synchronized o b() {
        return f1959a;
    }

    public static synchronized void a(o oVar) {
        if (oVar != null) {
            if (oVar.e()) {
                f1959a = oVar;
            }
        }
    }

    public static void c() throws Throwable {
        FileOutputStream fileOutputStream;
        o oVar = f1959a;
        if (oVar == null) {
            t.b("Version", "version save error1");
            return;
        }
        String strF = oVar.f();
        if (TextUtils.isEmpty(strF)) {
            t.b("Version", "version save error2");
            return;
        }
        File file = new File(b.e(), "temp_pkg_info.json");
        File file2 = new File(file + ".tmp");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(strF.getBytes("utf-8"));
                        if (file.exists()) {
                            file.delete();
                        }
                        file2.renameTo(file);
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                        t.c("Version", "version save error3", th);
                        if (fileOutputStream2 == null) {
                        } else {
                            fileOutputStream2.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException unused) {
        }
    }

    public static o.a a(String str) {
        if (!TextUtils.isEmpty(str) && b() != null && b().d() != null && b().e()) {
            for (o.a aVar : b().d()) {
                if (aVar.a() != null && aVar.a().equals(str)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public static boolean b(String str) {
        try {
            if (b() != null && !TextUtils.isEmpty(b().b())) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                String strB = b().b();
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = strB.split("\\.");
                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                for (int i = 0; i < iMin; i++) {
                    int length = strArrSplit[i].length() - strArrSplit2[i].length();
                    if (length != 0) {
                        return length > 0;
                    }
                    int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
                    if (iCompareTo > 0) {
                        return true;
                    }
                    if (iCompareTo < 0) {
                        return false;
                    }
                    if (i == iMin - 1) {
                        return strArrSplit.length > strArrSplit2.length;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public static void d() {
        o oVarB = b();
        if (oVarB == null) {
            return;
        }
        File fileE = b.e();
        try {
            new File(fileE, "temp_pkg_info.json").delete();
        } catch (Throwable unused) {
        }
        if (oVarB.d() != null) {
            Iterator<o.a> it = oVarB.d().iterator();
            while (it.hasNext()) {
                try {
                    new File(fileE, j.a(it.next().a())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
        f1959a = null;
    }
}
