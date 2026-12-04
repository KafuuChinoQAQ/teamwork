package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class n {

    public interface a {
        void a();

        void a(byte[] bArr);
    }

    public static void a(Context context, String str, int i, final a aVar) {
        com.bytedance.sdk.openadsdk.g.e.a(context).f().a(str, new com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b() { // from class: com.bytedance.sdk.openadsdk.utils.n.1
            @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
            public void a(com.bytedance.sdk.openadsdk.g.a.b.c cVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
            public void a(String str2, byte[] bArr) {
                if (bArr != null && bArr.length > 0 && aVar != null) {
                    t.b("ImageBytesHelper: ", "图片数据返回成功" + bArr.length);
                    aVar.a(bArr);
                    return;
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
            public void b(com.bytedance.sdk.openadsdk.g.a.b.c cVar) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        }, i, i);
    }

    public static Drawable a(byte[] bArr, int i) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }
}
