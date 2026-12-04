package com.ximalaya.ting.android.host.adapter;

import android.support.v4.app.Fragment;
import android.support.v4.app.j;
import android.support.v4.app.n;
import android.view.ViewGroup;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.opensdk.a.b;

/* JADX INFO: loaded from: classes2.dex */
public class a extends n {
    @Override // android.support.v4.app.n
    public Fragment bi(int i) {
        return null;
    }

    @Override // android.support.v4.view.o
    public int getCount() {
        return 0;
    }

    public a(j jVar) {
        super(jVar);
    }

    @Override // android.support.v4.app.n, android.support.v4.view.o
    public void l(ViewGroup viewGroup) throws Exception {
        try {
            super.l(viewGroup);
        } catch (Exception e) {
            e.printStackTrace();
            if (b.isDebug) {
                throw e;
            }
            CrashReport.postCatchedException(e);
        }
    }
}
