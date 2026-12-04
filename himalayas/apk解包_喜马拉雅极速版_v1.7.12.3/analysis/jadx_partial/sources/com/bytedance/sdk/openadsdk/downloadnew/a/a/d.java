package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.n;
import com.ss.android.a.a.a.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.ss.android.a.a.a.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f2002a;

    @Override // com.ss.android.a.a.a.f
    public void a(Activity activity, int i, String[] strArr, int[] iArr) {
    }

    public d(Context context) {
        this.f2002a = new WeakReference<>(context);
    }

    @Override // com.ss.android.a.a.a.f
    public void a(Activity activity, final String[] strArr, final l lVar) {
        boolean z;
        TTCustomController tTCustomControllerC;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else {
                    if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(strArr[i])) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            if (z && (tTCustomControllerC = com.bytedance.sdk.openadsdk.core.h.b().c()) != null && lVar != null && !tTCustomControllerC.isCanUseWriteExternal()) {
                lVar.a("android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 23 && com.ss.android.downloadlib.d.h.a((Context) activity) < 23) {
            if (lVar != null) {
                lVar.a();
            }
        } else if (strArr == null || strArr.length <= 0) {
            if (lVar != null) {
                lVar.a();
            }
        } else {
            long jHashCode = hashCode();
            for (String str : strArr) {
                jHashCode += (long) str.hashCode();
            }
            com.bytedance.sdk.openadsdk.utils.h.a(String.valueOf(jHashCode), strArr, new com.bytedance.sdk.openadsdk.utils.h.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.d.1
                @Override // com.bytedance.sdk.openadsdk.utils.h.a
                public void a() {
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a();
                    }
                    com.bytedance.sdk.openadsdk.f.a.a().a(true, strArr);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.h.a
                public void a(String str2) {
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a(str2);
                    }
                    com.bytedance.sdk.openadsdk.f.a.a().a(false, new String[]{str2});
                }
            });
        }
    }

    @Override // com.ss.android.a.a.a.f
    public boolean a(Context context, String str) {
        TTCustomController tTCustomControllerC;
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(str) && (tTCustomControllerC = com.bytedance.sdk.openadsdk.core.h.b().c()) != null && !tTCustomControllerC.isCanUseWriteExternal()) {
            return false;
        }
        if (context == null) {
            context = n.a();
        }
        return com.bytedance.sdk.openadsdk.core.g.d.a().a(context, str);
    }
}
