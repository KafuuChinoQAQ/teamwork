package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static com.airbnb.lottie.c.a.b f(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return a(jsonReader, eVar, true);
    }

    public static com.airbnb.lottie.c.a.b a(JsonReader jsonReader, com.airbnb.lottie.e eVar, boolean z) throws IOException {
        return new com.airbnb.lottie.c.a.b(a(jsonReader, z ? com.airbnb.lottie.f.f.tZ() : 1.0f, eVar, i.aAw));
    }

    static com.airbnb.lottie.c.a.d g(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.d(a(jsonReader, eVar, o.aAy));
    }

    static com.airbnb.lottie.c.a.f h(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.f(a(jsonReader, com.airbnb.lottie.f.f.tZ(), eVar, y.aAC));
    }

    static com.airbnb.lottie.c.a.g i(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.g((List<com.airbnb.lottie.g.a<com.airbnb.lottie.g.d>>) a(jsonReader, eVar, ac.aAD));
    }

    static com.airbnb.lottie.c.a.h j(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.h(a(jsonReader, com.airbnb.lottie.f.f.tZ(), eVar, ad.aAE));
    }

    static com.airbnb.lottie.c.a.j k(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.j(a(jsonReader, eVar, h.aAv));
    }

    static com.airbnb.lottie.c.a.a l(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new com.airbnb.lottie.c.a.a(a(jsonReader, eVar, f.aAu));
    }

    static com.airbnb.lottie.c.a.c a(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i) throws IOException {
        return new com.airbnb.lottie.c.a.c(a(jsonReader, eVar, new l(i)));
    }

    private static <T> List<com.airbnb.lottie.g.a<T>> a(JsonReader jsonReader, com.airbnb.lottie.e eVar, aj<T> ajVar) throws IOException {
        return r.a(jsonReader, eVar, 1.0f, ajVar);
    }

    private static <T> List<com.airbnb.lottie.g.a<T>> a(JsonReader jsonReader, float f, com.airbnb.lottie.e eVar, aj<T> ajVar) throws IOException {
        return r.a(jsonReader, eVar, f, ajVar);
    }
}
