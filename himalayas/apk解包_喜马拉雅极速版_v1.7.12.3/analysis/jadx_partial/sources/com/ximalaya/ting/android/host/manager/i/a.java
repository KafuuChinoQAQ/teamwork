package com.ximalaya.ting.android.host.manager.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.b.e;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.model.i.b;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.opensdk.model.statistic.RecordModel;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a.InterfaceC0229a {
    private static volatile a caK;
    private static b caL;
    private e<Boolean> caN;
    private Context mContext;
    private boolean caM = false;
    private BroadcastReceiver caO = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.host.manager.i.a.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && "com.ximalaya.device.stop".equals(action)) {
                if (intent.getBooleanExtra("show_warning", true)) {
                    g.fz("设备异常，正在切换为本地播放");
                }
                if (a.this.caN != null) {
                    a.this.caN.bi(null);
                }
            }
        }
    };
    private boolean caP = false;

    public static void dE(Context context) {
    }

    private a(Context context) {
        this.mContext = context;
    }

    public static synchronized a dB(Context context) {
        if (caK == null) {
            synchronized (a.class) {
                if (caK == null) {
                    caK = new a(context);
                }
            }
        }
        return caK;
    }

    public static boolean Vp() {
        return caL == null;
    }

    public static void dC(Context context) {
        try {
            ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) i.US().Vb()).pause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void dD(Context context) {
        try {
            ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) i.US().Vb()).play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean j(Context context, boolean z) {
        b bVar = caL;
        if (bVar == null || bVar.getUUID() == null) {
            return false;
        }
        try {
            ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) i.US().Vb()).k(caL.getUUID(), z);
            dB(context).Vq();
            av(context, caL.getUUID());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void av(Context context, String str) {
        RecordModel recordModel = new RecordModel();
        recordModel.setType(2);
        if (str.startsWith("ximalaya-doss-tb00")) {
            recordModel.setDevice(2);
        } else {
            recordModel.setDevice(8);
        }
        recordModel.setDeviceName(str);
        d.a(context, recordModel);
    }

    protected void Vq() {
        if (this.caO != null) {
            this.mContext.registerReceiver(this.caO, new IntentFilter("com.ximalaya.device.stop"));
            this.caM = true;
        }
    }

    protected void Vr() {
        try {
            if (this.caO == null || !this.caM) {
                return;
            }
            this.mContext.unregisterReceiver(this.caO);
            this.caM = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void release() {
        if (caK != null) {
            caK.Vr();
            caL = null;
            caK = null;
            try {
                ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.k.a) i.US().Vb()).a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
