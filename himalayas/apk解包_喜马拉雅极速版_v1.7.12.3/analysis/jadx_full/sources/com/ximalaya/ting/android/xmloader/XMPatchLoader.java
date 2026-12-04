package com.ximalaya.ting.android.xmloader;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class XMPatchLoader {
    private static final String INTENT_ERROR_INFO = "intent_return_exception";
    private static final String INTENT_LOAD_PATCH_VERSION = "intent_load_patch_version";
    private static final String INTENT_RETURN_CODE = "intent_return_code";
    private static final int LOAD_ERROR = -1;
    private static final int LOAD_OK = 0;
    private static final String TAG = "XMPatchLoader";
    private static final String USE_PATCH_DIR = "use_patch_dir";
    private String versionName;

    public Intent loadPatch(LoaderApplication loaderApplication) {
        File file;
        File file2;
        i iVarG;
        boolean zCheckPatchDirIsValid;
        File file3;
        i iVarG2;
        boolean zCheckPatchDirIsValid2;
        File file4;
        int i;
        c.i(TAG, "XMPatchLoader start loadPatch");
        if (k.fz(loaderApplication)) {
            checkRevert(loaderApplication);
        }
        Intent intent = new Intent();
        try {
            try {
                this.versionName = loaderApplication.getPackageManager().getPackageInfo(loaderApplication.getPackageName(), 0).versionName;
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (TextUtils.isEmpty(this.versionName)) {
                Log.e(TAG, "versionName is null");
                intent.putExtra(INTENT_RETURN_CODE, -1);
                intent.putExtra(INTENT_ERROR_INFO, "versionName is null");
                return intent;
            }
            PathClassLoader pathClassLoader = (PathClassLoader) loaderApplication.getClassLoader();
            if (pathClassLoader == null) {
                Log.e(TAG, "classloader is null");
                intent.putExtra(INTENT_RETURN_CODE, -1);
                intent.putExtra(INTENT_ERROR_INFO, "classloader is null");
                return intent;
            }
            File file5 = new File(loaderApplication.getDir("dex", 0), "dispatch_bundle");
            if (!file5.exists()) {
                Log.e(TAG, "hostPatchDir not exit");
                intent.putExtra(INTENT_RETURN_CODE, -1);
                intent.putExtra(INTENT_ERROR_INFO, "hostPatchDir not exit");
                return intent;
            }
            File file6 = new File(file5.getAbsolutePath() + File.separator + com.umeng.commonsdk.proguard.e.al);
            File file7 = new File(file5.getAbsolutePath() + File.separator + com.ximalaya.ting.android.host.manager.a.b.TAG);
            File file8 = null;
            if (file6.exists()) {
                file = new File(file6.getAbsolutePath() + File.separator + "patch.info");
                file2 = new File(file6.getAbsolutePath() + File.separator + "lock");
                iVarG = i.g(file, file2);
                zCheckPatchDirIsValid = checkPatchDirIsValid(this.versionName, iVarG, file6);
            } else {
                file = null;
                file2 = null;
                iVarG = null;
                zCheckPatchDirIsValid = false;
            }
            if (file7.exists()) {
                file8 = new File(file7.getAbsolutePath() + File.separator + "patch.info");
                file3 = new File(file7.getAbsolutePath() + File.separator + "lock");
                iVarG2 = i.g(file8, file3);
                zCheckPatchDirIsValid2 = checkPatchDirIsValid(this.versionName, iVarG2, file7);
            } else {
                file3 = null;
                iVarG2 = null;
                zCheckPatchDirIsValid2 = false;
            }
            int i2 = 2;
            if (zCheckPatchDirIsValid && zCheckPatchDirIsValid2) {
                c.i(TAG, " a dir & b dir all valid");
                if (k.aS(iVarG.patchVersion, iVarG2.patchVersion) == 3) {
                    c.i(TAG, "a dir & b dir all valid -> load a dir");
                    iVarG2 = iVarG;
                    i2 = 1;
                } else {
                    c.i(TAG, "a dir & b dir all valid -> load b dir");
                    file6 = file7;
                    file = file8;
                    file2 = file3;
                }
                file4 = file;
                file3 = file2;
                i = i2;
            } else if (zCheckPatchDirIsValid) {
                c.i(TAG, "load a dir");
                file4 = file;
                file3 = file2;
                iVarG2 = iVarG;
                i = 1;
            } else if (zCheckPatchDirIsValid2) {
                c.i(TAG, "load b dir");
                file6 = file7;
                file4 = file8;
                i = 2;
            } else {
                c.e(TAG, "a dir & b dir all not valid");
                intent.putExtra(INTENT_RETURN_CODE, -1);
                intent.putExtra(INTENT_ERROR_INFO, "a dir & b dir all not valid");
                return intent;
            }
            if (!k.fz(loaderApplication)) {
                SharedPreferences sharedPreferences = loaderApplication.getSharedPreferences("host_patch_file", 4);
                String string = sharedPreferences.getString("patch_version", "");
                boolean z = sharedPreferences.getBoolean("patch_load_success", false);
                if (TextUtils.isEmpty(string)) {
                    c.i(TAG, "mainProcessSavePatchVersion is null");
                    intent.putExtra(INTENT_RETURN_CODE, -1);
                    intent.putExtra(INTENT_ERROR_INFO, "mainProcessSavePatchVersion is null");
                    return intent;
                }
                if (!string.equals(iVarG2.patchVersion)) {
                    c.i(TAG, "mainProcessSavePatchVersion not equal xmPatchInfo.patchVersion");
                    intent.putExtra(INTENT_RETURN_CODE, -1);
                    intent.putExtra(INTENT_ERROR_INFO, "mainProcessSavePatchVersion not equal xmPatchInfo.patchVersion");
                    return intent;
                }
                if (!z) {
                    c.i(TAG, "mainProcessSave loadSuccess is false");
                    intent.putExtra(INTENT_RETURN_CODE, -1);
                    intent.putExtra(INTENT_ERROR_INFO, "mainProcessSave loadSuccess is false");
                    return intent;
                }
            }
            if (!checkSafeModeCount(loaderApplication)) {
                intent.putExtra(INTENT_RETURN_CODE, -1);
                intent.putExtra(INTENT_ERROR_INFO, "checkSafeModeCount is false");
                return intent;
            }
            if (iVarG2.hasDexPatch) {
                File file9 = new File(file6, "dex");
                File file10 = new File(file6, "oat");
                long jCurrentTimeMillis = System.currentTimeMillis();
                loadDex(loaderApplication, pathClassLoader, file9, file10, iVarG2, file4, file3);
                c.i(TAG, "load dex time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (iVarG2.hasResourcePatch) {
                File file11 = new File(file6, "newResource.apk");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                j.fy(loaderApplication);
                loadResource(loaderApplication, file11);
                c.i(TAG, "load resource time : " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            }
            if (k.fz(loaderApplication)) {
                SharedPreferences sharedPreferences2 = loaderApplication.getSharedPreferences("host_patch_file", 4);
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                String string2 = sharedPreferences2.getString("patch_version", "");
                if (!TextUtils.isEmpty(string2) && !string2.equals(iVarG2.patchVersion)) {
                    c.i(TAG, "oldVersion not equal newVersion");
                    k.fu(loaderApplication);
                } else {
                    c.i(TAG, "oldVersion equal newVersion");
                }
                editorEdit.putBoolean("patch_load_success", true);
                editorEdit.putString("patch_version", iVarG2.patchVersion);
                editorEdit.commit();
            }
            intent.putExtra(INTENT_LOAD_PATCH_VERSION, iVarG2.patchVersion);
            intent.putExtra(INTENT_RETURN_CODE, 0);
            intent.putExtra(USE_PATCH_DIR, i);
            c.i(TAG, "load patch success " + iVarG2.patchVersion);
            return intent;
        } catch (Throwable th) {
            c.e(TAG, "loadPatch error : " + th);
            SharedPreferences.Editor editorEdit2 = loaderApplication.getSharedPreferences("host_patch_file", 4).edit();
            editorEdit2.putBoolean("patch_load_success", false);
            editorEdit2.commit();
            intent.putExtra(INTENT_RETURN_CODE, -1);
            intent.putExtra(INTENT_ERROR_INFO, th + "");
            th.printStackTrace();
        }
    }

    private void checkRevert(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("plugin_share_file", 4);
        boolean z = false;
        if (sharedPreferences.getBoolean(g.mC("dispatch_bundle"), false) && doRevertDispatchBundlePluginPatch(context)) {
            sharedPreferences.edit().putBoolean(g.mC("dispatch_bundle"), false).apply();
            z = true;
        }
        if (z) {
            k.fu(context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c A[Catch: Exception -> 0x013c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x013c, blocks: (B:46:0x012c, B:53:0x0138), top: B:70:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00d9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.ximalaya.ting.android.xmloader.d] */
    private boolean doRevertDispatchBundlePluginPatch(Context context) throws Throwable {
        File file;
        d dVarO;
        File file2 = new File(context.getDir("dex", 0), "dispatch_bundle");
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(file2.getAbsolutePath() + File.separator + com.umeng.commonsdk.proguard.e.al);
        File file4 = new File(file2.getAbsolutePath() + File.separator + com.ximalaya.ting.android.host.manager.a.b.TAG);
        d dVarO2 = null;
        if (file3.exists()) {
            File file5 = new File(file3.getAbsolutePath() + File.separator + "patch.info");
            ?? r6 = file3.getAbsolutePath() + File.separator + "lock";
            try {
                try {
                    try {
                        dVarO = d.O(new File((String) r6));
                        try {
                            if (file5.exists() && file5.exists()) {
                                file5.delete();
                            }
                            if (dVarO != null) {
                                dVarO.close();
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (dVarO != null) {
                                dVarO.close();
                            }
                            if (file4.exists()) {
                                return true;
                            }
                            file = new File(file4.getAbsoluteFile() + File.separator + "patch.info");
                            try {
                                try {
                                    try {
                                        dVarO2 = d.O(new File(file4.getAbsoluteFile() + File.separator + "lock"));
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                        if (dVarO2 != null) {
                                            return true;
                                        }
                                        dVarO2.close();
                                        return true;
                                    } catch (Throwable th) {
                                        if (dVarO2 != null) {
                                            try {
                                                dVarO2.close();
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                    if (dVarO2 == null) {
                                        return true;
                                    }
                                    dVarO2.close();
                                }
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                return true;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (r6 != 0) {
                            try {
                                r6.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    dVarO = null;
                } catch (Throwable th3) {
                    th = th3;
                    r6 = 0;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        if (file4.exists()) {
            return true;
        }
        file = new File(file4.getAbsoluteFile() + File.separator + "patch.info");
        dVarO2 = d.O(new File(file4.getAbsoluteFile() + File.separator + "lock"));
        if (file.exists() && file.exists()) {
            file.delete();
        }
        if (dVarO2 != null) {
            return true;
        }
        dVarO2.close();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getIndexByName(String str) {
        if (str.equals("classes.dex")) {
            return 0;
        }
        try {
            return Integer.parseInt(str.substring(7, str.indexOf(".")));
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private void loadDex(Application application, PathClassLoader pathClassLoader, File file, File file2, i iVar, File file3, File file4) throws Exception {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (File file5 : file.listFiles()) {
            if (file5.exists() && !file5.isDirectory() && file5.getName().endsWith("dex")) {
                c.i(TAG, "dex file to load: " + file5.getName());
                arrayList.add(file5);
            }
        }
        Collections.sort(arrayList, new Comparator<File>() { // from class: com.ximalaya.ting.android.xmloader.XMPatchLoader.1
            @Override // java.util.Comparator
            public int compare(File file6, File file7) {
                return XMPatchLoader.this.getIndexByName(file6.getName()) - XMPatchLoader.this.getIndexByName(file7.getName());
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c.i(TAG, "dex file after sort: " + ((File) it.next()).getName());
        }
        if (k.arT() && k.mD(iVar.fingerPrint) && Build.VERSION.SDK_INT >= 21 && !k.arU()) {
            z = true;
        }
        if (z) {
            c.i(TAG, "isSystemOTA true");
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                b.bf(((File) it2.next()).getAbsolutePath(), file2.getAbsolutePath());
            }
            try {
                i.a(file3, iVar, file4);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        h.a(application, pathClassLoader, file2, arrayList);
    }

    private void loadResource(Application application, File file) throws Throwable {
        j.aM(application, file.getAbsolutePath());
    }

    @SuppressLint({"ApplySharedPref"})
    private boolean checkSafeModeCount(LoaderApplication loaderApplication) {
        SharedPreferences sharedPreferences = loaderApplication.getSharedPreferences("xm_own_config_" + k.getProcessName(loaderApplication), 0);
        int i = sharedPreferences.getInt("safe_mode_count", 0) + 1;
        if (i >= 3) {
            sharedPreferences.edit().putInt("safe_mode_count", 0).commit();
            c.i(TAG, "loader crash reach XM_SAFE_MODE_MAX_COUNT");
            return false;
        }
        loaderApplication.setUseSafeMode(true);
        sharedPreferences.edit().putInt("safe_mode_count", i).commit();
        return true;
    }

    private boolean checkPatchDirIsValid(String str, i iVar, File file) {
        if (iVar == null) {
            return false;
        }
        try {
            if (!iVar.patchSuccess) {
                return false;
            }
            String str2 = iVar.bundleVersion;
            if (!TextUtils.isEmpty(str2) && str.equals(str2)) {
                boolean z = true;
                if (iVar.hasDexPatch) {
                    if (iVar.dexFileSize == 0) {
                        z = false;
                    } else {
                        File file2 = new File(file, "dex");
                        if (file2.exists()) {
                            long jN = k.N(file2);
                            if (jN == 0 || jN != iVar.dexFileSize) {
                                c.i(TAG, "dexSize != xmPatchInfo.dexFileSize");
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                if (iVar.hasResourcePatch && (iVar.resourceFileSize == 0 || new File(file, "newResource.apk").length() != iVar.resourceFileSize)) {
                    z = false;
                }
                if (!iVar.hasSoPatch) {
                    return z;
                }
                if (iVar.soFileSize == 0) {
                    return false;
                }
                File file3 = new File(file, "lib");
                if (!file3.exists()) {
                    return false;
                }
                long totalSizeOfFilesInDir = k.getTotalSizeOfFilesInDir(file3);
                if (totalSizeOfFilesInDir == 0 || totalSizeOfFilesInDir != iVar.soFileSize) {
                    return false;
                }
                return z;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
