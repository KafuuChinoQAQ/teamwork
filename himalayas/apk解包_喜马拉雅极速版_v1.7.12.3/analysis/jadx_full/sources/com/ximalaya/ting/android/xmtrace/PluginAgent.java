package com.ximalaya.ting.android.xmtrace;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.j;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ExpandableListView;
import android.widget.HorizontalScrollView;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.SeekBar;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.android.xmtrace.model.SpecialProperty;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PluginAgent {
    public static final String SUB_WINDOW_PAGE_NAME = "sub_window";
    private static final String TAG = "PluginAgent";
    private static Throwable ajc$initFailureCause;
    public static final PluginAgent ajc$perSingletonInstance = null;
    private static b puppetEvent;
    public static int screenHeight;
    public static int screenWidth;
    private static WeakReference<View> weakView;
    private j.b fragmentLifecycleCallbacks = new j.b() { // from class: com.ximalaya.ting.android.xmtrace.PluginAgent.1
        @Override // android.support.v4.app.j.b
        public void onFragmentActivityCreated(j jVar, Fragment fragment, Bundle bundle) {
            super.onFragmentActivityCreated(jVar, fragment, bundle);
            if (fragment instanceof DialogFragment) {
                View view = fragment.getView();
                String dialogClassName = PluginAgent.this.getDialogClassName(fragment);
                if (view != null) {
                    view = view.getRootView();
                    view.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
                }
                PluginAgent.createDialogShowEvent(fragment, view, dialogClassName);
            }
        }

        @Override // android.support.v4.app.j.b
        public void onFragmentViewDestroyed(j jVar, Fragment fragment) {
            super.onFragmentViewDestroyed(jVar, fragment);
            jVar.a(PluginAgent.this.fragmentLifecycleCallbacks);
        }
    };
    private static List<Event> nonInitCacheEventes = new ArrayList();
    private static long seq = 0;
    static WeakReference<SeekBar> wSeekBar = null;
    static Integer seekBarStartValue = null;
    static Integer seekBarStopValue = null;
    private static LruCache<String, a> debounces = new LruCache<>(10);
    private static long latestTime = 0;

    private static void ajc$postClinit() {
        ajc$perSingletonInstance = new PluginAgent();
    }

    public static PluginAgent aspectOf() {
        PluginAgent pluginAgent = ajc$perSingletonInstance;
        if (pluginAgent != null) {
            return pluginAgent;
        }
        throw new org.a.a.b("com.ximalaya.ting.android.xmtrace.PluginAgent", ajc$initFailureCause);
    }

    private static boolean checkFragment(android.app.Fragment fragment) {
        return true;
    }

    private static boolean checkFragment(Fragment fragment) {
        return true;
    }

    public static void childClick(Object obj, ExpandableListView expandableListView, View view, int i, int i2, long j) {
    }

    public static void click(Object obj, DialogInterface dialogInterface, int i) {
    }

    public static void groupClick(Object obj, ExpandableListView expandableListView, View view, int i, long j) {
    }

    public static boolean hasAspect() {
        return ajc$perSingletonInstance != null;
    }

    public static void ratingChanged(Object obj, RatingBar ratingBar, float f, boolean z) {
    }

    public static void stopTrackingTouch(Object obj, SeekBar seekBar) {
    }

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public void onClick(org.a.a.a aVar) {
        click((View) aVar.aGz()[0]);
    }

    public void onLongClick(org.a.a.a aVar) {
        longClick((View) aVar.aGz()[0]);
    }

    public void onItemLick(org.a.a.a aVar) {
        itemClick(aVar.getTarget(), (AdapterView) aVar.aGz()[0], (View) aVar.aGz()[1], ((Integer) aVar.aGz()[2]).intValue(), ((Long) aVar.aGz()[3]).longValue());
    }

    public void onCheckedChanged(org.a.a.a aVar) {
        checkedChanged(aVar.getTarget(), (CompoundButton) aVar.aGz()[0], ((Boolean) aVar.aGz()[1]).booleanValue());
    }

    public void rGOnCheckedChanged(org.a.a.a aVar) {
        checkedChanged(aVar.getTarget(), (RadioGroup) aVar.aGz()[0], ((Integer) aVar.aGz()[1]).intValue());
    }

    public void seekBarStartTrack(org.a.a.a aVar) {
        if (aVar.aGz().length == 1 && (aVar.aGz()[0] instanceof SeekBar)) {
            startTrackingTouch((SeekBar) aVar.aGz()[0]);
        }
    }

    public void seekBarStopTrack(org.a.a.a aVar) {
        if (aVar.aGz().length == 1 && (aVar.aGz()[0] instanceof SeekBar)) {
            stopTrackingTouch((SeekBar) aVar.aGz()[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDialogClassName(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        if (!TextUtils.isEmpty(simpleName)) {
            return simpleName;
        }
        if (obj.getClass().getSuperclass() != null) {
            String simpleName2 = obj.getClass().getSuperclass().getSimpleName();
            if (!TextUtils.isEmpty(simpleName2)) {
                return simpleName2;
            }
        }
        return "pop";
    }

    public void afterDialogShow(org.a.a.a aVar) {
        Dialog dialog;
        Window window;
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (!(aVar.getTarget() instanceof Dialog) || (window = (dialog = (Dialog) aVar.getTarget()).getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        String dialogClassName = getDialogClassName(dialog);
        if (decorView != null) {
            decorView.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
        }
        createDialogShowEvent(dialog, decorView, dialogClassName);
    }

    public void afterDFShow(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if ((aVar.getTarget() instanceof DialogFragment) && (aVar.aGz()[0] instanceof j)) {
            ((j) aVar.aGz()[0]).a(this.fragmentLifecycleCallbacks, false);
        }
    }

    public void afterDFShowNow(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if ((aVar.getTarget() instanceof DialogFragment) && (aVar.aGz()[0] instanceof j)) {
            ((j) aVar.aGz()[0]).a(this.fragmentLifecycleCallbacks, false);
        }
    }

    public void afterDFShowT(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (aVar.getTarget() instanceof DialogFragment) {
            DialogFragment dialogFragment = (DialogFragment) aVar.getTarget();
            if (dialogFragment.eZ() != null) {
                dialogFragment.eZ().a(this.fragmentLifecycleCallbacks, false);
            }
        }
    }

    public void afterShowAtLocation(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (aVar.getTarget() instanceof PopupWindow) {
            PopupWindow popupWindow = (PopupWindow) aVar.getTarget();
            View contentView = popupWindow.getContentView();
            String dialogClassName = getDialogClassName(popupWindow);
            if (contentView != null) {
                contentView = contentView.getRootView();
                contentView.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
            }
            createDialogShowEvent(popupWindow, contentView, dialogClassName);
        }
    }

    public void popShowAsDrop(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (aVar.getTarget() instanceof PopupWindow) {
            PopupWindow popupWindow = (PopupWindow) aVar.getTarget();
            View contentView = popupWindow.getContentView();
            String dialogClassName = getDialogClassName(popupWindow);
            if (contentView != null) {
                contentView = contentView.getRootView();
                contentView.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
            }
            createDialogShowEvent(popupWindow, contentView, dialogClassName);
        }
    }

    public void popShowAsDrop4Args(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (aVar.getTarget() instanceof PopupWindow) {
            PopupWindow popupWindow = (PopupWindow) aVar.getTarget();
            View contentView = popupWindow.getContentView();
            String dialogClassName = getDialogClassName(popupWindow);
            if (contentView != null) {
                contentView = contentView.getRootView();
                contentView.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
            }
            createDialogShowEvent(popupWindow, contentView, dialogClassName);
        }
    }

    public void afterShowAsDrop1Args(org.a.a.a aVar) {
        com.ximalaya.ting.android.xmtrace.c.f.e(TAG, " " + aVar.aGy() + "  " + aVar.getTarget());
        if (aVar.getTarget() instanceof PopupWindow) {
            PopupWindow popupWindow = (PopupWindow) aVar.getTarget();
            View contentView = popupWindow.getContentView();
            String dialogClassName = getDialogClassName(popupWindow);
            if (contentView != null) {
                contentView = contentView.getRootView();
                contentView.setTag(c.a.trace_id_key_pop_class_name, dialogClassName);
            }
            createDialogShowEvent(popupWindow, contentView, dialogClassName);
        }
    }

    public static void click(View view) {
        getViewIdAndWrapEvent(view, false);
    }

    public static void longClick(View view) {
        getViewIdAndWrapEvent(view, false);
    }

    public static void itemClick(Object obj, AdapterView adapterView, View view, int i, long j) {
        getViewIdAndWrapEvent(view, false);
    }

    public static void itemSelected(Object obj, AdapterView adapterView, View view, int i, long j) {
        itemClick(obj, adapterView, view, i, j);
    }

    public static void checkedChanged(Object obj, RadioGroup radioGroup, int i) {
        CompoundButton compoundButton = (CompoundButton) radioGroup.findViewById(i);
        if (compoundButton != null && (!compoundButton.isChecked() || !compoundButton.getGlobalVisibleRect(new Rect()) || compoundButton.hasOnClickListeners())) {
            getViewIdAndWrapEvent(compoundButton, true);
        } else {
            getViewIdAndWrapEvent(compoundButton, false);
        }
    }

    public static void checkedChanged(Object obj, CompoundButton compoundButton, boolean z) {
        if (!z || !compoundButton.getGlobalVisibleRect(new Rect()) || compoundButton.hasOnClickListeners()) {
            getViewIdAndWrapEvent(compoundButton, true);
        } else {
            getViewIdAndWrapEvent(compoundButton, false);
        }
    }

    public static void startTrackingTouch(SeekBar seekBar) {
        seekBarStartValue = Integer.valueOf(seekBar.getProgress());
        wSeekBar = new WeakReference<>(seekBar);
    }

    public static void stopTrackingTouch(SeekBar seekBar) {
        WeakReference<SeekBar> weakReference = wSeekBar;
        if (weakReference == null || weakReference.get() != seekBar) {
            return;
        }
        seekBarStopValue = Integer.valueOf(seekBar.getProgress());
        wSeekBar = null;
        getViewIdAndWrapEvent(seekBar, false);
    }

    public static void onTabScroll(HorizontalScrollView horizontalScrollView, int i) {
        View childAt;
        if (horizontalScrollView.getChildCount() == 0) {
            return;
        }
        View childAt2 = horizontalScrollView.getChildAt(0);
        if (!(childAt2 instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) childAt2;
        while (true) {
            if (viewGroup == null || viewGroup.getChildCount() <= 0) {
                viewGroup = null;
                break;
            } else if (viewGroup.getChildCount() > i) {
                break;
            } else {
                viewGroup = viewGroup.getChildAt(0) instanceof ViewGroup ? (ViewGroup) viewGroup.getChildAt(0) : null;
            }
        }
        if (viewGroup == null || (childAt = viewGroup.getChildAt(i)) == null) {
            return;
        }
        if (com.ximalaya.ting.android.xmtrace.c.e.dJ(childAt)) {
            getViewIdAndWrapEvent(childAt, false);
            return;
        }
        if (!(childAt instanceof ViewGroup)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        com.ximalaya.ting.android.xmtrace.c.e.a(linkedList, (ViewGroup) childAt);
        while (true) {
            View view = (View) linkedList.poll();
            if (view == null) {
                return;
            }
            if (com.ximalaya.ting.android.xmtrace.c.e.dJ(view)) {
                getViewIdAndWrapEvent(view, false);
                return;
            }
            com.ximalaya.ting.android.xmtrace.c.e.a(linkedList, view);
        }
    }

    public static void onFragmentResume(Object obj) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (fragment.isHidden() || !isParentFraVisible(fragment)) {
                return;
            }
            realVisible(fragment);
        }
    }

    public static void onFragmentPause(Object obj) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (!fragment.getUserVisibleHint() || fragment.isHidden()) {
                return;
            }
            realHidden(fragment);
        }
    }

    public static void setFragmentUserVisibleHint(Object obj, boolean z) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (z) {
                realVisible(fragment);
            } else {
                realHidden(fragment);
            }
        }
    }

    public static void onFragmentHiddenChanged(Object obj, boolean z) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (!z) {
                realVisible(fragment);
            } else {
                realHidden(fragment);
            }
        }
    }

    public static void onFragmentDetach(Object obj) {
        if (obj != null) {
            Event.removeSrcModule(obj.getClass().getCanonicalName());
            Event.removePageShowInfo(com.ximalaya.ting.android.xmtrace.c.e.bw(obj));
            e.br(obj);
        }
    }

    public static void onFragmentDestroy(Object obj) {
        if (obj != null) {
            Event.removeSrcModule(obj.getClass().getCanonicalName());
            Event.removePageShowInfo(com.ximalaya.ting.android.xmtrace.c.e.bw(obj));
            e.br(obj);
            e.bu(obj);
        }
    }

    public static void onActivityDestroy(Object obj) {
        if (obj != null) {
            Event.removeSrcModule(obj.getClass().getCanonicalName());
            Event.removePageShowInfo(com.ximalaya.ting.android.xmtrace.c.e.bw(obj));
            e.br(obj);
            e.bu(obj);
        }
    }

    public static void onActivityPause(Activity activity) {
        createPageHideEvent(activity);
    }

    public static void onActivityResume(Activity activity) {
        g gVarAsD = g.asD();
        if (gVarAsD != null && gVarAsD.asE()) {
            sendCheckEvent(activity.getClass().getCanonicalName());
        } else {
            createPageShowEvent(activity);
        }
        onPageShow(activity);
    }

    public static void initScreenValue(Context context) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        screenWidth = displayMetrics.widthPixels;
        screenHeight = displayMetrics.heightPixels;
    }

    public static void setBuryPageAndLayoutTag(Object obj, Context context, View view, int i) {
        if (obj == null || context == null || view == null || i <= 0) {
            return;
        }
        view.setTag(c.a.trace_record_layout_file_id, getResourceEntryName(context, i));
        view.setTag(c.a.trace_mark_view_is_page_root_view, true);
        view.setTag(c.a.trace_record_page_class_current, obj.getClass().getCanonicalName());
        if (obj instanceof Fragment) {
            String strN = com.ximalaya.ting.android.xmtrace.c.e.N((Fragment) obj);
            int i2 = c.a.trace_record_fragment_id;
            if (strN == null) {
                strN = "";
            }
            view.setTag(i2, strN);
        }
    }

    public static void setFragmentTitle(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = c.a.trace_record_fragment_title;
        if (str == null) {
            str = "";
        }
        view.setTag(i, str);
    }

    private static String getResourceEntryName(Context context, int i) {
        try {
            return context.getResources().getResourceEntryName(i);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static boolean checkIsAutoTrace() {
        return !g.asD().asF() || g.asD().asG();
    }

    private static void realVisible(Fragment fragment) {
        if (checkIsAutoTrace()) {
            if (fragment.getUserVisibleHint() && fragment.isResumed() && isParentFraVisible(fragment)) {
                g gVarAsD = g.asD();
                if (gVarAsD != null && gVarAsD.asE()) {
                    sendCheckEvent(fragment.getClass().getCanonicalName());
                } else {
                    createPageShowEvent(fragment);
                    e.bt(fragment);
                }
                onPageShow(fragment);
            }
        }
    }

    private static void onPageShow(Object obj) {
        com.ximalaya.ting.android.xmtrace.b bVarAsB;
        if (obj == null) {
            return;
        }
        if (g.asD().asL() != null && (bVarAsB = g.asD().asL().asB()) != null) {
            bVarAsB.e(com.ximalaya.ting.android.d.a.currentTimeMillis(), obj.getClass().getName());
        }
        if (g.asD().asY() == null || !(obj instanceof Fragment)) {
            return;
        }
        g.asD().asY().c(5, obj);
    }

    private static boolean isParentFraVisible(Fragment fragment) {
        for (Fragment fragmentFc = fragment.fc(); fragmentFc != null; fragmentFc = fragmentFc.fc()) {
            if (fragmentFc.isHidden() || !fragmentFc.getUserVisibleHint()) {
                return false;
            }
        }
        return true;
    }

    private static void realHidden(Fragment fragment) {
        if (checkIsAutoTrace()) {
            createPageHideEvent(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v6 */
    private static View findNearestPageView(View view) {
        if (view == 0) {
            return null;
        }
        if (view.getTag(c.a.trace_mark_view_is_page_root_view) != null) {
            return view;
        }
        while (view != 0) {
            view = (view.getParent() == null || !(view.getParent() instanceof ViewGroup)) ? 0 : (ViewGroup) view.getParent();
            if (view == 0) {
                return null;
            }
            if (view.getTag(c.a.trace_mark_view_is_page_root_view) != null) {
                return view;
            }
        }
        return null;
    }

    private static void createPageShowEvent(Object obj) {
        AutoTraceHelper.IDataProvider iDataProviderDE;
        Bundle extras;
        String strDD;
        String str;
        String canonicalName = obj.getClass().getCanonicalName();
        com.ximalaya.ting.android.xmtrace.c.f.d(TAG, "createPageShow------- \npageName: " + canonicalName);
        View view = null;
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            Bundle arguments = fragment.getArguments();
            String strN = com.ximalaya.ting.android.xmtrace.c.e.N(fragment);
            View view2 = fragment.getView();
            strDD = com.ximalaya.ting.android.xmtrace.c.e.dD(view2);
            view = view2;
            iDataProviderDE = com.ximalaya.ting.android.xmtrace.c.e.dE(view2);
            str = strN;
            extras = arguments;
        } else if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            AutoTraceHelper.IDataProvider iDataProviderDF = com.ximalaya.ting.android.xmtrace.c.e.dF(activity.getWindow().getDecorView());
            Intent intent = activity.getIntent();
            strDD = null;
            str = null;
            extras = intent != null ? intent.getExtras() : null;
            iDataProviderDE = iDataProviderDF;
        } else {
            iDataProviderDE = null;
            extras = null;
            strDD = null;
            str = null;
        }
        Event eventCreatePageEvent = Event.createPageEvent(com.ximalaya.ting.android.xmtrace.c.e.bw(obj), extras, canonicalName, strDD, str, getFragmentSP(view), 1, getSeq(), 0);
        if (iDataProviderDE != null) {
            Object data = iDataProviderDE.getData();
            if (data == null) {
                eventCreatePageEvent.setDataProvider(iDataProviderDE);
            } else {
                eventCreatePageEvent.setPageAppendData(data);
            }
        }
        sendEvent(eventCreatePageEvent);
    }

    private static void createPageHideEvent(Object obj) {
        View view;
        Bundle bundle;
        String strDD;
        String str;
        AutoTraceHelper.IDataProvider iDataProviderDE;
        Object data;
        if (obj == null) {
            return;
        }
        String canonicalName = obj.getClass().getCanonicalName();
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            Bundle arguments = fragment.getArguments();
            String strN = com.ximalaya.ting.android.xmtrace.c.e.N(fragment);
            view = fragment.getView();
            strDD = com.ximalaya.ting.android.xmtrace.c.e.dD(view);
            iDataProviderDE = com.ximalaya.ting.android.xmtrace.c.e.dE(view);
            str = strN;
            bundle = arguments;
        } else {
            view = null;
            bundle = null;
            strDD = null;
            str = null;
            iDataProviderDE = null;
        }
        Event eventCreatePageEvent = Event.createPageEvent(com.ximalaya.ting.android.xmtrace.c.e.bw(obj), bundle, canonicalName, strDD, str, getFragmentSP(view), 1, getSeq(), 1);
        if (iDataProviderDE != null && (data = iDataProviderDE.getData()) != null) {
            eventCreatePageEvent.setPageAppendData(data);
        }
        sendEvent(eventCreatePageEvent);
        com.ximalaya.ting.android.xmtrace.c.f.d("PluginAgent页面曝光：", eventCreatePageEvent.exposureEvent.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createDialogShowEvent(Object obj, final View view, final String str) {
        if (view == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.ximalaya.ting.android.xmtrace.PluginAgent.2
            @Override // java.lang.Runnable
            public void run() {
                Object[] objArrE = com.ximalaya.ting.android.xmtrace.c.e.e(view, str);
                String str2 = (String) objArrE[0];
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                PluginAgent.sendEvent(Event.createDialogExposureEvent(objArrE[1], str2, 4, PluginAgent.getSeq()));
            }
        }, 600L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendEvent(Event event) {
        g gVarAsD = g.asD();
        if (!gVarAsD.asF()) {
            addNonInitCache(event);
        } else {
            if (checkIsAutoTrace() && gVarAsD.asJ() != null && nonInitCacheEventes.size() > 0) {
                for (int i = 0; i < nonInitCacheEventes.size(); i++) {
                    gVarAsD.asJ().sendMessage(gVarAsD.asJ().obtainMessage(4, nonInitCacheEventes.get(i)));
                }
            }
            nonInitCacheEventes.clear();
        }
        if (!checkIsAutoTrace() || gVarAsD.asJ() == null) {
            return;
        }
        gVarAsD.asJ().sendMessage(gVarAsD.asJ().obtainMessage(4, event));
        if (event.logTag != null) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : event.logTag.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            map.put("step", "sendEvent");
            map.put("viewId", event.getViewId());
            map.put("time", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
            g.asD().f("clickEvent", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, map);
        }
    }

    private static void addNonInitCache(Event event) {
        if (nonInitCacheEventes.size() >= 500) {
            return;
        }
        nonInitCacheEventes.add(event);
    }

    private static class a {
        public long cZJ = com.ximalaya.ting.android.d.a.currentTimeMillis();
        public String pageName;
        public int type;

        public a(String str, int i) {
            this.pageName = str;
            this.type = i;
        }
    }

    private static void createAndCacheADebounce(String str, int i) {
        try {
            a aVar = new a(str, i);
            if (debounces == null) {
                debounces = new LruCache<>(10);
            }
            debounces.put(str, aVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean isRepeatEvent(String str, int i) {
        LruCache<String, a> lruCache = debounces;
        if (lruCache == null) {
            return false;
        }
        try {
            a aVar = lruCache.get(str);
            return aVar != null && aVar.pageName.equals(str) && i == aVar.type;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void removeExitEvent(String str) {
        LruCache<String, a> lruCache = debounces;
        if (lruCache == null) {
            return;
        }
        try {
            lruCache.remove(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static SpecialProperty getFragmentSP(View view) {
        SpecialProperty specialProperty = new SpecialProperty();
        if (view == null) {
            return specialProperty;
        }
        while (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            if (view.getParent() instanceof ViewPager) {
                specialProperty.vpIndex = ((ViewPager) view.getParent()).getCurrentItem() + "";
                break;
            }
            view = (View) view.getParent();
        }
        return specialProperty;
    }

    private static void sendCheckEvent(String str) {
        g gVarAsD = g.asD();
        if (gVarAsD.asK() != null) {
            gVarAsD.asK().sendMessage(gVarAsD.asK().obtainMessage(16, str));
        }
    }

    private static class b {
        Event cZK;
        WeakReference<View> weakView;

        public b(View view, Event event) {
            this.weakView = new WeakReference<>(view);
            this.cZK = event;
        }
    }

    private static boolean checkIfRepeat(View view) {
        WeakReference<View> weakReference = weakView;
        if (weakReference != null && weakReference.get() != null && weakView.get() == view) {
            weakView = null;
            if (com.ximalaya.ting.android.d.a.currentTimeMillis() - latestTime <= 500) {
                return true;
            }
        }
        weakView = new WeakReference<>(view);
        latestTime = com.ximalaya.ting.android.d.a.currentTimeMillis();
        return false;
    }

    private static String getViewIdAndWrapEvent(View view, boolean z) {
        if (view == null) {
            return null;
        }
        if (!z && checkIfRepeat(view)) {
            return null;
        }
        Map<String, String> mapDH = com.ximalaya.ting.android.xmtrace.c.e.dH(view);
        if (mapDH != null) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : mapDH.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            map.put("step", "getId" + String.valueOf(checkIsAutoTrace()));
            map.put("time", com.ximalaya.ting.android.d.a.currentTimeMillis() + "");
            g.asD().f("clickEvent", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, map);
        }
        SpecialProperty specialProperty = new SpecialProperty();
        if ((view instanceof SeekBar) && seekBarStopValue != null && seekBarStartValue != null) {
            specialProperty.dragStartValue = seekBarStartValue + "";
            specialProperty.dragStopValue = seekBarStopValue + "";
            seekBarStartValue = null;
            seekBarStopValue = null;
        }
        String resourceEntryName = "";
        try {
            if (view.getId() > 0) {
                resourceEntryName = view.getContext().getResources().getResourceEntryName(view.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            com.ximalaya.ting.android.xmtrace.c.e.a aVarA = com.ximalaya.ting.android.xmtrace.c.e.a(view, resourceEntryName, specialProperty);
            if (!aVarA.dbA) {
                wrapEvent(view, aVarA, specialProperty, 0, null, null, z);
            } else {
                wrapEvent(view, aVarA, specialProperty, 3, null, null, z);
            }
            return aVarA.viewId;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    static String wrapEvent(View view, com.ximalaya.ting.android.xmtrace.c.e.a aVar, SpecialProperty specialProperty, int i, String str, String str2, boolean z) {
        Event eventCreateDialogTraceEvent;
        Object data;
        g gVarAsD = g.asD();
        if (!gVarAsD.asG() || gVarAsD.asJ() == null) {
            return null;
        }
        try {
            Object objDK = com.ximalaya.ting.android.xmtrace.c.e.dK(view);
            if (i == 0) {
                if (puppetEvent != null && puppetEvent.weakView.get() == view) {
                    eventCreateDialogTraceEvent = Event.createViewEvent(puppetEvent.cZK.getClientTime(), aVar.dbx, aVar.viewId, aVar.pageTitle, aVar.appendPageId, objDK, specialProperty, i, puppetEvent.cZK.getSeq());
                    eventCreateDialogTraceEvent.setPageDataObj(puppetEvent.cZK.getPageDataObj());
                    eventCreateDialogTraceEvent.setPageAppendData(puppetEvent.cZK.getPageAppendData());
                    eventCreateDialogTraceEvent.setCurrPage(puppetEvent.cZK.getCurrPage());
                    puppetEvent = null;
                } else {
                    eventCreateDialogTraceEvent = Event.createViewEvent(0L, aVar.dbx, aVar.viewId, aVar.pageTitle, aVar.appendPageId, objDK, specialProperty, i, getSeq());
                    if (aVar.dbz != null && (data = aVar.dbz.getData()) != null) {
                        eventCreateDialogTraceEvent.setPageAppendData(data);
                    }
                }
            } else if (i == 2) {
                eventCreateDialogTraceEvent = Event.createScrollEvent(str, aVar.viewId, aVar.pageTitle, aVar.appendPageId, str2, objDK, specialProperty, i, getSeq());
            } else if (i == 3) {
                eventCreateDialogTraceEvent = Event.createDialogTraceEvent(aVar.dbx, aVar.viewId, objDK, specialProperty, i, getSeq());
                if (aVar.dialogData != null) {
                    eventCreateDialogTraceEvent.setDialogData(aVar.dialogData);
                }
            } else {
                eventCreateDialogTraceEvent = null;
            }
            if (eventCreateDialogTraceEvent == null) {
                return null;
            }
            if (com.ximalaya.ting.android.xmtrace.c.e.dH(view) != null) {
                eventCreateDialogTraceEvent.logTag = com.ximalaya.ting.android.xmtrace.c.e.dH(view);
            }
            if (z) {
                puppetEvent = new b(view, eventCreateDialogTraceEvent);
            } else {
                sendEvent(eventCreateDialogTraceEvent);
            }
            return aVar.viewId;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static long getSeq() {
        long j;
        synchronized (PluginAgent.class) {
            j = seq;
            seq = 1 + j;
        }
        return j;
    }
}
