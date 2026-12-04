package com.ximalaya.ting.android.patch;

import android.annotation.SuppressLint;
import android.app.IntentService;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.patch.model.XMPatchInfo;
import dalvik.system.DexFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class XMPatchService extends IntentService {
    private static final String TAG = "XMPatchService";
    private static int cSN = -1119860829;
    private static boolean cSO = false;
    private Handler mHandler;

    private void a(File file, XMPatchInfo xMPatchInfo, String str) {
    }

    public XMPatchService() {
        super(XMPatchService.class.getSimpleName());
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.ximalaya.ting.android.patch.XMPatchService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                System.exit(0);
            }
        };
    }

    @Override // android.app.IntentService
    @SuppressLint({"ApplySharedPref"})
    protected void onHandleIntent(Intent intent) {
        long j;
        File file;
        com.ximalaya.ting.android.xmutil.d.i(TAG, "onHandleIntent invoked");
        if (cSO) {
            return;
        }
        cSO = true;
        this.mHandler.removeMessages(1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.ximalaya.ting.android.xmutil.d.i(TAG, "start patch");
        try {
            try {
                if (intent == null) {
                    throw new Exception("intent is null");
                }
                try {
                    String stringExtra = intent.getStringExtra("patch_path_extra");
                    String stringExtra2 = intent.getStringExtra("old_apk_path_extra");
                    String stringExtra3 = intent.getStringExtra("patch_compose_dir_name_extra");
                    String stringExtra4 = intent.getStringExtra("patch_version");
                    String stringExtra5 = intent.getStringExtra("dex_file_name_extra");
                    String stringExtra6 = intent.getStringExtra("bundle_version");
                    boolean booleanExtra = intent.getBooleanExtra("clean_unused_dir", false);
                    int intExtra = intent.getIntExtra("use_patch_dir", 0);
                    com.ximalaya.ting.android.xmutil.d.i(TAG, String.format(Locale.US, "patchPatch: %s\n oldApkPatch: %s\n bundleName: %s\n newPatchVersion: %s\n dexFileName: %s", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5));
                    if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra3) || TextUtils.isEmpty(stringExtra4)) {
                        throw new Exception("patchPath is null");
                    }
                    File file2 = new File(stringExtra);
                    if (!file2.exists()) {
                        throw new Exception("patchFile not exit");
                    }
                    if (!lV(stringExtra4)) {
                        throw new Exception("input newPatchVersion not valid");
                    }
                    File fileLN = lN(getDir("dex", 0).getAbsolutePath() + File.separator + stringExtra3);
                    File fileLN2 = lN(fileLN.getAbsolutePath() + File.separator + com.umeng.commonsdk.proguard.e.al);
                    File fileLN3 = lN(fileLN.getAbsolutePath() + File.separator + com.ximalaya.ting.android.host.manager.a.b.TAG);
                    XMPatchInfo andCheckPropertyWithLock = XMPatchInfo.readAndCheckPropertyWithLock(new File(fileLN2.getAbsolutePath() + File.separator + "patch.info"), new File(fileLN2.getAbsolutePath() + File.separator + "lock"));
                    boolean zCheckPatchDirIsValid = XMPatchInfo.checkPatchDirIsValid(stringExtra6, andCheckPropertyWithLock, fileLN2);
                    StringBuilder sb = new StringBuilder();
                    j = jCurrentTimeMillis;
                    sb.append(fileLN3.getAbsolutePath());
                    sb.append(File.separator);
                    sb.append("patch.info");
                    XMPatchInfo andCheckPropertyWithLock2 = XMPatchInfo.readAndCheckPropertyWithLock(new File(sb.toString()), new File(fileLN3.getAbsolutePath() + File.separator + "lock"));
                    boolean zCheckPatchDirIsValid2 = XMPatchInfo.checkPatchDirIsValid(stringExtra6, andCheckPropertyWithLock2, fileLN3);
                    File file3 = null;
                    if (zCheckPatchDirIsValid && zCheckPatchDirIsValid2) {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid");
                        if (i.aS(andCheckPropertyWithLock.patchVersion, andCheckPropertyWithLock2.patchVersion) == 3) {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> a new than b");
                            if (i.aS(andCheckPropertyWithLock.patchVersion, stringExtra4) == 3) {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> a is new -> not copy");
                                if (booleanExtra && intExtra != 2) {
                                    a(fileLN3, andCheckPropertyWithLock2, stringExtra3);
                                }
                            } else if (intExtra == 2) {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> a is old than new -> copy  ; but current use b");
                                file3 = fileLN2;
                            } else {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> a is old than new -> copy");
                                file3 = fileLN3;
                            }
                        } else {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> b new than a ");
                            if (i.aS(andCheckPropertyWithLock2.patchVersion, stringExtra4) == 3) {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> b is new -> not copy");
                                if (booleanExtra && intExtra != 1) {
                                    a(fileLN2, andCheckPropertyWithLock, stringExtra3);
                                }
                            } else if (intExtra == 1) {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> b is old than new  -> copy ; but current use a");
                                file3 = fileLN3;
                            } else {
                                com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all valid  -> b is old than new  -> copy");
                                file3 = fileLN2;
                            }
                        }
                        file = file3;
                    } else if (zCheckPatchDirIsValid) {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, " a valid");
                        if (i.aS(andCheckPropertyWithLock.patchVersion, stringExtra4) == 3) {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " a valid -> not need copy");
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " b is invalid need delete");
                            if (booleanExtra) {
                                a(fileLN3, andCheckPropertyWithLock2, stringExtra3);
                            }
                        } else {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " a valid -> a old than new -> need copy");
                            file3 = fileLN3;
                        }
                        file = file3;
                    } else if (zCheckPatchDirIsValid2) {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, " b valid");
                        if (i.aS(andCheckPropertyWithLock2.patchVersion, stringExtra4) == 3) {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " b valid -> not need copy");
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " a is invalid need delete");
                            if (booleanExtra) {
                                a(fileLN2, andCheckPropertyWithLock, stringExtra3);
                            }
                        } else {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, " b valid -> b old than new -> need copy");
                            file3 = fileLN2;
                        }
                        file = file3;
                    } else {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, " a & b all not valid");
                        file = fileLN2;
                    }
                    if (file != null) {
                        a(stringExtra2, file2, file, stringExtra4, stringExtra6);
                    }
                    SharedPreferences sharedPreferences = getSharedPreferences("plugin_share_file", 4);
                    if (sharedPreferences.getInt(g.lQ(stringExtra3), 0) < 2) {
                        sharedPreferences.edit().putInt(g.lQ(stringExtra3), 2).apply();
                    }
                } catch (Throwable th) {
                    th = th;
                    j = jCurrentTimeMillis;
                    Log.i(TAG, "make patch fail " + th);
                    th.printStackTrace();
                }
                Log.i(TAG, "cost time : " + (System.currentTimeMillis() - j));
                this.mHandler.sendEmptyMessageDelayed(1, 60000L);
                cSO = false;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public void a(String str, File file, File file2, String str2, String str3) throws Exception {
        long jN;
        long length;
        long totalSizeOfFilesInDir;
        i.lT(file2.getAbsolutePath());
        String str4 = file2.getAbsolutePath() + File.separator + "patch";
        String str5 = file2.getAbsolutePath() + File.separator + "dex";
        String str6 = file2.getAbsolutePath() + File.separator + "lib";
        String str7 = file2.getAbsolutePath() + File.separator + "patch.info";
        String str8 = file2.getAbsolutePath() + File.separator + "lock";
        File file3 = new File(str7);
        File file4 = new File(str8);
        i.e(file, str4);
        a aVarLU = lU(str4);
        if (aVarLU == null || !aVarLU.isValid) {
            com.ximalaya.ting.android.xmutil.d.i(TAG, "patchFileInfo not valid");
            throw new Exception("patchFileInfo not valid");
        }
        if (!aVarLU.hasDexPatch) {
            jN = 0;
        } else if (a(str, aVarLU, str4, str5, true)) {
            jN = i.N(new File(str5));
        } else {
            throw new Exception("create dex patch fail");
        }
        com.ximalaya.ting.android.xmutil.d.i(TAG, "create new dex finish");
        if (!aVarLU.hasResourcePatch) {
            length = 0;
        } else if (b(str, aVarLU, str4, file2.getAbsolutePath())) {
            length = new File(file2.getAbsolutePath(), "newResource.apk").length();
        } else {
            throw new Exception("create resource patch fail");
        }
        com.ximalaya.ting.android.xmutil.d.i(TAG, "create new resource finish ");
        if (!aVarLU.hasSoPatch) {
            totalSizeOfFilesInDir = 0;
        } else if (a(str, aVarLU, str4, str6)) {
            totalSizeOfFilesInDir = i.getTotalSizeOfFilesInDir(new File(str6));
        } else {
            throw new Exception("create so patch fail");
        }
        com.ximalaya.ting.android.xmutil.d.i(TAG, "so patch finish ");
        if (XMPatchInfo.writePatchInfoWithLock(file3, new XMPatchInfo(str3, str2, Build.FINGERPRINT, true, aVarLU.hasDexPatch, aVarLU.hasResourcePatch, aVarLU.hasSoPatch, jN, length, totalSizeOfFilesInDir), file4)) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("host_patch_file", 4).edit();
            editorEdit.putBoolean("need_exit_process_host", true);
            editorEdit.commit();
            com.ximalaya.ting.android.xmutil.d.i(TAG, "make patch success");
        } else {
            com.ximalaya.ting.android.xmutil.d.i(TAG, "writePatchInfoWithLock fail");
        }
        i.M(new File(str4));
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[Catch: Exception -> 0x02cb, SYNTHETIC, TRY_LEAVE, TryCatch #1 {Exception -> 0x02cb, blocks: (B:12:0x0028, B:13:0x0034, B:15:0x003b, B:16:0x005e, B:18:0x0064, B:20:0x007c, B:22:0x00ae, B:25:0x00b5, B:26:0x00bc, B:27:0x00bd, B:29:0x00ce, B:31:0x00fa, B:33:0x010b, B:36:0x0112, B:37:0x0119, B:38:0x011a, B:40:0x0143, B:44:0x0176, B:45:0x017f, B:47:0x0185, B:49:0x0197, B:50:0x01ad, B:52:0x01b3, B:57:0x01d2, B:59:0x01fb, B:62:0x0202, B:63:0x0209, B:111:0x0268, B:113:0x0279, B:116:0x0280, B:117:0x0287, B:118:0x0288, B:83:0x0234, B:78:0x022b, B:134:0x02c9, B:133:0x02c6, B:127:0x02bb, B:104:0x025a, B:74:0x0225, B:100:0x0254, B:123:0x02b5, B:129:0x02c0), top: B:142:0x0028, inners: #2, #4, #8, #10 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(String str, a aVar, String str2, String str3, boolean z) throws Exception {
        boolean z2;
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        Exception exc;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2) || aVar == null) {
            throw new Exception("apk path is null");
        }
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            boolean z3 = false;
            for (Map.Entry<String, String> entry : aVar.cSQ.entrySet()) {
                String str4 = entry.getKey().split("\\.")[0];
                String value = entry.getValue();
                ZipFile zipFile = new ZipFile(str);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (str4.equals(zipEntryNextElement.getName().split("\\.")[0])) {
                        File file2 = new File(str2, "dex" + File.separator + entry.getKey());
                        File file3 = new File(str3, zipEntryNextElement.getName());
                        if (file3.exists() && !file3.delete()) {
                            throw new Exception("newDexFile delete failed");
                        }
                        d.a(zipFile.getInputStream(zipEntryNextElement), file3, file2);
                        String strK = i.K(file3);
                        if (value.equals(strK)) {
                            com.ximalaya.ting.android.xmutil.d.i(TAG, "md5 equal. new dex file " + file3.getAbsolutePath() + " md5 " + strK + "  oldApkPath:" + str);
                            if (z) {
                                File file4 = new File(file.getParent(), "oat");
                                if (!file4.exists() && !file4.mkdirs()) {
                                    throw new Exception("oatDir.mkdirs failed");
                                }
                                DexFile.loadDex(file3.getAbsolutePath(), new File(c.f(new File(file3.getAbsolutePath()), new File(file4.getAbsolutePath()))).getAbsolutePath(), 0);
                            }
                            z3 = true;
                            break;
                        }
                        com.ximalaya.ting.android.xmutil.d.i(TAG, "md5 not equal. new dex file " + file3.getAbsolutePath() + " md5 " + strK + "  oldApkPath:" + str);
                        return false;
                    }
                }
            }
            ZipFile zipFile2 = new ZipFile(str);
            Enumeration<? extends ZipEntry> enumerationEntries2 = zipFile2.entries();
            while (enumerationEntries2.hasMoreElements()) {
                ZipEntry zipEntryNextElement2 = enumerationEntries2.nextElement();
                if (zipEntryNextElement2.getName().endsWith("dex")) {
                    String str5 = zipEntryNextElement2.getName().split("\\.")[0];
                    Iterator<Map.Entry<String, String>> it = aVar.cSQ.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (it.next().getKey().split("\\.")[0].equals(str5)) {
                            z2 = true;
                            break;
                        }
                    }
                    if (z2) {
                        continue;
                    } else {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, "dex not in patch: " + zipEntryNextElement2.getName());
                        File file5 = new File(str3, zipEntryNextElement2.getName());
                        if (file5.exists() && !file5.delete()) {
                            throw new Exception("newDexFile delete failed");
                        }
                        InputStream inputStream2 = null;
                        try {
                            inputStream = zipFile2.getInputStream(zipEntryNextElement2);
                            try {
                                fileOutputStream = new FileOutputStream(file5);
                                try {
                                    byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                                    while (true) {
                                        int i = inputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        exc = e2;
                                        exc.printStackTrace();
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    inputStream2 = inputStream;
                                    try {
                                        e.printStackTrace();
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Exception e5) {
                                                exc = e5;
                                                exc.printStackTrace();
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream = inputStream2;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e6) {
                                                e6.printStackTrace();
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                                throw th;
                                            } catch (Exception e7) {
                                                e7.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        throw th;
                                    }
                                    throw th;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                fileOutputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            fileOutputStream = null;
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                            fileOutputStream = null;
                        }
                        if (z) {
                            File file6 = new File(file.getParent(), "oat");
                            if (!file6.exists() && !file6.mkdirs()) {
                                throw new Exception("oatDir.mkdirs failed");
                            }
                            DexFile.loadDex(file5.getAbsolutePath(), new File(c.f(new File(file5.getAbsolutePath()), new File(file6.getAbsolutePath()))).getAbsolutePath(), 0);
                        } else {
                            continue;
                        }
                    }
                }
            }
            return z3;
        } catch (Exception e10) {
            com.ximalaya.ting.android.xmutil.d.i(TAG, "createNewDex error " + e10);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(String str, a aVar, String str2, String str3) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            throw new Exception("apk path is null");
        }
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            for (Map.Entry<String, String> entry : aVar.cSS.entrySet()) {
                String str4 = entry.getKey().split("\\.")[0];
                String value = entry.getValue();
                ZipFile zipFile = new ZipFile(str);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String str5 = new File(zipEntryNextElement.getName()).getName().split("\\.")[0];
                    if (zipEntryNextElement.getName().endsWith(".so") && zipEntryNextElement.getName().startsWith("lib") && str4.equals(str5)) {
                        File file2 = new File(str2, "so" + File.separator + entry.getKey());
                        StringBuilder sb = new StringBuilder();
                        sb.append(str5);
                        sb.append(".so");
                        File file3 = new File(str3, sb.toString());
                        if (file3.exists() && !file3.delete()) {
                            throw new Exception("newSoFile delete failed");
                        }
                        com.ximalaya.ting.android.patch.d.a.a(zipFile.getInputStream(zipEntryNextElement), zipEntryNextElement.getSize(), file3, file2);
                        if (!value.equals(i.K(file3))) {
                            return false;
                        }
                        com.ximalaya.ting.android.xmutil.d.i(TAG, "new dex file " + file3.getAbsolutePath() + " md5 " + i.K(file3));
                        break;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.i(TAG, "createNewSo error : " + e);
            throw e;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean b(String str, a aVar, String str2, String str3) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || aVar == null) {
            throw new Exception("apk path is null");
        }
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "temp");
        File file3 = new File(str2, "resource");
        File file4 = new File(str3, "newResource.apk");
        try {
            try {
                if (file2.exists()) {
                    i.lT(file2.getAbsolutePath());
                } else {
                    file2.mkdirs();
                }
                i.aT(str, file2.getAbsolutePath());
                for (Map.Entry<String, String> entry : aVar.cSR.entrySet()) {
                    if (entry.getKey().contains("resources.arsc")) {
                        File file5 = new File(file2, "resources.arsc");
                        File file6 = new File(file3, entry.getKey());
                        File file7 = new File(file3, "resources.arsc");
                        if (file7.exists() && !file7.delete()) {
                            throw new Exception("newArscFile delete failed");
                        }
                        if (file5.exists() && file6.exists()) {
                            com.ximalaya.ting.android.patch.d.a.a(file5, file7, file6);
                            String strK = i.K(file7);
                            if (entry.getValue() != null && entry.getValue().equals(strK)) {
                                i.aU(file7.getAbsolutePath(), file5.getAbsolutePath());
                            } else {
                                throw new Exception("resources.arsc merge failed");
                            }
                        }
                    } else {
                        File file8 = new File(file2, entry.getKey());
                        File file9 = new File(file3, entry.getKey());
                        if (file8.exists() && file9.exists()) {
                            i.aU(file9.getAbsolutePath(), file8.getAbsolutePath());
                        } else if (!file8.exists() && file9.exists()) {
                            i.b(file2, entry.getKey(), file9.getAbsolutePath());
                        }
                    }
                }
                i.aV(file2.getAbsolutePath(), file4.getAbsolutePath());
                i.M(file2);
                return true;
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.i(TAG, "createNewResource error : " + e);
                e.printStackTrace();
                throw e;
            }
        } catch (Throwable th) {
            i.M(file2);
            throw th;
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        a(context, str, str2, str3, str4, str5, str6, i, false);
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z) {
        try {
            Intent intent = new Intent(context, (Class<?>) XMPatchService.class);
            intent.putExtra("patch_path_extra", str);
            intent.putExtra("old_apk_path_extra", str2);
            intent.putExtra("patch_compose_dir_name_extra", str3);
            intent.putExtra("patch_version", str4);
            intent.putExtra("dex_file_name_extra", str5);
            intent.putExtra("bundle_version", str6);
            intent.putExtra("clean_unused_dir", z);
            intent.putExtra("use_patch_dir", i);
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static class InnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            try {
                startForeground(XMPatchService.cSN, new Notification());
            } catch (Throwable th) {
                th.printStackTrace();
            }
            stopSelf();
        }

        @Override // android.app.Service
        public void onDestroy() {
            stopForeground(true);
            super.onDestroy();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private a lU(String str) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        a aVar = new a();
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(new File(str, "patch.info")));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                if (line.contains("dex-patch-name") && line.contains("dex-patch-md5")) {
                                    String[] strArrSplit = line.split("&");
                                    String str2 = strArrSplit[0].split("=")[1];
                                    String str3 = strArrSplit[1].split("=")[1];
                                    if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                                        throw new Exception("dex patch info error");
                                    }
                                    com.ximalaya.ting.android.xmutil.d.i(TAG, "dex patch info , dexPatchName= " + str2 + " dexPatchMd5= " + str3);
                                    aVar.cSQ.put(str2, str3);
                                    aVar.hasDexPatch = true;
                                } else if (line.contains("resource-patch-name") && line.contains("resource-patch-md5")) {
                                    String[] strArrSplit2 = line.split("&");
                                    String str4 = strArrSplit2[0].split("=")[1];
                                    String str5 = strArrSplit2[1].split("=")[1];
                                    if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
                                        throw new Exception("resource patch info error");
                                    }
                                    com.ximalaya.ting.android.xmutil.d.i(TAG, "resource patch info , resourcePatchName= " + str4 + " resourcePatchMd5= " + str5);
                                    aVar.cSR.put(str4, str5);
                                    aVar.hasResourcePatch = true;
                                } else if (line.contains("so-patch-name") && line.contains("so-patch-md5")) {
                                    String[] strArrSplit3 = line.split("&");
                                    String str6 = strArrSplit3[0].split("=")[1];
                                    String str7 = strArrSplit3[1].split("=")[1];
                                    if (TextUtils.isEmpty(str6) || TextUtils.isEmpty(str7)) {
                                        throw new Exception("so patch info error");
                                    }
                                    com.ximalaya.ting.android.xmutil.d.i(TAG, "so patch info , soPatchName= " + str6 + " soPatchMd5= " + str7);
                                    aVar.cSS.put(str6, str7);
                                    aVar.hasSoPatch = true;
                                }
                            } else {
                                aVar.isValid = true;
                                bufferedReader.close();
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            aVar.isValid = false;
                            com.ximalaya.ting.android.xmutil.d.i(TAG, "parsePatchFileInfo error " + th);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        return aVar;
    }

    private boolean lV(String str) {
        return i.lS(str);
    }

    private File lN(String str) throws Exception {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new Exception("create " + str + " fail");
    }

    class a {
        public Map<String, String> cSQ = new HashMap();
        public Map<String, String> cSR = new HashMap();
        public Map<String, String> cSS = new HashMap();
        public boolean hasDexPatch;
        public boolean hasResourcePatch;
        public boolean hasSoPatch;
        public boolean isValid;

        a() {
        }
    }
}
