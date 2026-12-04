package com.ximalaya.ting.android.detect;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneGrade {
    private final String TAG;
    private b bpx;
    private Context mContext;
    private volatile int mDeviceType;

    public native int getNativeType();

    private static class a {
        private static PhoneGrade bpz = new PhoneGrade();
    }

    public static PhoneGrade HD() {
        return a.bpz;
    }

    private PhoneGrade() {
        this.TAG = "PhoneGrade";
        this.mDeviceType = 0;
    }

    public void a(Context context, com.ximalaya.ting.android.detect.a aVar) {
        this.mContext = context;
        if (aVar != null) {
            aVar.ab(context, "detect");
        } else {
            System.loadLibrary("detect");
        }
        HE();
    }

    public void HE() {
        new AsyncTask<Void, Void, Integer>() { // from class: com.ximalaya.ting.android.detect.PhoneGrade.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer doInBackground(Void... voidArr) {
                return Integer.valueOf(PhoneGrade.this.HF());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Integer num) {
                PhoneGrade.this.mDeviceType = num.intValue();
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int HF() {
        if (getNativeType() == -1) {
            eB("native find the type");
            return 2;
        }
        if (HH()) {
            return 2;
        }
        return HG() ? 1 : 0;
    }

    private boolean HG() {
        if (TextUtils.isEmpty(bC(this.mContext))) {
            eB("battery temp is null");
            return true;
        }
        if (TextUtils.isEmpty(bD(this.mContext))) {
            eB("battery volt is null");
            return true;
        }
        if (!bE(this.mContext)) {
            eB("no GPS sensor");
            return true;
        }
        if (!bF(this.mContext)) {
            eB("no Gravity sensor");
            return true;
        }
        if (!HI()) {
            eB("no Bluetooth");
            return true;
        }
        if (HJ()) {
            return false;
        }
        eB("no canResolveTelephoneIntent");
        return true;
    }

    private boolean HH() {
        if (Build.FINGERPRINT.toLowerCase().contains("vbox") || Build.FINGERPRINT.toLowerCase().contains("test-keys") || Build.FINGERPRINT.equalsIgnoreCase("sdk")) {
            eB("Build.FINGERPRINT " + Build.FINGERPRINT);
            return true;
        }
        if (Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator")) {
            eB("Build.MODEL " + Build.MODEL);
            return true;
        }
        if (Build.MANUFACTURER.contains("Genymotion")) {
            eB("Build.MANUFACTURER " + Build.MANUFACTURER);
            return true;
        }
        if (Build.PRODUCT.contains("google_sdk")) {
            eB("Build.PRODUCT " + Build.PRODUCT);
            return true;
        }
        if (Build.HARDWARE.equalsIgnoreCase("goldfish")) {
            eB("Build.HARDWARE " + Build.HARDWARE);
            return true;
        }
        if (!Build.BRAND.equalsIgnoreCase("generic")) {
            return false;
        }
        eB("Build.HARDWARE " + Build.HARDWARE);
        return true;
    }

    private void eB(String str) {
        b bVar = this.bpx;
        if (bVar != null) {
            bVar.eA(str);
        }
    }

    private String bC(Context context) {
        Intent intentRegisterReceiver;
        int intExtra;
        if (context == null || (intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null || (intExtra = intentRegisterReceiver.getIntExtra("temperature", -1)) <= 0) {
            return null;
        }
        return String.valueOf(intExtra);
    }

    private String bD(Context context) {
        Intent intentRegisterReceiver;
        int intExtra;
        if (context == null || (intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null || (intExtra = intentRegisterReceiver.getIntExtra("voltage", -1)) <= 0) {
            return null;
        }
        return String.valueOf(intExtra);
    }

    private boolean bE(Context context) {
        List<String> allProviders;
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager == null || (allProviders = locationManager.getAllProviders()) == null) {
            return false;
        }
        return allProviders.contains("gps");
    }

    private boolean bF(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(e.aa);
        if (sensorManager != null) {
            Iterator<Sensor> it = sensorManager.getSensorList(-1).iterator();
            while (it.hasNext()) {
                if (it.next().getType() == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean HI() {
        return BluetoothAdapter.getDefaultAdapter() != null;
    }

    private boolean HJ() {
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse("tel:123456"));
            intent.setAction("android.intent.action.DIAL");
            return intent.resolveActivity(this.mContext.getPackageManager()) != null;
        } catch (Exception unused) {
            return true;
        }
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }
}
