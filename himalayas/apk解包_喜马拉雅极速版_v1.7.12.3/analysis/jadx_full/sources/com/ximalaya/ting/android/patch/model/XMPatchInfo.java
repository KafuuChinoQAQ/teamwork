package com.ximalaya.ting.android.patch.model;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.patch.f;
import com.ximalaya.ting.android.patch.i;
import com.ximalaya.ting.android.xmutil.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public class XMPatchInfo {
    private static final String BUNDLE_VERSION = "bundle_version";
    private static final String DEX_FILE_SIZE = "dex_file_size";
    private static final String FINGER_PRINT = "fingerprint";
    private static final String HAS_DEX_PATCH = "has_dex_patch";
    private static final String HAS_RESOURCE_PATCH = "has_resource_patch";
    private static final String HAS_SO_PATCH = "has_so_patch";
    private static final String PATCH_SUCCESS = "patch_success";
    private static final String PATCH_VERSION = "patch_version";
    private static final String RESOURCE_FILE_SIZE = "resource_file_size";
    private static final String SO_FILE_SIZE = "so_file_size";
    private static final String TAG = "XMPatchInfo";
    public String bundleVersion;
    public long dexFileSize;
    public String fingerPrint;
    public boolean hasDexPatch;
    public boolean hasResourcePatch;
    public boolean hasSoPatch;
    public boolean patchSuccess;
    public String patchVersion;
    public long resourceFileSize;
    public long soFileSize;

    public XMPatchInfo(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, long j3) {
        this.bundleVersion = str;
        this.patchVersion = str2;
        this.fingerPrint = str3;
        this.patchSuccess = z;
        this.hasDexPatch = z2;
        this.hasResourcePatch = z3;
        this.hasSoPatch = z4;
        this.dexFileSize = j;
        this.resourceFileSize = j2;
        this.soFileSize = j3;
    }

    public static boolean writePatchInfoWithLock(File file, XMPatchInfo xMPatchInfo, File file2) throws Exception {
        if (file == null || xMPatchInfo == null || file2 == null) {
            return false;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        f fVarJ = null;
        try {
            try {
                fVarJ = f.J(file2);
                boolean zRewritePatchInfoFile = rewritePatchInfoFile(file, xMPatchInfo);
                if (fVarJ != null) {
                    try {
                        fVarJ.close();
                    } catch (IOException unused) {
                    }
                }
                return zRewritePatchInfoFile;
            } catch (Throwable th) {
                if (fVarJ != null) {
                    try {
                        fVarJ.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            throw new Exception("rewritePatchInfoFileWithLock fail", e);
        }
    }

    private static boolean rewritePatchInfoFile(File file, XMPatchInfo xMPatchInfo) throws Throwable {
        if (file == null || xMPatchInfo == null) {
            return false;
        }
        xMPatchInfo.fingerPrint = Build.FINGERPRINT;
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        int i = 0;
        boolean z = false;
        while (i < 2 && !z) {
            i++;
            Properties properties = new Properties();
            properties.put(BUNDLE_VERSION, xMPatchInfo.bundleVersion);
            properties.put(PATCH_VERSION, xMPatchInfo.patchVersion);
            properties.put(FINGER_PRINT, xMPatchInfo.fingerPrint);
            properties.put(DEX_FILE_SIZE, xMPatchInfo.dexFileSize + "");
            properties.put(RESOURCE_FILE_SIZE, xMPatchInfo.resourceFileSize + "");
            properties.put(SO_FILE_SIZE, xMPatchInfo.soFileSize + "");
            if (xMPatchInfo.patchSuccess) {
                properties.put(PATCH_SUCCESS, "true");
            } else {
                properties.put(PATCH_SUCCESS, Bugly.SDK_IS_DEV);
            }
            if (xMPatchInfo.hasDexPatch) {
                properties.put(HAS_DEX_PATCH, "true");
            } else {
                properties.put(HAS_DEX_PATCH, Bugly.SDK_IS_DEV);
            }
            if (xMPatchInfo.hasResourcePatch) {
                properties.put(HAS_RESOURCE_PATCH, "true");
            } else {
                properties.put(HAS_RESOURCE_PATCH, Bugly.SDK_IS_DEV);
            }
            if (xMPatchInfo.hasSoPatch) {
                properties.put(HAS_SO_PATCH, "true");
            } else {
                properties.put(HAS_SO_PATCH, Bugly.SDK_IS_DEV);
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                    try {
                        properties.store(fileOutputStream2, "");
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
            }
            XMPatchInfo andCheckProperty = readAndCheckProperty(file);
            z = andCheckProperty != null && andCheckProperty.patchVersion.equals(xMPatchInfo.patchVersion);
            if (!z) {
                file.delete();
            }
        }
        return z;
    }

    public static XMPatchInfo readAndCheckPropertyWithLock(File file, File file2) throws Exception {
        f fVarJ = null;
        if (file == null || file2 == null || !file.exists()) {
            return null;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            try {
                fVarJ = f.J(file2);
                XMPatchInfo andCheckProperty = readAndCheckProperty(file);
                if (fVarJ != null) {
                    try {
                        fVarJ.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return andCheckProperty;
            } catch (Exception e2) {
                throw new Exception("readAndCheckPropertyWithLock fail", e2);
            }
        } catch (Throwable th) {
            if (fVarJ != null) {
                try {
                    fVarJ.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static XMPatchInfo readAndCheckProperty(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        int i;
        String str;
        Exception exc;
        int i2 = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = false;
        String property = null;
        String property2 = null;
        String property3 = null;
        boolean zEqualsIgnoreCase = false;
        boolean zEqualsIgnoreCase2 = false;
        boolean zEqualsIgnoreCase3 = false;
        boolean zEqualsIgnoreCase4 = false;
        while (i2 < 2 && !z) {
            int i3 = i2 + 1;
            Properties properties = new Properties();
            try {
                try {
                    i = i3;
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            try {
                                properties.load(fileInputStream);
                                property = properties.getProperty(BUNDLE_VERSION, "");
                                property2 = properties.getProperty(PATCH_VERSION, "");
                                property3 = properties.getProperty(FINGER_PRINT, "");
                                str = property;
                                try {
                                    zEqualsIgnoreCase = "true".equalsIgnoreCase(properties.getProperty(PATCH_SUCCESS, Bugly.SDK_IS_DEV));
                                    zEqualsIgnoreCase2 = "true".equalsIgnoreCase(properties.getProperty(HAS_DEX_PATCH, Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase2) {
                                        String property4 = properties.getProperty(DEX_FILE_SIZE, "");
                                        if (!TextUtils.isEmpty(property4)) {
                                            try {
                                                j = Long.parseLong(property4);
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                    zEqualsIgnoreCase3 = "true".equalsIgnoreCase(properties.getProperty(HAS_RESOURCE_PATCH, Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase3) {
                                        String property5 = properties.getProperty(RESOURCE_FILE_SIZE, "");
                                        if (!TextUtils.isEmpty(property5)) {
                                            try {
                                                j2 = Long.parseLong(property5);
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                    }
                                    zEqualsIgnoreCase4 = "true".equalsIgnoreCase(properties.getProperty(HAS_SO_PATCH, Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase4) {
                                        String property6 = properties.getProperty(SO_FILE_SIZE, "");
                                        if (!TextUtils.isEmpty(property6)) {
                                            try {
                                                j3 = Long.parseLong(property6);
                                            } catch (Exception e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                    }
                                    try {
                                        fileInputStream.close();
                                    } catch (Exception e4) {
                                        exc = e4;
                                        exc.printStackTrace();
                                    }
                                } catch (IOException e5) {
                                    e = e5;
                                    e.printStackTrace();
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Exception e6) {
                                            exc = e6;
                                            exc.printStackTrace();
                                        }
                                    }
                                }
                            } catch (IOException e7) {
                                e = e7;
                                str = property;
                            }
                            property = str;
                            if (!TextUtils.isEmpty(property2)) {
                                z = true;
                            }
                            i2 = i;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                    throw th;
                                } catch (Exception e8) {
                                    e8.printStackTrace();
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e9) {
                        e = e9;
                        str = property;
                        fileInputStream = null;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        property = str;
                        if (!TextUtils.isEmpty(property2)) {
                            z = true;
                        }
                        i2 = i;
                    }
                } catch (IOException e10) {
                    e = e10;
                    i = i3;
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        if (z) {
            return new XMPatchInfo(property, property2, property3, zEqualsIgnoreCase, zEqualsIgnoreCase2, zEqualsIgnoreCase3, zEqualsIgnoreCase4, j, j2, j3);
        }
        return null;
    }

    public static boolean checkPatchDirIsValid(String str, XMPatchInfo xMPatchInfo, File file) {
        if (xMPatchInfo == null) {
            return false;
        }
        try {
            if (!TextUtils.isEmpty(str) && xMPatchInfo.patchSuccess) {
                String str2 = xMPatchInfo.bundleVersion;
                if (!TextUtils.isEmpty(str2) && str.equals(str2)) {
                    boolean z = true;
                    if (xMPatchInfo.hasDexPatch) {
                        if (xMPatchInfo.dexFileSize == 0) {
                            z = false;
                        } else {
                            File file2 = new File(file, "dex.apk");
                            File file3 = new File(file, "dex");
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length == 0 || length != xMPatchInfo.dexFileSize) {
                                    d.i(TAG, "dexSize != xmPatchInfo.dexFileSize");
                                    z = false;
                                }
                            } else if (file3.exists()) {
                                long jN = i.N(file3);
                                if (jN == 0 || jN != xMPatchInfo.dexFileSize) {
                                    d.i(TAG, "dexSize != xmPatchInfo.dexFileSize");
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (xMPatchInfo.hasResourcePatch) {
                        if (xMPatchInfo.resourceFileSize == 0) {
                            z = false;
                        } else if (new File(file, "newResource.apk").length() != xMPatchInfo.resourceFileSize) {
                            Log.i(TAG, "resourceFile.length() != xmPatchInfo.resourceFileSize");
                            z = false;
                        }
                    }
                    if (!xMPatchInfo.hasSoPatch) {
                        return z;
                    }
                    if (xMPatchInfo.soFileSize == 0) {
                        return false;
                    }
                    File file4 = new File(file, "lib");
                    if (!file4.exists()) {
                        return false;
                    }
                    long totalSizeOfFilesInDir = i.getTotalSizeOfFilesInDir(file4);
                    if (totalSizeOfFilesInDir != 0 && totalSizeOfFilesInDir == xMPatchInfo.soFileSize) {
                        return z;
                    }
                    Log.i(TAG, "soFileDirSize != xmPatchInfo.soFileSize");
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
