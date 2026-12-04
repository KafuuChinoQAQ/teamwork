package com.ximalaya.ting.android.host.manager.c;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class x {
    private static volatile x bXV;

    public interface a {
        void MJ();
    }

    public static x Tn() {
        if (bXV == null) {
            synchronized (x.class) {
                if (bXV == null) {
                    bXV = new x();
                }
            }
        }
        return bXV;
    }

    public void a(final MainActivity mainActivity, final a aVar) {
        if (k(mainActivity)) {
            HashMap map = new HashMap();
            map.put("isFirstInstalled", String.valueOf(true));
            CommonRequestM.queryPutInIting(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.setting.a>() { // from class: com.ximalaya.ting.android.host.manager.c.x.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.setting.a aVar2) {
                    MainActivity mainActivity2 = mainActivity;
                    if (mainActivity2 == null || mainActivity2.isFinishing()) {
                        a aVar3 = aVar;
                        if (aVar3 != null) {
                            aVar3.MJ();
                            return;
                        }
                        return;
                    }
                    if (aVar2 == null || TextUtils.isEmpty(aVar2.utingUrl)) {
                        a aVar4 = aVar;
                        if (aVar4 != null) {
                            aVar4.MJ();
                            return;
                        }
                        return;
                    }
                    String str = aVar2.utingUrl;
                    if (str.startsWith("iting://") || str.startsWith("uting://")) {
                        try {
                            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(mainActivity, Uri.parse(str));
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            a aVar5 = aVar;
                            if (aVar5 != null) {
                                aVar5.MJ();
                                return;
                            }
                            return;
                        }
                    }
                    if (str.startsWith("http") || str.startsWith("https")) {
                        Bundle bundle = new Bundle();
                        bundle.putString("extra_url", str);
                        mainActivity.a(NativeHybridFragment.H(bundle), (View) null);
                    } else {
                        a aVar6 = aVar;
                        if (aVar6 != null) {
                            aVar6.MJ();
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.MJ();
                    }
                }
            });
        } else if (aVar != null) {
            aVar.MJ();
        }
    }

    private boolean k(MainActivity mainActivity) {
        if (mainActivity == null) {
            return false;
        }
        return com.ximalaya.ting.android.host.util.a.l.cs(mainActivity);
    }
}
