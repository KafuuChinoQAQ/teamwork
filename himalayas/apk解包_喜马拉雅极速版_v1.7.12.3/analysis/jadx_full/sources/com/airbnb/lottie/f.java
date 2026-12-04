package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;
import android.util.Log;
import com.airbnb.lottie.e.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final Map<String, m<e>> aue = new HashMap();

    public static m<e> s(Context context, String str) {
        return com.airbnb.lottie.d.c.v(context, str);
    }

    public static m<e> t(Context context, final String str) {
        final Context applicationContext = context.getApplicationContext();
        return a(str, new Callable<l<e>>() { // from class: com.airbnb.lottie.f.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: rA, reason: merged with bridge method [inline-methods] */
            public l<e> call() {
                return f.u(applicationContext, str);
            }
        });
    }

    public static l<e> u(Context context, String str) {
        try {
            String str2 = "asset_" + str;
            if (str.endsWith(".zip")) {
                return a(new ZipInputStream(context.getAssets().open(str)), str2);
            }
            return a(context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new l<>((Throwable) e);
        }
    }

    public static m<e> B(Context context, final int i) {
        final Context applicationContext = context.getApplicationContext();
        return a(eZ(i), new Callable<l<e>>() { // from class: com.airbnb.lottie.f.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: rA, reason: merged with bridge method [inline-methods] */
            public l<e> call() {
                return f.C(applicationContext, i);
            }
        });
    }

    public static l<e> C(Context context, int i) {
        try {
            return a(context.getResources().openRawResource(i), eZ(i));
        } catch (Resources.NotFoundException e) {
            return new l<>((Throwable) e);
        }
    }

    private static String eZ(int i) {
        return "rawRes_" + i;
    }

    public static l<e> a(InputStream inputStream, String str) {
        return a(inputStream, str, true);
    }

    private static l<e> a(InputStream inputStream, String str, boolean z) {
        try {
            return b(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.airbnb.lottie.f.f.b(inputStream);
            }
        }
    }

    public static m<e> a(final JsonReader jsonReader, final String str) {
        return a(str, new Callable<l<e>>() { // from class: com.airbnb.lottie.f.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: rA, reason: merged with bridge method [inline-methods] */
            public l<e> call() {
                return f.b(jsonReader, str);
            }
        });
    }

    public static l<e> b(JsonReader jsonReader, String str) {
        try {
            e eVarD = t.d(jsonReader);
            com.airbnb.lottie.c.g.sv().a(str, eVarD);
            return new l<>(eVarD);
        } catch (Exception e) {
            return new l<>((Throwable) e);
        }
    }

    public static l<e> a(ZipInputStream zipInputStream, String str) {
        try {
            return b(zipInputStream, str);
        } finally {
            com.airbnb.lottie.f.f.b(zipInputStream);
        }
    }

    private static l<e> b(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            e value = null;
            while (nextEntry != null) {
                if (nextEntry.getName().contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    value = a(zipInputStream, str, false).getValue();
                } else if (nextEntry.getName().contains(".png")) {
                    String[] strArrSplit = nextEntry.getName().split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (value == null) {
                return new l<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                h hVarA = a(value, (String) entry.getKey());
                if (hVarA != null) {
                    hVarA.setBitmap((Bitmap) entry.getValue());
                }
            }
            for (Map.Entry<String, h> entry2 : value.rx().entrySet()) {
                if (entry2.getValue().getBitmap() == null) {
                    return new l<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().getFileName()));
                }
            }
            com.airbnb.lottie.c.g.sv().a(str, value);
            return new l<>(value);
        } catch (IOException e) {
            return new l<>((Throwable) e);
        }
    }

    private static h a(e eVar, String str) {
        for (h hVar : eVar.rx().values()) {
            if (hVar.getFileName().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    private static m<e> a(final String str, Callable<l<e>> callable) {
        final e eVarAD = com.airbnb.lottie.c.g.sv().aD(str);
        if (eVarAD != null) {
            return new m<>(new Callable<l<e>>() { // from class: com.airbnb.lottie.f.5
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: rA, reason: merged with bridge method [inline-methods] */
                public l<e> call() {
                    Log.d("Gabe", "call\treturning from cache");
                    return new l<>(eVarAD);
                }
            });
        }
        if (aue.containsKey(str)) {
            return aue.get(str);
        }
        m<e> mVar = new m<>(callable);
        mVar.a(new i<e>() { // from class: com.airbnb.lottie.f.6
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                if (str != null) {
                    com.airbnb.lottie.c.g.sv().a(str, eVar);
                }
                f.aue.remove(str);
            }
        });
        mVar.c(new i<Throwable>() { // from class: com.airbnb.lottie.f.2
            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void onResult(Throwable th) {
                f.aue.remove(str);
            }
        });
        aue.put(str, mVar);
        return mVar;
    }
}
