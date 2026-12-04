package com.ximalaya.ting.android.host.fragment.other.web;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.ximalaya.ting.android.host.b.j;
import com.ximalaya.ting.android.host.util.u;

/* JADX INFO: loaded from: classes2.dex */
public class e implements j {
    private final com.ximalaya.ting.android.host.fragment.web.a.b bIJ;
    private Uri bIK;
    private final Context mContext;

    @Override // com.ximalaya.ting.android.host.b.j
    public void ND() {
    }

    public e(com.ximalaya.ting.android.host.fragment.web.a.b bVar) {
        this.bIJ = bVar;
        this.mContext = this.bIJ.getActivity().getApplicationContext();
    }

    public Uri NU() {
        return this.bIK;
    }

    @Override // com.ximalaya.ting.android.host.b.j
    public void c(int i, Intent intent) {
        if (this.bIJ.Oz() == null) {
            return;
        }
        this.bIK = u.cmG;
        if (i == 10) {
            b(this.bIK, true);
        } else if (i == 11) {
            b(u.h(this.mContext, intent.getData()), true);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.j
    public void NE() {
        if (this.bIJ.Oz() != null) {
            this.bIJ.Oz().onReceiveValue(null);
            this.bIJ.c(null);
        }
    }

    public void b(Uri uri, boolean z) {
        com.ximalaya.ting.android.framework.g.c.a(uri, z, new com.ximalaya.ting.android.framework.g.c.a() { // from class: com.ximalaya.ting.android.host.fragment.other.web.e.1
            @Override // com.ximalaya.ting.android.framework.g.c.a
            public void a(final Uri uri2, final boolean z2) {
                if (e.this.bIJ.isAdded()) {
                    e.this.bIJ.getActivity().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.other.web.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.bIJ.p(z2 ? uri2 : null);
                            e.this.bIJ.q(uri2);
                        }
                    });
                }
            }
        });
    }
}
