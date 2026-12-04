package com.ss.android.socialbase.downloader.j;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.SparseArray;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.ss.android.socialbase.downloader.a.h;
import com.ss.android.socialbase.downloader.a.i;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.impls.l;
import com.tencent.bugly.CrashModule;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3323a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3324b;
    private static volatile SparseArray<Boolean> bhF = new SparseArray<>();
    private static volatile SparseArray<List<com.ss.android.socialbase.downloader.c.d>> bgE = new SparseArray<>();
    private static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Pattern bii = null;
    private static Pattern bij = null;

    public static long a() {
        return 2147483648L;
    }

    public static boolean a(int i) {
        return i == 206 || i == 1;
    }

    public static boolean a(long j) {
        return j == -1;
    }

    public static boolean a(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public static boolean b(int i) {
        return i == 200 || i == 201 || i == 0;
    }

    public static boolean c(int i) {
        return i == 206 || i == 200;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        return a(bArr, 0, bArr.length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 * 2;
        char[] cArr = new char[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = bArr[i5 + i] & 255;
            int i7 = i4 + 1;
            char[] cArr2 = e;
            cArr[i4] = cArr2[i6 >> 4];
            i4 = i7 + 1;
            cArr[i7] = cArr2[i6 & 15];
        }
        return new String(cArr, 0, i3);
    }

    public static long b(com.ss.android.socialbase.downloader.h.c cVar) {
        if (cVar == null) {
            return -1L;
        }
        String strA = cVar.a("Content-Length");
        if (TextUtils.isEmpty(strA)) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static String f(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (bii == null) {
                bii = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
            }
            Matcher matcher = bii.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
            if (bij == null) {
                bij = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
            }
            Matcher matcher2 = bij.matcher(str);
            if (matcher2.find()) {
                return matcher2.group(1);
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static String a(com.ss.android.socialbase.downloader.h.c cVar, String str) {
        String strF = f(cVar.a("Content-Disposition"));
        return TextUtils.isEmpty(strF) ? c(str) : strF;
    }

    public static com.ss.android.socialbase.downloader.f.f E(String str, String str2) throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new com.ss.android.socialbase.downloader.d.a(1021, new IOException("path must be not empty"));
        }
        File file = new File(str, str2);
        if (file.exists() && file.isDirectory()) {
            throw new com.ss.android.socialbase.downloader.d.a(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
        }
        if (!file.exists()) {
            try {
                File file2 = new File(str);
                if (!file2.exists() || !file2.isDirectory()) {
                    if (!file2.exists()) {
                        if (!file2.mkdirs()) {
                            throw new com.ss.android.socialbase.downloader.d.a(1030, "download savePath directory can not created");
                        }
                    } else {
                        file2.delete();
                        throw new com.ss.android.socialbase.downloader.d.a(1031, "download savePath is not directory");
                    }
                }
                file.createNewFile();
            } catch (IOException e2) {
                throw new com.ss.android.socialbase.downloader.d.a(1036, e2);
            }
        }
        return new com.ss.android.socialbase.downloader.f.f(file);
    }

    public static List<com.ss.android.socialbase.downloader.f.b> a(List<com.ss.android.socialbase.downloader.f.b> list) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (com.ss.android.socialbase.downloader.f.b bVar : list) {
            if (bVar != null) {
                if (bVar.e()) {
                    sparseArray.put(bVar.t(), bVar);
                    List<com.ss.android.socialbase.downloader.f.b> list2 = (List) sparseArray2.get(bVar.t());
                    if (list2 != null) {
                        Iterator<com.ss.android.socialbase.downloader.f.b> it = list2.iterator();
                        while (it.hasNext()) {
                            it.next().a(bVar);
                        }
                        bVar.a(list2);
                    }
                } else {
                    com.ss.android.socialbase.downloader.f.b bVar2 = (com.ss.android.socialbase.downloader.f.b) sparseArray.get(bVar.b());
                    if (bVar2 != null) {
                        List<com.ss.android.socialbase.downloader.f.b> listH = bVar2.h();
                        if (listH == null) {
                            listH = new ArrayList<>();
                            bVar2.a(listH);
                        }
                        bVar.a(bVar2);
                        listH.add(bVar);
                    } else {
                        List arrayList = (List) sparseArray2.get(bVar.b());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            sparseArray2.put(bVar.b(), arrayList);
                        }
                        arrayList.add(bVar);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList2.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList2.isEmpty() ? list : arrayList2;
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return String.format("%s%s%s", str, File.separator, str2);
    }

    public static String c(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.temp", str);
    }

    public static long b(List<com.ss.android.socialbase.downloader.f.b> list) {
        Iterator<com.ss.android.socialbase.downloader.f.b> it = list.iterator();
        long jP = 0;
        while (it.hasNext()) {
            jP += it.next().p();
        }
        return jP;
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        d(cVar.k(), cVar.h());
        d(cVar.l(), cVar.m());
    }

    public static void d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str, str2);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean a(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) != 0) ? false : true;
    }

    public static boolean d(com.ss.android.socialbase.downloader.f.c cVar) {
        return a(cVar, cVar.EB(), cVar.A());
    }

    public static boolean a(com.ss.android.socialbase.downloader.f.c cVar, boolean z, String str) {
        if (z || TextUtils.isEmpty(cVar.k()) || TextUtils.isEmpty(cVar.h())) {
            return false;
        }
        try {
            return new File(cVar.k(), cVar.h()).exists() && i(cVar.k(), cVar.h(), str) == i.VALID;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
    }

    public static i i(String str, String str2, String str3) throws Throwable {
        if (TextUtils.isEmpty(str3)) {
            return i.VALID;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return i.INVALID_FILE_NO_EXIST;
        }
        String strA = a.a(file);
        if (TextUtils.isEmpty(strA)) {
            return i.INVALID_FILE_MD5_EMPTY;
        }
        if (!strA.equals(str3)) {
            return i.INVALID_MD5_NOT_EQUALS;
        }
        return i.VALID;
    }

    private static i d(File file, String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return i.VALID;
        }
        String strA = a.a(file);
        if (TextUtils.isEmpty(strA)) {
            return i.INVALID_FILE_MD5_EMPTY;
        }
        if (!strA.equals(str)) {
            return i.INVALID_MD5_NOT_EQUALS;
        }
        return i.VALID;
    }

    public static long b(String str) throws com.ss.android.socialbase.downloader.d.a {
        try {
            StatFs statFs = new StatFs(str);
            if (Build.VERSION.SDK_INT >= 18) {
                return statFs.getAvailableBytes();
            }
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (IllegalArgumentException e2) {
            throw new com.ss.android.socialbase.downloader.d.a(1050, e2);
        } catch (Throwable th) {
            throw new com.ss.android.socialbase.downloader.d.a(1052, th);
        }
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.c.d dVar) {
        com.ss.android.socialbase.downloader.d.a aVar;
        boolean z;
        com.ss.android.socialbase.downloader.e.a.b(f3323a, "saveFileAsTargetName targetName is " + cVar.n());
        try {
            File file = new File(cVar.l(), cVar.m());
            File file2 = new File(cVar.k(), cVar.h());
            com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).gV(cVar.g());
            if (!file.exists()) {
                com.ss.android.socialbase.downloader.e.a.b(f3323a, "tempFile not exist");
                if (file2.exists()) {
                    com.ss.android.socialbase.downloader.e.a.b(f3323a, "targetFile exist");
                    if (cVar.Fo() == i.VALID) {
                        com.ss.android.socialbase.downloader.e.a.b(f3323a, "tempFile not exist , targetFile exists and md5 check valid");
                        if (dVar != null) {
                            dVar.a();
                            return;
                        }
                        return;
                    }
                    if (cVarGV != null && cVarGV.Fl()) {
                        cVarGV.a(dVar);
                        return;
                    }
                } else {
                    com.ss.android.socialbase.downloader.e.a.b(f3323a, "targetFile not exist");
                    if (cVarGV != null && cVarGV.Fl()) {
                        cVarGV.a(dVar);
                        return;
                    }
                }
            } else if (file2.exists()) {
                com.ss.android.socialbase.downloader.e.a.b(f3323a, "targetFile exist");
                i iVarFo = cVar.Fo();
                if (iVarFo == i.VALID) {
                    com.ss.android.socialbase.downloader.e.a.b(f3323a, "tempFile exist , targetFile exists and md5 check valid");
                    if (dVar != null) {
                        dVar.a();
                        return;
                    }
                    return;
                }
                if (cVarGV != null && cVarGV.Fl()) {
                    cVarGV.a(dVar);
                    return;
                }
                if (cVarGV != null) {
                    cVarGV.g(true);
                }
                if (!file2.delete()) {
                    com.ss.android.socialbase.downloader.d.a aVar2 = new com.ss.android.socialbase.downloader.d.a(1037, "delete targetPath file existed with md5 check invalid status:" + iVarFo.name() + " failed!");
                    if (dVar != null) {
                        dVar.b(aVar2);
                    }
                    if (cVarGV != null) {
                        cVarGV.a(false, aVar2);
                        return;
                    }
                    return;
                }
            }
            if (cVarGV != null) {
                cVarGV.g(true);
            }
            try {
                z = !b(file, file2);
                aVar = null;
            } catch (com.ss.android.socialbase.downloader.d.a e2) {
                aVar = e2;
                z = false;
            }
            if (!z) {
                if (dVar != null) {
                    dVar.a();
                }
                if (cVarGV != null) {
                    cVarGV.a(true, (com.ss.android.socialbase.downloader.d.a) null);
                    return;
                }
                return;
            }
            if (aVar == null) {
                aVar = new com.ss.android.socialbase.downloader.d.a(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s), temp file is exist: %d", cVar.l(), cVar.m(), cVar.k(), cVar.h(), Boolean.valueOf(file.exists())));
            }
            if (dVar != null) {
                dVar.b(aVar);
            }
            if (cVarGV != null) {
                cVarGV.a(false, aVar);
            }
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.e.a.b(f3323a, "saveFileAsTargetName throwable " + th.getMessage());
            if (dVar != null) {
                dVar.b(new com.ss.android.socialbase.downloader.d.a(1038, b(th, "saveFileAsTargetName")));
            }
        }
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar, ae aeVar, com.ss.android.socialbase.downloader.c.d dVar) {
        boolean z;
        com.ss.android.socialbase.downloader.d.a aVar;
        boolean z2;
        com.ss.android.socialbase.downloader.e.a.b(f3323a, "saveFileAsTargetName targetName is " + cVar.n());
        try {
            synchronized (bhF) {
                if (bhF.get(cVar.g()) == Boolean.TRUE) {
                    com.ss.android.socialbase.downloader.e.a.b(f3323a, "has another same task is saving temp file");
                    if (dVar != null) {
                        List<com.ss.android.socialbase.downloader.c.d> arrayList = bgE.get(cVar.g());
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            bgE.put(cVar.g(), arrayList);
                        }
                        arrayList.add(dVar);
                    }
                    return;
                }
                com.ss.android.socialbase.downloader.e.a.b(f3323a, "saveTempFileStatusMap put id:" + cVar.g());
                bhF.put(cVar.g(), Boolean.TRUE);
                File file = new File(cVar.l(), cVar.m());
                File file2 = new File(cVar.k(), cVar.h());
                if (file2.exists()) {
                    com.ss.android.socialbase.downloader.e.a.b(f3323a, "targetFile exist");
                    i iVarFo = cVar.Fo();
                    if (iVarFo == i.VALID) {
                        com.ss.android.socialbase.downloader.e.a.b(f3323a, "tempFile not exist , targetFile exists and md5 check valid");
                        if (dVar != null) {
                            dVar.a();
                        }
                        a(cVar.g(), true, (com.ss.android.socialbase.downloader.d.a) null);
                        z = false;
                    } else {
                        if (file.exists()) {
                            z = true;
                        } else {
                            com.ss.android.socialbase.downloader.d.a aVar2 = new com.ss.android.socialbase.downloader.d.a(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist and target file is exist but md5 verify invalid :%s", cVar.l(), cVar.m(), cVar.k(), cVar.h(), iVarFo.name()));
                            if (dVar != null) {
                                dVar.b(aVar2);
                            }
                            a(cVar.g(), false, aVar2);
                            z = false;
                        }
                        if (!file2.delete()) {
                            if (z) {
                                com.ss.android.socialbase.downloader.d.a aVar3 = new com.ss.android.socialbase.downloader.d.a(1037, "delete targetPath file existed with md5 check invalid status:" + iVarFo.name() + " failed!");
                                if (dVar != null) {
                                    dVar.b(aVar3);
                                }
                                a(cVar.g(), false, aVar3);
                                z = false;
                            } else if (aeVar != null) {
                                com.ss.android.socialbase.downloader.g.a.a(aeVar, cVar, new com.ss.android.socialbase.downloader.d.a(1038, "tempFile is not exist and target file is exist but md5 verify invalid, delete target file failed"), cVar.q());
                            }
                        }
                    }
                } else if (file.exists()) {
                    z = true;
                } else {
                    com.ss.android.socialbase.downloader.d.a aVar4 = new com.ss.android.socialbase.downloader.d.a(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist", cVar.l(), cVar.m(), cVar.k(), cVar.h()));
                    if (dVar != null) {
                        dVar.b(aVar4);
                    }
                    a(cVar.g(), false, aVar4);
                    z = false;
                }
                if (z) {
                    i iVarD = d(file, cVar.A());
                    if (iVarD != i.VALID) {
                        com.ss.android.socialbase.downloader.d.a aVar5 = new com.ss.android.socialbase.downloader.d.a(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile md5 is invalid : %s", cVar.l(), cVar.m(), cVar.k(), cVar.h(), iVarD.name()));
                        if (dVar != null) {
                            dVar.b(aVar5);
                        }
                        a(cVar.g(), false, aVar5);
                        if (file.delete() || aeVar == null) {
                            return;
                        }
                        com.ss.android.socialbase.downloader.g.a.a(aeVar, cVar, new com.ss.android.socialbase.downloader.d.a(1038, "tempFile md5 is invalid ,but delete failed"), cVar.q());
                        return;
                    }
                    try {
                        z2 = !b(file, file2);
                        aVar = null;
                    } catch (com.ss.android.socialbase.downloader.d.a e2) {
                        aVar = e2;
                        z2 = false;
                    }
                    if (z2) {
                        if (aVar == null) {
                            aVar = new com.ss.android.socialbase.downloader.d.a(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s)", cVar.l(), cVar.m(), cVar.k(), cVar.h()));
                        }
                        if (dVar != null) {
                            dVar.b(aVar);
                        }
                        a(cVar.g(), false, aVar);
                        return;
                    }
                    if (dVar != null) {
                        dVar.a();
                    }
                    a(cVar.g(), true, (com.ss.android.socialbase.downloader.d.a) null);
                }
            }
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.e.a.b(f3323a, "saveFileAsTargetName throwable " + th.getMessage());
            if (dVar != null) {
                dVar.b(new com.ss.android.socialbase.downloader.d.a(1038, b(th, "saveFileAsTargetName")));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static void a(int i, boolean z, com.ss.android.socialbase.downloader.d.a aVar) {
        synchronized (bhF) {
            List<com.ss.android.socialbase.downloader.c.d> list = bgE.get(i);
            if (list != null) {
                for (com.ss.android.socialbase.downloader.c.d dVar : list) {
                    if (dVar != null) {
                        if (z) {
                            dVar.a();
                        } else {
                            dVar.b(aVar);
                        }
                    }
                }
            }
            com.ss.android.socialbase.downloader.e.a.b(f3323a, "handleTempSaveCallback id:" + i);
            bhF.remove(i);
        }
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar, String str) throws com.ss.android.socialbase.downloader.d.a {
        if (cVar == null || TextUtils.isEmpty(str) || str.equals(cVar.h())) {
            return;
        }
        File file = new File(cVar.k(), str);
        File file2 = new File(cVar.k(), cVar.h());
        if (file2.exists() && !file2.delete()) {
            throw new com.ss.android.socialbase.downloader.d.a(1037, "targetPath file exists but can't delete");
        }
        if (!a(file, file2)) {
            throw new com.ss.android.socialbase.downloader.d.a(CommonCode.StatusCode.API_CLIENT_EXPIRED, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", cVar.k(), str, cVar.k(), cVar.h()));
        }
    }

    public static boolean a(File file, File file2) throws com.ss.android.socialbase.downloader.d.a {
        return a(file, file2, true);
    }

    public static boolean a(File file, File file2, boolean z) throws com.ss.android.socialbase.downloader.d.a {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && !file.isDirectory() && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        throw new com.ss.android.socialbase.downloader.d.a(1053, "Destination '" + parentFile + "' directory cannot be created");
                    }
                    if (file2.exists() && !file2.canWrite() && !file2.delete()) {
                        throw new IOException("Destination '" + file2 + "' exists but is read-only and delete failed");
                    }
                    b(file, file2, z);
                    return true;
                }
            } catch (com.ss.android.socialbase.downloader.d.a e2) {
                throw e2;
            } catch (Throwable th) {
                a(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[Catch: all -> 0x00d0, Throwable -> 0x00d3, TRY_ENTER, TryCatch #7 {all -> 0x00d0, blocks: (B:12:0x003c, B:26:0x006a, B:45:0x00c8, B:47:0x00cc, B:48:0x00cf), top: B:96:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd A[Catch: all -> 0x00e1, Throwable -> 0x00e4, TRY_ENTER, TryCatch #0 {all -> 0x00e1, blocks: (B:11:0x0037, B:27:0x006d, B:56:0x00d9, B:58:0x00dd, B:59:0x00e0), top: B:87:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0 A[Catch: all -> 0x00f4, Throwable -> 0x00f6, TRY_ENTER, TryCatch #14 {, blocks: (B:10:0x0033, B:29:0x0072, B:70:0x00f0, B:71:0x00f3), top: B:99:0x0033, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @TargetApi(19)
    private static void b(File file, File file2, boolean z) throws IOException {
        Throwable th;
        Throwable th2;
        Throwable th3;
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        try {
                            FileChannel channel2 = fileOutputStream.getChannel();
                            try {
                                long size = channel.size();
                                long j = 0;
                                while (j < size) {
                                    long j2 = size - j;
                                    long jTransferFrom = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280L : j2);
                                    if (jTransferFrom == 0) {
                                        break;
                                    } else {
                                        j += jTransferFrom;
                                    }
                                }
                                if (channel2 != null) {
                                    channel2.close();
                                }
                                fileOutputStream.close();
                                if (channel != null) {
                                    channel.close();
                                }
                                fileInputStream.close();
                                long length = file.length();
                                long length2 = file2.length();
                                if (length == length2) {
                                    if (z) {
                                        file2.setLastModified(file.lastModified());
                                        return;
                                    }
                                    return;
                                }
                                throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                            } catch (Throwable th4) {
                                th = th4;
                                th3 = null;
                                if (channel2 != null) {
                                    if (th3 != null) {
                                        channel2.close();
                                    } else {
                                        channel2.close();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = null;
                            if (th2 != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable unused) {
                                }
                            } else {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        try {
                            throw th2;
                        } catch (Throwable th7) {
                            th = th7;
                            if (th2 != null) {
                                fileOutputStream.close();
                            } else {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    th = null;
                    if (channel != null) {
                        if (th != null) {
                            try {
                                channel.close();
                            } catch (Throwable unused2) {
                            }
                        } else {
                            channel.close();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th9) {
                th = th9;
                try {
                    throw th;
                } catch (Throwable th10) {
                    th = th10;
                    if (channel != null) {
                        if (th != null) {
                            channel.close();
                        } else {
                            channel.close();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th11) {
            if (0 != 0) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused3) {
                }
            } else {
                fileInputStream.close();
            }
            throw th11;
        }
    }

    public static boolean b(File file, File file2) throws com.ss.android.socialbase.downloader.d.a {
        boolean zRenameTo = file.renameTo(file2);
        if (!zRenameTo) {
            zRenameTo = a(file, file2);
            try {
                file.delete();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return zRenameTo;
    }

    public static boolean F(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str, str2).exists();
    }

    public static List<com.ss.android.socialbase.downloader.f.e> a(List<com.ss.android.socialbase.downloader.f.e> list, String str, com.ss.android.socialbase.downloader.f.b bVar) {
        return a(list, str, bVar.n(), bVar.q());
    }

    public static List<com.ss.android.socialbase.downloader.f.e> a(List<com.ss.android.socialbase.downloader.f.e> list, String str, long j, long j2) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                if (eVar != null) {
                    arrayList.add(eVar);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new com.ss.android.socialbase.downloader.f.e("If-Match", str));
        }
        arrayList.add(new com.ss.android.socialbase.downloader.f.e("Accept-Encoding", "identity"));
        com.ss.android.socialbase.downloader.e.a.b(f3323a, "range CurrentOffset:" + j + " EndOffset:" + j2);
        if (j2 == 0) {
            str2 = String.format("bytes=%s-", String.valueOf(j));
        } else {
            str2 = String.format("bytes=%s-%s", String.valueOf(j), String.valueOf(j2));
        }
        arrayList.add(new com.ss.android.socialbase.downloader.f.e("Range", str2));
        return arrayList;
    }

    public static boolean e(int i, String str, String str2) {
        return i == -3 && !F(str, str2);
    }

    public static boolean a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable() && 1 == activeNetworkInfo.getType();
        } catch (Exception unused) {
            return false;
        }
    }

    public static String c(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return a(messageDigest.digest());
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    public static String b(Context context) {
        String str = f3324b;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (com.ss.android.socialbase.downloader.e.a.a()) {
                            com.ss.android.socialbase.downloader.e.a.b("Process", "processName = " + runningAppProcessInfo.processName);
                        }
                        f3324b = runningAppProcessInfo.processName;
                        return f3324b;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f3324b = f();
        return f3324b;
    }

    private static String f() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i <= 0) {
                        break;
                    }
                    sb.append((char) i);
                }
                if (com.ss.android.socialbase.downloader.e.a.a()) {
                    com.ss.android.socialbase.downloader.e.a.b("Process", "get processName = " + sb.toString());
                }
                String string = sb.toString();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                return string;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable th) {
            th = th;
        }
    }

    public static boolean b() {
        String strB = b(com.ss.android.socialbase.downloader.downloader.b.DQ());
        return (strB == null || !strB.contains(Constants.COLON_SEPARATOR)) && strB != null && strB.equals(com.ss.android.socialbase.downloader.downloader.b.DQ().getPackageName());
    }

    public static boolean c() {
        return !d() && com.ss.android.socialbase.downloader.downloader.b.b() && l.cA(true).f();
    }

    public static boolean d() {
        String strB = b(com.ss.android.socialbase.downloader.downloader.b.DQ());
        if (strB == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(com.ss.android.socialbase.downloader.downloader.b.DQ().getPackageName());
        sb.append(":downloader");
        return strB.equals(sb.toString());
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String strB = b(com.ss.android.socialbase.downloader.downloader.b.DQ());
        return strB != null && strB.equals(str);
    }

    public static boolean e() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        if (!(th instanceof SocketTimeoutException)) {
            if (TextUtils.isEmpty(strP)) {
                return false;
            }
            if (!strP.contains("time out") && !strP.contains("Time-out")) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(Throwable th) {
        com.ss.android.socialbase.downloader.d.c cVar;
        if (th == null) {
            return false;
        }
        String strP = p(th);
        if (!(th instanceof com.ss.android.socialbase.downloader.d.c) || (((cVar = (com.ss.android.socialbase.downloader.d.c) th) == null || cVar.c() != 403) && (TextUtils.isEmpty(strP) || !strP.contains("403")))) {
            return !TextUtils.isEmpty(strP) && strP.contains("Forbidden");
        }
        return true;
    }

    public static boolean j(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        return !TextUtils.isEmpty(strP) && strP.contains("network not available");
    }

    public static boolean l(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        return !TextUtils.isEmpty(strP) && strP.contains("Exception in connect");
    }

    public static boolean m(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        return !TextUtils.isEmpty(strP) && strP.contains("Precondition Failed");
    }

    public static boolean n(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        return !TextUtils.isEmpty(strP) && strP.contains("Requested Range Not Satisfiable");
    }

    public static boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        return aVar != null && aVar.a() == 1051;
    }

    public static boolean e(com.ss.android.socialbase.downloader.d.a aVar) {
        if (aVar instanceof com.ss.android.socialbase.downloader.d.c) {
            com.ss.android.socialbase.downloader.d.c cVar = (com.ss.android.socialbase.downloader.d.c) aVar;
            if (cVar.c() == 412 || cVar.c() == 416) {
                return true;
            }
        }
        return false;
    }

    public static void a(Throwable th, String str) throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (th instanceof com.ss.android.socialbase.downloader.d.a) {
            com.ss.android.socialbase.downloader.d.a aVar = (com.ss.android.socialbase.downloader.d.a) th;
            aVar.a(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + aVar.b());
            throw aVar;
        }
        if (th instanceof SSLHandshakeException) {
            throw new com.ss.android.socialbase.downloader.d.a(Advertis.TYPE_VIDEO_AND_DANMU, b(th, str));
        }
        if (a(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1048, b(th, str));
        }
        if (m(th)) {
            throw new com.ss.android.socialbase.downloader.d.c(CrashModule.MODULE_ID, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX, b(th, str));
        }
        if (n(th)) {
            throw new com.ss.android.socialbase.downloader.d.c(CrashModule.MODULE_ID, TbsListener.ErrorCode.INFO_USE_BACKUP_FILE_INSTALL_BY_SERVER, b(th, str));
        }
        if (b(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1047, b(th, str));
        }
        if (j(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1049, b(th, str));
        }
        if (l(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1041, b(th, str));
        }
        if (th instanceof IOException) {
            if (o(th)) {
                throw new com.ss.android.socialbase.downloader.d.a(1006, b(th, str));
            }
            throw new com.ss.android.socialbase.downloader.d.a(1023, b(th, str));
        }
        throw new com.ss.android.socialbase.downloader.d.a(1000, b(th, str));
    }

    private static boolean o(Throwable th) {
        if (th == null) {
            return false;
        }
        String strP = p(th);
        return !TextUtils.isEmpty(strP) && strP.contains("ENOSPC");
    }

    public static String b(Throwable th, String str) {
        if (str == null) {
            return p(th);
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + p(th);
    }

    public static String p(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "throwable getMsg error";
        }
    }

    public static h hF(int i) {
        h hVar = h.MAIN;
        if (i == h.SUB.ordinal()) {
            return h.SUB;
        }
        return i == h.NOTIFICATION.ordinal() ? h.NOTIFICATION : hVar;
    }
}
