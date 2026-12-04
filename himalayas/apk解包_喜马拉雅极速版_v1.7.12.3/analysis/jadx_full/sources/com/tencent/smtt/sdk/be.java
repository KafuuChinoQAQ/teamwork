package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class be implements TbsReaderView.ReaderCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsReaderPredownload f3752a;

    be(TbsReaderPredownload tbsReaderPredownload) {
        this.f3752a = tbsReaderPredownload;
    }

    @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
    public void onCallBackAction(Integer num, Object obj, Object obj2) {
        int iIntValue;
        if (num.intValue() == 5012 && 5014 != (iIntValue = ((Integer) obj).intValue())) {
            if (5013 == iIntValue || iIntValue == 0) {
                this.f3752a.a(0);
            } else {
                this.f3752a.a(-1);
            }
            TbsReaderPredownload tbsReaderPredownload = this.f3752a;
            tbsReaderPredownload.j = "";
            tbsReaderPredownload.a(3, 100);
        }
    }
}
