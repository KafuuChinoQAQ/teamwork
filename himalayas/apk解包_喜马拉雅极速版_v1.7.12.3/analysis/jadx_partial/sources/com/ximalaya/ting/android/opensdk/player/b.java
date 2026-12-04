package com.ximalaya.ting.android.opensdk.player;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.ximalaya.ting.android.opensdk.player.service.IXmPlayer;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b cLk;
    private IXmPlayer cKG;
    private Context cKH;
    private boolean cKI = false;
    private CopyOnWriteArrayList<a> cLl = new CopyOnWriteArrayList<>();
    private ServiceConnection cbM = new ServiceConnection() { // from class: com.ximalaya.ting.android.opensdk.player.b.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b.this.cKG = IXmPlayer.Stub.H(iBinder);
            if (b.this.cLl != null) {
                Iterator it = b.this.cLl.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).onConnected();
                }
            }
        }
    };

    public interface a {
        void onConnected();
    }

    public static b eT(Context context) {
        if (cLk == null) {
            synchronized (b.class) {
                if (cLk == null) {
                    cLk = new b(context);
                }
            }
        }
        return cLk;
    }

    private b(Context context) {
        this.cKH = context.getApplicationContext();
    }

    private void a(a aVar) {
        if (aVar == null || this.cLl.contains(aVar)) {
            return;
        }
        this.cLl.add(aVar);
    }

    public void b(a aVar) {
        a(aVar);
        init();
    }

    public static void akZ() {
        if (cLk == null || cLk.cKH == null || cLk.cbM == null || cLk.cKG == null || cLk.cKG.asBinder() == null || !cLk.cKG.asBinder().isBinderAlive()) {
            return;
        }
        cLk.cKH.unbindService(cLk.cbM);
    }

    public void init() {
        try {
            boolean z = false;
            if (Build.VERSION.SDK_INT >= 26) {
                this.cKH.startForegroundService(XmPlayerService.s(this.cKH, true));
                z = true;
            } else {
                this.cKH.startService(XmPlayerService.s(this.cKH, false));
            }
            this.cKI = this.cKH.bindService(XmPlayerService.s(this.cKH, z), this.cbM, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void release() {
        if (cLk == null || cLk.cLl == null) {
            return;
        }
        cLk.cLl.clear();
    }
}
