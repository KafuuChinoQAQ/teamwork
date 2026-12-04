package com.ximalaya.ting.lite.main.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.lite.main.album.fragment.AggregateRankFragment;
import com.ximalaya.ting.lite.main.earn.fragment.CMGameCenterFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryContentTabFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryRecommendFragment;
import com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment;
import com.ximalaya.ting.lite.main.model.rank.AggregateRankArgsModel;
import com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String TAG = "b";
    boolean dwd = false;
    private Uri dwe;
    private long dwf;

    private boolean nQ(int i) {
        return i == 10002;
    }

    public boolean c(Activity activity, Uri uri) {
        this.dwe = uri;
        return a(activity, w(uri));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean a(Activity activity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (aVar == null) {
            return false;
        }
        com.ximalaya.ting.android.xmutil.d.d("MainActivity", "handleITing messageType " + aVar.messageType + ", " + aVar.recSrc + ", " + aVar.msgId);
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (!aVar.keepWeb && mainActivity != null && !nQ(aVar.messageType)) {
            mainActivity.Mz();
        }
        if (i(activity, aVar.schema)) {
            return true;
        }
        if (mainActivity == null) {
            return false;
        }
        if (aVar.isPush) {
            return c(activity, Uri.parse(aVar.url));
        }
        try {
            switch (aVar.messageType) {
                case 0:
                case 43:
                case 50:
                    return true;
                case 11:
                    h(mainActivity, aVar);
                    return true;
                case 13:
                    n(mainActivity, aVar);
                    return true;
                case 14:
                    l(mainActivity, aVar);
                    return true;
                case 21:
                    k(mainActivity, aVar);
                    return true;
                case 34:
                    f(mainActivity, aVar);
                    return true;
                case 38:
                    d(mainActivity, aVar);
                    return true;
                case 46:
                    com.ximalaya.ting.android.host.manager.m.a.WA();
                    return true;
                case 74:
                    m(mainActivity, aVar);
                    return true;
                case 76:
                    g(mainActivity, aVar);
                    return true;
                case 10001:
                    e(mainActivity, aVar);
                    return true;
                case 10002:
                    c(mainActivity, aVar);
                    return true;
                case 10003:
                    b(mainActivity, aVar);
                    return true;
                case 10004:
                    i(mainActivity, aVar);
                    return true;
                case 10005:
                    a(mainActivity, aVar);
                    return true;
                default:
                    com.ximalaya.ting.android.framework.g.g.eQ("无法打开页面");
                    return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (mainActivity == null) {
                Z(activity);
            }
            return false;
        }
    }

    private void a(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity != null && com.ximalaya.ting.android.host.manager.a.c.SI()) {
            Activity topActivity = BaseApplication.getTopActivity();
            if (!(topActivity instanceof MainActivity) && topActivity != null && !topActivity.isFinishing()) {
                topActivity.finish();
            }
            com.ximalaya.ting.android.host.manager.a.c.de(mainActivity);
            mainActivity.G(null);
        }
    }

    private void b(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null) {
            return;
        }
        mainActivity.F(new CMGameCenterFragment());
    }

    private void c(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        switch (aVar.navigation) {
            case "home":
                mainActivity.D(null);
                break;
            case "subscribe":
                mainActivity.E(null);
                break;
            case "task":
                mainActivity.F((Bundle) null);
                break;
            case "me":
                mainActivity.G(null);
                break;
            default:
                mainActivity.D(null);
                break;
        }
    }

    private void d(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null || !com.ximalaya.ting.android.host.model.o.a.TYPE_GROUP_RANK.equals(aVar.type)) {
            return;
        }
        AggregateRankFragment aggregateRankFragment = new AggregateRankFragment();
        AggregateRankArgsModel aggregateRankArgsModel = new AggregateRankArgsModel();
        aggregateRankArgsModel.selectRankingListId = aVar.rankingListId;
        aggregateRankArgsModel.selectRankClusterId = aVar.clusterId;
        aggregateRankFragment.setArguments(AggregateRankFragment.a(aggregateRankArgsModel));
        mainActivity.F(aggregateRankFragment);
    }

    private void e(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        Bundle bundleI = KeywordMetadataFragment.i(aVar.categoryId, aVar.keywordId, aVar.title);
        KeywordMetadataFragment keywordMetadataFragment = new KeywordMetadataFragment();
        keywordMetadataFragment.setArguments(bundleI);
        mainActivity.F(keywordMetadataFragment);
    }

    private void f(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        int i = aVar.categoryId;
        String str = aVar.title;
        if (TextUtils.isEmpty(str)) {
            str = aVar.tagName;
        }
        HomeCategoryRecommendFragment homeCategoryRecommendFragmentQ = HomeCategoryRecommendFragment.Q(i, str);
        homeCategoryRecommendFragmentQ.F(homeCategoryRecommendFragmentQ);
        mainActivity.F(homeCategoryRecommendFragmentQ);
    }

    private void g(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        Bundle bundleP;
        if (mainActivity == null || aVar == null) {
            return;
        }
        HomeCategoryContentTabFragment homeCategoryContentTabFragment = new HomeCategoryContentTabFragment();
        int i = aVar.categoryId;
        int i2 = aVar.keywordId;
        String str = aVar.title;
        if (aVar.keywordId > 0) {
            bundleP = HomeCategoryContentTabFragment.cI(i, i2);
        } else {
            bundleP = HomeCategoryContentTabFragment.P(i, str);
        }
        com.ximalaya.ting.android.xmutil.d.d("ItingHandle==", "handleCategoryContentTabPage==" + i + "  " + i2);
        homeCategoryContentTabFragment.setArguments(bundleP);
        mainActivity.F(homeCategoryContentTabFragment);
    }

    private void Z(Activity activity) {
        if (this.dwe != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(this.dwe);
            l.j(activity, intent);
        }
    }

    public com.ximalaya.ting.android.host.model.o.a w(Uri uri) {
        return com.ximalaya.ting.android.host.manager.r.a.b(uri, "");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    private boolean i(Activity activity, String str) {
        boolean z;
        String str2;
        if (activity != null && !(activity instanceof MainActivity)) {
            if (TextUtils.isEmpty(str)) {
                z = false;
            } else {
                Uri uri = Uri.parse(str);
                String host = uri == null ? "" : uri.getHost();
                if (uri == null || TextUtils.isEmpty(host) || !host.contains("component.xm")) {
                    z = false;
                } else {
                    String query = uri.getQuery();
                    com.ximalaya.ting.android.host.hybrid.b.b.QI().QJ();
                    int count = com.ximalaya.ting.android.host.hybrid.b.b.QI().getCount();
                    if (!TextUtils.isEmpty(query)) {
                        if (str.endsWith("&")) {
                            str2 = str + "__signcheck=" + count;
                        } else {
                            str2 = str + "&__signcheck=" + count;
                        }
                    } else if (str.endsWith("?")) {
                        str2 = str + "__signcheck=" + count;
                    } else {
                        str2 = str + "?__signcheck=" + count;
                    }
                    this.dwe = Uri.parse(str2);
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
            Z(activity);
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri uri2 = Uri.parse(str);
            if (activity != null && uri2 != null && !uri2.isOpaque()) {
                String host2 = uri2.getHost();
                if ("component.xm".equals(host2)) {
                    if (activity instanceof MainActivity) {
                        MainActivity mainActivity = (MainActivity) activity;
                        try {
                            Intent intent = new Intent();
                            intent.setData(uri2);
                            mainActivity.F(i.UP().Uz().o(intent));
                            return true;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return false;
                        }
                    }
                } else if ("component.xm.debug".equals(host2)) {
                    try {
                        i.UP().UA().am(uri2.getQueryParameter("compId"), uri2.getQueryParameter("downloadUrl"));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void h(final MainActivity mainActivity, final com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        final Track track = new Track();
        track.setDataId(aVar.trackId);
        track.setPlaySource(21);
        if (!com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).isConnected()) {
            this.dwf = System.currentTimeMillis();
            com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.lite.main.b.b.1
                @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
                public void onConnected() {
                    com.ximalaya.ting.android.host.model.o.a aVar2;
                    com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).b(this);
                    if (System.currentTimeMillis() - b.this.dwf > com.umeng.commonsdk.proguard.c.d || mainActivity == null || track == null || (aVar2 = aVar) == null) {
                        return;
                    }
                    if (aVar2.albumId > 0) {
                        com.ximalaya.ting.android.host.util.c.d.a((Context) mainActivity, track.getDataId(), aVar.albumId, (View) null, 21, false);
                    } else {
                        com.ximalaya.ting.android.host.util.c.d.a((Context) mainActivity, aVar.trackId, 21, (View) null, true);
                    }
                }
            });
        } else if (aVar.albumId > 0) {
            com.ximalaya.ting.android.host.util.c.d.a((Context) mainActivity, track.getDataId(), aVar.albumId, (View) null, 21, false);
        } else {
            com.ximalaya.ting.android.host.util.c.d.a((Context) mainActivity, aVar.trackId, 21, (View) null, true);
        }
    }

    private void i(final MainActivity mainActivity, final com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        Track track = new Track();
        track.setDataId(aVar.trackId);
        track.setPlaySource(21);
        if (com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).isConnected()) {
            j(mainActivity, aVar);
        } else {
            this.dwf = System.currentTimeMillis();
            com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).a(new com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a() { // from class: com.ximalaya.ting.lite.main.b.b.2
                @Override // com.ximalaya.ting.android.opensdk.player.a.InterfaceC0275a
                public void onConnected() {
                    com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).b(this);
                    if (System.currentTimeMillis() - b.this.dwf > com.umeng.commonsdk.proguard.c.d) {
                        return;
                    }
                    b.this.j(mainActivity, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity);
        if (aVarES.alp() == 0) {
            try {
                i.UU().UF().b(mainActivity, Uri.parse(com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "emptyPlayerV2", "uting://open?msg_type=38&type=cluster&clusterId=278")));
                return;
            } catch (Exception unused) {
                com.ximalaya.ting.android.framework.g.g.eQ("暂无播放内容");
                return;
            }
        }
        mainActivity.K(null, 4);
        if (aVarES.isPlaying()) {
            return;
        }
        aVarES.play();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    private void k(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (com.ximalaya.ting.android.host.manager.a.c.SI() || mainActivity == null) {
            return;
        }
        ?? r0 = 0;
        String str = "";
        if (aVar != null) {
            boolean zEquals = "1".equals(aVar.type);
            str = aVar.title;
            r0 = zEquals;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            com.ximalaya.ting.android.host.manager.login.b.f(bundle, str);
        }
        com.ximalaya.ting.android.host.manager.a.c.a(mainActivity, r0, bundle);
    }

    private void l(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        mainActivity.F(NativeHybridFragment.f(aVar.url, true));
    }

    private void m(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (mainActivity == null || aVar == null) {
            return;
        }
        if (!(mainActivity.Mn() instanceof OneKeyPlayNewPlusFragment)) {
            OneKeyPlayNewPlusFragment.a(mainActivity, aVar.listenChannelId);
            return;
        }
        PlayableModel playableModelAlh = com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).alh();
        if ((playableModelAlh instanceof Track) && ((Track) playableModelAlh).getChannelId() != aVar.listenChannelId) {
            OneKeyPlayNewPlusFragment.a(mainActivity, aVar.listenChannelId);
        } else {
            if (com.ximalaya.ting.android.opensdk.player.a.eS(mainActivity).isPlaying()) {
                return;
            }
            com.ximalaya.ting.android.host.util.c.d.dD(mainActivity);
        }
    }

    private void n(MainActivity mainActivity, com.ximalaya.ting.android.host.model.o.a aVar) {
        if (aVar == null || mainActivity == null) {
            return;
        }
        try {
            com.ximalaya.ting.android.host.manager.z.a.C0249a c0249a = new com.ximalaya.ting.android.host.manager.z.a.C0249a();
            c0249a.isAutoPlay = true;
            BaseFragment baseFragmentA = i.UU().UE().a("", aVar.albumId, aVar.from > 0 ? aVar.from : 15, aVar.playSource > 0 ? aVar.playSource : 99, null, null, -1, c0249a);
            String str = baseFragmentA.getClass().getSimpleName() + aVar.albumId;
            Fragment fragmentES = mainActivity.Mo().eS(str);
            if (fragmentES != null) {
                com.ximalaya.ting.android.host.view.d.agt();
                mainActivity.I(fragmentES);
            } else {
                mainActivity.b(baseFragmentA, str, 0, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
