package com.ximalaya.ting.android.host.manager.l;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.earn.HasLoginEarnGuideDataModel;
import com.ximalaya.ting.android.host.model.earn.q;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static String ccq;
    private static String ccr;
    private static String ccs;
    public static String cct;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("EarnHomeGuideDialogManager.java", i.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 426);
    }

    static {
        ajc$preClinit();
        ccq = "sp_key_no_login_reward_guide_show_time_v2";
        ccr = "sp_key_21yuan_float_view_show_ts";
        ccs = "login_newer_award_finish_";
        cct = "no_login_can_show_21yuan_guide";
    }

    public static void a(final FragmentActivity fragmentActivity, final com.ximalaya.ting.android.host.b.h hVar) {
        final com.ximalaya.ting.android.host.model.earn.k kVarWg = Wg();
        if (kVarWg == null || !kVarWg.isNoLoginGuideCanShow()) {
            if (hVar != null) {
                hVar.MI();
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=开关关闭");
            return;
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (hVar != null) {
                hVar.MI();
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=已登录");
            return;
        }
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        if (!Wc()) {
            if (hVar != null) {
                hVar.MI();
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=该设备不再发起21元请求");
        } else if (Wd()) {
            if (hVar != null) {
                hVar.MI();
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=今天已经弹出过1次了¬");
        } else {
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=发起请求");
            CommonRequestM.requestIsEarnCanObtainReward(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<q>() { // from class: com.ximalaya.ting.android.host.manager.l.i.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(q qVar) {
                    if (qVar == null) {
                        com.ximalaya.ting.android.host.b.h hVar2 = hVar;
                        if (hVar2 != null) {
                            hVar2.MI();
                            return;
                        }
                        return;
                    }
                    if (!qVar.needPop) {
                        com.ximalaya.ting.android.host.b.h hVar3 = hVar;
                        if (hVar3 != null) {
                            hVar3.MI();
                        }
                        i.Wf();
                        com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=已经领取过奖励了，之后21元弹框之后不需要再次弹出");
                        return;
                    }
                    com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=可以弹出弹框==");
                    com.ximalaya.ting.android.framework.c.h.bZ(fragmentActivity).a(kVarWg.image, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.manager.l.i.1.1
                        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                        static {
                            ajc$preClinit();
                        }

                        private static void ajc$preClinit() {
                            org.a.b.b.b bVar = new org.a.b.b.b("EarnHomeGuideDialogManager.java", C02371.class);
                            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 139);
                        }

                        @Override // com.ximalaya.ting.android.framework.c.h.a
                        public void e(String str, Bitmap bitmap) {
                            if (fragmentActivity == null || fragmentActivity.isFinishing()) {
                                return;
                            }
                            if (bitmap == null) {
                                if (hVar != null) {
                                    hVar.MI();
                                    return;
                                }
                                return;
                            }
                            try {
                                BaseDialogFragment baseDialogFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().a(hVar);
                                android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragmentA, supportFragmentManager, "");
                                try {
                                    baseDialogFragmentA.a(supportFragmentManager, "");
                                    PluginAgent.aspectOf().afterDFShow(aVarA);
                                    com.ximalaya.ting.android.opensdk.util.m.fr(fragmentActivity).av(i.ccq, i.Wj());
                                } catch (Throwable th) {
                                    PluginAgent.aspectOf().afterDFShow(aVarA);
                                    throw th;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                if (hVar != null) {
                                    hVar.MI();
                                }
                            }
                        }
                    });
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    com.ximalaya.ting.android.host.b.h hVar2 = hVar;
                    if (hVar2 != null) {
                        hVar2.MI();
                    }
                }
            });
        }
    }

    public static boolean Wc() {
        return com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).getBoolean(cct, true);
    }

    private static boolean Wd() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(myApplicationContext).getString(ccq);
        return !TextUtils.isEmpty(string) && string.equals(Wj());
    }

    private static boolean We() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(myApplicationContext).getString(ccr);
        return !TextUtils.isEmpty(string) && string.equals(Wj());
    }

    public static void Wf() {
        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(cct, false);
    }

    public static void eh(final boolean z) {
        a(new com.ximalaya.ting.android.host.manager.l.a.e() { // from class: com.ximalaya.ting.android.host.manager.l.i.2
            @Override // com.ximalaya.ting.android.host.manager.l.a.e
            public void b(final q qVar) {
                Activity topActivity = BaseApplication.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    final FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
                    if (z) {
                        a.a(fragmentActivity, new com.ximalaya.ting.android.host.manager.l.a.d() { // from class: com.ximalaya.ting.android.host.manager.l.i.2.1
                            @Override // com.ximalaya.ting.android.host.manager.l.a.d
                            public void Wk() {
                                q qVar2 = qVar;
                                if (qVar2 != null) {
                                    i.a(fragmentActivity, qVar2);
                                }
                            }
                        });
                    } else if (qVar != null) {
                        i.a(fragmentActivity, qVar);
                    }
                }
            }
        });
    }

    public static void a(final com.ximalaya.ting.android.host.manager.l.a.e eVar) {
        com.ximalaya.ting.android.host.model.earn.k kVarWg = Wg();
        if (kVarWg == null || !kVarWg.isHasLoginGuideCanShow()) {
            if (eVar != null) {
                eVar.b(null);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:开关关闭");
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (eVar != null) {
                eVar.b(null);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录");
            return;
        }
        if (com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).getBoolean(ccs + com.ximalaya.ting.android.host.manager.a.c.getUid(), false)) {
            if (eVar != null) {
                eVar.b(null);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:已经领取过奖励了===");
        } else {
            com.ximalaya.ting.android.host.c.e.log("登录奖励:请求接口===");
            CommonRequestM.requestIsEarnCanObtainReward(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<q>() { // from class: com.ximalaya.ting.android.host.manager.l.i.3
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(q qVar) {
                    if (qVar == null) {
                        com.ximalaya.ting.android.host.manager.l.a.e eVar2 = eVar;
                        if (eVar2 != null) {
                            eVar2.b(null);
                            return;
                        }
                        return;
                    }
                    if (!qVar.isHasLoginAwardEnable()) {
                        com.ximalaya.ting.android.host.manager.l.a.e eVar3 = eVar;
                        if (eVar3 != null) {
                            eVar3.b(null);
                        }
                        com.ximalaya.ting.android.host.c.e.log("登录奖励:奖励类型没有，已经领取过奖励，不再处理，本地保存");
                        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(i.ccs + com.ximalaya.ting.android.host.manager.a.c.getUid(), true);
                        return;
                    }
                    if (TextUtils.isEmpty(qVar.amount)) {
                        com.ximalaya.ting.android.host.manager.l.a.e eVar4 = eVar;
                        if (eVar4 != null) {
                            eVar4.b(null);
                            return;
                        }
                        return;
                    }
                    com.ximalaya.ting.android.host.c.e.log("登录奖励:可以弹出弹框");
                    com.ximalaya.ting.android.host.manager.l.a.e eVar5 = eVar;
                    if (eVar5 != null) {
                        eVar5.b(qVar);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    com.ximalaya.ting.android.host.c.e.log("登录奖励:请求失败");
                    com.ximalaya.ting.android.host.manager.l.a.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.b(null);
                    }
                }
            });
        }
    }

    public static void a(final com.ximalaya.ting.android.host.manager.l.a.b bVar) {
        com.ximalaya.ting.android.host.model.earn.k kVarWg = Wg();
        if (kVarWg == null || !kVarWg.isNoLoginGuideCanShow()) {
            if (bVar != null) {
                bVar.dQ(false);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=开关关闭");
            return;
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (bVar != null) {
                bVar.dQ(false);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=已登录");
        } else if (!Wc()) {
            if (bVar != null) {
                bVar.dQ(false);
            }
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=该设备不再发起21元请求");
        } else if (!We()) {
            com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=发起请求");
            CommonRequestM.requestIsEarnCanObtainReward(new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<q>() { // from class: com.ximalaya.ting.android.host.manager.l.i.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(q qVar) {
                    if (qVar == null) {
                        com.ximalaya.ting.android.host.manager.l.a.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.dQ(false);
                            return;
                        }
                        return;
                    }
                    if (!qVar.needPop) {
                        com.ximalaya.ting.android.host.manager.l.a.b bVar3 = bVar;
                        if (bVar3 != null) {
                            bVar3.dQ(false);
                        }
                        i.Wf();
                        com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=已经领取过奖励了，之后21元弹框之后不需要再次弹出");
                        return;
                    }
                    com.ximalaya.ting.android.host.c.e.log("登录奖励:未登录=可以弹出弹框==");
                    if (bVar != null) {
                        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).av(i.ccr, i.Wj());
                        bVar.dQ(true);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    com.ximalaya.ting.android.host.manager.l.a.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.dQ(false);
                    }
                }
            });
        } else if (bVar != null) {
            bVar.dQ(false);
        }
    }

    public static void a(FragmentActivity fragmentActivity, q qVar) {
        if (fragmentActivity == null || fragmentActivity.isFinishing() || !com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return;
        }
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.b bVarUE = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE();
            HasLoginEarnGuideDataModel hasLoginEarnGuideDataModel = new HasLoginEarnGuideDataModel();
            hasLoginEarnGuideDataModel.awardType = "2".equals(qVar.awardType) ? 1 : 0;
            hasLoginEarnGuideDataModel.awardNumber = qVar.amount;
            BaseDialogFragment baseDialogFragmentA = bVarUE.a(hasLoginEarnGuideDataModel);
            android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, null, baseDialogFragmentA, supportFragmentManager, "");
            try {
                baseDialogFragmentA.a(supportFragmentManager, "");
                PluginAgent.aspectOf().afterDFShow(aVarA);
                com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(ccs + com.ximalaya.ting.android.host.manager.a.c.getUid(), true);
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDFShow(aVarA);
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static com.ximalaya.ting.android.host.model.earn.k Wg() {
        String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "loginReward", "");
        com.ximalaya.ting.android.host.c.e.log("领钱卡片---数据===" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (com.ximalaya.ting.android.host.model.earn.k) new Gson().fromJson(string, com.ximalaya.ting.android.host.model.earn.k.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void Wh() {
        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).jW(ccs + com.ximalaya.ting.android.host.manager.a.c.getUid());
    }

    public static void Wi() {
        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).jW(cct);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String Wj() {
        try {
            return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        } catch (Exception unused) {
            return "";
        }
    }
}
