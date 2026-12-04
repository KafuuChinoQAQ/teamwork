package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.libwebp;
import com.tencent.smtt.utils.TbsLog;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3764b;
    private String c;
    private String[] d;
    private DexLoader e;
    private String f;
    private String g = null;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public bn(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        boolean tbsCoreSandboxModeEnable;
        boolean zEquals;
        this.f3763a = null;
        this.f3764b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = "TbsDexOpt";
        TbsLog.i("TbsWizard", "construction start...");
        if (context == null || ((context2 == null && TbsShareManager.getHostCorePathAppDefined() == null) || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0)) {
            throw new Exception("TbsWizard paramter error:-1callerContext:" + context + "hostcontext" + context2 + "isEmpty" + TextUtils.isEmpty(str) + "dexfileList" + strArr);
        }
        this.f3763a = context.getApplicationContext();
        if (context2.getApplicationContext() != null) {
            this.f3764b = context2.getApplicationContext();
        } else {
            this.f3764b = context2;
        }
        this.c = str;
        this.d = strArr;
        this.f = str2;
        for (int i = 0; i < this.d.length; i++) {
            TbsLog.i("TbsWizard", "#2 mDexFileList[" + i + "]: " + this.d[i]);
        }
        TbsLog.i("TbsWizard", "new DexLoader #2 libraryPath is " + str3 + " mCallerAppContext is " + this.f3763a + " dexOutPutDir is " + str2);
        this.e = new DexLoader(str3, this.f3763a, this.d, str2, QbSdk.n);
        System.currentTimeMillis();
        a(context);
        libwebp.loadWepLibraryIfNeed(context2, this.c);
        if ("com.nd.android.pandahome2".equals(this.f3763a.getApplicationInfo().packageName)) {
            this.e.invokeStaticMethod("com.tencent.tbs.common.beacon.X5CoreBeaconUploader", "getInstance", new Class[]{Context.class}, this.f3763a);
        }
        if (QbSdk.n != null) {
            try {
                tbsCoreSandboxModeEnable = TbsPVConfig.getInstance(this.f3763a).getTbsCoreSandboxModeEnable();
            } catch (Throwable unused) {
                tbsCoreSandboxModeEnable = false;
            }
            try {
                zEquals = "true".equals(String.valueOf(QbSdk.n.get(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX)));
            } catch (Throwable th) {
                th.printStackTrace();
                zEquals = false;
            }
            QbSdk.n.put(TbsCoreSettings.TBS_SETTINGS_USE_SANDBOX, Boolean.valueOf(tbsCoreSandboxModeEnable && zEquals));
            this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.n);
        }
        int iB = b(context);
        if (iB >= 0) {
            TbsLog.i("TbsWizard", "construction end...");
            return;
        }
        throw new Exception("TbsWizard init error: " + iB + "; msg: " + this.g);
    }

    private int b(Context context) {
        Object objInvokeStaticMethod;
        int iIntValue;
        String str;
        if (this.f3764b != null || TbsShareManager.getHostCorePathAppDefined() == null) {
            TbsLog.i("TbsWizard", "initTesRuntimeEnvironment callerContext is " + context + " mHostContext is " + this.f3764b + " mDexLoader is " + this.e + " mtbsInstallLocation is " + this.c + " mDexOptPath is " + this.f);
            objInvokeStaticMethod = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class}, context, this.f3764b, this.e, this.c, this.f, TbsConfig.TBS_SDK_VERSIONNAME, 43646, QbSdk.a());
        } else {
            objInvokeStaticMethod = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class, String.class, Integer.TYPE, String.class, String.class}, context, this.f3764b, this.e, this.c, this.f, TbsConfig.TBS_SDK_VERSIONNAME, 43646, QbSdk.a(), TbsShareManager.getHostCorePathAppDefined());
        }
        if (objInvokeStaticMethod == null) {
            c();
            d();
            DexLoader dexLoader = this.e;
            objInvokeStaticMethod = dexLoader.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTesRuntimeEnvironment", new Class[]{Context.class, Context.class, DexLoader.class, String.class, String.class}, context, this.f3764b, dexLoader, this.c, this.f);
        }
        if (objInvokeStaticMethod == null) {
            iIntValue = -3;
        } else if (objInvokeStaticMethod instanceof Integer) {
            iIntValue = ((Integer) objInvokeStaticMethod).intValue();
        } else if (objInvokeStaticMethod instanceof Throwable) {
            TbsCoreLoadStat.getInstance().a(this.f3763a, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, (Throwable) objInvokeStaticMethod);
            iIntValue = -5;
        } else {
            iIntValue = -4;
        }
        if (iIntValue < 0) {
            Object objInvokeStaticMethod2 = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
            if (objInvokeStaticMethod2 instanceof Throwable) {
                Throwable th = (Throwable) objInvokeStaticMethod2;
                this.g = "#" + th.getMessage() + "; cause: " + th.getCause() + "; th: " + th;
            }
            str = objInvokeStaticMethod2 instanceof String ? (String) objInvokeStaticMethod2 : null;
            return iIntValue;
        }
        this.g = str;
        return iIntValue;
    }

    private void c() {
        this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "setTesSdkVersionName", new Class[]{String.class}, TbsConfig.TBS_SDK_VERSIONNAME);
    }

    private void d() {
        this.e.setStaticField("com.tencent.tbs.tbsshell.TBSShell", "VERSION", 43646);
    }

    public String a() {
        String str = null;
        Object objInvokeStaticMethod = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "invokeStaticMethod", new Class[]{Boolean.TYPE, String.class, String.class, Class[].class, Object[].class}, true, "com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        if (objInvokeStaticMethod == null) {
            objInvokeStaticMethod = this.e.invokeStaticMethod("com.tencent.smtt.util.CrashTracker", "getCrashExtraInfo", null, new Object[0]);
        }
        if (objInvokeStaticMethod != null) {
            str = String.valueOf(objInvokeStaticMethod) + " ReaderPackName=" + TbsReaderView.gReaderPackName + " ReaderPackVersion=" + TbsReaderView.gReaderPackVersion;
        }
        return str == null ? "X5 core get nothing..." : str;
    }

    void a(Context context) {
        if (Build.VERSION.SDK_INT != 21) {
            return;
        }
        boolean zBooleanValue = false;
        Map<String, Object> map = QbSdk.n;
        if (map != null) {
            Object obj = map.get(TbsCoreSettings.TBS_SETTINGS_CHECK_TBS_VALIDITY);
            if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        }
        if (zBooleanValue) {
            com.tencent.smtt.utils.t.a(context);
        }
    }

    public void a(Context context, Context context2, String str, String str2, String[] strArr, String str3) throws Exception {
        this.f3763a = context.getApplicationContext();
        if (this.f3764b.getApplicationContext() != null) {
            this.f3764b = this.f3764b.getApplicationContext();
        }
        this.c = str;
        this.d = strArr;
        this.f = str2;
        libwebp.loadWepLibraryIfNeed(context2, this.c);
        if (QbSdk.n != null) {
            this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "initTbsSettings", new Class[]{Map.class}, QbSdk.n);
        }
        int iB = b(context);
        if (iB >= 0) {
            return;
        }
        throw new Exception("continueInit init error: " + iB + "; msg: " + this.g);
    }

    public boolean a(Context context, String str, String str2, Bundle bundle) {
        Object objInvokeStaticMethod = this.e.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "installLocalQbApk", new Class[]{Context.class, String.class, String.class, Bundle.class}, context, str, str2, bundle);
        if (objInvokeStaticMethod == null) {
            return false;
        }
        return ((Boolean) objInvokeStaticMethod).booleanValue();
    }

    public DexLoader b() {
        return this.e;
    }
}
