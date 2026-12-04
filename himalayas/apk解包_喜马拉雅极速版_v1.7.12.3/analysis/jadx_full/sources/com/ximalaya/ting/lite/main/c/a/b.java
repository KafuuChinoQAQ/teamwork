package com.ximalaya.ting.lite.main.c.a;

import android.support.v4.app.FragmentActivity;
import android.support.v4.app.j;
import com.ximalaya.ting.android.host.c.e;
import com.ximalaya.ting.android.host.c.q;
import com.ximalaya.ting.android.opensdk.b.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment;
import com.ximalaya.ting.lite.main.model.a.f;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static void i(final FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        final m mVarFr = m.fr(fragmentActivity);
        String strAE = q.RH().aE(System.currentTimeMillis());
        String string = mVarFr.getString("sp_key_task_center_pop_can_next_show_day");
        e.log("我页网赚--日期save:" + string);
        e.log("我页网赚--日期curr:" + strAE);
        if (string == null) {
            string = "";
        }
        long j = 0;
        long j2 = mVarFr.getLong("sp_key_task_center_pop_next_show_ts", 0L);
        if (string.equals(strAE)) {
            j = j2;
        } else {
            e.log("我页网赚--不一致清除保存的次数:重置日期");
            mVarFr.m("sp_key_task_center_pop_show_number", 0);
            mVarFr.av("sp_key_task_center_pop_can_next_show_day", strAE);
            mVarFr.j("sp_key_task_center_pop_next_show_ts", 0L);
        }
        e.log("我页网赚--:nextTs=" + j);
        e.log("我页网赚--:currTs=" + System.currentTimeMillis());
        if (System.currentTimeMillis() < j) {
            e.log("我页网赚--:没有达到展示的时间return");
        } else {
            e.log("我页网赚--发起请求");
            com.ximalaya.ting.lite.main.d.a.C(new HashMap(), new c<f>() { // from class: com.ximalaya.ting.lite.main.c.a.b.1
                private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                static {
                    ajc$preClinit();
                }

                private static void ajc$preClinit() {
                    org.a.b.b.b bVar = new org.a.b.b.b("TaskCenterResourcePopManager.java", AnonymousClass1.class);
                    ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.earn.dialog.CommonPopupDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 115);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(f fVar) {
                    List<com.ximalaya.ting.lite.main.model.a.e> list;
                    com.ximalaya.ting.lite.main.model.a.e eVar;
                    if (fVar == null || fVar.popInterval <= 0 || (list = fVar.resources) == null || list.size() == 0 || (eVar = list.get(0)) == null || !eVar.checkParams() || eVar.showTimesOneDay <= 0) {
                        return;
                    }
                    int i = mVarFr.getInt("sp_key_task_center_pop_show_number", 0);
                    e.log("我页网赚--当前已经展示的次数==" + i);
                    e.log("我页网赚--最大可展展示的次数==" + eVar.showTimesOneDay);
                    if (i >= eVar.showTimesOneDay) {
                        return;
                    }
                    mVarFr.j("sp_key_task_center_pop_next_show_ts", System.currentTimeMillis() + ((long) (fVar.popInterval * 60000)));
                    mVarFr.m("sp_key_task_center_pop_show_number", i + 1);
                    com.ximalaya.ting.android.host.model.earn.c cVar = new com.ximalaya.ting.android.host.model.earn.c(1);
                    cVar.imageUrl = eVar.image;
                    cVar.linkUrl = eVar.targetUrl;
                    CommonPopupDialogFragment commonPopupDialogFragment = new CommonPopupDialogFragment();
                    commonPopupDialogFragment.setArguments(CommonPopupDialogFragment.a(cVar));
                    j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, commonPopupDialogFragment, supportFragmentManager, "");
                    try {
                        commonPopupDialogFragment.a(supportFragmentManager, "");
                    } finally {
                        PluginAgent.aspectOf().afterDFShow(aVarA);
                    }
                }
            });
        }
    }
}
