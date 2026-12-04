package com.ximalaya.ting.android.host.hybrid.provider.j;

import android.app.Activity;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.util.a.j;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.pay.basepay.PayActionHelper;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private Activity mActivity;

    public a(Activity activity) {
        this.mActivity = activity;
    }

    public void a(String str, p pVar, final d.a aVar) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PayActionHelper.a(this.mActivity, pVar.getAttachFragment(), str, new PayActionHelper.a() { // from class: com.ximalaya.ting.android.host.hybrid.provider.j.a.1
            @Override // com.ximalaya.ting.android.pay.basepay.PayActionHelper.a
            public void a(com.ximalaya.ting.android.pay.basepay.a aVar2) {
                if (aVar2 != null) {
                    if (aVar2.retCode == 0) {
                        aVar.b(new z(aVar2.retCode, j.jK(aVar2.errorMsg) ? "支付成功" : aVar2.errorMsg));
                        return;
                    } else if (aVar2.retCode == -101) {
                        aVar.b(new z(-101L, j.jK(aVar2.errorMsg) ? "支付失败" : aVar2.errorMsg));
                        return;
                    } else {
                        aVar.b(new z(-1L, j.jK(aVar2.errorMsg) ? "支付失败" : aVar2.errorMsg));
                        return;
                    }
                }
                aVar.b(new z(-1L, "支付异常"));
            }
        });
    }
}
