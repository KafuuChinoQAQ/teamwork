package android.support.v7.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class p {
    private static p WY;
    private final LocationManager WZ;
    private final a Xa = new a();
    private final Context mContext;

    static p R(Context context) {
        if (WY == null) {
            Context applicationContext = context.getApplicationContext();
            WY = new p(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return WY;
    }

    p(Context context, LocationManager locationManager) {
        this.mContext = context;
        this.WZ = locationManager;
    }

    boolean jK() {
        a aVar = this.Xa;
        if (jM()) {
            return aVar.Xb;
        }
        Location locationJL = jL();
        if (locationJL != null) {
            c(locationJL);
            return aVar.Xb;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @SuppressLint({"MissingPermission"})
    private Location jL() {
        Location locationAi = android.support.v4.content.d.o(this.mContext, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? ai("network") : null;
        Location locationAi2 = android.support.v4.content.d.o(this.mContext, "android.permission.ACCESS_FINE_LOCATION") == 0 ? ai("gps") : null;
        if (locationAi2 == null || locationAi == null) {
            return locationAi2 != null ? locationAi2 : locationAi;
        }
        return locationAi2.getTime() > locationAi.getTime() ? locationAi2 : locationAi;
    }

    private Location ai(String str) {
        try {
            if (this.WZ.isProviderEnabled(str)) {
                return this.WZ.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    private boolean jM() {
        return this.Xa.Xg > System.currentTimeMillis();
    }

    private void c(Location location) {
        long j;
        long j2;
        a aVar = this.Xa;
        long jCurrentTimeMillis = System.currentTimeMillis();
        o oVarJJ = o.jJ();
        oVarJJ.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j3 = oVarJJ.WW;
        oVarJJ.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = oVarJJ.state == 1;
        long j4 = oVarJJ.WX;
        long j5 = oVarJJ.WW;
        boolean z2 = z;
        oVarJJ.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j6 = oVarJJ.WX;
        if (j4 == -1 || j5 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            if (jCurrentTimeMillis > j5) {
                j2 = 0 + j6;
            } else {
                j2 = jCurrentTimeMillis > j4 ? 0 + j5 : 0 + j4;
            }
            j = j2 + 60000;
        }
        aVar.Xb = z2;
        aVar.Xc = j3;
        aVar.Xd = j4;
        aVar.Xe = j5;
        aVar.Xf = j6;
        aVar.Xg = j;
    }

    private static class a {
        boolean Xb;
        long Xc;
        long Xd;
        long Xe;
        long Xf;
        long Xg;

        a() {
        }
    }
}
