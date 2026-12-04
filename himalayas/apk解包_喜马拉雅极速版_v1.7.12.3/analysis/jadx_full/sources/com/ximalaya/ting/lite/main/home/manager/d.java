package com.ximalaya.ting.lite.main.home.manager;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.widget.ListView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.ximalaya.ting.android.framework.adapter.AbstractAdapter;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.c.p;
import com.ximalaya.ting.android.host.model.ad.o;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.lite.main.model.album.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d<T> {
    private int bug;
    private b<T> dtU;
    private TTAdNative dtV;
    private int dtW;
    private int dtX;
    private long dtY;
    private long dub;
    private int dtZ = 0;
    private final List<Advertis> dua = new ArrayList();
    private final List<o> duc = new ArrayList();
    private final List<TTFeedAd> dud = new CopyOnWriteArrayList();
    private final List<TTFeedAd> due = new CopyOnWriteArrayList();
    private int duf = -1;
    private final com.ximalaya.ting.android.host.fragment.e bGJ = new com.ximalaya.ting.android.host.fragment.e() { // from class: com.ximalaya.ting.lite.main.home.manager.d.4
        private boolean dus;
        private boolean dut;

        @Override // com.ximalaya.ting.android.host.fragment.e
        public void J(Fragment fragment) {
            if (this.dus) {
                d.this.axB();
            }
        }

        @Override // com.ximalaya.ting.android.host.fragment.e
        public void K(Fragment fragment) {
            this.dus = true;
        }

        @Override // com.ximalaya.ting.android.host.fragment.e
        public void q(Fragment fragment, boolean z) {
            if (fragment != null && fragment.isResumed() && this.dut != z && z) {
                d.this.axB();
            }
            this.dut = z;
        }
    };

    public interface a<T> {
        o bE(T t);

        List<T> getListData();
    }

    public interface b<T> {
        Fragment axd();

        boolean axe();

        List<o> axf();

        T b(o oVar);

        void b(boolean z, List<T> list);

        Activity getActivity();

        void notifyDataSetChanged();
    }

    public static String axA() {
        return i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_BIG;
    }

    public static String axz() {
        return i.RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_SMALL;
    }

    public d(b<T> bVar) {
        this.dtW = 4;
        this.dtX = 6;
        this.dtU = bVar;
        this.dtV = TTAdSdk.getAdManager().createAdNative(bVar.getActivity());
        if (bVar.axd() instanceof BaseFragment2) {
            ((BaseFragment2) bVar.axd()).a(this.bGJ);
        }
        JSONObject json = com.ximalaya.ting.android.configurecenter.d.Hu().getJson("ximalaya_lite", "streamAdGap");
        if (json != null) {
            try {
                this.dtW = json.optInt("firstGap", 4);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                this.dtX = json.optInt("repeatGap", 6);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.dtW <= 0) {
            this.dtW = 4;
        }
        if (this.dtX <= 0) {
            this.dtX = 6;
        }
    }

    public void h(List<T> list, boolean z) {
        b(list, z, true);
    }

    public void b(final List<T> list, final boolean z, final boolean z2) {
        if (this.bug == 0) {
            this.dub = System.currentTimeMillis();
        }
        this.bug++;
        if (this.bug % 100 == 0) {
            System.out.println("HomeRecommendAdManager.loadAd  " + (System.currentTimeMillis() - this.dub));
            if (System.currentTimeMillis() - this.dub < 20000) {
                this.dub = System.currentTimeMillis();
                return;
            }
            this.dub = System.currentTimeMillis();
        }
        if ((this.dtU.axe() || !z2) && !l.c(list)) {
            this.dtY = System.currentTimeMillis();
            final long j = this.dtY;
            com.ximalaya.ting.android.host.manager.c.b.e(new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.lite.main.home.manager.d.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<Advertis> list2) {
                    if (j != d.this.dtY) {
                        return;
                    }
                    if (d.this.dtU.axe() || !z2) {
                        if (!l.c(list2)) {
                            d.this.dua.addAll(list2);
                        }
                        if (l.c(list)) {
                            return;
                        }
                        d.this.a((List) list, z, z2, true, !l.c(list2));
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    d.this.a((List) list, z, z2, true, true);
                }
            });
        }
    }

    public void c(List<T> list, boolean z, boolean z2) {
        a((List) list, z, z2, false, true);
    }

    public void a(List<T> list, boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
        boolean z5;
        int size;
        if (l.c(this.dua) && !z3) {
            b(list, z, z2);
            return;
        }
        if (l.c(list)) {
            return;
        }
        int i2 = this.dtZ;
        while (true) {
            if (i2 >= this.dua.size()) {
                z5 = true;
                break;
            }
            Advertis advertis = this.dua.get(i2);
            int i3 = this.duf;
            if (i3 == -1) {
                size = this.dtW;
            } else {
                int i4 = this.dtX;
                size = i4 >= i3 ? i4 - i3 : (list.size() - this.duf) + this.dtX;
            }
            com.ximalaya.ting.android.xmutil.d.log("HomeRecommendAdManager test : adIndex =  " + size);
            if (size >= list.size() + 1) {
                this.duf += list.size();
                z5 = false;
                break;
            }
            o oVar = new o(advertis);
            this.duc.add(oVar);
            if (advertis.getAdtype() == 10014) {
                if (advertis.getShowstyle() == 7) {
                    oVar.setItemType(axz());
                    if (!l.c(this.due)) {
                        oVar.setFeedAd(this.due.remove(0));
                    }
                } else if (advertis.getShowstyle() == 37) {
                    oVar.setItemType(axA());
                    if (!l.c(this.dud)) {
                        oVar.setFeedAd(this.dud.remove(0));
                    }
                }
            }
            if (size <= 0) {
                size = list.size();
            }
            list.add(size, this.dtU.b(oVar));
            this.duf = (list.size() - 1) - size;
            this.dtZ++;
            com.ximalaya.ting.android.xmutil.d.log("HomeRecommendAdManager test : lastRemainingCount  " + this.duf + "   listSize =" + list.size());
            if (this.duf < this.dtX) {
                z5 = false;
                break;
            }
            i2++;
        }
        if (this.dtZ == this.dua.size() && this.dua.size() != 0 && z5 && z4) {
            b(list, z, z2);
            return;
        }
        this.dtU.b(z, list);
        int i5 = 0;
        int i6 = 0;
        for (i = 0; i < this.duc.size(); i++) {
            o oVar2 = this.duc.get(i);
            if (oVar2.getNativeExpressAd() == null && oVar2.getFeedAd() == null && oVar2.getAdvertis() != null && oVar2.getAdvertis().getAdtype() == 10014 && !oVar2.isRequesting()) {
                if (oVar2.getAdvertis().getShowstyle() == 37) {
                    i6++;
                } else if (oVar2.getAdvertis().getShowstyle() == 7) {
                    i5++;
                }
                oVar2.setRequesting(true);
            }
        }
        a(i5, i6, false, this.duc, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i, final int i2, final boolean z, final List<o> list, final boolean z2) {
        if (i > 0) {
            this.dtV.loadFeedAd(new AdSlot.Builder().setCodeId("929027279").setSupportDeepLink(false).setImageAcceptedSize(640, 320).setAdCount(3).build(), new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.lite.main.home.manager.d.2
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
                public void onError(int i3, String str) {
                    com.ximalaya.ting.android.xmutil.d.log("HomeRecommendFragment loadFeedAd : onError small " + str + "  code= " + i3);
                    p.p("sub_feed_skip", Advertis.AD_SOURCE_CSJ);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
                public void onFeedAdLoad(List<TTFeedAd> list2) {
                    if (l.c(list2)) {
                        p.p("sub_feed_skip", Advertis.AD_SOURCE_CSJ);
                    }
                    if ((list2 == null || list2.size() < i) && !z) {
                        d.this.a(i - (list2 == null ? 0 : list2.size()), 0, true, (List<o>) list, false);
                    }
                    d.this.a(list, list2, true, z2);
                }
            });
        }
        if (i2 > 0) {
            this.dtV.loadFeedAd(new AdSlot.Builder().setCodeId("929027320").setSupportDeepLink(false).setImageAcceptedSize(640, 320).setAdCount(3).build(), new TTAdNative.FeedAdListener() { // from class: com.ximalaya.ting.lite.main.home.manager.d.3
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener, com.bytedance.sdk.openadsdk.a.b
                public void onError(int i3, String str) {
                    com.ximalaya.ting.android.xmutil.d.log("HomeRecommendFragment loadFeedAd self_rending : onError small " + str + "   code=" + i3);
                    p.p("sub_feed_skip", Advertis.AD_SOURCE_CSJ);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
                public void onFeedAdLoad(List<TTFeedAd> list2) {
                    if (l.c(list2)) {
                        p.p("sub_feed_skip", Advertis.AD_SOURCE_CSJ);
                    }
                    if ((list2 == null || list2.size() < i2) && !z) {
                        d.this.a(i2 - (list2 == null ? 0 : list2.size()), 0, true, (List<o>) list, false);
                    }
                    d.this.a(list, list2, false, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<o> list, List<TTFeedAd> list2, boolean z, boolean z2) {
        if (l.c(list) || l.c(list2)) {
            return;
        }
        boolean z3 = false;
        for (o oVar : list) {
            if (((oVar.getNativeExpressAd() == null && oVar.getFeedAd() == null && oVar.isRequesting()) || z2) && oVar.getAdvertis() != null && oVar.getAdvertis().getAdtype() == 10014 && !l.c(list2) && ((oVar.getAdvertis().getShowstyle() == 7 && z) || (oVar.getAdvertis().getShowstyle() == 37 && !z))) {
                oVar.setBindViewTag(null);
                oVar.setRequesting(false);
                oVar.setFeedAd(list2.remove(0));
                z3 = true;
            }
        }
        if (!l.c(list2)) {
            if (z) {
                this.due.addAll(list2);
            } else {
                this.dud.addAll(list2);
            }
        }
        if (z3) {
            this.dtU.notifyDataSetChanged();
        }
    }

    public void onRefresh() {
        this.dua.clear();
        this.dtZ = 0;
        this.duf = -1;
    }

    public static <T> AbstractAdapter<T> a(Context context, HolderAdapter holderAdapter) {
        return new HomeRecommendAdManager$4(context, holderAdapter.getListData(), holderAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axB() {
        b<T> bVar = this.dtU;
        if (bVar == null) {
            return;
        }
        List<o> listAxf = bVar.axf();
        if (l.c(listAxf)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < listAxf.size(); i3++) {
            o oVar = listAxf.get(i3);
            if (TextUtils.equals(oVar.getItemType(), axz())) {
                if (l.c(this.due)) {
                    i2++;
                } else {
                    oVar.setFeedAd(this.due.remove(0));
                    oVar.setBindViewTag(null);
                    arrayList.add(oVar);
                }
            } else if (TextUtils.equals(oVar.getItemType(), axA())) {
                if (l.c(this.dud)) {
                    i++;
                } else {
                    oVar.setFeedAd(this.dud.remove(0));
                    oVar.setBindViewTag(null);
                    arrayList.add(oVar);
                }
            }
        }
        if (i == 0 && i2 == 0) {
            this.dtU.notifyDataSetChanged();
        } else {
            listAxf.removeAll(arrayList);
            a(i2, i, false, listAxf, true);
        }
    }

    public static <T> List<o> a(ListView listView, a<T> aVar) {
        o oVarBE;
        if (listView == null || aVar == null) {
            return null;
        }
        int firstVisiblePosition = listView.getFirstVisiblePosition() - listView.getHeaderViewsCount();
        int lastVisiblePosition = listView.getLastVisiblePosition() - listView.getHeaderViewsCount();
        ArrayList arrayList = new ArrayList();
        List<T> listData = aVar.getListData();
        if (firstVisiblePosition < 0) {
            firstVisiblePosition = 0;
        }
        if (listData != null && listData.size() > lastVisiblePosition) {
            while (firstVisiblePosition <= lastVisiblePosition) {
                if (listData.get(firstVisiblePosition) instanceof o) {
                    oVarBE = (o) listData.get(firstVisiblePosition);
                } else {
                    oVarBE = aVar.bE(listData.get(firstVisiblePosition));
                }
                if (oVarBE != null) {
                    arrayList.add(oVarBE);
                }
                firstVisiblePosition++;
            }
        }
        return arrayList;
    }
}
