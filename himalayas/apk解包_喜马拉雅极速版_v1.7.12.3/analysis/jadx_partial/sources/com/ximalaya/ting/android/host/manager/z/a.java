package com.ximalaya.ting.android.host.manager.z;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.dialog.j;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.v;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public static f cjw;
    private static List<b> cjx;
    private static com.ximalaya.ting.android.host.b.f cjy;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.z.a$a, reason: collision with other inner class name */
    public static class C0249a implements Serializable {
        public boolean cjY;
        public boolean isAutoPlay;
        public long trackId;
    }

    public interface b {
        void b(boolean z, long j);
    }

    public interface d {
        boolean Yz();

        void ep(boolean z);

        void fail(String str);
    }

    public interface e {
        void ag(List<AlbumM> list);
    }

    public interface f {
        void e(Album album);
    }

    public interface g {
        void eq(boolean z);
    }

    public interface h {
        void onError();

        void p(Track track);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AlbumEventManage.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.framework.view.dialog.MyProgressDialog", "", "", "", "void"), 1076);
    }

    public static int kI(int i) {
        switch (i) {
            case 1:
            case 9:
            case 11:
                return 2;
            case 2:
            case 3:
            case 12:
            case 17:
            case 18:
            case 19:
            case 20:
                return 5;
            case 4:
            case 5:
            case 7:
            case 10:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                return 0;
            case 6:
                return 4;
            case 8:
                return 3;
        }
    }

    static {
        ajc$preClinit();
        cjx = new CopyOnWriteArrayList();
    }

    public static void a(b bVar) {
        if (cjx.contains(bVar)) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.i("AlbumEventManage", "增加了订阅监听: " + bVar);
        cjx.add(bVar);
    }

    public static void b(b bVar) {
        if (cjx.contains(bVar)) {
            com.ximalaya.ting.android.xmutil.d.i("AlbumEventManage", "移除了订阅监听: " + bVar);
            cjx.remove(bVar);
        }
    }

    private static class c implements com.ximalaya.ting.android.host.b.d, d {
        private AlbumM bFW;
        private com.ximalaya.ting.android.host.b.d cjZ;
        private d cka;
        private Context context = BaseApplication.getMyApplicationContext();

        public void a(AlbumM albumM) {
            this.bFW = albumM;
        }

        public void a(com.ximalaya.ting.android.host.b.d dVar) {
            this.cjZ = dVar;
        }

        public void a(d dVar) {
            this.cka = dVar;
        }

        @Override // com.ximalaya.ting.android.host.b.d
        public void v(int i, boolean z) {
            if (this.bFW != null) {
                boolean zRemove = false;
                m mVarFr = m.fr(this.context);
                ArrayList<String> arrayListLD = mVarFr.lD("keyCollectedAlbumIds");
                if (z) {
                    zRemove = arrayListLD.add(String.valueOf(this.bFW.getId()));
                } else if (!l.c(arrayListLD)) {
                    zRemove = arrayListLD.remove(String.valueOf(this.bFW.getId()));
                }
                if (zRemove) {
                    mVarFr.c("keyCollectedAlbumIds", arrayListLD);
                }
            }
            com.ximalaya.ting.android.host.b.d dVar = this.cjZ;
            if (dVar != null) {
                dVar.v(i, z);
            }
        }

        @Override // com.ximalaya.ting.android.host.b.d
        public void onError() {
            com.ximalaya.ting.android.host.b.d dVar = this.cjZ;
            if (dVar != null) {
                dVar.onError();
            }
        }

        @Override // com.ximalaya.ting.android.host.manager.z.a.d
        public boolean Yz() {
            d dVar = this.cka;
            if (dVar == null) {
                return false;
            }
            dVar.Yz();
            return false;
        }

        @Override // com.ximalaya.ting.android.host.manager.z.a.d
        public void ep(boolean z) {
            d dVar = this.cka;
            if (dVar != null) {
                dVar.ep(z);
            }
        }

        @Override // com.ximalaya.ting.android.host.manager.z.a.d
        public void fail(String str) {
            d dVar = this.cka;
            if (dVar != null) {
                dVar.fail(str);
            }
        }
    }

    public static void a(final AlbumM albumM, final Fragment fragment, com.ximalaya.ting.android.host.b.d dVar) {
        FragmentActivity fragmentActivityEY;
        if (albumM == null || fragment == null || (fragmentActivityEY = fragment.eY()) == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            com.ximalaya.ting.android.host.manager.a.c.dd(fragmentActivityEY);
            return;
        }
        f fVar = cjw;
        if (fVar != null) {
            fVar.e(albumM);
        }
        final c cVar = new c();
        cVar.a(albumM);
        cVar.a(dVar);
        if (!albumM.isFavorite()) {
            a(false, albumM, fragment, (com.ximalaya.ting.android.host.b.d) cVar);
            return;
        }
        com.ximalaya.ting.android.framework.view.dialog.a aVar = new com.ximalaya.ting.android.framework.view.dialog.a(fragmentActivityEY);
        aVar.D("确定取消订阅该专辑？");
        aVar.a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.z.a.1
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                a.a(true, albumM, fragment, (com.ximalaya.ting.android.host.b.d) cVar);
            }
        });
        aVar.Ld();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final boolean z, final AlbumM albumM, final Fragment fragment, final com.ximalaya.ting.android.host.b.d dVar) {
        if (dVar == null || fragment == null || albumM == null) {
            return;
        }
        if (fragment.eY() != null && com.ximalaya.ting.android.xmutil.f.fN(fragment.eY())) {
            final j jVar = new j(fragment.eY(), 0);
            jVar.setTitle(com.ximalaya.ting.android.host.a.h.host_sending_please_waiting);
            jVar.setMessage(fragment.getResources().getString(com.ximalaya.ting.android.host.a.h.host_loading_data));
            jVar.Lk();
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumM.getId() + "");
            CommonRequestM.collectAlbumAddOrDel(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.z.a.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str) {
                    if (fragment.eY() == null) {
                        return;
                    }
                    try {
                        if (new JSONObject(str).optInt("ret") == 0) {
                            jVar.dismiss();
                            albumM.setFavorite(!z);
                            dVar.v(0, albumM.isFavorite());
                            com.ximalaya.ting.android.host.manager.z.c.YA().d(albumM);
                            Iterator it = a.cjx.iterator();
                            while (it.hasNext()) {
                                ((b) it.next()).b(!z, albumM.getId());
                            }
                            if (z) {
                                return;
                            }
                            com.ximalaya.ting.android.host.manager.u.a.XR();
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    jVar.dismiss();
                    Fragment fragment2 = fragment;
                    if (fragment2 == null || fragment2.eY() == null) {
                        return;
                    }
                    if (i == 791) {
                        albumM.setFavorite(true);
                        dVar.v(i, true);
                        com.ximalaya.ting.android.framework.g.g.fz(str + "");
                        return;
                    }
                    if (i == 792) {
                        dVar.onError();
                        com.ximalaya.ting.android.framework.g.g.fz(str + "");
                        return;
                    }
                    dVar.onError();
                    if (TextUtils.isEmpty(str)) {
                        str = z ? "取消订阅失败,请稍后重试!" : "订阅失败,请稍后重试!";
                    }
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
            }, Boolean.valueOf(z));
            return;
        }
        com.ximalaya.ting.android.framework.g.g.fz("网络连接不可用，请检查网络设置");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.z.a$3, reason: invalid class name */
    static class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ d cjE;
        final /* synthetic */ BaseFragment cjF;
        final /* synthetic */ Album cjG;
        final /* synthetic */ int cjH;
        final /* synthetic */ int cjI;
        final /* synthetic */ ImageView yf;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlbumEventManage.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.track.AlbumEventManage$3", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH);
        }

        AnonymousClass3(d dVar, BaseFragment baseFragment, ImageView imageView, Album album, int i, int i2) {
            this.cjE = dVar;
            this.cjF = baseFragment;
            this.yf = imageView;
            this.cjG = album;
            this.cjH = i;
            this.cjI = i2;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                com.ximalaya.ting.android.host.manager.a.c.dd(view.getContext());
                return;
            }
            d dVar = anonymousClass3.cjE;
            if (dVar != null) {
                dVar.Yz();
            }
            a.b(anonymousClass3.cjF, anonymousClass3.yf, anonymousClass3.cjG, anonymousClass3.cjH, anonymousClass3.cjI, anonymousClass3.cjE);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.host.manager.z.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public static void a(BaseFragment baseFragment, ImageView imageView, Album album, int i, int i2, d dVar) {
        imageView.setVisibility(0);
        imageView.setOnClickListener(new AnonymousClass3(dVar, baseFragment, imageView, album, i, i2));
        AutoTraceHelper.d(imageView, "");
        a(album, baseFragment, imageView, i, i2);
    }

    public static void b(BaseFragment baseFragment, ImageView imageView, Album album, int i, int i2, d dVar) {
        a(imageView, album, baseFragment, (HolderAdapter) null, -1, i, i2, dVar);
    }

    private static void a(final View view, final Album album, final BaseFragment baseFragment, final HolderAdapter holderAdapter, final int i, final int i2, final int i3, final d dVar) {
        if (com.ximalaya.ting.android.host.manager.a.c.SI() && (album instanceof AlbumM)) {
            AlbumM albumM = (AlbumM) album;
            boolean zIsFavorite = albumM.isFavorite();
            if (!zIsFavorite) {
                a(zIsFavorite, view, albumM, baseFragment, holderAdapter, i, i2, i3, dVar);
                return;
            } else {
                a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.z.a.4
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        a.a(true, view, (AlbumM) album, baseFragment, holderAdapter, i, i2, i3, dVar);
                    }
                }, baseFragment.eY());
                return;
            }
        }
        com.ximalaya.ting.android.host.manager.a.c.H(baseFragment.getContext(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final boolean z, final View view, final AlbumM albumM, final BaseFragment baseFragment, final HolderAdapter holderAdapter, final int i, final int i2, final int i3, d dVar) {
        if (baseFragment != null && baseFragment.eY() != null && com.ximalaya.ting.android.xmutil.f.fN(baseFragment.eY())) {
            final c cVar = new c();
            cVar.a(dVar);
            final j jVar = new j(baseFragment.eY(), 0);
            jVar.setTitle(com.ximalaya.ting.android.host.a.h.host_sending_please_waiting);
            jVar.setMessage(baseFragment.getResources().getString(com.ximalaya.ting.android.host.a.h.host_loading_data));
            jVar.Lk();
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, albumM.getId() + "");
            CommonRequestM.collectAlbumAddOrDel(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.z.a.5
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onSuccess(String str) {
                    if (baseFragment.eY() == null) {
                        return;
                    }
                    try {
                        if (new JSONObject(str).optInt("ret") == 0) {
                            jVar.dismiss();
                            albumM.setFavorite(!z);
                            a.a(view, !z, baseFragment, holderAdapter, i, i2, i3);
                            if (cVar != null) {
                                cVar.ep(!z);
                            }
                            com.ximalaya.ting.android.host.manager.z.c.YA().d(albumM);
                            Iterator it = a.cjx.iterator();
                            while (it.hasNext()) {
                                ((b) it.next()).b(!z, albumM.getId());
                            }
                            if (!z) {
                                com.ximalaya.ting.android.host.manager.u.a.XR();
                            }
                            new com.ximalaya.ting.android.host.xdcs.a.b().setItem("album").setItemId(albumM.getId()).statIting("lite-event", albumM.isFavorite() ? "subscribe" : "unsubscribe");
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i4, String str) {
                    int i5;
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.fail("操作失败,请稍后重试!");
                    }
                    jVar.dismiss();
                    BaseFragment baseFragment2 = baseFragment;
                    if (baseFragment2 == null || baseFragment2.eY() == null) {
                        return;
                    }
                    if (i4 == 791) {
                        albumM.setFavorite(true);
                        View view2 = view;
                        if (view2 != null && (i5 = i3) > 0) {
                            ((ImageView) view2).setImageResource(i5);
                        }
                        com.ximalaya.ting.android.framework.g.g.fz(str + "");
                        return;
                    }
                    if (i4 == 792) {
                        com.ximalaya.ting.android.framework.g.g.fz(str + "");
                        return;
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = z ? "取消订阅失败,请稍后重试!" : "订阅失败,请稍后重试!";
                    }
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
            }, Boolean.valueOf(z));
            return;
        }
        if (baseFragment == null || baseFragment.eY() == null) {
            return;
        }
        com.ximalaya.ting.android.framework.g.g.fz("网络连接不可用，请检查网络设置");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(View view, boolean z, BaseFragment baseFragment, HolderAdapter holderAdapter, int i, int i2, int i3) {
        if (baseFragment == null || !baseFragment.IX()) {
            return;
        }
        if (holderAdapter == null || i == -1) {
            if (z) {
                if (view != null && i3 > 0) {
                    ((ImageView) view).setImageResource(i3);
                }
                com.ximalaya.ting.android.framework.g.b.h.A("订阅成功");
                return;
            }
            if (view != null && i2 > 0) {
                ((ImageView) view).setImageResource(i2);
            }
            com.ximalaya.ting.android.framework.g.g.js(com.ximalaya.ting.android.host.a.h.host_cancel_collect_success);
            return;
        }
        holderAdapter.jk(i);
        if ((holderAdapter.getItem(0) instanceof String) && (holderAdapter.getCount() == 1 || (holderAdapter.getCount() > 1 && (holderAdapter.getItem(1) instanceof String)))) {
            holderAdapter.jk(0);
        } else {
            holderAdapter.notifyDataSetChanged();
        }
        if (holderAdapter.getCount() == 0) {
            baseFragment.a(BaseFragment.a.NOCONTENT);
        }
        com.ximalaya.ting.android.framework.g.g.js(com.ximalaya.ting.android.host.a.h.host_cancel_collect_success);
    }

    private static void a(com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a interfaceC0193a, Activity activity) {
        if (interfaceC0193a == null || activity == null) {
            return;
        }
        new com.ximalaya.ting.android.framework.view.dialog.a(activity).D("确定取消订阅该节目？").a(interfaceC0193a).Ld();
    }

    public static boolean a(Album album, Fragment fragment) {
        return (fragment == null || album == null || com.ximalaya.ting.android.framework.c.a.bY(fragment.eY()).ar(album.getId()) == null) ? false : true;
    }

    public static void a(Album album, BaseFragment baseFragment, ImageView imageView, int i, int i2) {
        a(album, baseFragment, imageView, i, i2, (g) null);
    }

    public static void a(final Album album, final BaseFragment baseFragment, final ImageView imageView, final int i, final int i2, final g gVar) {
        if (album == null) {
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            if (a(album, baseFragment) && i2 > 0) {
                imageView.setImageResource(i2);
                if (gVar != null) {
                    gVar.eq(true);
                    return;
                }
                return;
            }
            if (a(album, baseFragment) || i <= 0) {
                return;
            }
            imageView.setImageResource(i);
            if (gVar != null) {
                gVar.eq(false);
                return;
            }
            return;
        }
        if (album instanceof AlbumM) {
            AlbumM albumM = (AlbumM) album;
            if (albumM.isHasGetFavoriteStatus()) {
                if (albumM.isFavorite() && i2 > 0) {
                    imageView.setImageResource(i2);
                    if (gVar != null) {
                        gVar.eq(true);
                        return;
                    }
                    return;
                }
                if (albumM.isFavorite() || i <= 0) {
                    return;
                }
                imageView.setImageResource(i);
                if (gVar != null) {
                    gVar.eq(false);
                    return;
                }
                return;
            }
        }
        imageView.setEnabled(false);
        long uid = com.ximalaya.ting.android.host.manager.a.c.SH().SL().getUid();
        HashMap map = new HashMap();
        map.put("device", "android");
        map.put("album_ids", album.getId() + "");
        map.put(Oauth2AccessToken.KEY_UID, uid + "");
        CommonRequestM.getCollectAlbums(map, new com.ximalaya.ting.android.opensdk.b.c<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.z.a.6
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Map<Long, Integer> map2) {
                BaseFragment baseFragment2;
                int i3;
                int i4;
                imageView.setEnabled(true);
                if (map2 == null || map2.isEmpty() || (baseFragment2 = baseFragment) == null || !baseFragment2.IX()) {
                    return;
                }
                long id = album.getId();
                boolean z = map2.get(Long.valueOf(id)) != null && map2.get(Long.valueOf(id)).intValue() == 1;
                new com.ximalaya.ting.android.host.xdcs.a.b().setItem("album").setItemId(album.getId()).statIting("lite-event", z ? "subscribe" : "unsubscribe");
                Album album2 = album;
                if (album2 instanceof AlbumM) {
                    ((AlbumM) album2).setFavorite(z);
                    ((AlbumM) album).setHasGetFavoriteStatus(true);
                }
                if (z && (i4 = i2) > 0) {
                    imageView.setImageResource(i4);
                    g gVar2 = gVar;
                    if (gVar2 != null) {
                        gVar2.eq(true);
                        return;
                    }
                    return;
                }
                if (z || (i3 = i) <= 0) {
                    return;
                }
                imageView.setImageResource(i3);
                g gVar3 = gVar;
                if (gVar3 != null) {
                    gVar3.eq(false);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i3, String str) {
                BaseFragment baseFragment2 = baseFragment;
                if (baseFragment2 == null || !baseFragment2.IX()) {
                    return;
                }
                imageView.setEnabled(true);
                if (i > 0) {
                    g gVar2 = gVar;
                    if (gVar2 != null) {
                        gVar2.eq(false);
                    }
                    imageView.setImageResource(i);
                }
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_net_error);
            }
        });
    }

    public static void a(Fragment fragment, List<AlbumM> list, e eVar) {
        if (fragment == null || fragment.eY() == null) {
            return;
        }
        a(fragment.eY(), list, eVar);
    }

    public static void a(Activity activity, final List<AlbumM> list, final e eVar) {
        if (activity == null) {
            return;
        }
        long uid = 0;
        if (list == null || list.isEmpty()) {
            if (eVar != null) {
                eVar.ag(list);
                return;
            }
        } else if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            uid = com.ximalaya.ting.android.host.manager.a.c.SH().SL().getUid();
        } else {
            List<Album> albumList = com.ximalaya.ting.android.framework.c.a.bY(activity).getAlbumList();
            if (albumList != null && !albumList.isEmpty()) {
                for (AlbumM albumM : list) {
                    long id = albumM.getId();
                    Iterator<Album> it = albumList.iterator();
                    while (it.hasNext()) {
                        if (id == it.next().getId()) {
                            albumM.setFavorite(true);
                            albumM.setHasGetFavoriteStatus(true);
                            break;
                        }
                    }
                }
                if (eVar != null) {
                    eVar.ag(list);
                    return;
                }
            } else if (eVar != null) {
                eVar.ag(list);
                return;
            }
        }
        String str = "";
        for (AlbumM albumM2 : list) {
            if (albumM2 instanceof Album) {
                str = str + albumM2.getId() + Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
        }
        HashMap map = new HashMap();
        map.put("device", "android");
        if (str.length() > 1) {
            map.put("album_ids", str.substring(0, str.length() - 1));
        }
        map.put(Oauth2AccessToken.KEY_UID, uid + "");
        CommonRequestM.getCollectAlbums(map, new com.ximalaya.ting.android.opensdk.b.c<Map<Long, Integer>>() { // from class: com.ximalaya.ting.android.host.manager.z.a.7
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Map<Long, Integer> map2) {
                if (map2 != null && !map2.isEmpty()) {
                    for (AlbumM albumM3 : list) {
                        if (albumM3 != null) {
                            long id2 = albumM3.getId();
                            boolean z = false;
                            if (map2.get(Long.valueOf(id2)) != null && map2.get(Long.valueOf(id2)).intValue() == 1) {
                                z = true;
                            }
                            albumM3.setFavorite(z);
                            albumM3.setHasGetFavoriteStatus(true);
                        }
                    }
                }
                e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.ag(list);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.ag(list);
                }
            }
        });
    }

    public static void a(Context context, ImageView imageView, int i) {
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(true);
        switch (i) {
            case 0:
            case 1:
                imageView.setEnabled(false);
                if (context == null) {
                    return;
                }
                imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_downloading);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, com.ximalaya.ting.android.host.a.C0195a.host_loading_rotate);
                animationLoadAnimation.setInterpolator(new LinearInterpolator());
                imageView.clearAnimation();
                imageView.startAnimation(animationLoadAnimation);
                return;
            case 2:
                break;
            case 3:
                com.ximalaya.ting.android.framework.g.g.fz("下载失败,请重试!");
                break;
            case 4:
                imageView.setEnabled(false);
                imageView.clearAnimation();
                imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_downloaded);
                return;
            default:
                imageView.setEnabled(true);
                imageView.clearAnimation();
                imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_download_selector);
                return;
        }
        imageView.setEnabled(true);
        imageView.clearAnimation();
        imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_download_selector);
    }

    public static void a(Context context, ImageView imageView, int i, boolean z) {
        if (!z) {
            a(context, imageView, i);
            return;
        }
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(true);
        if (i != 4) {
            switch (i) {
                case 0:
                case 1:
                    imageView.setEnabled(false);
                    if (context != null) {
                        imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_downloading);
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, com.ximalaya.ting.android.host.a.C0195a.host_loading_rotate);
                        animationLoadAnimation.setInterpolator(new LinearInterpolator());
                        imageView.clearAnimation();
                        imageView.startAnimation(animationLoadAnimation);
                        break;
                    }
                    break;
                case 2:
                    imageView.setEnabled(false);
                    imageView.clearAnimation();
                    imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_btn_download_pause);
                    break;
                default:
                    imageView.setEnabled(true);
                    imageView.clearAnimation();
                    imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_album_edit_more_selector);
                    break;
            }
            return;
        }
        imageView.setEnabled(true);
        imageView.clearAnimation();
        imageView.setImageResource(com.ximalaya.ting.android.host.a.d.host_ic_album_edit_more_selector);
    }

    public static void a(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<Track> cVar, View view, View[] viewArr) {
        CommonRequestM.getInstanse().getDownloadTrackInfo(map, cVar);
    }

    public static void a(Context context, View view, Track track, h hVar) {
        a(context, view, track, hVar, false);
    }

    public static void a(final Context context, View view, final Track track, final h hVar, final boolean z) {
        HashMap map = new HashMap();
        long announcerId = track.getAnnouncer() != null ? track.getAnnouncer().getAnnouncerId() : 0L;
        final boolean z2 = announcerId == com.ximalaya.ting.android.host.manager.a.c.getUid();
        map.put(Oauth2AccessToken.KEY_UID, announcerId + "");
        map.put("device", "android");
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track.getDataId() + "");
        map.put("traceId", v.getTraceId());
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, "" + System.currentTimeMillis());
        map.put("sequenceId", track.getSequenceId());
        map.put("sendDataTime ", "" + System.currentTimeMillis());
        map.put("clientTraffic ", "" + track.getDownloadedSize());
        long downloadedSize = track.getDownloadedSize();
        long downloadSize = track.getDownloadSize();
        map.put("downloadPercent", (downloadSize != 0 ? (downloadedSize * 100) / downloadSize : 0L) + "");
        a(map, new com.ximalaya.ting.android.opensdk.b.c<Track>() { // from class: com.ximalaya.ting.android.host.manager.z.a.8
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Track track2) {
                if (track2 != null) {
                    track2.setPlayCount(track.getPlayCount());
                    track2.setFavoriteCount(track.getFavoriteCount());
                    track2.setCommentCount(track.getCommentCount());
                    track2.setCoverUrlLarge(track.getCoverUrlLarge());
                    track2.setCoverUrlMiddle(track.getCoverUrlMiddle());
                    track2.setCoverUrlSmall(track.getCoverUrlSmall());
                    track2.setPlayUrl24M4a(track.getPlayUrl24M4a());
                    track2.setPlayUrl64M4a(track.getPlayUrl64M4a());
                    track2.setPlayUrl64(track.getPlayUrl64());
                    track2.setPlayUrl32(track.getPlayUrl32());
                    track2.setPlayPathHq(track.getPlayPathHq());
                    if (track2.getType() == 0) {
                        track2.setType(track.getType());
                    }
                    if (track.getPlaySource() == 31) {
                        track2.setChannelId(track.getChannelId());
                        track2.setChannelName(track.getChannelName());
                        track2.setPlaySource(31);
                    }
                    if (!track2.isPaid() && TextUtils.isEmpty(track2.getDownloadUrl())) {
                        o.O("download", "resource=AlbumEventManage;track={" + track2.toString() + "}");
                    }
                    if (z2 || track2.isAuthorized() || !track2.isPayTrack()) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("device", "android");
                        map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, track2.getDataId() + "");
                        try {
                            i.UU().UF().a(map2, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.play.c>() { // from class: com.ximalaya.ting.android.host.manager.z.a.8.1
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str) {
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onSuccess(com.ximalaya.ting.android.host.model.play.c cVar) {
                                    if (cVar != null) {
                                        com.ximalaya.ting.android.host.util.c.a.a(context, cVar);
                                    }
                                }
                            }, "/" + track2.getDataId());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (z) {
                            if (p.getDownloadService().addTask(track2, true)) {
                                if (!com.ximalaya.ting.android.host.util.c.c.la(com.ximalaya.ting.android.host.util.c.c.g(track2))) {
                                    com.ximalaya.ting.android.framework.g.g.eQ("正在为您下载...");
                                }
                                h hVar2 = hVar;
                                if (hVar2 != null) {
                                    hVar2.p(track2);
                                    return;
                                }
                                return;
                            }
                        } else if (p.getDownloadService().addTask(track2)) {
                            if (!com.ximalaya.ting.android.host.util.c.c.la(com.ximalaya.ting.android.host.util.c.c.g(track2))) {
                                com.ximalaya.ting.android.framework.g.g.eQ("正在为您下载...");
                            }
                            h hVar3 = hVar;
                            if (hVar3 != null) {
                                hVar3.p(track2);
                                return;
                            }
                            return;
                        }
                    }
                }
                com.ximalaya.ting.android.framework.g.g.fz("数据异常,请稍后重试.");
                h hVar4 = hVar;
                if (hVar4 != null) {
                    hVar4.onError();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                if (TextUtils.isEmpty(str)) {
                    com.ximalaya.ting.android.framework.g.g.fz("数据异常,请稍后重试.");
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz(str);
                }
                h hVar2 = hVar;
                if (hVar2 != null) {
                    hVar2.onError();
                }
            }
        }, view, new View[0]);
    }

    public static void a(long j, int i, int i2, String str, String str2, int i3, Activity activity) {
        a(j, i, i2, str, str2, i3, activity, (C0249a) null);
    }

    public static void a(final long j, final int i, final int i2, final String str, final String str2, final int i3, final Activity activity, final C0249a c0249a) {
        if (activity == null) {
            return;
        }
        final j jVar = new j(activity);
        jVar.setMessage("正在加载数据，请等待...");
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) null, jVar);
        try {
            jVar.show();
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            HashMap map = new HashMap();
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, j + "");
            CommonRequestM.getAlbumSimpleInfo(map, new com.ximalaya.ting.android.opensdk.b.c<AlbumM>() { // from class: com.ximalaya.ting.android.host.manager.z.a.9
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void onSuccess(AlbumM albumM) {
                    j jVar2 = jVar;
                    if (jVar2 != null && jVar2.isShowing()) {
                        jVar.dismiss();
                    }
                    int i4 = i;
                    if (i4 == 25) {
                        i4 = 8;
                        if (albumM.isPaid() && !albumM.isAuthorized()) {
                            com.ximalaya.ting.android.framework.g.g.eQ("购买后才能收听更多哦");
                        }
                    }
                    if (a.a(albumM, true, activity, i4, i2, str, str2, i3, c0249a)) {
                        return;
                    }
                    a.a(activity, j, i4, i2, str, str2, i3, c0249a);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i4, String str3) {
                    j jVar2 = jVar;
                    if (jVar2 != null && jVar2.isShowing()) {
                        jVar.dismiss();
                    }
                    a.a(activity, j, i, i2, str, str2, i3, c0249a);
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
            throw th;
        }
    }

    public static void a(AlbumM albumM, int i, int i2, String str, String str2, int i3, Activity activity) {
        if (activity == null || albumM == null || a(albumM, false, activity, i, i2, str, str2, i3, (C0249a) null)) {
            return;
        }
        a(albumM.getId(), i, i2, str, str2, i3, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Activity activity, long j, int i, int i2, String str, String str2, int i3, C0249a c0249a) {
        BaseFragment baseFragmentA;
        if (activity == null || !(activity instanceof MainActivity)) {
            return;
        }
        try {
            baseFragmentA = i.UU().UE().a(null, j, i, i2, str, str2, i3, c0249a);
        } catch (Exception e2) {
            e2.printStackTrace();
            baseFragmentA = null;
        }
        if (baseFragmentA != null) {
            if (cjy != null && (baseFragmentA instanceof BaseFragment2)) {
                Bundle arguments = baseFragmentA.getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                    baseFragmentA.setArguments(arguments);
                }
                arguments.putInt("request_code_key_album_fragment", 4097);
                ((BaseFragment2) baseFragmentA).a(cjy);
            }
            cjy = null;
            ((MainActivity) activity).F(baseFragmentA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(AlbumM albumM, boolean z, Activity activity, int i, int i2, String str, String str2, int i3, C0249a c0249a) {
        if (!(activity instanceof MainActivity) || albumM == null) {
            return false;
        }
        if (!albumM.isPaid() || albumM.isAuthorized()) {
            a(activity, albumM.getId(), i, i2, str, str2, i3, c0249a);
            return true;
        }
        return false;
    }

    public static void b(com.ximalaya.ting.android.host.b.f fVar) {
        cjy = fVar;
    }
}
