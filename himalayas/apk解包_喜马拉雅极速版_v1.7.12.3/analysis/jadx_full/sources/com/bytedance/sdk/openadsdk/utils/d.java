package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTLocation;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f2312a = 1800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f2313b = new Handler(Looper.getMainLooper());
    private static ExecutorService c = Executors.newSingleThreadExecutor();

    public static c a(Context context) {
        if (!com.bytedance.sdk.openadsdk.core.h.b().c().isCanUseLocation() && com.bytedance.sdk.openadsdk.core.h.b().c().getTTLocation() == null) {
            return null;
        }
        Context contextA = context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context.getApplicationContext();
        f2312a = com.bytedance.sdk.openadsdk.core.n.h().k() * 60 * 1000;
        return !b(contextA) ? c(contextA) : d(contextA);
    }

    private static boolean b(Context context) {
        long jLongValue = com.bytedance.sdk.openadsdk.core.d.a(context).b("lbstime", -1L).longValue();
        return jLongValue == -1 || System.currentTimeMillis() - jLongValue > f2312a;
    }

    private static c c(Context context) {
        com.bytedance.sdk.openadsdk.core.d dVarA = com.bytedance.sdk.openadsdk.core.d.a(context);
        float fB = dVarA.b("latitude", -1.0f);
        float fB2 = dVarA.b("longitude", -1.0f);
        if (fB == -1.0f || fB2 == -1.0f) {
            return null;
        }
        return new c(fB, fB2);
    }

    private static c d(final Context context) {
        c cVar = null;
        if (!com.bytedance.sdk.openadsdk.core.h.b().c().isCanUseLocation()) {
            try {
                TTLocation tTLocationA = a();
                if (tTLocationA != null) {
                    a(context, tTLocationA);
                    return new c(Double.valueOf(tTLocationA.getLatitude()).floatValue(), Double.valueOf(tTLocationA.getLongitude()).floatValue());
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        final LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            try {
                Location locationA = a(locationManager);
                if (locationA != null && b(locationA)) {
                    b(context, locationA);
                    cVar = new c((float) locationA.getLatitude(), (float) locationA.getLongitude());
                }
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.d.1
                        @Override // java.lang.Runnable
                        public void run() {
                            d.b(context, locationManager);
                        }
                    });
                } else {
                    b(context, locationManager);
                }
            } catch (Throwable th) {
                if (t.c()) {
                    th.printStackTrace();
                }
            }
        }
        return cVar;
    }

    private static Location a(LocationManager locationManager) {
        Location locationA = a(locationManager, "gps");
        if (locationA == null) {
            locationA = a(locationManager, "network");
        }
        return locationA == null ? a(locationManager, "passive") : locationA;
    }

    private static Location a(LocationManager locationManager, String str) {
        try {
            FutureTask futureTask = new FutureTask(new b(locationManager, str));
            c.execute(futureTask);
            Location location = (Location) futureTask.get(1L, TimeUnit.SECONDS);
            t.b("AdLocationUtils", "location:" + location);
            return location;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static TTLocation a() {
        try {
            FutureTask futureTask = new FutureTask(new a());
            c.execute(futureTask);
            TTLocation tTLocation = (TTLocation) futureTask.get(1L, TimeUnit.SECONDS);
            t.b("AdLocationUtils", "location dev:" + tTLocation);
            return tTLocation;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static class b implements Callable<Location> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LocationManager f2320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2321b;

        public b(LocationManager locationManager, String str) {
            this.f2320a = locationManager;
            this.f2321b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Location call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Location lastKnownLocation = this.f2320a.getLastKnownLocation(this.f2321b);
            t.b("AdLocationUtils", "location:" + lastKnownLocation + ",getLastKnownLocation use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return lastKnownLocation;
        }
    }

    private static class a implements Callable<TTLocation> {
        private a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TTLocation call() throws Exception {
            return com.bytedance.sdk.openadsdk.core.h.b().c().getTTLocation();
        }
    }

    private static String b(LocationManager locationManager) {
        if (locationManager.isProviderEnabled("gps")) {
            return "gps";
        }
        if (locationManager.isProviderEnabled("network")) {
            return "network";
        }
        if (locationManager.isProviderEnabled("passive")) {
            return "passive";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.bytedance.sdk.openadsdk.utils.d.2
            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null && d.b(location)) {
                    d.b(context, location);
                }
                d.b(locationManager, this);
            }
        };
        try {
            String strB = b(locationManager);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            locationManager.requestSingleUpdate(strB, locationListener, Looper.getMainLooper());
            f2313b.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.d.3
                @Override // java.lang.Runnable
                public void run() {
                    d.b(locationManager, locationListener);
                }
            }, com.umeng.commonsdk.proguard.c.d);
        } catch (Throwable th) {
            if (t.c()) {
                th.printStackTrace();
            }
            b(locationManager, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (t.c()) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, Location location) {
        if (b(location)) {
            com.bytedance.sdk.openadsdk.core.d dVarA = com.bytedance.sdk.openadsdk.core.d.a(context);
            dVarA.a("latitude", (float) location.getLatitude());
            dVarA.a("longitude", (float) location.getLongitude());
            dVarA.a("lbstime", System.currentTimeMillis());
        }
    }

    private static void a(Context context, TTLocation tTLocation) {
        if (tTLocation == null || tTLocation.getLatitude() == 0.0d || tTLocation.getLongitude() == 0.0d) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.d dVarA = com.bytedance.sdk.openadsdk.core.d.a(context);
        dVarA.a("latitude", (float) tTLocation.getLatitude());
        dVarA.a("longitude", (float) tTLocation.getLongitude());
        dVarA.a("lbstime", System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}
