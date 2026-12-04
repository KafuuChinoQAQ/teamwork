package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ai;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.bytedance.sdk.openadsdk.core.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.e.i f1796a;

    public c(Context context, k kVar, String str, int i) {
        super(context, kVar, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.b
    protected com.bytedance.sdk.openadsdk.core.e.e a(int i, int i2, int i3, int i4, long j, long j2, View view, View view2) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int i5;
        int i6;
        long j3;
        long j4;
        this.v = 1;
        this.w = 0;
        this.x = 0;
        int[] iArrA = ai.a(view);
        if (iArrA == null || iArrA.length != 2) {
            iA = i;
            iA2 = i2;
            iA3 = i3;
            iA4 = i4;
            i5 = 0;
            i6 = 0;
        } else {
            i5 = iArrA[0];
            i6 = iArrA[1];
            iA = ((int) ai.a(this.f1622b, i)) + i5;
            iA2 = ((int) ai.a(this.f1622b, i2)) + i6;
            iA3 = ((int) ai.a(this.f1622b, i3)) + i5;
            iA4 = ((int) ai.a(this.f1622b, i4)) + i6;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        com.bytedance.sdk.openadsdk.core.e.i iVar = this.f1796a;
        if (iVar != null) {
            j3 = iVar.e;
            j4 = this.f1796a.f;
            iArr[0] = ((int) ai.a(this.f1622b, this.f1796a.g)) + i5;
            iArr[1] = ((int) ai.a(this.f1622b, this.f1796a.h)) + i6;
            int iA5 = (int) ai.a(this.f1622b, this.f1796a.i);
            int iA6 = (int) ai.a(this.f1622b, this.f1796a.j);
            iArr2[0] = iA5;
            iArr2[1] = iA6;
        } else {
            j3 = j;
            j4 = j2;
        }
        return new com.bytedance.sdk.openadsdk.core.e.e.a().d(iA).c(iA2).b(iA3).a(iA4).b(j3).a(j4).b(iArrA).a(iArr).c(ai.b(view)).d(iArr2).e(this.v).f(this.w).g(this.x).a();
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        this.f1796a = iVar;
    }
}
