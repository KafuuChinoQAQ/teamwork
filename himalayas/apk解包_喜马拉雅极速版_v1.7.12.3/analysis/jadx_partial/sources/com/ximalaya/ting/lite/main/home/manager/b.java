package com.ximalaya.ting.lite.main.home.manager;

import android.view.View;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.c.n;
import com.ximalaya.ting.android.host.model.earn.FulliCoinRewardReqModel;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public Map<Integer, C0313b> dtL = new HashMap<Integer, C0313b>() { // from class: com.ximalaya.ting.lite.main.home.manager.b.1
        {
            put(1, new C0313b("恭喜您获得%s幸运金币！", "今日还有%s个红包可领哦", "已有%s人领取"));
            put(2, new C0313b("恭喜你获得%s金币", "观看趣味视频赢金币", "已有%s人领取"));
            put(3, new C0313b("恭喜您获得%s幸运金币！", "今日还有%s个红包可领哦", null));
        }
    };
    public Map<Integer, C0313b> dtM = new HashMap<Integer, C0313b>() { // from class: com.ximalaya.ting.lite.main.home.manager.b.2
        {
            put(1, new C0313b("恭喜您获得%s幸运金币！", "前往福利页有更多金币可领哦", "已有%s人领取"));
            put(2, new C0313b("恭喜你获得%s金币！", "观看趣味视频赢金币", "已有%s人领取"));
            put(3, new C0313b("恭喜您获得%s幸运金币！", "前往福利页有更多金币可领哦", null));
        }
    };
    private int dtN = 1;
    private List<Object> dtO;

    public void aQ(List<Object> list) {
        this.dtO = list;
    }

    private static class a {
        private static final b dtS = new b();
    }

    public static b axv() {
        return a.dtS;
    }

    public int axw() {
        return this.dtN;
    }

    public void nN(int i) {
        if (i > 3 || i < 1) {
            i = 1;
        }
        this.dtN = i;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.manager.b$b, reason: collision with other inner class name */
    public static class C0313b {
        private String dtT;
        private String subTitle;
        private String title;

        public C0313b(String str, String str2, String str3) {
            this.title = str;
            this.subTitle = str2;
            this.dtT = str3;
        }

        public String getSubTitle() {
            return this.subTitle;
        }

        public String axy() {
            return this.dtT;
        }

        public String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.manager.b$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.host.model.l.b.a dtQ;
        final /* synthetic */ com.ximalaya.ting.lite.main.home.adapter.f dtR;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HomeExcitationVideoManager.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.manager.HomeExcitationVideoManager$3", "android.view.View", "v", "", "void"), 127);
        }

        AnonymousClass3(com.ximalaya.ting.android.host.model.l.b.a aVar, com.ximalaya.ting.lite.main.home.adapter.f fVar) {
            this.dtQ = aVar;
            this.dtR = fVar;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                b.this.b(anonymousClass3.dtQ, anonymousClass3.dtR);
            } else {
                com.ximalaya.ting.android.host.manager.a.c.dd(MainApplication.getMyApplicationContext());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public View.OnClickListener a(com.ximalaya.ting.android.host.model.l.b.a aVar, com.ximalaya.ting.lite.main.home.adapter.f fVar) {
        return new AnonymousClass3(aVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.ximalaya.ting.android.host.model.l.b.a aVar, final com.ximalaya.ting.lite.main.home.adapter.f fVar) {
        FulliCoinRewardReqModel fulliCoinRewardReqModel = new FulliCoinRewardReqModel();
        fulliCoinRewardReqModel.ballAward = null;
        fulliCoinRewardReqModel.ballType = 6;
        n.Ry().c(fulliCoinRewardReqModel, new com.ximalaya.ting.android.host.c.a.c() { // from class: com.ximalaya.ting.lite.main.home.manager.b.4
            @Override // com.ximalaya.ting.android.host.c.a.c
            public void a(int i, com.ximalaya.ting.android.host.model.earn.n nVar) {
                com.ximalaya.ting.android.host.model.l.b.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.setUsed(true);
                }
                com.ximalaya.ting.android.host.c.e.log("Jssdk==成功回调==阶段");
                com.ximalaya.ting.lite.main.home.adapter.f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.notifyDataSetChanged();
                }
            }

            @Override // com.ximalaya.ting.android.host.c.a.c
            public void a(int i, String str, com.ximalaya.ting.android.host.model.earn.n nVar) {
                com.ximalaya.ting.android.host.c.e.log("Jssdk==失败回调==阶段");
                com.ximalaya.ting.lite.main.home.adapter.f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.notifyDataSetChanged();
                }
            }
        });
    }
}
