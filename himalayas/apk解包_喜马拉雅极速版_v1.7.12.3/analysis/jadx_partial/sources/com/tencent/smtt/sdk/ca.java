package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ca f3785a;
    private static FileLock e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cb f3786b;
    private boolean c;
    private boolean d;

    private ca() {
    }

    public static ca a() {
        if (f3785a == null) {
            synchronized (ca.class) {
                if (f3785a == null) {
                    f3785a = new ca();
                }
            }
        }
        return f3785a;
    }

    public cb a(boolean z) {
        return z ? this.f3786b : c();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x015f A[Catch: all -> 0x01c5, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0165 A[Catch: all -> 0x01c5, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0185 A[Catch: all -> 0x01c5, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a2 A[Catch: all -> 0x01c5, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01be A[Catch: all -> 0x01c5, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:9:0x0032, B:11:0x003e, B:17:0x0063, B:19:0x0067, B:22:0x007e, B:24:0x009a, B:28:0x00ab, B:30:0x00b1, B:31:0x00bd, B:33:0x00c1, B:34:0x00f0, B:36:0x00f4, B:40:0x010d, B:42:0x0119, B:43:0x0139, B:53:0x01c1, B:44:0x013e, B:39:0x010a, B:45:0x015f, B:47:0x0165, B:48:0x0181, B:49:0x0185, B:50:0x01a2, B:52:0x01be, B:14:0x0045, B:15:0x0060, B:20:0x0076), top: B:60:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0165, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x0185, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x01a2, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Context context) {
        Throwable th;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i;
        Throwable th2;
        TbsCoreLoadStat tbsCoreLoadStat2;
        int i2;
        Throwable th3;
        TbsLog.i("X5CoreEngine", "init #1");
        s sVarA = s.a(true);
        sVarA.a(context, false, false);
        StringBuilder sb = new StringBuilder();
        bn bnVarA = sVarA.a();
        if (!sVarA.b() || bnVarA == null) {
            this.c = false;
            sb.append("can not use X5 by !tbs available");
        } else {
            if (!this.d) {
                this.f3786b = new cb(bnVarA.b());
                try {
                    try {
                        this.c = this.f3786b.a();
                        if (!this.c) {
                            sb.append("can not use X5 by x5corewizard return false");
                        }
                    } catch (NoSuchMethodException unused) {
                        this.c = true;
                    }
                    th = null;
                } catch (Throwable th4) {
                    th = th4;
                    this.c = false;
                    sb.append("can not use x5 by throwable " + Log.getStackTraceString(th));
                }
                if (this.c) {
                    CookieManager.getInstance().a(context, true, true);
                    CookieManager.getInstance().a();
                }
            }
            TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
            if (this.c) {
                TbsLog.i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + e);
                if (e == null) {
                    b(context);
                }
            } else {
                TbsLog.e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (sVarA.b() || bnVarA == null || th != null) {
                    if (sVarA.b()) {
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    tbsCoreLoadStat.a(context, i, th2);
                } else {
                    try {
                        DexLoader dexLoaderB = bnVarA.b();
                        Object objInvokeStaticMethod = dexLoaderB != null ? dexLoaderB.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]) : null;
                        if (objInvokeStaticMethod instanceof Throwable) {
                            Throwable th5 = (Throwable) objInvokeStaticMethod;
                            sb.append("#" + th5.getMessage() + "; cause: " + th5.getCause() + "; th: " + th5);
                        }
                        if (objInvokeStaticMethod instanceof String) {
                            sb.append("failure detail:" + objInvokeStaticMethod);
                        }
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    if (sb.toString().contains("isPreloadX5Disabled:-10000")) {
                        tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    } else {
                        tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    }
                    tbsCoreLoadStat2.a(context, i2, th3);
                }
            }
            this.d = true;
        }
        th = null;
        TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
        if (this.c) {
            TbsLog.e("X5CoreEngine", "mCanUseX5 is false --> report");
            if (sVarA.b()) {
                if (sVarA.b()) {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                    th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                } else {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                    th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                }
                tbsCoreLoadStat.a(context, i, th2);
            } else {
                if (sVarA.b()) {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                    th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                } else {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                    th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                }
                tbsCoreLoadStat.a(context, i, th2);
            }
            throw th;
        }
        TbsLog.i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + e);
        if (e == null) {
            b(context);
        }
        this.d = true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (ca.class) {
            if (e != null) {
                e = com.tencent.smtt.utils.k.e(context);
                if (e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded!";
                }
                TbsLog.i(str, str2);
            }
        }
        return e;
    }

    public boolean b() {
        if (QbSdk.f3598a) {
            return false;
        }
        return this.c;
    }

    public cb c() {
        if (QbSdk.f3598a) {
            return null;
        }
        return this.f3786b;
    }

    boolean d() {
        return this.d;
    }
}
