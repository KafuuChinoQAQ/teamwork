package com.alipay.sdk.widget;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {
    final /* synthetic */ a aCC;

    c(a aVar) {
        this.aCC = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.aCC.aCA == null || !this.aCC.aCA.isShowing()) {
            return;
        }
        try {
            this.aCC.l.removeMessages(1);
            this.aCC.aCA.dismiss();
        } catch (Exception e) {
            com.alipay.sdk.i.d.a(e);
        }
    }
}
