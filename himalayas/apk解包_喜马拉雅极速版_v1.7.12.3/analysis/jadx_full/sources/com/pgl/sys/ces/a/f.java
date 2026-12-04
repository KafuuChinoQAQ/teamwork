package com.pgl.sys.ces.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    static class a implements Comparator<Object> {
        a() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iAbs = Math.abs(((ScanResult) obj).level);
            int iAbs2 = Math.abs(((ScanResult) obj2).level);
            if (iAbs > iAbs2) {
                return 1;
            }
            return iAbs == iAbs2 ? 0 : -1;
        }
    }

    public static String a(Context context) {
        String str;
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            String bssid = connectionInfo.getBSSID();
            String strTrim = bssid == null ? "" : bssid.trim();
            String ssid = connectionInfo.getSSID();
            String strReplace = (ssid == null ? "" : ssid.trim()).replace(' ', ' ').replace('\'', ' ').replace('\"', ' ');
            String string = Integer.toString(connectionInfo.getIpAddress());
            str = strTrim + "[<!>]" + strReplace + "[<!>]" + (string == null ? "" : string.trim()) + "[<!>]";
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String b(Context context) {
        String string;
        JSONArray jSONArray = new JSONArray();
        if (context == null) {
            com.pgl.a.b.d.a("Context Instance is null...");
            return jSONArray.toString();
        }
        try {
            List<ScanResult> scanResults = ((WifiManager) context.getSystemService("wifi")).getScanResults();
            if (scanResults != null && scanResults.size() > 0) {
                Collections.sort(scanResults, new a());
                for (int i = 0; i < scanResults.size() && i < 10; i++) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ss", scanResults.get(i).SSID.replaceAll("\"", "_"));
                        jSONObject.put("bs", scanResults.get(i).BSSID.replaceAll("\"", "_"));
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                string = jSONArray.toString();
                return string == null ? "[]" : string.trim();
            }
            com.pgl.a.b.d.a("WifiList is null");
            return jSONArray.toString();
        } catch (Throwable unused2) {
            string = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0086 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0089  */
    @SuppressLint({"MissingPermission"})
    public static String c(Context context) {
        String string;
        StringBuilder sb;
        String str = null;
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation == null) {
                Location lastKnownLocation2 = locationManager.getLastKnownLocation("network");
                if (lastKnownLocation2 != null) {
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(lastKnownLocation2.getLongitude());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(lastKnownLocation2.getLatitude());
                } else {
                    Location lastKnownLocation3 = locationManager.getLastKnownLocation("passive");
                    if (lastKnownLocation3 != null) {
                        string = "" + lastKnownLocation3.getLongitude() + Constants.ACCEPT_TIME_SEPARATOR_SP + lastKnownLocation3.getLatitude();
                        str = string;
                    }
                }
                if (str == null) {
                    return "";
                }
                return str.trim();
            }
            sb = new StringBuilder();
            sb.append("");
            sb.append(lastKnownLocation.getLongitude());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(lastKnownLocation.getLatitude());
            string = sb.toString();
            str = string;
        } catch (Throwable unused) {
        }
        if (str == null) {
            return "";
        }
        return str.trim();
    }
}
