package com.bytedance.sdk.openadsdk.core;

import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface o<T> {

    public interface a {
        void a(boolean z, long j, long j2);
    }

    public interface b {
        void a(int i, String str);

        void a(com.bytedance.sdk.openadsdk.core.e.a aVar);
    }

    public interface c {
        void a(int i, String str);

        void a(p.c cVar);
    }

    com.bytedance.sdk.openadsdk.c.h a(List<T> list);

    com.bytedance.sdk.openadsdk.c.h a(JSONObject jSONObject);

    com.bytedance.sdk.openadsdk.core.e.o a();

    void a(int i, String str, String str2, Bitmap bitmap);

    void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.l lVar, int i, b bVar);

    void a(com.bytedance.sdk.openadsdk.core.e.k kVar, List<FilterWord> list);

    void a(String str, String str2, a aVar);

    void a(JSONObject jSONObject, c cVar);

    boolean a(JSONObject jSONObject, int i);
}
