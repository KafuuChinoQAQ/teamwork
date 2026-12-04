package com.ximalaya.ting.android.host.fragment.guide;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.z;
import com.ximalaya.ting.android.framework.view.pageindicator.CirclePageIndicator;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.view.other.MyViewPager;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.g;

/* JADX INFO: loaded from: classes2.dex */
public class GuideUserForYuzhuangFragment extends BaseFragment2 {
    private MyViewPager bHN;
    private CirclePageIndicator bHO;
    private TextView bHP;
    private RelativeLayout bHQ;
    private com.ximalaya.ting.android.framework.a.a bHR;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bHN = (MyViewPager) findViewById(com.ximalaya.ting.android.host.a.e.host_viewpager);
        this.bHO = (CirclePageIndicator) findViewById(com.ximalaya.ting.android.host.a.e.host_indicator_dot);
        this.bHP = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_jump_over);
        d dVar = new d(fa());
        dVar.a(new GuideUserForYuzhuangItemFramgment.a() { // from class: com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangFragment.1
            @Override // com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangItemFramgment.a
            public void onClick(int i) {
                if (i <= 1) {
                    GuideUserForYuzhuangFragment.this.bHN.setCurrentItem(i + 1, true);
                } else {
                    GuideUserForYuzhuangFragment.this.NI();
                }
                int i2 = 12425;
                String str = "firstWlcm";
                if (i == 1) {
                    i2 = 12429;
                    str = "secondWlcm";
                } else if (i == 2) {
                    i2 = 12432;
                    str = "thirdWlcm";
                }
                new g.j().no(i2).bj("currPage", str).bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, i == 2 ? "开始体验" : "下一页").ath();
            }
        });
        this.bHN.setAdapter(dVar);
        this.bHO.setViewPager(this.bHN);
        this.bHP.setOnClickListener(new AnonymousClass2());
        this.bHQ = (RelativeLayout) findViewById(com.ximalaya.ting.android.host.a.e.host_top_view_lay);
        this.bHO.setOnPageChangeListener(new ViewPager.e() { // from class: com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangFragment.3
            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                if (i == 2) {
                    GuideUserForYuzhuangFragment.this.bHP.setVisibility(4);
                } else {
                    GuideUserForYuzhuangFragment.this.bHP.setVisibility(0);
                }
            }
        });
        try {
            z.n(this.bHQ, com.ximalaya.ting.android.framework.g.b.cq(this.mContext), 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GuideUserForYuzhuangFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangFragment$2", "android.view.View", "v", "", "void"), 79);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            GuideUserForYuzhuangFragment.this.NI();
            new g.j().no(GuideUserForYuzhuangFragment.this.bHN.getCurrentItem() == 0 ? 12424 : 12428).bj("currPage", GuideUserForYuzhuangFragment.this.bHN.getCurrentItem() == 0 ? "firstWlcm" : "secondWlcm").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "跳过").ath();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NI() {
        com.ximalaya.ting.android.framework.a.a aVar = this.bHR;
        if (aVar != null) {
            aVar.onReady();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_guide_user_for_yz_lay;
    }

    public void b(com.ximalaya.ting.android.framework.a.a aVar) {
        this.bHR = aVar;
    }
}
