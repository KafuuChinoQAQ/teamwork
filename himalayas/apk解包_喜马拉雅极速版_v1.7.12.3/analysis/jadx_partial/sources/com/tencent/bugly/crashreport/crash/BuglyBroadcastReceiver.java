package com.tencent.bugly.crashreport.crash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.tencent.bugly.proguard.u;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.z;

/* JADX INFO: loaded from: classes.dex */
public class BuglyBroadcastReceiver extends BroadcastReceiver {
    private static BuglyBroadcastReceiver d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3400b;
    private String c;
    private boolean e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IntentFilter f3399a = new IntentFilter();

    public static synchronized BuglyBroadcastReceiver getInstance() {
        if (d == null) {
            d = new BuglyBroadcastReceiver();
        }
        return d;
    }

    public synchronized void addFilter(String str) {
        if (!this.f3399a.hasAction(str)) {
            this.f3399a.addAction(str);
        }
        x.c("add action %s", str);
    }

    public synchronized void register(Context context) {
        this.f3400b = context;
        z.a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    x.a(BuglyBroadcastReceiver.d.getClass(), "Register broadcast receiver of Bugly.", new Object[0]);
                    synchronized (this) {
                        BuglyBroadcastReceiver.this.f3400b.registerReceiver(BuglyBroadcastReceiver.d, BuglyBroadcastReceiver.this.f3399a);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public synchronized void unregister(Context context) {
        try {
            x.a(getClass(), "Unregister broadcast receiver of Bugly.", new Object[0]);
            context.unregisterReceiver(this);
            this.f3400b = context;
        } catch (Throwable th) {
            if (x.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            a(context, intent);
        } catch (Throwable th) {
            if (x.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized boolean a(Context context, Intent intent) {
        if (context != null && intent != null) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (this.e) {
                    this.e = false;
                    return true;
                }
                String strC = com.tencent.bugly.crashreport.common.info.b.c(this.f3400b);
                x.c("is Connect BC " + strC, new Object[0]);
                x.a("network %s changed to %s", this.c, strC);
                if (strC == null) {
                    this.c = null;
                    return true;
                }
                String str = this.c;
                this.c = strC;
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
                u uVarA = u.a();
                com.tencent.bugly.crashreport.common.info.a aVarA2 = com.tencent.bugly.crashreport.common.info.a.a(context);
                if (aVarA != null && uVarA != null && aVarA2 != null) {
                    if (!strC.equals(str)) {
                        if (jCurrentTimeMillis - uVarA.a(c.f3417a) > com.umeng.commonsdk.proguard.c.d) {
                            x.a("try to upload crash on network changed.", new Object[0]);
                            c cVarA = c.a();
                            if (cVarA != null) {
                                cVarA.a(0L);
                            }
                        }
                        if (jCurrentTimeMillis - uVarA.a(CommonCode.StatusCode.API_CLIENT_EXPIRED) > com.umeng.commonsdk.proguard.c.d) {
                            x.a("try to upload userinfo on network changed.", new Object[0]);
                            com.tencent.bugly.crashreport.biz.b.f3385a.b();
                        }
                    }
                    return true;
                }
                x.d("not inited BC not work", new Object[0]);
                return true;
            }
        }
        return false;
    }
}
