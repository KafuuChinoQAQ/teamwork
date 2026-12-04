package com.pgl.sys.ces.b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.commonsdk.proguard.e;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public final class a implements SensorEventListener {
    private static a aUI;
    private SensorManager aUG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2967b;
    private int c = 0;
    private float[] d = new float[3];
    private DecimalFormat aUH = new DecimalFormat("0.0");

    private a(Context context) {
        this.aUG = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            this.aUG = (SensorManager) applicationContext.getSystemService(e.aa);
        }
    }

    public static a aO(Context context) {
        if (aUI == null) {
            synchronized (a.class) {
                if (aUI == null) {
                    aUI = new a(context);
                }
            }
        }
        return aUI;
    }

    private synchronized void b() {
        try {
            if (this.aUG != null) {
                if (this.f2967b == 0) {
                    if (!this.aUG.registerListener(this, this.aUG.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.f2967b++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void c() {
        try {
            if (this.aUG != null) {
                this.f2967b--;
                if (this.f2967b == 0) {
                    this.aUG.unregisterListener(this);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String a() {
        StringBuilder sb;
        DecimalFormat decimalFormat;
        float f;
        b();
        try {
            try {
                synchronized (this) {
                    int i = 0;
                    while (this.c == 0 && i < 10) {
                        i++;
                        wait(100L);
                    }
                }
                sb = new StringBuilder();
                sb.append(this.aUH.format(this.d[0]));
                sb.append(", ");
                sb.append(this.aUH.format(this.d[1]));
                sb.append(", ");
                decimalFormat = this.aUH;
                f = this.d[2];
            } catch (Exception e) {
                e.printStackTrace();
                sb = new StringBuilder();
                sb.append(this.aUH.format(this.d[0]));
                sb.append(", ");
                sb.append(this.aUH.format(this.d[1]));
                sb.append(", ");
                decimalFormat = this.aUH;
                f = this.d[2];
            }
            sb.append(decimalFormat.format(f));
            String string = sb.toString();
            c();
            this.c = 0;
            return string;
        } catch (Throwable th) {
            String str = this.aUH.format(this.d[0]) + ", " + this.aUH.format(this.d[1]) + ", " + this.aUH.format(this.d[2]);
            c();
            this.c = 0;
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.d = sensorEvent.values;
        this.c = 1;
    }
}
