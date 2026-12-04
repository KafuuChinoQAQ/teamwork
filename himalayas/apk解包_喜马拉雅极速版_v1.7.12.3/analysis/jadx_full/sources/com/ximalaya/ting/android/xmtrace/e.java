package com.ximalaya.ting.android.xmtrace;

import android.app.Activity;
import android.graphics.Rect;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import com.ximalaya.ting.android.xmtrace.model.ConfigDataModel;
import com.ximalaya.ting.android.xmtrace.model.ConfigModel;
import com.ximalaya.ting.android.xmtrace.model.SpecialProperty;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static Map<String, String> cZR;
    private static Map<String, String> cZQ = new HashMap();
    private static ThreadPoolExecutor cZP = new ThreadPoolExecutor(0, 1, 200, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.ximalaya.ting.android.xmtrace.e.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "thread_handle_scroll_view_track");
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static void bq(Object obj) {
        cZQ.put(com.ximalaya.ting.android.xmtrace.c.e.bw(obj), "");
    }

    static void br(Object obj) {
        cZQ.remove(com.ximalaya.ting.android.xmtrace.c.e.bw(obj));
    }

    private static boolean bs(Object obj) {
        return cZQ.get(com.ximalaya.ting.android.xmtrace.c.e.bw(obj)) != null;
    }

    private static class b implements Runnable {
        WeakReference<Object> cZZ;

        b(Object obj) {
            this.cZZ = new WeakReference<>(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            final View decorView;
            final String canonicalName;
            final ConfigDataModel.PageScrollModel pageScrollModel;
            Object obj = this.cZZ.get();
            if (obj == null) {
                return;
            }
            if (obj instanceof Fragment) {
                Fragment fragment = (Fragment) obj;
                decorView = fragment.getView();
                String strDD = com.ximalaya.ting.android.xmtrace.c.e.dD(fragment.getView());
                canonicalName = fragment.getClass().getCanonicalName();
                if (!TextUtils.isEmpty(strDD)) {
                    pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName + strDD);
                    if (pageScrollModel != null) {
                        canonicalName = canonicalName + strDD;
                    } else {
                        pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
                    }
                } else {
                    pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
                }
                if (pageScrollModel == null) {
                    return;
                }
            } else {
                if (!(obj instanceof Activity)) {
                    return;
                }
                Activity activity = (Activity) obj;
                decorView = activity.getWindow().getDecorView();
                canonicalName = activity.getClass().getCanonicalName();
                pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
            }
            e.bq(obj);
            if (decorView == null || pageScrollModel == null) {
                return;
            }
            decorView.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.b.1
                @Override // java.lang.Runnable
                public void run() {
                    e.cZP.execute(new c(decorView, canonicalName, pageScrollModel));
                }
            }, 500L);
        }
    }

    private static class c implements Runnable {
        WeakReference<View> daf;
        ConfigDataModel.PageScrollModel dag;
        String pageId;

        c(View view, String str, ConfigDataModel.PageScrollModel pageScrollModel) {
            this.daf = new WeakReference<>(view);
            this.pageId = str;
            this.dag = pageScrollModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.daf.get();
            if (view == null) {
                return;
            }
            e.a(view, this.pageId, this.dag);
        }
    }

    private static class a implements Runnable {
        WeakReference<Object> cZZ;
        WeakReference<View> daa;

        a(Object obj, View view) {
            this.cZZ = new WeakReference<>(obj);
            this.daa = new WeakReference<>(view);
        }

        @Override // java.lang.Runnable
        public void run() {
            String canonicalName;
            ConfigDataModel.PageScrollModel pageScrollModel;
            Object obj = this.cZZ.get();
            View view = this.daa.get();
            if (obj == null || view == null) {
                return;
            }
            Object obj2 = null;
            if (obj instanceof Fragment) {
                Fragment fragment = (Fragment) obj;
                canonicalName = fragment.getClass().getCanonicalName();
                String strDD = com.ximalaya.ting.android.xmtrace.c.e.dD(fragment.getView());
                if (!TextUtils.isEmpty(strDD)) {
                    pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName + strDD);
                    if (pageScrollModel != null) {
                        canonicalName = canonicalName + strDD;
                    } else {
                        pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
                    }
                } else {
                    pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
                }
            } else {
                if (!(obj instanceof Activity)) {
                    return;
                }
                canonicalName = obj2.getClass().getCanonicalName();
                pageScrollModel = ConfigDataModel.pageScrollModels.get(canonicalName);
            }
            if (pageScrollModel == null) {
                return;
            }
            if (view.getLocalVisibleRect(new Rect())) {
                String resourceEntryName = "";
                SpecialProperty specialProperty = new SpecialProperty();
                try {
                    if (view.getId() > 0) {
                        resourceEntryName = view.getContext().getResources().getResourceEntryName(view.getId());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    specialProperty.exploreType = "1";
                    String str = com.ximalaya.ting.android.xmtrace.c.e.a(view, resourceEntryName, specialProperty).viewId;
                    if (!pageScrollModel.existScrollview(str)) {
                        return;
                    } else {
                        e.a(canonicalName, pageScrollModel, view, str, specialProperty);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            e.d(obj, view);
        }
    }

    static void bt(Object obj) {
        if (bs(obj)) {
            return;
        }
        cZP.execute(new b(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(View view, String str, ConfigDataModel.PageScrollModel pageScrollModel) {
        if (pageScrollModel == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        b(linkedList, view);
        while (true) {
            View view2 = (View) linkedList.poll();
            if (view2 == null) {
                return;
            }
            if (com.ximalaya.ting.android.xmtrace.c.e.dI(view2) && view2.getLocalVisibleRect(new Rect())) {
                String resourceEntryName = "";
                try {
                    if (view2.getId() > 0) {
                        resourceEntryName = view2.getContext().getResources().getResourceEntryName(view2.getId());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    String str2 = com.ximalaya.ting.android.xmtrace.c.e.a(view2, resourceEntryName, new SpecialProperty()).viewId;
                    if (pageScrollModel.existScrollview(str2)) {
                        try {
                            if (view2 instanceof AbsListView) {
                                a(view2, str, str2);
                            } else if (view2 instanceof RecyclerView) {
                                b(view2, str, str2);
                            } else if (view2 instanceof ViewPager) {
                                c(view2, str, str2);
                            }
                        } catch (IllegalAccessException e2) {
                            e2.printStackTrace();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            b(linkedList, view2);
        }
    }

    private static void b(Queue<View> queue, View view) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                queue.offer(childAt);
            }
            i++;
        }
    }

    private static void a(View view, final String str, final String str2) throws Exception {
        com.ximalaya.ting.android.xmtrace.c.f.d("ScrollViewTraceManager", "handleView: " + view + " " + str2);
        final AbsListView absListView = (AbsListView) view;
        final AbsListView.OnScrollListener onScrollListener = null;
        Field declaredField = null;
        for (Class<?> superclass = absListView.getClass(); declaredField == null && superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField("mOnScrollListener");
            } catch (NoSuchFieldException unused) {
            }
        }
        if (declaredField != null) {
            declaredField.setAccessible(true);
            Object obj = declaredField.get(absListView);
            if (obj instanceof AbsListView.OnScrollListener) {
                onScrollListener = (AbsListView.OnScrollListener) obj;
            }
        }
        if (onScrollListener instanceof d) {
            return;
        }
        absListView.post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.2
            @Override // java.lang.Runnable
            public void run() {
                absListView.setOnScrollListener(new d(onScrollListener, str, str2));
            }
        });
    }

    private static class d implements AbsListView.OnScrollListener {
        AbsListView.OnScrollListener dah;
        String pageId;
        String viewId;

        public d(AbsListView.OnScrollListener onScrollListener, String str, String str2) {
            this.dah = onScrollListener;
            this.pageId = str;
            this.viewId = str2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(final AbsListView absListView, int i) {
            AbsListView.OnScrollListener onScrollListener = this.dah;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, i);
            }
            if (i == 0) {
                final ConfigDataModel.PageScrollModel pageScrollModel = ConfigDataModel.pageScrollModels.get(this.pageId);
                e.a(this.pageId, pageScrollModel, absListView, this.viewId, new SpecialProperty());
                absListView.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        e.cZP.execute(new c(absListView, d.this.pageId, pageScrollModel));
                    }
                }, 200L);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AbsListView.OnScrollListener onScrollListener = this.dah;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i, i2, i3);
            }
        }
    }

    private static void b(View view, final String str, final String str2) throws Exception {
        final RecyclerView recyclerView = (RecyclerView) view;
        try {
            Class<?> superclass = recyclerView.getClass();
            while (superclass != null && superclass != RecyclerView.class) {
                superclass = superclass.getSuperclass();
            }
            Field declaredField = superclass.getDeclaredField("mScrollListeners");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(recyclerView);
                if (obj instanceof List) {
                    for (RecyclerView.m mVar : (List) obj) {
                        if ((mVar instanceof f) && ((f) mVar).viewId.equals(str2)) {
                            return;
                        }
                    }
                }
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        recyclerView.post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.3
            @Override // java.lang.Runnable
            public void run() {
                recyclerView.a(new f(str, str2));
            }
        });
    }

    private static class f extends RecyclerView.m {
        int dam = -10;
        String pageId;
        String viewId;

        public f(String str, String str2) {
            this.pageId = str;
            this.viewId = str2;
        }

        @Override // android.support.v7.widget.RecyclerView.m
        public void onScrollStateChanged(final RecyclerView recyclerView, int i) {
            int i2;
            super.onScrollStateChanged(recyclerView, i);
            com.ximalaya.ting.android.xmtrace.c.f.d("ScrollViewTraceManager", "rvstate: " + i);
            if (i == 1) {
                this.dam = -10;
            }
            if (i == 0 && this.dam == -10) {
                this.dam = 0;
            }
            if (i != 0 && (i2 = this.dam) >= 0) {
                this.dam = i2 + i;
            }
            if (i == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.f.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (f.this.dam > 0) {
                            f.this.dam = -10;
                            return;
                        }
                        ConfigDataModel.PageScrollModel pageScrollModel = ConfigDataModel.pageScrollModels.get(f.this.pageId);
                        e.a(f.this.pageId, pageScrollModel, recyclerView, f.this.viewId, new SpecialProperty());
                        e.cZP.execute(new c(recyclerView, f.this.pageId, pageScrollModel));
                    }
                }, 200L);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.m
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    private static void c(View view, final String str, final String str2) throws Exception {
        final ViewPager viewPager = (ViewPager) view;
        try {
            Class<?> superclass = viewPager.getClass();
            while (superclass != null && superclass != ViewPager.class) {
                superclass = superclass.getSuperclass();
            }
            Field declaredField = superclass.getDeclaredField("mOnPageChangeListeners");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(viewPager);
                if (obj instanceof List) {
                    for (ViewPager.e eVar : (List) obj) {
                        if ((eVar instanceof C0295e) && ((C0295e) eVar).viewId.equals(str2)) {
                            return;
                        }
                    }
                }
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        viewPager.post(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.4
            @Override // java.lang.Runnable
            public void run() {
                ViewPager viewPager2 = viewPager;
                viewPager2.a(new C0295e(str, str2, viewPager2));
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.xmtrace.e$e, reason: collision with other inner class name */
    private static class C0295e implements ViewPager.e {
        WeakReference<ViewPager> dal;
        String pageId;
        String viewId;

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageSelected(int i) {
        }

        public C0295e(String str, String str2, ViewPager viewPager) {
            this.pageId = str;
            this.viewId = str2;
            this.dal = new WeakReference<>(viewPager);
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                com.ximalaya.ting.android.xmtrace.c.f.d("ScrollViewTraceManager", "viewpager idle: " + i);
                WeakReference<ViewPager> weakReference = this.dal;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                e.a(this.pageId, ConfigDataModel.pageScrollModels.get(this.pageId), this.dal.get(), this.viewId, new SpecialProperty());
            }
        }
    }

    static void bu(Object obj) {
        Map<String, String> map = cZR;
        if (map == null || map.size() == 0) {
            return;
        }
        String strBw = com.ximalaya.ting.android.xmtrace.c.e.bw(obj);
        for (Map.Entry<String, String> entry : cZR.entrySet()) {
            if (strBw.equals(entry.getValue())) {
                cZR.remove(entry.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, View view) {
        if (cZR == null) {
            cZR = new ConcurrentHashMap();
        }
        cZR.put(view.hashCode() + "", com.ximalaya.ting.android.xmtrace.c.e.bw(obj));
    }

    private static boolean du(View view) {
        Map<String, String> map = cZR;
        if (map != null) {
            if (map.get(view.hashCode() + "") != null) {
                return true;
            }
        }
        return false;
    }

    static void e(final Object obj, final View view) {
        if (obj == null || view == null || du(view) || view == null || !com.ximalaya.ting.android.xmtrace.c.e.dI(view)) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.e.5
            @Override // java.lang.Runnable
            public void run() {
                e.cZP.execute(new a(obj, view));
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(String str, ConfigDataModel.PageScrollModel pageScrollModel, View view, String str2, SpecialProperty specialProperty) {
        List<ConfigModel.Scroll> list;
        if (pageScrollModel == null || (list = pageScrollModel.scrIncludeTrace.get(str2)) == null || list.size() == 0 || !(view instanceof ViewGroup)) {
            return;
        }
        if (TextUtils.isEmpty(specialProperty.exploreType)) {
            specialProperty.exploreType = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
        LinkedList linkedList = new LinkedList();
        com.ximalaya.ting.android.xmtrace.c.e.a(linkedList, (ViewGroup) view);
        while (true) {
            View view2 = (View) linkedList.poll();
            if (view2 == null) {
                return;
            }
            try {
                if ((com.ximalaya.ting.android.xmtrace.c.e.dJ(view2) || com.ximalaya.ting.android.xmtrace.c.e.dz(view2)) && dv(view2)) {
                    com.ximalaya.ting.android.xmtrace.c.e.a aVarA = com.ximalaya.ting.android.xmtrace.c.e.a(view2, com.ximalaya.ting.android.xmtrace.c.e.dC(view2), specialProperty);
                    String str3 = aVarA.viewId;
                    Iterator<ConfigModel.Scroll> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().viewId.equals(str3)) {
                            PluginAgent.wrapEvent(view2, aVarA, specialProperty, 2, str, str2, false);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.ximalaya.ting.android.xmtrace.c.e.a(linkedList, view2);
        }
    }

    private static boolean dv(View view) throws Exception {
        if ((PluginAgent.screenHeight == 0 || PluginAgent.screenWidth == 0) && g.asD().getContext() != null && g.asD().getContext().getResources() != null) {
            PluginAgent.initScreenValue(g.asD().getContext());
        }
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect)) {
            return false;
        }
        view.getGlobalVisibleRect(rect);
        return rect.right > 0 && rect.left < PluginAgent.screenWidth && rect.bottom > 0 && rect.top < PluginAgent.screenHeight && Math.abs(rect.bottom - rect.top) * Math.abs(rect.right - rect.left) >= (view.getWidth() * view.getHeight()) / 2;
    }
}
