package com.ximalaya.ting.android.host.manager.c;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b extends CommonRequestM {
    public static boolean bXo = true;
    private static Rect nh = new Rect();

    public static void getWelcomeAd(Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<List<Advertis>> cVar) {
        Map<String, String> mapK = com.ximalaya.ting.android.host.util.a.l.K(map);
        mapK.put("appid", "1463");
        mapK.put("name", "loading");
        baseGetRequest(n.SV().SW(), mapK, cVar, new CommonRequestM.b<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.b.1
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Advertis> success(String str) throws Exception {
                return a.hv(str);
            }
        }, 2500);
    }

    public static void e(com.ximalaya.ting.android.opensdk.b.c<List<Advertis>> cVar) {
        HashMap map = new HashMap();
        map.put("name", "sub_feed_skip");
        map.put("appid", "1463");
        map.put("device", "android");
        map.put("network", com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext()).getName());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(MainApplication.getMyApplicationContext()) + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext()));
        baseGetRequest(n.SV().SY(), com.ximalaya.ting.android.host.util.a.l.K(map), cVar, new CommonRequestM.b<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.b.2
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Advertis> success(String str) throws Exception {
                return a.hv(str);
            }
        }, 2500);
    }

    public static void a(t tVar) {
        a(com.ximalaya.ting.android.host.util.b.a.cnr, n.SV().SX(), null, tVar);
    }

    public static void a(String str, com.ximalaya.ting.android.opensdk.b.c<List<Advertis>> cVar) {
        HashMap map = new HashMap();
        map.put("name", str);
        map.put("appid", "1463");
        map.put("device", "android");
        map.put("network", com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext()).getName());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(MainApplication.getMyApplicationContext()) + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext()));
        baseGetRequest(n.SV().SZ(), com.ximalaya.ting.android.host.util.a.l.K(map), cVar, new CommonRequestM.b<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.b.3
            @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
            /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
            public List<Advertis> success(String str2) throws Exception {
                return a.hv(str2);
            }
        }, 2500);
    }

    public static void b(t tVar) {
        a("sub_personal_center_large", n.SV().Ta(), null, tVar);
    }

    private static void a(String str, String str2, s<List<Advertis>> sVar, t tVar) {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug && sVar == null && tVar == null) {
            throw new RuntimeException("adDataCallBack setDataToViewHandler 不能同时为null");
        }
        HashMap map = new HashMap();
        map.put("name", str);
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, com.ximalaya.ting.android.host.util.c.d.eJ(MainApplication.getMyApplicationContext()) + "");
        map.put("appid", "1463");
        map.put("device", "android");
        map.put("network", com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext()).getName());
        map.put("operator", com.ximalaya.ting.android.xmutil.f.eF(MainApplication.getMyApplicationContext()) + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext()));
        a(str2, str, com.ximalaya.ting.android.host.util.a.l.K(map), sVar, tVar);
    }

    private static void a(String str, final String str2, Map<String, String> map, final s<List<Advertis>> sVar, final t tVar) {
        if (bXo) {
            HashMap map2 = new HashMap();
            if (str2 != null) {
                map2.put("name", str2);
            }
            map2.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, com.ximalaya.ting.android.host.util.c.d.eJ(MainApplication.getMyApplicationContext()) + "");
            map2.put("appid", "1463");
            map2.put("device", "android");
            map2.put("network", com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext()).getName());
            map2.put("operator", com.ximalaya.ting.android.xmutil.f.eF(MainApplication.getMyApplicationContext()) + "");
            map2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, com.ximalaya.ting.android.host.util.a.c.getVersion(MainApplication.getMyApplicationContext()));
            if (map != null) {
                map2.putAll(map);
            }
            baseGetRequest(str, com.ximalaya.ting.android.host.util.a.l.K(map2), new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.b.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<Advertis> list) {
                    if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
                        return;
                    }
                    final u uVarHy = b.hy(str2);
                    final Advertis advertis = list.get(0);
                    if (tVar != null) {
                        if (advertis.getAdtype() == 0) {
                            if (tVar.Tm()) {
                                tVar.e(advertis);
                                a.a(MainApplication.getMyApplicationContext(), advertis, "tingShow", str2);
                            }
                        } else if (tVar.Tk()) {
                            com.ximalaya.ting.android.host.model.ad.i iVarKi = uVarHy.ki(advertis.getAdtype());
                            if (iVarKi != null) {
                                uVarHy.L(tVar.a(advertis, iVarKi.getThirdAd()), advertis.getAdtype());
                            } else {
                                tVar.a(advertis.getAdtype(), new w() { // from class: com.ximalaya.ting.android.host.manager.c.b.4.1
                                    @Override // com.ximalaya.ting.android.host.manager.c.w
                                    public void onError(int i, String str3) {
                                        com.ximalaya.ting.android.xmutil.d.log("AdRequest : onError code=" + i + "   message=" + str3);
                                        p.p(str2, Advertis.AD_SOURCE_CSJ);
                                    }

                                    @Override // com.ximalaya.ting.android.host.manager.c.w
                                    public void bj(Object obj) {
                                        if (!tVar.Tl()) {
                                            uVarHy.d(advertis.getAdtype(), tVar.f(advertis.getAdtype(), obj));
                                        } else {
                                            uVarHy.L(tVar.a(advertis, obj), advertis.getAdtype());
                                        }
                                    }
                                });
                            }
                        }
                    }
                    s sVar2 = sVar;
                    if (sVar2 != null) {
                        sVar2.a(list, uVarHy);
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str3) {
                    s sVar2 = sVar;
                    if (sVar2 != null) {
                        sVar2.onError(i, str3);
                    }
                }
            }, new CommonRequestM.b<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.manager.c.b.5
                @Override // com.ximalaya.ting.android.host.manager.request.CommonRequestM.b
                /* JADX INFO: renamed from: hA, reason: merged with bridge method [inline-methods] */
                public List<Advertis> success(String str3) throws Exception {
                    return a.hv(str3);
                }
            }, 2500);
            return;
        }
        final u uVarHy = hy(str2);
        if (tVar != null && tVar.Tk()) {
            com.ximalaya.ting.android.host.model.ad.i iVarKi = uVarHy.ki(Advertis.AD_SOURCE_CSJ);
            if (iVarKi != null) {
                uVarHy.L(tVar.a((Advertis) null, iVarKi.getThirdAd()), Advertis.AD_SOURCE_CSJ);
            } else {
                tVar.a(Advertis.AD_SOURCE_CSJ, new w() { // from class: com.ximalaya.ting.android.host.manager.c.b.6
                    @Override // com.ximalaya.ting.android.host.manager.c.w
                    public void onError(int i, String str3) {
                        p.p(str2, Advertis.AD_SOURCE_CSJ);
                    }

                    @Override // com.ximalaya.ting.android.host.manager.c.w
                    public void bj(Object obj) {
                        if (!tVar.Tl()) {
                            uVarHy.d(Advertis.AD_SOURCE_CSJ, tVar.f(Advertis.AD_SOURCE_CSJ, obj));
                        } else {
                            uVarHy.L(tVar.a((Advertis) null, obj), Advertis.AD_SOURCE_CSJ);
                        }
                    }
                });
            }
        }
        if (sVar != null) {
            sVar.a(null, uVarHy);
        }
    }

    private static long dg(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (view != null) {
            view.setTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id, Long.valueOf(jCurrentTimeMillis));
        }
        return jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u hy(final String str) {
        return new u() { // from class: com.ximalaya.ting.android.host.manager.c.b.7
            @Override // com.ximalaya.ting.android.host.manager.c.u
            public com.ximalaya.ting.android.host.model.ad.i ki(int i) {
                com.ximalaya.ting.android.xmutil.d.log("AdRequest : onRequestAdSDK adType " + i + "   positionName=" + str);
                com.ximalaya.ting.android.host.model.ad.i iVarR = r.Ti().r(str, i);
                if (iVarR == null) {
                    b.n(str, i);
                }
                return iVarR;
            }

            @Override // com.ximalaya.ting.android.host.manager.c.u
            public void L(View view, int i) {
                com.ximalaya.ting.android.xmutil.d.log("AdRequest : onShowReady    positionName=" + str);
                b.a(view, str, i);
            }

            @Override // com.ximalaya.ting.android.host.manager.c.u
            public void d(int i, List<com.ximalaya.ting.android.host.model.ad.i> list) {
                com.ximalaya.ting.android.xmutil.d.log("AdRequest : onShowNoReady " + i + "   positionName=" + str);
                r.Ti().a(str, i, list);
            }
        };
    }

    public static void a(View view, final String str, final int i) {
        if (view == null) {
            return;
        }
        final long jDg = dg(view);
        if (jDg == 0) {
            return;
        }
        if (view.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_scroll_change) instanceof ViewTreeObserver.OnScrollChangedListener) {
            view.getViewTreeObserver().removeOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) view.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_scroll_change));
        }
        final WeakReference weakReference = new WeakReference(view);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.c.b.8
            @Override // java.lang.Runnable
            public void run() {
                final View view2 = (View) weakReference.get();
                if (view2 != null && (view2.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id) instanceof Long) && ((Long) view2.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id)).longValue() == jDg) {
                    if (b.dh(view2)) {
                        view2.setTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id, 0);
                        b.o(str, i);
                    } else {
                        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.ximalaya.ting.android.host.manager.c.b.8.1
                            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                            public void onScrollChanged() {
                                if ((view2.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id) instanceof Long) && ((Long) view2.getTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id)).longValue() == jDg && b.dh(view2)) {
                                    view2.setTag(com.ximalaya.ting.android.host.a.e.host_flag_view_id, 0);
                                    b.o(str, i);
                                    view2.getViewTreeObserver().removeOnScrollChangedListener(this);
                                }
                            }
                        };
                        view2.setTag(com.ximalaya.ting.android.host.a.e.host_flag_view_scroll_change, onScrollChangedListener);
                        view2.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                    }
                }
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean dh(View view) {
        return view.isShown() && di(view) && android.support.v4.view.t.aH(view);
    }

    public static synchronized boolean di(View view) {
        if (view == null) {
            return false;
        }
        if (view.getGlobalVisibleRect(nh) && view.getHeight() > 0) {
            com.ximalaya.ting.android.xmutil.d.log("AdRequest : bottom - top " + (nh.bottom - nh.top) + "  " + view.getHeight());
            if ((nh.bottom - nh.top) * 5 > view.getHeight()) {
                return true;
            }
        }
        return false;
    }

    public static void n(String str, int i) {
        CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_REQUEST_SDK, i));
    }

    public static void o(String str, int i) {
        CommonRequestM.statOnlineAd(new com.ximalaya.ting.android.host.model.ad.c(str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW_READY, i));
    }
}
