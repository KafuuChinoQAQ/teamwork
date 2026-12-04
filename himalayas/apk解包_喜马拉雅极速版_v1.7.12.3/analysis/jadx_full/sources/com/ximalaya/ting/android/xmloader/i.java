package com.ximalaya.ting.android.xmloader;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.bugly.Bugly;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class i {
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

    public i(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, long j3) {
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

    public static boolean a(File file, i iVar, File file2) throws Exception {
        if (file == null || iVar == null || file2 == null) {
            return false;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        d dVarO = null;
        try {
            try {
                dVarO = d.O(file2);
                boolean zA = a(file, iVar);
                if (dVarO != null) {
                    try {
                        dVarO.close();
                    } catch (IOException unused) {
                    }
                }
                return zA;
            } catch (Throwable th) {
                if (dVarO != null) {
                    try {
                        dVarO.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            throw new Exception("rewritePatchInfoFileWithLock fail", e);
        }
    }

    private static boolean a(File file, i iVar) throws Throwable {
        if (file == null || iVar == null) {
            return false;
        }
        iVar.fingerPrint = Build.FINGERPRINT;
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        int i = 0;
        boolean z = false;
        while (i < 2 && !z) {
            i++;
            Properties properties = new Properties();
            properties.put("bundle_version", iVar.bundleVersion);
            properties.put("patch_version", iVar.patchVersion);
            properties.put("fingerprint", iVar.fingerPrint);
            properties.put("dex_file_size", iVar.dexFileSize + "");
            properties.put("resource_file_size", iVar.resourceFileSize + "");
            properties.put("so_file_size", iVar.soFileSize + "");
            if (iVar.patchSuccess) {
                properties.put("patch_success", "true");
            } else {
                properties.put("patch_success", Bugly.SDK_IS_DEV);
            }
            if (iVar.hasDexPatch) {
                properties.put("has_dex_patch", "true");
            } else {
                properties.put("has_dex_patch", Bugly.SDK_IS_DEV);
            }
            if (iVar.hasResourcePatch) {
                properties.put("has_resource_patch", "true");
            } else {
                properties.put("has_resource_patch", Bugly.SDK_IS_DEV);
            }
            if (iVar.hasSoPatch) {
                properties.put("has_so_patch", "true");
            } else {
                properties.put("has_so_patch", Bugly.SDK_IS_DEV);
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
            i iVarP = P(file);
            z = iVarP != null && iVarP.patchVersion.equals(iVar.patchVersion);
            if (!z) {
                file.delete();
            }
        }
        return z;
    }

    public static i g(File file, File file2) throws Exception {
        d dVarO = null;
        if (file == null || file2 == null) {
            return null;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            try {
                dVarO = d.O(file2);
                i iVarP = P(file);
                if (dVarO != null) {
                    try {
                        dVarO.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return iVarP;
            } catch (Throwable th) {
                if (dVarO != null) {
                    try {
                        dVarO.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            throw new Exception("readAndCheckPropertyWithLock fail", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static i P(File file) throws Throwable {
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
                                property = properties.getProperty("bundle_version", "");
                                property2 = properties.getProperty("patch_version", "");
                                property3 = properties.getProperty("fingerprint", "");
                                str = property;
                                try {
                                    zEqualsIgnoreCase = "true".equalsIgnoreCase(properties.getProperty("patch_success", Bugly.SDK_IS_DEV));
                                    zEqualsIgnoreCase2 = "true".equalsIgnoreCase(properties.getProperty("has_dex_patch", Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase2) {
                                        String property4 = properties.getProperty("dex_file_size", "");
                                        if (!TextUtils.isEmpty(property4)) {
                                            try {
                                                j = Long.parseLong(property4);
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                    zEqualsIgnoreCase3 = "true".equalsIgnoreCase(properties.getProperty("has_resource_patch", Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase3) {
                                        String property5 = properties.getProperty("resource_file_size", "");
                                        if (!TextUtils.isEmpty(property5)) {
                                            try {
                                                j2 = Long.parseLong(property5);
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                    }
                                    zEqualsIgnoreCase4 = "true".equalsIgnoreCase(properties.getProperty("has_so_patch", Bugly.SDK_IS_DEV));
                                    if (zEqualsIgnoreCase4) {
                                        String property6 = properties.getProperty("so_file_size", "");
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
            return new i(property, property2, property3, zEqualsIgnoreCase, zEqualsIgnoreCase2, zEqualsIgnoreCase3, zEqualsIgnoreCase4, j, j2, j3);
        }
        return null;
    }
}
