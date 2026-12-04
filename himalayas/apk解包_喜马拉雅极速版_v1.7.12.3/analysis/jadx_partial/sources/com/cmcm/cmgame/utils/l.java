package com.cmcm.cmgame.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final a aPB = new a(null);
    private c aPA;
    private b aPz;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2621b;

    public interface c {
        void a();
    }

    public l(Context context) {
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        this.f2621b = context;
        this.aPz = new b();
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    public final void a() {
        Context context = this.f2621b;
        if (context != null) {
            if (context == null) {
                a.b.b.c.aBz();
            }
            context.registerReceiver(this.aPz, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
    }

    public final void a(c cVar) {
        a.b.b.c.i(cVar, "onHomeBtnPressListener");
        this.aPA = cVar;
    }

    public final void b() {
        Context context = this.f2621b;
        if (context != null) {
            if (context == null) {
                a.b.b.c.aBz();
            }
            context.unregisterReceiver(this.aPz);
        }
    }

    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            l.this.a(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Intent intent) {
        c cVar;
        if (intent == null || !"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction()) || !"homekey".equals(intent.getStringExtra("reason")) || (cVar = this.aPA) == null) {
            return;
        }
        if (cVar == null) {
            a.b.b.c.aBz();
        }
        cVar.a();
    }
}
