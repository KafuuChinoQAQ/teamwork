package com.vivo.push.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import com.vivo.push.PushClient;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.p;
import com.vivo.push.util.o;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class PushServiceReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f4348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f4349b;
    private static a c = new a();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action) || "android.intent.action.ACTION_POWER_CONNECTED".equals(action) || "android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            if (f4348a == null) {
                HandlerThread handlerThread = new HandlerThread("PushServiceReceiver");
                f4348a = handlerThread;
                handlerThread.start();
                f4349b = new Handler(f4348a.getLooper());
            }
            o.d("PushServiceReceiver", context.getPackageName() + ": start PushSerevice for by " + action + "  ; handler : " + f4349b);
            a.a(c, context, action);
            f4349b.removeCallbacks(c);
            f4349b.postDelayed(c, 2000L);
        }
    }

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f4350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4351b;

        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4350a.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (!(activeNetworkInfo != null ? activeNetworkInfo.isConnectedOrConnecting() : false)) {
                o.d("PushServiceReceiver", this.f4350a.getPackageName() + ": 无网络  by " + this.f4351b);
                o.a(this.f4350a, "触发静态广播:无网络(" + this.f4351b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4350a.getPackageName() + ")");
                return;
            }
            o.d("PushServiceReceiver", this.f4350a.getPackageName() + ": 执行开始出发动作: " + this.f4351b);
            o.a(this.f4350a, "触发静态广播(" + this.f4351b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4350a.getPackageName() + ")");
            p.a().a(this.f4350a);
            if (ClientConfigManagerImpl.getInstance(this.f4350a).isCancleBroadcastReceiver()) {
                return;
            }
            PushClient.getInstance(this.f4350a).initialize();
        }

        static /* synthetic */ void a(a aVar, Context context, String str) {
            aVar.f4350a = context.getApplicationContext();
            aVar.f4351b = str;
        }
    }
}
