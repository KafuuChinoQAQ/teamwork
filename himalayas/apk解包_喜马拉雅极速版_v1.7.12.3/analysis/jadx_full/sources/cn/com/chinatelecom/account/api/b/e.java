package cn.com.chinatelecom.account.api.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import cn.com.chinatelecom.account.api.CtAuth;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public class e extends cn.com.chinatelecom.account.api.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1007b = "e";
    private a f;
    private boolean c = false;
    private ConnectivityManager d = null;
    private ConnectivityManager.NetworkCallback e = null;
    private long g = 0;
    private long h = 0;

    public interface a {
        void a();

        void a(int i, String str, long j);

        void a(Network network, long j);
    }

    public static int a(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (Throwable th) {
            CtAuth.warn(f1007b, "When InetAddress.getByName(),throws exception", th);
            return -1;
        }
    }

    @TargetApi(21)
    private void a(Context context) {
        this.g = 0L;
        this.d = (ConnectivityManager) context.getSystemService("connectivity");
        this.h = System.currentTimeMillis();
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addCapability(12);
        builder.addTransportType(0);
        NetworkRequest networkRequestBuild = builder.build();
        this.e = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.b.e.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                e eVar = e.this;
                eVar.g = jCurrentTimeMillis - eVar.h;
                e.this.c = true;
                if (e.this.f != null) {
                    e.this.f.a(network, e.this.g);
                }
                if (e.this.d != null) {
                    try {
                        e.this.d.unregisterNetworkCallback(this);
                        e.this.d = null;
                    } catch (Throwable th) {
                        CtAuth.warn(e.f1007b, "switchToMobileForAboveL", th);
                    }
                }
            }
        };
        this.d.requestNetwork(networkRequestBuild, this.e);
    }

    public static String b(String str) {
        int iIndexOf = str.indexOf("://");
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 >= 0) {
            str = str.substring(0, iIndexOf3);
        }
        int iIndexOf4 = str.indexOf(63);
        return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ConnectivityManager connectivityManager;
        ConnectivityManager.NetworkCallback networkCallback;
        if (Build.VERSION.SDK_INT < 21 || (connectivityManager = this.d) == null || (networkCallback = this.e) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (Throwable th) {
            CtAuth.warn(f1007b, "unregisterNetworkCallback", th);
        }
        this.d = null;
    }

    private boolean b(Context context, String str) {
        boolean zBooleanValue = false;
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            this.g = 0L;
            this.h = System.currentTimeMillis();
            this.d = (ConnectivityManager) context.getSystemService("connectivity");
            if (this.d.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) != 0) {
                cls.getMethod("startUsingNetworkFeature", Integer.TYPE, String.class).invoke(this.d, 0, "enableHIPRI");
                for (int i = 0; i < 5; i++) {
                    try {
                        if (this.d.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (Throwable th) {
                        CtAuth.warn(f1007b, "switchToMobileForUnderL", th);
                    }
                }
            }
            zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", Integer.TYPE, Integer.TYPE).invoke(this.d, 5, Integer.valueOf(a(b(str))))).booleanValue();
            this.g = System.currentTimeMillis() - this.h;
            CtAuth.info(f1007b, "Switch network result ： " + zBooleanValue + " (4.x) , expendTime ：" + this.g);
            return zBooleanValue;
        } catch (Throwable th2) {
            CtAuth.warn(f1007b, "4.x网络切换异常", th2);
            return zBooleanValue;
        }
    }

    public void a(final int i) {
        g.a(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                if (i > 2500) {
                    try {
                        Thread.sleep(2500L);
                    } catch (Throwable th) {
                        CtAuth.warn(e.f1007b, "timeoutCheckRunnable exception!", th);
                    }
                    if (!e.this.c) {
                        if (e.this.f != null) {
                            e.this.f.a(80800, "WIFI切换超时", 2500L);
                        }
                        CtAuth.info(e.f1007b, "切换网络超时(L)");
                        e.this.b();
                        return;
                    }
                }
                try {
                    Thread.sleep(i <= 2500 ? i : i - 2500);
                } catch (Throwable th2) {
                    CtAuth.warn(e.f1007b, "timeoutCheckRunnable exception!", th2);
                }
                if (e.this.f != null) {
                    e.this.f.a();
                }
            }
        });
    }

    public void a(Context context, a aVar) {
        this.f = aVar;
        try {
            a(context);
        } catch (Throwable th) {
            CtAuth.warn(f1007b, "switchToMobileForAboveL", th);
            a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.a(80801, "WIFI切换异常", -1L);
            }
        }
    }

    public boolean a(Context context, String str) {
        return b(context, str);
    }
}
