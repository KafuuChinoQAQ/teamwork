package com.vivo.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.vivo.push.aa;
import com.vivo.push.util.o;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends aa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f4352b;
    private Handler c = new Handler(Looper.getMainLooper());
    private String d;

    private a() {
    }

    public static synchronized a a() {
        if (f4352b == null) {
            f4352b = new a();
        }
        return f4352b;
    }

    public final void b() {
        this.d = null;
    }

    public final void a(Intent intent) {
        if (intent == null || this.f4239a == null) {
            o.d("CommandWorker", " sendMessage error: intent : " + intent + ", mContext: " + this.f4239a);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = intent;
        a(messageObtain);
    }

    @Override // com.vivo.push.aa
    public final void b(Message message) {
        Intent intent = (Intent) message.obj;
        if (intent == null || this.f4239a == null) {
            o.d("CommandWorker", " handleMessage error: intent : " + intent + ", mContext: " + this.f4239a);
            return;
        }
        String action = intent.getAction();
        String packageName = this.f4239a.getPackageName();
        if (TextUtils.isEmpty(this.d)) {
            this.d = a(this.f4239a, packageName, action);
            if (TextUtils.isEmpty(this.d)) {
                o.d("CommandWorker", " reflectReceiver error: receiver for: " + action + " not found, package: " + packageName);
                intent.setPackage(packageName);
                this.f4239a.sendBroadcast(intent);
                return;
            }
        }
        try {
            Class<?> cls = Class.forName(this.d);
            Object objNewInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            Method method = cls.getMethod("onReceive", Context.class, Intent.class);
            intent.setClassName(packageName, this.d);
            this.c.post(new b(this, method, objNewInstance, new Object[]{this.f4239a.getApplicationContext(), intent}));
        } catch (Exception e) {
            o.b("CommandWorker", "reflect e: ", e);
        }
    }

    private static String a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 64)) == null || listQueryBroadcastReceivers.size() <= 0) {
                return null;
            }
            return listQueryBroadcastReceivers.get(0).activityInfo.name;
        } catch (Exception e) {
            o.a("CommandWorker", "error  " + e.getMessage());
            return null;
        }
    }
}
