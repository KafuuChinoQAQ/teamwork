package com.ximalaya.ting.android.xmtrace;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.ximalaya.ting.android.xmtrace.model.WrapModuleData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AutoTraceHelper {

    public interface IDataProvider {
        Object getData();

        Object getModule();

        String getModuleType();
    }

    @Deprecated
    public static void d(View view, Object obj) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_trace_data, obj);
        view.setTag(c.a.trace_record_module_type, "default");
    }

    public static void a(View view, String str, Object obj) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_trace_data, obj);
        view.setTag(c.a.trace_record_module_type, str);
    }

    public static void a(View view, String str, DataWrap dataWrap) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_trace_data, dataWrap);
        view.setTag(c.a.trace_record_module_type, str);
    }

    public static void a(View view, String str, Object obj, Object obj2) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_trace_data, new WrapModuleData(obj, obj2));
        view.setTag(c.a.trace_record_module_type, str);
    }

    public static void a(View view, IDataProvider iDataProvider) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_data_callback, iDataProvider);
    }

    public static void a(Fragment fragment, IDataProvider iDataProvider) {
        View view;
        if (fragment == null || (view = fragment.getView()) == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_bind_page_data_callback, iDataProvider);
    }

    public static void a(HorizontalScrollView horizontalScrollView, List list, Object obj, String str) {
        if (horizontalScrollView == null || horizontalScrollView.getChildCount() <= 0 || list == null || list.size() == 0 || horizontalScrollView.getChildCount() != 1) {
            return;
        }
        View childAt = horizontalScrollView.getChildAt(0);
        if (childAt instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) childAt;
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount && i < list.size(); i++) {
                a(linearLayout.getChildAt(i), str, obj, list.get(i));
            }
        }
    }

    public static void dt(View view) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.trace_id_key_has_multi_same_sub_view, true);
    }

    public static void a(ViewGroup viewGroup, View... viewArr) {
        if (viewGroup == null || viewArr == null) {
            return;
        }
        viewGroup.setTag(c.a.trace_id_key_has_multi_same_sub_view, true);
        for (View view : viewArr) {
            view.setTag(c.a.trace_id_key_is_same_view, true);
        }
    }

    public static void U(Activity activity) {
        View rootView;
        if (activity == null || (rootView = activity.getWindow().getDecorView().getRootView()) == null) {
            return;
        }
        rootView.setTag(c.a.trace_id_key_is_lock_screen, true);
    }

    public static void b(Fragment fragment, View view) {
        e.e(fragment, view);
    }

    public static class DataWrap {
        public static final int INVALID_INDEX = -1000;
        private Object data;
        private int index;

        public DataWrap(int i, Object obj) {
            this.index = -1000;
            this.index = i;
            this.data = obj;
        }

        public int getIndex() {
            return this.index;
        }

        public void setIndex(int i) {
            this.index = i;
        }

        public Object getData() {
            return this.data;
        }

        public void setData(Object obj) {
            this.data = obj;
        }
    }
}
