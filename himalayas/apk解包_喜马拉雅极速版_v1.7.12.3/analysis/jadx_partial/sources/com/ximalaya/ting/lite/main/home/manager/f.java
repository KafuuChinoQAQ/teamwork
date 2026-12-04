package com.ximalaya.ting.lite.main.home.manager;

import android.app.Activity;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdapter;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import com.ximalaya.ting.lite.main.model.album.g;
import com.ximalaya.ting.lite.main.model.album.i;
import com.ximalaya.ting.lite.main.model.album.n;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private HomeRecommendAdapter dti;
    private com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a duu;
    private long duv = -1;
    private Activity mActivity;

    public f(HomeRecommendAdapter homeRecommendAdapter, com.ximalaya.ting.lite.main.home.b.a.InterfaceC0310a interfaceC0310a) {
        this.dti = homeRecommendAdapter;
        this.duu = interfaceC0310a;
        this.mActivity = this.duu.getActivity();
    }

    public void aR(List<i> list) {
        if (this.dti == null || list == null || list.size() == 0) {
            return;
        }
        for (i iVar : list) {
            if (iVar != null) {
                if ("TRACK".equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqP);
                } else if ("ALBUM".equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqQ);
                } else if (i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_SMALL.equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqS);
                } else if (i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_BIG.equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqT);
                } else if (i.RECOMMEND_TYPE_LOCAL_AD_CUSTOM.equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqV);
                } else if (i.RECOMMEND_TYPE_LOCAL_AD_CUSTOM_STYLE3.equals(iVar.getItemType())) {
                    this.dti.add(iVar, HomeRecommendAdapter.dqW);
                }
            }
        }
    }

    public void aS(List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> list) {
        HomeRecommendAdapter homeRecommendAdapter = this.dti;
        if (homeRecommendAdapter == null || list == null) {
            return;
        }
        homeRecommendAdapter.clear();
        Iterator<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> it = list.iterator();
        while (it.hasNext()) {
            this.dti.a(it.next());
        }
        this.dti.notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0178  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa A[LOOP:3: B:87:0x01a8->B:88:0x01aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c6 A[LOOP:4: B:90:0x01c0->B:92:0x01c6, LOOP_END] */
    public void b(com.ximalaya.ting.lite.main.model.album.b bVar) {
        List<g> list;
        List<AlbumM> list2;
        boolean z;
        Iterator<AlbumM> it;
        int size;
        int i;
        if (bVar == null || (list = bVar.getList()) == null || list.size() == 0) {
            return;
        }
        this.dti.clear();
        this.duv = -1L;
        for (int i2 = 0; i2 < list.size(); i2++) {
            g gVar = list.get(i2);
            if (gVar != null) {
                String cardClass = gVar.getCardClass();
                int moduleType = gVar.getModuleType();
                if (moduleType == 1 || moduleType == 3 || moduleType == 18) {
                    list2 = gVar.getList();
                    if (!l.c(list2) || (g.ITEM_DIRECTION_HORI.equals(cardClass) && list2.size() < 3)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        this.dti.add(new n(gVar.getCategoryId(), gVar, new com.ximalaya.ting.lite.main.home.a.a(gVar, this.duu.No())), HomeRecommendAdapter.dqI);
                        if (g.ITEM_DIRECTION_HORI.equals(cardClass)) {
                            size = list2.size() / 3;
                            if (size > 0) {
                                for (i = 0; i < size; i++) {
                                    int i3 = i * 3;
                                    this.dti.a(list2.subList(i3, i3 + 3), HomeRecommendAdapter.dqL, gVar);
                                }
                            }
                        } else {
                            it = list2.iterator();
                            while (it.hasNext()) {
                                this.dti.add(it.next(), HomeRecommendAdapter.dqJ).setTag(gVar);
                            }
                        }
                        if (gVar.getModuleType() != 5 && gVar.getLoopCount() > 1) {
                            this.dti.add(c(gVar), HomeRecommendAdapter.dqK);
                        }
                    }
                } else if (moduleType == 26) {
                    List<AlbumM> list3 = gVar.getList();
                    if (!l.c(list3) && list3.size() >= 3) {
                        if (i2 != 0) {
                            this.dti.a(new n(gVar.getCategoryId(), gVar, new com.ximalaya.ting.lite.main.home.a.a(gVar, this.duu.No())), HomeRecommendAdapter.dqI, gVar);
                        }
                        if (g.ITEM_DIRECTION_HORI.equals(cardClass)) {
                            int size2 = list3.size() / 3;
                            if (size2 > 0) {
                                for (int i4 = 0; i4 < size2; i4++) {
                                    int i5 = i4 * 3;
                                    this.dti.a(list3.subList(i5, i5 + 3), HomeRecommendAdapter.dqL, gVar);
                                }
                            }
                        } else {
                            Iterator<AlbumM> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                this.dti.add(it2.next(), HomeRecommendAdapter.dqJ).setTag(gVar);
                            }
                        }
                        if (gVar.getLoopCount() > 1) {
                            this.dti.add(c(gVar), HomeRecommendAdapter.dqK);
                        }
                    }
                } else if (moduleType == 30) {
                    List<RecommendDiscoveryM> hotKeywordList = gVar.getHotKeywordList();
                    if (hotKeywordList != null && hotKeywordList.size() != 0) {
                        this.dti.add(hotKeywordList, HomeRecommendAdapter.dqN);
                    }
                } else if (moduleType == 35) {
                    this.duv = gVar.getChannelId();
                    this.duu.setHasMore(true);
                    n nVar = new n(gVar.getCategoryId(), gVar, null);
                    nVar.setShowBottomDivider(true);
                    this.dti.a(nVar, HomeRecommendAdapter.dqI, "feedStream");
                    aR(gVar.feedStreamItemList);
                } else if (moduleType != 46) {
                    switch (moduleType) {
                        case 5:
                        case 6:
                        case 7:
                            list2 = gVar.getList();
                            if (l.c(list2)) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                this.dti.add(new n(gVar.getCategoryId(), gVar, new com.ximalaya.ting.lite.main.home.a.a(gVar, this.duu.No())), HomeRecommendAdapter.dqI);
                                if (g.ITEM_DIRECTION_HORI.equals(cardClass)) {
                                    size = list2.size() / 3;
                                    if (size > 0) {
                                        while (i < size) {
                                            int i6 = i * 3;
                                            this.dti.a(list2.subList(i6, i6 + 3), HomeRecommendAdapter.dqL, gVar);
                                        }
                                    }
                                } else {
                                    it = list2.iterator();
                                    while (it.hasNext()) {
                                        this.dti.add(it.next(), HomeRecommendAdapter.dqJ).setTag(gVar);
                                    }
                                }
                                if (gVar.getModuleType() != 5) {
                                }
                            }
                            break;
                    }
                } else {
                    List<RecommendDiscoveryM> tanghuluList = gVar.getTanghuluList();
                    if (tanghuluList != null && tanghuluList.size() != 0) {
                        if (g.TANGHUYLU_DISPLAY_CLASS_HOME_NORMAL.equals(gVar.getDisplayClass())) {
                            this.dti.add(tanghuluList, HomeRecommendAdapter.dqM);
                        }
                        if (g.TANGHUYLU_DISPLAY_CLASS_CATEGORY_RANKONEKEY.equals(gVar.getDisplayClass())) {
                            this.dti.add(tanghuluList, HomeRecommendAdapter.dqO);
                        }
                        if (g.TANGHUYLU_DISPLAY_CLASS_ONLY_ONE_KEY.equals(gVar.getDisplayClass())) {
                            this.dti.add("一键听", HomeRecommendAdapter.dqR);
                        }
                    }
                }
            }
        }
        if (this.duv < 0) {
            this.duu.setHasMore(false);
        }
        this.dti.notifyDataSetChanged();
    }

    private com.ximalaya.ting.lite.main.model.album.c c(g gVar) {
        return new com.ximalaya.ting.lite.main.model.album.c(this.mActivity, gVar);
    }

    public long axC() {
        return this.duv;
    }
}
