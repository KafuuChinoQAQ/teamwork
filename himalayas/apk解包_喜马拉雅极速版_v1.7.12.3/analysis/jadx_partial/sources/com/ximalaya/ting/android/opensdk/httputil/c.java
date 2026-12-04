package com.ximalaya.ting.android.opensdk.httputil;

import java.io.IOException;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private ac cKc;

    public c(ac acVar) {
        this.cKc = acVar;
    }

    public int getStatusCode() {
        return this.cKc.aDD();
    }

    public String akU() throws IOException {
        try {
            return this.cKc.aDE().string();
        } catch (Exception e) {
            if (e instanceof IOException) {
                throw e;
            }
            throw new IOException("cause:" + e.getMessage());
        }
    }
}
