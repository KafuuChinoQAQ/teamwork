package com.tencent.smtt.sdk;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
class bg implements TbsReaderView.ReaderCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsReaderView f3754a;

    bg(TbsReaderView tbsReaderView) {
        this.f3754a = tbsReaderView;
    }

    @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
    public void onCallBackAction(Integer num, Object obj, Object obj2) {
        TbsReaderView tbsReaderView;
        String str;
        Bundle bundle;
        TbsReaderView tbsReaderView2;
        String str2;
        int iIntValue = num.intValue();
        Bundle bundle2 = null;
        boolean z = true;
        if (iIntValue != 5026) {
            if (iIntValue != 5030) {
                switch (iIntValue) {
                    case TbsReaderView.ReaderCallback.READER_PDF_LIST /* 5008 */:
                        if (!com.tencent.smtt.sdk.a.d.c(this.f3754a.f3646a)) {
                            num = Integer.valueOf(TbsReaderView.ReaderCallback.INSTALL_QB);
                            String resString = TbsReaderView.getResString(this.f3754a.f3646a, TbsReaderView.ReaderCallback.READER_PLUGIN_RES_PDF_GUIDE);
                            bundle = new Bundle();
                            bundle.putString("tip", resString);
                            bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD);
                            bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_PDF_ID);
                            tbsReaderView2 = this.f3754a;
                            str2 = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DIALOG;
                            tbsReaderView2.userStatistics(str2);
                            obj = bundle;
                            z = false;
                        } else {
                            String string = "";
                            if (obj != null) {
                                bundle2 = (Bundle) obj;
                                string = bundle2.getString("docpath");
                            }
                            QbSdk.startQBForDoc(this.f3754a.f3646a, string, 4, 0, "pdf", bundle2);
                            tbsReaderView = this.f3754a;
                            str = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_BROWSER;
                            tbsReaderView.userStatistics(str);
                        }
                        break;
                    case TbsReaderView.ReaderCallback.READER_PPT_PLAY_MODEL /* 5009 */:
                        if (!com.tencent.smtt.sdk.a.d.c(this.f3754a.f3646a)) {
                            num = Integer.valueOf(TbsReaderView.ReaderCallback.INSTALL_QB);
                            String resString2 = TbsReaderView.getResString(this.f3754a.f3646a, TbsReaderView.ReaderCallback.READER_PLUGIN_RES_PPT_GUIDE);
                            bundle = new Bundle();
                            bundle.putString("tip", resString2);
                            bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD);
                            bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_PPT_ID);
                            tbsReaderView2 = this.f3754a;
                            str2 = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DIALOG;
                            tbsReaderView2.userStatistics(str2);
                            obj = bundle;
                            z = false;
                        } else {
                            String string2 = "";
                            if (obj != null) {
                                bundle2 = (Bundle) obj;
                                string2 = bundle2.getString("docpath");
                            }
                            QbSdk.startQBForDoc(this.f3754a.f3646a, string2, 4, 0, "", bundle2);
                            tbsReaderView = this.f3754a;
                            str = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_BROWSER;
                            tbsReaderView.userStatistics(str);
                        }
                        break;
                    case TbsReaderView.ReaderCallback.READER_TXT_READING_MODEL /* 5010 */:
                        if (!com.tencent.smtt.sdk.a.d.c(this.f3754a.f3646a)) {
                            num = Integer.valueOf(TbsReaderView.ReaderCallback.INSTALL_QB);
                            String resString3 = TbsReaderView.getResString(this.f3754a.f3646a, TbsReaderView.ReaderCallback.READER_PLUGIN_RES_TXT_GUIDE);
                            bundle = new Bundle();
                            bundle.putString("tip", resString3);
                            bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD);
                            bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_TXT_ID);
                            tbsReaderView2 = this.f3754a;
                            str2 = TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DIALOG;
                            tbsReaderView2.userStatistics(str2);
                            obj = bundle;
                            z = false;
                        } else {
                            String string3 = "";
                            if (obj != null) {
                                bundle2 = (Bundle) obj;
                                string3 = bundle2.getString("docpath");
                            }
                            QbSdk.startQBForDoc(this.f3754a.f3646a, string3, 4, 0, "txt", bundle2);
                        }
                        break;
                    default:
                        z = false;
                        break;
                }
            } else if (obj != null) {
                Bundle bundle3 = (Bundle) obj;
                TbsReaderView.gReaderPackName = bundle3.getString("name");
                TbsReaderView.gReaderPackVersion = bundle3.getString(com.ximalaya.ting.android.hybridview.e.a.cHK);
            }
        } else if (com.tencent.smtt.sdk.a.d.c(this.f3754a.f3646a)) {
            String string4 = "";
            if (obj != null) {
                bundle2 = (Bundle) obj;
                string4 = bundle2.getString("docpath");
            }
            QbSdk.startQBForDoc(this.f3754a.f3646a, string4, 4, 0, "doc", bundle2);
            tbsReaderView = this.f3754a;
            str = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_BROWSER;
            tbsReaderView.userStatistics(str);
        } else {
            num = Integer.valueOf(TbsReaderView.ReaderCallback.INSTALL_QB);
            String resString4 = TbsReaderView.getResString(this.f3754a.f3646a, TbsReaderView.ReaderCallback.READER_PLUGIN_RES_DOC_GUIDE);
            bundle = new Bundle();
            bundle.putString("tip", resString4);
            bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD);
            bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_DOC_ID);
            tbsReaderView2 = this.f3754a;
            str2 = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DIALOG;
            tbsReaderView2.userStatistics(str2);
            obj = bundle;
            z = false;
        }
        if (this.f3754a.d == null || z) {
            return;
        }
        this.f3754a.d.onCallBackAction(num, obj, obj2);
    }
}
