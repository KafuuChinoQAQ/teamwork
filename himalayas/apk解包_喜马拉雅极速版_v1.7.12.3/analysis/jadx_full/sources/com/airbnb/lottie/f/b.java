package com.airbnb.lottie.f;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static float Y(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float Z(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int b(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fZ = Z(((i >> 16) & 255) / 255.0f);
        float fZ2 = Z(((i >> 8) & 255) / 255.0f);
        float fZ3 = Z((i & 255) / 255.0f);
        float fZ4 = Z(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fZ5 = fZ2 + ((Z(((i2 >> 8) & 255) / 255.0f) - fZ2) * f);
        float fZ6 = fZ3 + (f * (Z((i2 & 255) / 255.0f) - fZ3));
        return (Math.round(Y(fZ + ((fZ4 - fZ) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(Y(fZ5) * 255.0f) << 8) | Math.round(Y(fZ6) * 255.0f);
    }
}
