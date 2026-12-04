package com.ss.android.downloadlib.b;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.ss.android.a.a.a.f;
import com.ss.android.a.a.a.l;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f3190a;

    @Override // com.ss.android.a.a.a.f
    public void a(Activity activity, String[] strArr, l lVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f3190a = lVar;
            activity.requestPermissions(strArr, 1);
        } else if (lVar != null) {
            lVar.a();
        }
    }

    @Override // com.ss.android.a.a.a.f
    public boolean a(Context context, String str) {
        return context != null && android.support.v4.content.a.o(context, str) == 0;
    }

    @Override // com.ss.android.a.a.a.f
    public void a(Activity activity, int i, String[] strArr, int[] iArr) {
        l lVar;
        if (iArr.length <= 0 || (lVar = this.f3190a) == null) {
            return;
        }
        if (iArr[0] == -1) {
            lVar.a(strArr[0]);
        } else if (iArr[0] == 0) {
            lVar.a();
        }
    }
}
