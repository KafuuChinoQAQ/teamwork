package com.google.gson;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public k bX(String str) throws t {
        return b(new StringReader(str));
    }

    public k b(Reader reader) throws t, l {
        try {
            com.google.gson.d.a aVar = new com.google.gson.d.a(reader);
            k kVarH = h(aVar);
            if (!kVarH.zb() && aVar.zw() != com.google.gson.d.b.END_DOCUMENT) {
                throw new t("Did not consume the entire document.");
            }
            return kVarH;
        } catch (com.google.gson.d.d e) {
            throw new t(e);
        } catch (IOException e2) {
            throw new l(e2);
        } catch (NumberFormatException e3) {
            throw new t(e3);
        }
    }

    public k h(com.google.gson.d.a aVar) throws t, l {
        boolean zIsLenient = aVar.isLenient();
        aVar.setLenient(true);
        try {
            try {
                try {
                    k kVarH = com.google.gson.b.l.h(aVar);
                    aVar.setLenient(zIsLenient);
                    return kVarH;
                } catch (StackOverflowError e) {
                    throw new o("Failed parsing JSON source: " + aVar + " to Json", e);
                }
            } catch (OutOfMemoryError e2) {
                throw new o("Failed parsing JSON source: " + aVar + " to Json", e2);
            }
        } catch (Throwable th) {
            aVar.setLenient(zIsLenient);
            throw th;
        }
    }
}
