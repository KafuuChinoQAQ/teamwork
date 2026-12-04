package com.airbnb.lottie.d;

import android.content.Context;
import android.support.v4.f.j;
import com.airbnb.lottie.d;
import com.airbnb.lottie.e;
import com.airbnb.lottie.f;
import com.airbnb.lottie.l;
import com.airbnb.lottie.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final b aAs;
    private final Context appContext;
    private final String url;

    public static m<e> v(Context context, String str) {
        return new c(context, str).tJ();
    }

    private c(Context context, String str) {
        this.appContext = context.getApplicationContext();
        this.url = str;
        this.aAs = new b(this.appContext, str);
    }

    private m<e> tJ() {
        return new m<>(new Callable<l<e>>() { // from class: com.airbnb.lottie.d.c.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: rA, reason: merged with bridge method [inline-methods] */
            public l<e> call() throws Exception {
                return c.this.tK();
            }
        });
    }

    public l<e> tK() {
        e eVarTL = tL();
        if (eVarTL != null) {
            return new l<>(eVarTL);
        }
        d.aq("Animation for " + this.url + " not found in cache. Fetching from network.");
        return tM();
    }

    private e tL() {
        l<e> lVarA;
        j<a, InputStream> jVarTI = this.aAs.tI();
        if (jVarTI == null) {
            return null;
        }
        a aVar = jVarTI.first;
        InputStream inputStream = jVarTI.second;
        if (aVar == a.Zip) {
            lVarA = f.a(new ZipInputStream(inputStream), this.url);
        } else {
            lVarA = f.a(inputStream, this.url);
        }
        if (lVarA.getValue() != null) {
            return lVarA.getValue();
        }
        return null;
    }

    private l<e> tM() {
        try {
            return tN();
        } catch (IOException e) {
            return new l<>((Throwable) e);
        }
    }

    private l tN() throws IOException {
        a aVar;
        l<e> lVarA;
        d.aq("Fetching " + this.url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.url).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        if (httpURLConnection.getErrorStream() != null || httpURLConnection.getResponseCode() != 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    return new l((Throwable) new IllegalArgumentException("Unable to fetch " + this.url + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + ((Object) sb)));
                }
            }
        } else {
            String contentType = httpURLConnection.getContentType();
            byte b2 = -1;
            int iHashCode = contentType.hashCode();
            if (iHashCode != -1248325150) {
                if (iHashCode == -43840953 && contentType.equals("application/json")) {
                    b2 = 1;
                }
            } else if (contentType.equals("application/zip")) {
                b2 = 0;
            }
            if (b2 == 0) {
                d.aq("Handling zip response.");
                aVar = a.Zip;
                lVarA = f.a(new ZipInputStream(new FileInputStream(this.aAs.a(httpURLConnection.getInputStream(), aVar))), this.url);
            } else {
                d.aq("Received json response.");
                aVar = a.Json;
                lVarA = f.a(new FileInputStream(new File(this.aAs.a(httpURLConnection.getInputStream(), aVar).getAbsolutePath())), this.url);
            }
            if (lVarA.getValue() != null) {
                this.aAs.a(aVar);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Completed fetch from network. Success: ");
            sb2.append(lVarA.getValue() != null);
            d.aq(sb2.toString());
            return lVarA;
        }
    }
}
