package com.ximalaya.ting.android.host.manager.l;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public static int cbT;
    public static int cbU;
    private static boolean cbV;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinDialogManager.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 373);
    }

    static {
        ajc$preClinit();
        cbT = 1;
        cbU = 2;
        cbV = false;
    }

    public static boolean c(final FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || fragmentActivity.isFinishing() || com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return false;
        }
        int iCN = com.ximalaya.ting.android.host.c.c.QT().cN(BaseApplication.getMyApplicationContext());
        com.ximalaya.ting.android.host.model.earn.e eVarWz = com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wz();
        int i = iCN >= eVarWz.step1Time ? eVarWz.step1Reward + 0 : 0;
        if (iCN >= eVarWz.step2Time) {
            i += eVarWz.step2Reward;
        }
        if (iCN >= eVarWz.step3Time) {
            i += eVarWz.step3Reward;
        }
        if (i == 0) {
            com.ximalaya.ting.android.host.c.b.log("第1阶段的时长没有达到，不进行弹框");
            return false;
        }
        try {
            BaseDialogFragment baseDialogFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().a(i + "", new com.ximalaya.ting.android.host.manager.l.a.f() { // from class: com.ximalaya.ting.android.host.manager.l.a.1
                @Override // com.ximalaya.ting.android.host.manager.l.a.f
                public void eg(boolean z) {
                    FragmentActivity fragmentActivity2;
                    if (z || (fragmentActivity2 = fragmentActivity) == null || fragmentActivity2.isFinishing() || com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        return;
                    }
                    new com.ximalaya.ting.android.framework.view.dialog.a(fragmentActivity).cX(false).cZ(false).D("确认放弃领取金币吗？").fO("不要了").a("登录领取", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.l.a.1.1
                        @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                        public void Li() {
                            com.ximalaya.ting.android.host.manager.a.c.a(fragmentActivity, 1, com.ximalaya.ting.android.host.manager.login.b.b(new Bundle(), 1));
                        }
                    }).Ld();
                }
            });
            android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, null, baseDialogFragmentA, supportFragmentManager, "");
            try {
                baseDialogFragmentA.a(supportFragmentManager, "");
                return true;
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void a(final FragmentActivity fragmentActivity, final com.ximalaya.ting.android.host.manager.l.a.d dVar) {
        if (cbV) {
            return;
        }
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            if (dVar != null) {
                dVar.Wk();
                return;
            }
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (dVar != null) {
                dVar.Wk();
                return;
            }
            return;
        }
        final int iDG = dG(fragmentActivity);
        if (iDG >= 3) {
            if (dVar != null) {
                dVar.Wk();
            }
            com.ximalaya.ting.android.host.c.b.log("今日已经领取到了第3阶段，不在发起领取请求");
            return;
        }
        int iCN = com.ximalaya.ting.android.host.c.c.QT().cN(BaseApplication.getMyApplicationContext());
        if (iCN < com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wz().step1Time) {
            if (dVar != null) {
                dVar.Wk();
            }
            com.ximalaya.ting.android.host.c.b.log("未达到第1阶段时间，不发起请求");
            return;
        }
        com.ximalaya.ting.android.host.c.b.log("达到时间，发起请求");
        HashMap map = new HashMap();
        map.put("currentTimeMillis", com.ximalaya.ting.android.host.c.j.Re().cR(fragmentActivity) + "");
        map.put("gameTime", iCN + "");
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, EncryptUtil.bH(fragmentActivity).d(fragmentActivity, map));
        map.put("activtyId", "gameTimeAward");
        cbV = true;
        CommonRequestM.getCoinReward(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.n>() { // from class: com.ximalaya.ting.android.host.manager.l.a.2
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("CMGameRewardCoinDialogManager.java", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 287);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.earn.n nVar) {
                com.ximalaya.ting.android.host.manager.l.a.d dVar2;
                boolean unused = a.cbV = false;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                if (fragmentActivity2 == null || fragmentActivity2.isFinishing()) {
                    com.ximalaya.ting.android.host.manager.l.a.d dVar3 = dVar;
                    if (dVar3 != null) {
                        dVar3.Wk();
                        return;
                    }
                    return;
                }
                if (nVar == null || nVar.hasApiError()) {
                    b.VT().kt(2);
                    if (a.e(fragmentActivity) || (dVar2 = dVar) == null) {
                        return;
                    }
                    dVar2.Wk();
                    return;
                }
                if (nVar.hasMaxLimit()) {
                    a.d(fragmentActivity);
                    a.I(fragmentActivity, 3);
                    com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.VT().kt(1);
                        }
                    }, 100L);
                    return;
                }
                a.I(fragmentActivity, nVar.currentRewardStep);
                int i = nVar.amount;
                if (i == 0 && nVar.currentRewardStep >= 3) {
                    a.d(fragmentActivity);
                    com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.a.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            b.VT().kt(1);
                        }
                    }, 100L);
                    return;
                }
                if (i == 0 && (nVar.currentRewardStep == 1 || nVar.currentRewardStep == 2)) {
                    if ((nVar.currentRewardStep == 1 && iDG != 1) || (nVar.currentRewardStep == 2 && iDG != 2)) {
                        com.ximalaya.ting.android.framework.g.g.fA("本阶段金币已领取哦");
                    }
                    com.ximalaya.ting.android.host.manager.l.a.d dVar4 = dVar;
                    if (dVar4 != null) {
                        dVar4.Wk();
                    }
                    com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.a.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            b.VT().VU();
                        }
                    }, 100L);
                }
                if (i == 0) {
                    com.ximalaya.ting.android.host.c.b.log("结果为0，本阶段以及领取过了");
                    com.ximalaya.ting.android.host.manager.l.a.d dVar5 = dVar;
                    if (dVar5 != null) {
                        dVar5.Wk();
                        return;
                    }
                    return;
                }
                com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.a.2.4
                    @Override // java.lang.Runnable
                    public void run() {
                        b.VT().VU();
                    }
                }, 100L);
                String str = i + "";
                try {
                    BaseDialogFragment baseDialogFragmentA = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().a(str + "", (com.ximalaya.ting.android.host.manager.l.a.f) null);
                    baseDialogFragmentA.a(new BaseDialogFragment.a() { // from class: com.ximalaya.ting.android.host.manager.l.a.2.5
                        @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment.a
                        public void onDismiss() {
                            if (dVar != null) {
                                dVar.Wk();
                            }
                        }
                    });
                    android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragmentA, supportFragmentManager, "");
                    try {
                        baseDialogFragmentA.a(supportFragmentManager, "");
                    } finally {
                        PluginAgent.aspectOf().afterDFShow(aVarA);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    com.ximalaya.ting.android.host.manager.l.a.d dVar6 = dVar;
                    if (dVar6 != null) {
                        dVar6.Wk();
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                com.ximalaya.ting.android.host.manager.l.a.d dVar2;
                boolean unused = a.cbV = false;
                com.ximalaya.ting.android.host.c.b.log("领取金币接口error:code=" + i + " message=" + str);
                b.VT().kt(2);
                if (a.e(fragmentActivity) || (dVar2 = dVar) == null) {
                    return;
                }
                dVar2.Wk();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || fragmentActivity.isFinishing() || !com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return;
        }
        try {
            BaseDialogFragment baseDialogFragmentKp = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().kp(cbU);
            android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, null, baseDialogFragmentKp, supportFragmentManager, "");
            try {
                baseDialogFragmentKp.a(supportFragmentManager, "");
            } finally {
                PluginAgent.aspectOf().afterDFShow(aVarA);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(FragmentActivity fragmentActivity) {
        int iDG;
        if (fragmentActivity == null || fragmentActivity.isFinishing() || !com.ximalaya.ting.android.host.manager.a.c.SI() || (iDG = dG(fragmentActivity)) >= 3) {
            return false;
        }
        int iCN = com.ximalaya.ting.android.host.c.c.QT().cN(BaseApplication.getMyApplicationContext());
        com.ximalaya.ting.android.host.model.earn.e eVarWz = com.ximalaya.ting.android.host.manager.l.a.a.Wx().Wz();
        boolean z = iDG == 0 && iCN >= eVarWz.step1Time;
        if (iDG == 1 && iCN >= eVarWz.step2Time) {
            z = true;
        }
        boolean z2 = (iDG != 2 || iCN < eVarWz.step2Time) ? z : true;
        if (z2) {
            try {
                BaseDialogFragment baseDialogFragmentKp = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().kp(cbT);
                android.support.v4.app.j supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                org.a.a.a aVarA = org.a.b.b.b.a(aJs, null, baseDialogFragmentKp, supportFragmentManager, "");
                try {
                    baseDialogFragmentKp.a(supportFragmentManager, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return z2;
    }

    public static int dG(Context context) {
        String strCS = com.ximalaya.ting.android.host.c.j.Re().cS(context);
        if (TextUtils.isEmpty(strCS)) {
            return 0;
        }
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(context).getString("cm_game_has_reward_step_" + com.ximalaya.ting.android.host.manager.a.c.getUid());
        if (TextUtils.isEmpty(string) || !string.contains("@")) {
            return 0;
        }
        String[] strArrSplit = string.split("@");
        if (strArrSplit.length < 2) {
            return 0;
        }
        if (strCS.equals(strArrSplit[0])) {
            com.ximalaya.ting.android.host.c.b.log("当天获取领取到了哪个阶段=" + strCS + "  " + hm(strArrSplit[1]));
            return hm(strArrSplit[1]);
        }
        com.ximalaya.ting.android.host.c.b.log("日期不一致--清除本地数据");
        com.ximalaya.ting.android.opensdk.util.m.fr(context).jW("cm_game_has_reward_step_" + com.ximalaya.ting.android.host.manager.a.c.getUid());
        return 0;
    }

    public static void I(Context context, int i) {
        String strCS = com.ximalaya.ting.android.host.c.j.Re().cS(context);
        if (TextUtils.isEmpty(strCS)) {
            return;
        }
        com.ximalaya.ting.android.host.c.b.log("保存当天领取的阶段==" + strCS + "  " + i);
        com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(context);
        StringBuilder sb = new StringBuilder();
        sb.append("cm_game_has_reward_step_");
        sb.append(com.ximalaya.ting.android.host.manager.a.c.getUid());
        mVarFr.av(sb.toString(), strCS + "@" + i);
    }

    public static boolean VS() {
        if (com.ximalaya.ting.android.host.manager.t.f.XM().XO()) {
            com.ximalaya.ting.android.host.c.b.log("当前是否在播放页=true");
            return true;
        }
        com.ximalaya.ting.android.host.c.b.log("当前是否在播放页=false");
        try {
            IMainFunctionAction iMainFunctionActionUF = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF();
            com.ximalaya.ting.android.host.c.b.log("当前是否在游戏中心页面=" + iMainFunctionActionUF.Ui());
            return iMainFunctionActionUF.Ui();
        } catch (Exception unused) {
            com.ximalaya.ting.android.host.c.b.log("当前是否在游戏中心页面=false-error");
            return false;
        }
    }

    private static int hm(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
