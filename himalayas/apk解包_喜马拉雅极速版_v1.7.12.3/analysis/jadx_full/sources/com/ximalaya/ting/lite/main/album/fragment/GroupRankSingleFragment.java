package com.ximalaya.ting.lite.main.album.fragment;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.astuetz.PagerSlidingTabStrip;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.album.adapter.RankAlbumListFragment;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class GroupRankSingleFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ViewPager Mk;
    private PagerSlidingTabStrip dhK;
    private com.ximalaya.ting.android.framework.adapter.c dhL;
    private ImageView dhM;
    private List<com.ximalaya.ting.android.framework.adapter.c.a> dhO;
    private TextView dkm;
    private long dkn;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("GroupRankSingleFragment.java", GroupRankSingleFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.fragment.GroupRankSingleFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.COPY_SRCDIR_ERROR);
    }

    public GroupRankSingleFragment() {
        super(true, null);
        this.dhO = new CopyOnWriteArrayList();
    }

    public static GroupRankSingleFragment bD(long j) {
        GroupRankSingleFragment groupRankSingleFragment = new GroupRankSingleFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("rank_cluster_id", j);
        groupRankSingleFragment.setArguments(bundle);
        return groupRankSingleFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dkn = arguments.getLong("rank_cluster_id", -1L);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return this.dkm.getText() == null ? "" : this.dkm.getText().toString();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dhK = (PagerSlidingTabStrip) findViewById(com.ximalaya.ting.android.a.a.f.main_tabs);
        this.Mk = (ViewPager) findViewById(com.ximalaya.ting.android.a.a.f.main_content);
        this.dhK.setTabPaddingLeftRight(com.ximalaya.ting.android.framework.g.b.d(eY(), 17.0f));
        PagerSlidingTabStrip pagerSlidingTabStrip = this.dhK;
        pagerSlidingTabStrip.setDisallowInterceptTouchEventView((ViewGroup) pagerSlidingTabStrip.getParent());
        this.dkm = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_title);
        this.dhM = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_back);
        this.dhM.setOnClickListener(this);
        AutoTraceHelper.d(this.dhM, "");
        this.Mk.a(new ViewPager.e() { // from class: com.ximalaya.ting.lite.main.album.fragment.GroupRankSingleFragment.1
            @Override // android.support.v4.view.ViewPager.e
            public void onPageSelected(int i) {
                com.ximalaya.ting.android.xmutil.d.log("GroupRankonPageSelected" + i);
                if (GroupRankSingleFragment.this.IY() != null) {
                    if (i == 0) {
                        GroupRankSingleFragment.this.IY().setSlide(true);
                    } else {
                        GroupRankSingleFragment.this.IY().setSlide(false);
                    }
                }
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrolled(int i, float f, int i2) {
                com.ximalaya.ting.android.xmutil.d.log("GroupRankonPageScrolled");
            }

            @Override // android.support.v4.view.ViewPager.e
            public void onPageScrollStateChanged(int i) {
                com.ximalaya.ting.android.xmutil.d.log("GroupRankonPageScrollStateChanged");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        avS();
    }

    private void avS() {
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        map.put("rankClusterId", this.dkn + "");
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(eY()));
        map.put("speed", "1");
        com.ximalaya.ting.lite.main.d.a.y(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.lite.main.model.rank.f>() { // from class: com.ximalaya.ting.lite.main.album.fragment.GroupRankSingleFragment.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.lite.main.model.rank.f fVar) {
                if (GroupRankSingleFragment.this.IX()) {
                    GroupRankSingleFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.album.fragment.GroupRankSingleFragment.2.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (GroupRankSingleFragment.this.IX()) {
                                GroupRankSingleFragment.this.a(BaseFragment.a.OK);
                                com.ximalaya.ting.lite.main.model.rank.f fVar2 = fVar;
                                if (fVar2 == null || fVar2.rankingList == null) {
                                    GroupRankSingleFragment.this.a(BaseFragment.a.NETWOEKERROR);
                                    return;
                                }
                                List<com.ximalaya.ting.lite.main.model.rank.g> list = fVar.rankingList;
                                int size = list.size();
                                if (size != 0) {
                                    GroupRankSingleFragment.this.dkm.setText(fVar.title);
                                    com.ximalaya.ting.lite.main.model.rank.g gVar = list.get(0);
                                    if (gVar == null) {
                                        GroupRankSingleFragment.this.a(BaseFragment.a.NETWOEKERROR);
                                        return;
                                    }
                                    long j = gVar.rankingListId;
                                    String str = gVar.displayName;
                                    GroupRankSingleFragment.this.dhO.add(new com.ximalaya.ting.android.framework.adapter.c.a(RankAlbumListFragment.class, str, RankAlbumListFragment.b(j, str, fVar.title)));
                                    GroupRankSingleFragment.this.dhL = new com.ximalaya.ting.android.framework.adapter.c(GroupRankSingleFragment.this.fa(), GroupRankSingleFragment.this.dhO);
                                    GroupRankSingleFragment.this.dhK.setVisibility(GroupRankSingleFragment.this.dhO.size() < 2 ? 8 : 0);
                                    GroupRankSingleFragment.this.dhK.setShouldExpand(size < 5);
                                    GroupRankSingleFragment.this.Mk.setAdapter(GroupRankSingleFragment.this.dhL);
                                    GroupRankSingleFragment.this.dhK.setViewPager(GroupRankSingleFragment.this.Mk);
                                    return;
                                }
                                GroupRankSingleFragment.this.a(BaseFragment.a.NETWOEKERROR);
                            }
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                if (GroupRankSingleFragment.this.IX()) {
                    GroupRankSingleFragment.this.a(BaseFragment.a.NETWOEKERROR);
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_group_rank_single;
    }

    static final void a(GroupRankSingleFragment groupRankSingleFragment, View view, org.a.a.a aVar) {
        if (view.getId() == com.ximalaya.ting.android.a.a.f.main_iv_back) {
            groupRankSingleFragment.ID();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new y(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
