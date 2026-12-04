package com.ximalaya.ting.lite.main.home.a;

import android.os.Bundle;
import android.view.View;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.lite.main.home.fragment.CategoryMetadataFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeCategoryDetailFragment;
import com.ximalaya.ting.lite.main.home.fragment.HomeGuessYouLikeListFragment;
import com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment;
import com.ximalaya.ting.lite.main.home.viewmodel.HomeGuessYouLikeViewModel;
import com.ximalaya.ting.lite.main.model.album.g;

/* JADX INFO: loaded from: classes2.dex */
public class a implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseFragment2 dpV;
    private g titleBean;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NormalTitleClickListener.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.listener.NormalTitleClickListener", "android.view.View", "v", "", "void"), 34);
    }

    public a(g gVar, BaseFragment2 baseFragment2) {
        this.titleBean = gVar;
        this.dpV = baseFragment2;
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        g gVar;
        if (!q.KC().cV(view) || (gVar = aVar.titleBean) == null || aVar.dpV == null) {
            return;
        }
        int moduleType = gVar.getModuleType();
        d.d("首页_更多点击", "首页更多点击--楼层--" + moduleType);
        if (moduleType != 1) {
            if (moduleType == 3) {
                Bundle bundleNL = CategoryMetadataFragment.nL(aVar.titleBean.getCategoryId());
                CategoryMetadataFragment categoryMetadataFragment = new CategoryMetadataFragment();
                categoryMetadataFragment.setArguments(bundleNL);
                aVar.dpV.F(categoryMetadataFragment);
                return;
            }
            if (moduleType != 18) {
                if (moduleType != 26) {
                    switch (moduleType) {
                        case 5:
                            Bundle bundleI = KeywordMetadataFragment.i(aVar.titleBean.getCategoryId(), aVar.titleBean.getKeywordId(), aVar.titleBean.getTitle());
                            KeywordMetadataFragment keywordMetadataFragment = new KeywordMetadataFragment();
                            keywordMetadataFragment.setArguments(bundleI);
                            aVar.dpV.F(keywordMetadataFragment);
                            break;
                    }
                    return;
                }
                HomeGuessYouLikeViewModel homeGuessYouLikeViewModel = new HomeGuessYouLikeViewModel();
                homeGuessYouLikeViewModel.title = aVar.titleBean.getTitle();
                homeGuessYouLikeViewModel.keywordId = aVar.titleBean.getKeywordId();
                homeGuessYouLikeViewModel.categoryId = aVar.titleBean.getCategoryId();
                homeGuessYouLikeViewModel.moduleType = aVar.titleBean.getModuleType();
                homeGuessYouLikeViewModel.personalRecSubType = aVar.titleBean.getPersonalRecSubType();
                Bundle bundleA = HomeGuessYouLikeListFragment.a(homeGuessYouLikeViewModel);
                HomeGuessYouLikeListFragment homeGuessYouLikeListFragment = new HomeGuessYouLikeListFragment();
                homeGuessYouLikeListFragment.setArguments(bundleA);
                aVar.dpV.F(homeGuessYouLikeListFragment);
                return;
            }
        }
        Bundle bundleI2 = HomeCategoryDetailFragment.i(aVar.titleBean.getCategoryId(), aVar.titleBean.getKeywordId(), aVar.titleBean.getTitle());
        HomeCategoryDetailFragment homeCategoryDetailFragment = new HomeCategoryDetailFragment();
        homeCategoryDetailFragment.setArguments(bundleI2);
        aVar.dpV.F(homeCategoryDetailFragment);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
