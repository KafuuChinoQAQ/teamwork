package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.ShareFailMsg;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    private com.tencent.tauth.b chs;

    public f(IShareDstType.IShareTypeEnum iShareTypeEnum) {
        super(iShareTypeEnum);
        this.chs = new com.tencent.tauth.b() { // from class: com.ximalaya.ting.android.shareservice.f.1
            @Override // com.tencent.tauth.b
            public void aX(Object obj) {
                f.this.shareSuccess();
            }

            @Override // com.tencent.tauth.b
            public void a(com.tencent.tauth.d dVar) {
                f.this.shareFail(new ShareFailMsg(1, dVar.errorMessage));
            }

            @Override // com.tencent.tauth.b
            public void onCancel() {
                f.this.shareFail(new ShareFailMsg(2, "分享取消！"));
            }
        };
    }

    @Override // com.ximalaya.ting.android.shareservice.a
    public void T(Activity activity) {
        com.tencent.tauth.c cVarE = com.tencent.tauth.c.e(com.ximalaya.ting.android.wxcallback.wxsharelogin.a.QQ_APP_ID, activity.getApplicationContext());
        d.a aVar = (d.a) this.cXp;
        if (aVar.arB() != null) {
            aVar.arB().setTencentIUIListener(this.chs);
        }
        if (aVar.arC() == 0) {
            a(cVarE, activity, aVar);
        } else {
            b(cVarE, activity, aVar);
        }
    }

    private void a(com.tencent.tauth.c cVar, Activity activity, d.a aVar) {
        cVar.a(activity, aVar.getBundle(), this.chs);
    }

    private void b(com.tencent.tauth.c cVar, Activity activity, d.a aVar) {
        cVar.d(activity, aVar.getBundle(), this.chs);
    }
}
