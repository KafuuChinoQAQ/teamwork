package com.alipay.sdk.widget;

import com.alipay.sdk.widget.a.AlertDialogC0045a;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {
    final /* synthetic */ a aCC;

    b(a aVar) {
        this.aCC = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.aCC.aCA == null) {
            a aVar = this.aCC;
            aVar.aCA = aVar.new AlertDialogC0045a(aVar.aCB);
            this.aCC.aCA.setCancelable(this.aCC.k);
        }
        try {
            if (this.aCC.aCA.isShowing()) {
                return;
            }
            this.aCC.aCA.show();
            this.aCC.l.sendEmptyMessageDelayed(1, 15000L);
        } catch (Exception e) {
            com.alipay.sdk.i.d.a(e);
        }
    }
}
