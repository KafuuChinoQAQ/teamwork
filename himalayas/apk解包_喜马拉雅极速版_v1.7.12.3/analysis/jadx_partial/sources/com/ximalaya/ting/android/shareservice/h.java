package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import android.content.Intent;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.ShareFailMsg;

/* JADX INFO: loaded from: classes2.dex */
public class h extends com.ximalaya.ting.android.shareservice.a {

    private interface b {
        void mZ(int i);
    }

    public h(IShareDstType.IShareTypeEnum iShareTypeEnum) {
        super(iShareTypeEnum);
    }

    @Override // com.ximalaya.ting.android.shareservice.a
    protected void T(Activity activity) {
        a.arJ().a(new b() { // from class: com.ximalaya.ting.android.shareservice.h.1
            @Override // com.ximalaya.ting.android.shareservice.h.b
            public void mZ(int i) {
                if (i == 0) {
                    h.this.shareSuccess();
                } else if (i == 1) {
                    h.this.shareFail(new ShareFailMsg(6, "分享失败！"));
                } else {
                    h.this.shareFail(new ShareFailMsg(2, "分享取消！"));
                }
            }
        });
        Intent intent = new Intent(activity, (Class<?>) SinaWBShareActivity.class);
        intent.putExtra("wb_model", (d.b) this.cXp);
        activity.startActivity(intent);
    }

    static class a {
        private static a cXM;
        private b cXN;

        a() {
        }

        public void a(b bVar) {
            this.cXN = bVar;
        }

        public static a arJ() {
            if (cXM == null) {
                cXM = new a();
            }
            return cXM;
        }

        public void na(int i) {
            b bVar = this.cXN;
            if (bVar != null) {
                bVar.mZ(i);
            }
            release();
        }

        private void release() {
            if (cXM != null) {
                cXM = null;
            }
        }
    }
}
