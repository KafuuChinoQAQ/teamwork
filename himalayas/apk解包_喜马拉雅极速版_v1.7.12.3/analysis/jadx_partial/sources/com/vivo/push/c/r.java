package com.vivo.push.c;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InsideNotificationItem f4296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.q f4297b;
    final /* synthetic */ q c;

    r(q qVar, InsideNotificationItem insideNotificationItem, com.vivo.push.b.q qVar2) {
        this.c = qVar;
        this.f4296a = insideNotificationItem;
        this.f4297b = qVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        if (this.c.f4277b.onNotificationMessageArrived(this.c.f4386a, com.vivo.push.util.p.a(this.f4296a))) {
            com.vivo.push.util.o.d("OnNotificationArrivedTask", "this notification has Intercept");
            return;
        }
        com.vivo.push.util.k kVar = new com.vivo.push.util.k(this.c.f4386a, this.f4296a, this.f4297b.f(), this.c.f4277b.isAllowNet(this.c.f4386a));
        boolean zIsShowBigPicOnMobileNet = this.f4296a.isShowBigPicOnMobileNet();
        String purePicUrl = this.f4296a.getPurePicUrl();
        if (TextUtils.isEmpty(purePicUrl)) {
            purePicUrl = this.f4296a.getCoverUrl();
        }
        if (!TextUtils.isEmpty(purePicUrl)) {
            com.vivo.push.util.o.c("OnNotificationArrivedTask", "showCode=" + zIsShowBigPicOnMobileNet);
            if (!zIsShowBigPicOnMobileNet) {
                com.vivo.push.util.o.a(this.c.f4386a, "mobile net unshow");
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.f4386a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    int type = activeNetworkInfo.getType();
                    if (type == 1) {
                        c = 2;
                    } else {
                        c = type == 0 ? (char) 1 : (char) 3;
                    }
                } else {
                    c = 0;
                }
                if (c == 1) {
                    purePicUrl = null;
                    this.f4296a.clearCoverUrl();
                    this.f4296a.clearPurePicUrl();
                }
            } else {
                com.vivo.push.util.o.a(this.c.f4386a, "mobile net show");
            }
        }
        kVar.execute(this.f4296a.getIconUrl(), purePicUrl);
    }
}
