package com.ximalaya.ting.android.patch;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ximalaya.ting.android.patch.model.BundleModel;
import com.ximalaya.ting.android.patch.model.XMPatchInfo;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a cSE;
    private File cSF;
    private File cSG;
    private File cSH;
    private Context mContext;

    private a(Context context) {
        this.mContext = context;
        this.cSF = this.mContext.getDir("bundle_dir", 0);
        this.cSG = this.mContext.getDir("dex", 0);
        this.cSH = this.mContext.getDir("bundle_download", 0);
    }

    public static a ft(Context context) {
        if (cSE == null) {
            synchronized (a.class) {
                if (cSE == null) {
                    cSE = new a(context);
                }
            }
        }
        return cSE;
    }

    public void a(BundleModel bundleModel) {
        if (bundleModel == null || !TextUtils.isEmpty(bundleModel.patchSoFilePath)) {
            return;
        }
        File file = new File(this.cSH.getAbsolutePath() + File.separator + bundleModel.bundleName);
        if (!file.exists()) {
            file.mkdir();
        }
        bundleModel.downloadDirectory = file.getAbsolutePath();
        bundleModel.dexRootDir = this.cSG.getAbsolutePath() + File.separator + bundleModel.bundleName;
        File file2 = new File(bundleModel.dexRootDir);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        bundleModel.originApkPath = this.mContext.getApplicationInfo().sourceDir;
        bundleModel.dexFilePath = bundleModel.originApkPath;
        bundleModel.optimizedDirectory = file2.getAbsolutePath() + File.separator + "origin/oat";
        File file3 = new File(bundleModel.optimizedDirectory);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundleModel.resourceFilePath = bundleModel.originApkPath;
        bundleModel.libraryPath = file2.getAbsoluteFile() + File.separator + "origin" + File.separator + "lib";
        File file4 = new File(bundleModel.libraryPath);
        if (!file4.exists()) {
            file4.mkdirs();
        }
        bundleModel.soFilePath = this.cSF.getAbsolutePath() + File.separator + bundleModel.soFileName;
        bundleModel.patchSoFilePath = this.cSF.getAbsolutePath() + File.separator + bundleModel.patchBundleName;
        bundleModel.patchDexFilePath = file2.getAbsolutePath() + File.separator + bundleModel.patchBundleName;
        try {
            File fileLN = lN(file2.getAbsolutePath() + File.separator + com.umeng.commonsdk.proguard.e.al);
            File fileLN2 = lN(file2.getAbsolutePath() + File.separator + com.ximalaya.ting.android.host.manager.a.b.TAG);
            XMPatchInfo andCheckPropertyWithLock = XMPatchInfo.readAndCheckPropertyWithLock(new File(fileLN.getAbsolutePath() + File.separator + "patch.info"), new File(fileLN.getAbsolutePath() + File.separator + "lock"));
            boolean zCheckPatchDirIsValid = XMPatchInfo.checkPatchDirIsValid(bundleModel.version, andCheckPropertyWithLock, fileLN);
            XMPatchInfo andCheckPropertyWithLock2 = XMPatchInfo.readAndCheckPropertyWithLock(new File(fileLN2.getAbsolutePath() + File.separator + "patch.info"), new File(fileLN2.getAbsolutePath() + File.separator + "lock"));
            boolean zCheckPatchDirIsValid2 = XMPatchInfo.checkPatchDirIsValid(bundleModel.version, andCheckPropertyWithLock2, fileLN2);
            if (!com.ximalaya.ting.android.xmutil.g.isMainProcess(this.mContext)) {
                String string = this.mContext.getSharedPreferences("plugin_share_file", 4).getString(g.lP(bundleModel.bundleName), "");
                if (!TextUtils.isEmpty(string)) {
                    if (zCheckPatchDirIsValid && string.equals(andCheckPropertyWithLock.patchVersion)) {
                        bundleModel.usePatchDir = 1;
                        a(com.umeng.commonsdk.proguard.e.al, andCheckPropertyWithLock, bundleModel);
                    } else if (zCheckPatchDirIsValid2 && string.equals(andCheckPropertyWithLock2.patchVersion)) {
                        bundleModel.usePatchDir = 2;
                        a(com.ximalaya.ting.android.host.manager.a.b.TAG, andCheckPropertyWithLock2, bundleModel);
                    }
                }
            } else if (zCheckPatchDirIsValid && zCheckPatchDirIsValid2) {
                com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", " a dir & b dir all valid");
                if (i.aS(andCheckPropertyWithLock.patchVersion, andCheckPropertyWithLock2.patchVersion) == 3) {
                    com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "a dir & b dir all valid -> load a dir");
                    a(com.umeng.commonsdk.proguard.e.al, andCheckPropertyWithLock, bundleModel);
                    bundleModel.usePatchDir = 1;
                    a(bundleModel, andCheckPropertyWithLock);
                } else {
                    com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "a dir & b dir all valid -> load b dir");
                    a(com.ximalaya.ting.android.host.manager.a.b.TAG, andCheckPropertyWithLock2, bundleModel);
                    bundleModel.usePatchDir = 2;
                    a(bundleModel, andCheckPropertyWithLock2);
                }
            } else if (zCheckPatchDirIsValid) {
                com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "load a dir");
                a(com.umeng.commonsdk.proguard.e.al, andCheckPropertyWithLock, bundleModel);
                bundleModel.usePatchDir = 1;
                a(bundleModel, andCheckPropertyWithLock);
            } else if (zCheckPatchDirIsValid2) {
                com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "load b dir");
                a(com.ximalaya.ting.android.host.manager.a.b.TAG, andCheckPropertyWithLock2, bundleModel);
                bundleModel.usePatchDir = 2;
                a(bundleModel, andCheckPropertyWithLock2);
            } else {
                bundleModel.usePatchDir = 0;
                com.ximalaya.ting.android.xmutil.d.e("BundleFileManager", "a dir & b dir all not valid");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(BundleModel bundleModel, XMPatchInfo xMPatchInfo) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("plugin_share_file", 4);
        String string = sharedPreferences.getString(g.lP(bundleModel.bundleName), "");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(g.lP(bundleModel.bundleName), xMPatchInfo.patchVersion);
        editorEdit.putInt(g.lQ(bundleModel.bundleName), 3);
        editorEdit.apply();
        if (!TextUtils.isEmpty(string) && !string.equals(xMPatchInfo.patchVersion)) {
            com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "oldVersion not equal newVersion");
            i.fu(this.mContext);
        } else {
            com.ximalaya.ting.android.xmutil.d.i("BundleFileManager", "oldVersion equal newVersion");
        }
    }

    private void a(String str, XMPatchInfo xMPatchInfo, BundleModel bundleModel) {
        bundleModel.xmPatchInfo = xMPatchInfo;
        File file = new File(this.cSG.getAbsolutePath() + File.separator + bundleModel.bundleName);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (xMPatchInfo.hasDexPatch) {
            bundleModel.dexFilePath = file.getAbsolutePath() + File.separator + str + File.separator + "dex.apk";
            bundleModel.optimizedDirectory = file.getAbsolutePath() + File.separator + str + File.separator + "oat";
        }
        if (xMPatchInfo.hasResourcePatch) {
            bundleModel.resourceFilePath = file.getAbsolutePath() + File.separator + str + File.separator + "newResource.apk";
        }
        if (xMPatchInfo.hasSoPatch) {
            bundleModel.libraryPath = file.getAbsolutePath() + File.separator + str + File.separator + "lib";
        }
    }

    private File lN(String str) throws Exception {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new Exception("create " + str + " fail");
    }
}
