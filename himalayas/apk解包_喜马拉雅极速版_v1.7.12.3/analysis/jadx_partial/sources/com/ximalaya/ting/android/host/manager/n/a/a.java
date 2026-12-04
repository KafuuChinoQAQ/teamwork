package com.ximalaya.ting.android.host.manager.n.a;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public abstract void a(Context context, com.ximalaya.ting.android.opensdk.b.c<Boolean> cVar);

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.n.a.a$a, reason: collision with other inner class name */
    class C0239a {
        String cel;
        String cem;
        int code;

        public C0239a(int i, String str, String str2) {
            this.code = i;
            this.cel = str;
            this.cem = str2;
        }
    }

    C0239a J(Context context, int i) {
        String strAz = Az();
        String str = null;
        if (TextUtils.isEmpty(strAz)) {
            return new C0239a(0, null, null);
        }
        String strXa = com.ximalaya.ting.android.host.manager.n.c.dH(context).Xa();
        try {
            str = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId() + strAz;
            if (str.equals(strXa)) {
                int iA = com.ximalaya.ting.android.host.manager.n.c.dH(context).A(i, str);
                if (iA >= 0) {
                    return new C0239a(iA, str, strAz);
                }
            } else {
                com.ximalaya.ting.android.host.manager.n.c.dH(context).hU(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new C0239a(2, str, strAz);
    }

    public static String Az() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }
}
