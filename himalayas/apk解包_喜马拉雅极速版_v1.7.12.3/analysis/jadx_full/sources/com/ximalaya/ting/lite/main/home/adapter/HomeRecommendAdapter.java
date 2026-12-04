package com.ximalaya.ting.lite.main.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.base.album.AlbumAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class HomeRecommendAdapter extends BaseAdapter implements View.OnClickListener, bc.a, f {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static int dqG;
    private static final int dqH;
    public static final int dqI;
    public static final int dqJ;
    public static final int dqK;
    public static final int dqL;
    public static final int dqM;
    public static final int dqN;
    public static final int dqO;
    public static final int dqP;
    public static final int dqQ;
    public static final int dqR;
    public static final int dqS;
    public static final int dqT;
    public static final int dqU;
    public static final int dqV;
    public static final int dqW;
    private final BaseFragment2 bLs;
    private final MainActivity bUZ;
    private LayoutInflater cuX;
    private Map<Integer, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a> dqX;
    private final AlbumAdapter dqY;
    private com.ximalaya.ting.lite.main.album.a.b dqZ;
    private com.ximalaya.ting.lite.main.home.viewmodel.b dra;
    private List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> listData;

    public interface a {
        void onRelease();
    }

    static final void a(HomeRecommendAdapter homeRecommendAdapter, View view, org.a.a.a aVar) {
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HomeRecommendAdapter.java", HomeRecommendAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.UNZIP_DIR_ERROR);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.adapter.HomeRecommendAdapter", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.RENAME_SUCCESS);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    static {
        ajc$preClinit();
        dqG = 0;
        int i = dqG;
        dqH = i;
        dqG = i + 1;
        dqI = i;
        int i2 = dqG;
        dqG = i2 + 1;
        dqJ = i2;
        int i3 = dqG;
        dqG = i3 + 1;
        dqK = i3;
        int i4 = dqG;
        dqG = i4 + 1;
        dqL = i4;
        int i5 = dqG;
        dqG = i5 + 1;
        dqM = i5;
        int i6 = dqG;
        dqG = i6 + 1;
        dqN = i6;
        int i7 = dqG;
        dqG = i7 + 1;
        dqO = i7;
        int i8 = dqG;
        dqG = i8 + 1;
        dqP = i8;
        int i9 = dqG;
        dqG = i9 + 1;
        dqQ = i9;
        int i10 = dqG;
        dqG = i10 + 1;
        dqR = i10;
        int i11 = dqG;
        dqG = i11 + 1;
        dqS = i11;
        int i12 = dqG;
        dqG = i12 + 1;
        dqT = i12;
        int i13 = dqG;
        dqG = i13 + 1;
        dqU = i13;
        int i14 = dqG;
        dqG = i14 + 1;
        dqV = i14;
        int i15 = dqG;
        dqG = i15 + 1;
        dqW = i15;
    }

    public HomeRecommendAdapter(BaseFragment2 baseFragment2, com.ximalaya.ting.lite.main.home.viewmodel.b bVar) {
        this(baseFragment2, bVar, null);
    }

    public HomeRecommendAdapter(BaseFragment2 baseFragment2, com.ximalaya.ting.lite.main.home.viewmodel.b bVar, com.ximalaya.ting.lite.main.album.a.b bVar2) {
        this.dra = new com.ximalaya.ting.lite.main.home.viewmodel.b();
        this.bLs = baseFragment2;
        this.bUZ = (MainActivity) baseFragment2.eY();
        this.cuX = LayoutInflater.from(this.bUZ);
        this.listData = new ArrayList(0);
        if (bVar != null) {
            this.dra.updateSelf(bVar);
        }
        this.dqZ = bVar2;
        awZ();
        this.dqY = new AlbumAdapter(this.bUZ, null);
    }

    private void awZ() {
        this.dqX = new android.support.v4.f.a();
        this.dqX.put(Integer.valueOf(dqI), new aq());
        this.dqX.put(Integer.valueOf(dqJ), null);
        this.dqX.put(Integer.valueOf(dqL), new u(this.bLs, this.dqZ));
        this.dqX.put(Integer.valueOf(dqK), new bc(this.bLs, this));
        this.dqX.put(Integer.valueOf(dqM), new com.ximalaya.ting.lite.main.home.adapter.a(this.bLs));
        this.dqX.put(Integer.valueOf(dqN), new y(this.bLs, this));
        this.dqX.put(Integer.valueOf(dqO), new g(this.bLs));
        this.dqX.put(Integer.valueOf(dqP), new aj(this.bLs, this, this.dqZ));
        this.dqX.put(Integer.valueOf(dqQ), new af(this.bLs, this, this.dqZ));
        this.dqX.put(Integer.valueOf(dqR), new as(this.bLs));
        this.dqX.put(Integer.valueOf(dqS), new p(this.bLs.getContext(), "sub_feed_skip"));
        this.dqX.put(Integer.valueOf(dqT), new j(this.bLs.getContext(), "sub_feed_skip"));
        this.dqX.put(Integer.valueOf(dqU), new ba(this.bLs));
        this.dqX.put(Integer.valueOf(dqV), new ab(this.bLs, this));
        this.dqX.put(Integer.valueOf(dqW), new ad(this.bLs, this));
    }

    private void checkViewType(int i) {
        Map<Integer, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a> map = this.dqX;
        if ((map == null || !map.containsKey(Integer.valueOf(i))) && com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException("设置ViewType时要先进行配置");
        }
    }

    public com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c add(Object obj, int i) {
        return a(obj, i, (Object) null);
    }

    public com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c a(Object obj, int i, Object obj2) {
        if (obj == null) {
            return null;
        }
        checkViewType(i);
        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar = new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(obj, i);
        cVar.setTag(obj2);
        this.listData.add(cVar);
        return cVar;
    }

    public com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c a(com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar) {
        this.listData.add(cVar);
        return cVar;
    }

    @Override // com.ximalaya.ting.lite.main.home.adapter.f
    public List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> getListData() {
        if (this.listData == null) {
            this.listData = new ArrayList();
        }
        return this.listData;
    }

    public void clear() {
        List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> list = this.listData;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        } else {
            this.listData = new ArrayList();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.listData.size();
    }

    @Override // android.widget.Adapter
    public com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c getItem(int i) {
        List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> list = this.listData;
        if (list == null || list.size() <= 0 || i >= this.listData.size() || i < 0) {
            return null;
        }
        return this.listData.get(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        Map<Integer, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a> map = this.dqX;
        return (map != null ? map.size() : 0) + 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c item = getItem(i);
        if (item != null) {
            return item.getViewType();
        }
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException(getClass().getName() + " : 相关的viewType 没有注册");
        }
        return dqH;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        HolderAdapter.a aVarBuildHolder;
        AlbumAdapter.a aVar;
        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar = this.listData.get(i);
        Object object = cVar.getObject();
        int itemViewType = getItemViewType(i);
        if (itemViewType == dqJ) {
            AlbumM albumM = (AlbumM) object;
            if (view == null) {
                LayoutInflater layoutInflater = this.cuX;
                int i2 = com.ximalaya.ting.android.a.a.h.main_item_album_home_lite;
                view = (View) com.ximalaya.a.c.Hm().a(new s(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                aVar = new AlbumAdapter.a(view);
                view.setTag(aVar);
            } else {
                aVar = (AlbumAdapter.a) view.getTag();
            }
            this.dqY.a((HolderAdapter.a) aVar, (Album) albumM, i);
        } else {
            com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a aVar2 = this.dqX.get(Integer.valueOf(itemViewType));
            if (view == null) {
                view = aVar2.getView(this.cuX, i, viewGroup);
                aVarBuildHolder = aVar2.buildHolder(view);
                view.setTag(aVarBuildHolder);
            } else {
                aVarBuildHolder = (HolderAdapter.a) view.getTag();
            }
            aVar2.bindViewDatas(aVarBuildHolder, cVar, view, i);
        }
        return view;
    }

    static final View a(HomeRecommendAdapter homeRecommendAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new t(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void release() {
        Iterator<Map.Entry<Integer, com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a>> it = this.dqX.entrySet().iterator();
        while (it.hasNext()) {
            com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.a value = it.next().getValue();
            if (value instanceof a) {
                ((a) value).onRelease();
            }
        }
    }

    public com.ximalaya.ting.lite.main.home.viewmodel.b axa() {
        return this.dra;
    }

    @Override // com.ximalaya.ting.lite.main.home.adapter.f
    public int getCategoryId() {
        if (axa() != null) {
            return axa().categoryId;
        }
        return -1;
    }

    @Override // com.ximalaya.ting.lite.main.home.adapter.f
    public void removeItem(int i) {
        List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> list = this.listData;
        if (list != null && i >= 0 && i < list.size()) {
            this.listData.remove(i);
            notifyDataSetChanged();
        }
    }

    @Override // com.ximalaya.ting.lite.main.home.adapter.bc.a
    public void a(List<AlbumM> list, com.ximalaya.ting.lite.main.model.album.c cVar, int i) {
        if (list == null || cVar == null) {
            return;
        }
        a(i, list, cVar.albumMList.getCardClass());
    }

    private void a(int i, List<AlbumM> list, String str) {
        int i2;
        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar;
        com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar2;
        int i3;
        int i4;
        List<com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c> list2 = this.listData;
        if (list2 == null || list2.size() == 0 || list == null || list.size() == 0 || this.listData.size() <= i) {
            return;
        }
        if (com.ximalaya.ting.lite.main.model.album.g.ITEM_DIRECTION_HORI.equals(str) && list.size() < 3) {
            return;
        }
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 < (com.ximalaya.ting.lite.main.model.album.g.ITEM_DIRECTION_HORI.equals(str) ? size / 3 : size)) {
                if (com.ximalaya.ting.lite.main.model.album.g.ITEM_DIRECTION_HORI.equals(str)) {
                    int i6 = (i - (size / 3)) + i5;
                    if (this.listData.size() > i6 && i6 >= 0 && (cVar2 = this.listData.get(i6)) != null && cVar2.getViewType() == dqL && list.size() >= (i4 = (i3 = i5 * 3) + 3)) {
                        cVar2.setObject(new ArrayList(list.subList(i3, i4)));
                    }
                } else if (com.ximalaya.ting.lite.main.model.album.g.ITEM_DIRECTION_VERT.equals(str) && this.listData.size() > (i2 = (i - size) + i5) && i2 > 0 && (cVar = this.listData.get(i2)) != null && cVar.getViewType() == dqJ && list.size() > i5) {
                    com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c cVar3 = new com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c(list.get(i5), cVar.getViewType(), cVar.getDataType());
                    cVar3.setTag(cVar.getTag());
                    this.listData.set(i2, cVar3);
                }
                i5++;
            } else {
                notifyDataSetChanged();
                return;
            }
        }
    }
}
