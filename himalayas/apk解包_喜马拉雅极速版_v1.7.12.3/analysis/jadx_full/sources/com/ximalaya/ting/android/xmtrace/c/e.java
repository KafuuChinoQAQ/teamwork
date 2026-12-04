package com.ximalaya.ting.android.xmtrace.c;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.app.Fragment;
import android.support.v4.app.m;
import android.support.v4.app.n;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.CompoundButton;
import android.widget.HeaderViewListAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ListAdapter;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.model.SpecialProperty;
import com.ximalaya.ting.android.xmtrace.model.WrapModuleData;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static String mVersion = "";

    public static String N(Fragment fragment) {
        return null;
    }

    public static String bk(String str, String str2) {
        if (str != null) {
            return str;
        }
        if (str2 != null) {
            return str2;
        }
        return null;
    }

    public static class a {
        public String appendPageId;
        public boolean dbA;
        public String dbx;
        public String dby;
        public AutoTraceHelper.IDataProvider dbz;
        public Object dialogData;
        public String pageTitle;
        public String viewId;

        public a(String str, String str2, String str3, String str4, String str5, boolean z, Object obj, AutoTraceHelper.IDataProvider iDataProvider) {
            this.viewId = str;
            this.appendPageId = str2;
            this.pageTitle = str3;
            this.dbx = str4;
            this.dby = str5;
            this.dbA = z;
            this.dialogData = obj;
            this.dbz = iDataProvider;
        }
    }

    private static boolean dw(View view) {
        return dy(view) || (view instanceof AbsListView) || (view instanceof RecyclerView) || (view instanceof TableRow) || (view instanceof TableLayout) || dx(view) || (view.getParent() instanceof com.ximalaya.ting.android.xmtrace.view.a) || (view instanceof RadioGroup) || (view instanceof ViewPager) || (view instanceof ViewFlipper);
    }

    private static boolean dx(View view) {
        Object tag = null;
        int i = 0;
        while (view.getParent() != null && (view.getParent() instanceof View)) {
            i++;
            if (tag != null || i >= 5) {
                break;
            }
            tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_page_class_current);
            if (view.getParent() instanceof HorizontalScrollView) {
                return true;
            }
            view = (View) view.getParent();
        }
        return false;
    }

    public static boolean dy(View view) {
        if (view != null) {
            return view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_has_multi_same_sub_view) != null || (view instanceof com.ximalaya.ting.android.xmtrace.view.b);
        }
        return false;
    }

    public static String a(String str, String str2, String str3, String str4, String str5, boolean z, String str6, boolean z2) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str2)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str2);
        }
        if (!TextUtils.isEmpty(str3) && !z2) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str4);
        }
        if ((TextUtils.isEmpty(str3) || z2) && !TextUtils.isEmpty(str5)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str6);
        }
        return sb.toString();
    }

    public static Object a(AbsListView absListView, View view) {
        try {
            if (absListView.getAdapter() == null) {
                return null;
            }
            return ((ListAdapter) absListView.getAdapter()).getItem(absListView.getPositionForView(view));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object a(RecyclerView recyclerView, View view) {
        Object adapter = recyclerView.getAdapter();
        if (!(adapter instanceof com.ximalaya.ting.android.xmtrace.widget.b)) {
            return null;
        }
        try {
            return ((com.ximalaya.ting.android.xmtrace.widget.b) adapter).getItem(recyclerView.cb(view));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean dz(View view) {
        return dA(view) || dB(view);
    }

    private static boolean dA(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof AbsListView) {
                    AbsListView absListView = (AbsListView) parent;
                    return (absListView.getOnItemClickListener() == null && absListView.getOnItemLongClickListener() == null) ? false : true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static boolean dB(View view) {
        return view.getParent() instanceof RecyclerView;
    }

    public static a a(View view, String str, SpecialProperty specialProperty) throws Exception {
        String str2;
        boolean z;
        String str3;
        String str4;
        Object obj;
        String str5;
        String str6;
        String str7;
        String str8;
        String strValueOf;
        char c;
        Object tag;
        Object tag2;
        Object tag3;
        Object tag4;
        Object tag5;
        Object tag6;
        View view2 = view;
        f.i("createIdForAClickedView", "获取点击view 的id -------" + view2);
        StringBuilder sb = new StringBuilder();
        boolean z2 = view2 instanceof TextView;
        if (z2) {
            TextView textView = (TextView) view2;
            specialProperty.text = textView.getText() != null ? textView.getText().toString() : null;
        }
        if (view2 instanceof CompoundButton) {
            if (((CompoundButton) view2).isChecked()) {
                specialProperty.switchButton = "on";
            } else {
                specialProperty.switchButton = "off";
            }
        }
        specialProperty.contentDescription = view.getContentDescription() != null ? view.getContentDescription().toString() : null;
        boolean zDz = dz(view);
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(z2 ? ((TextView) view2).getText() : "")) {
                view.getContentDescription();
            }
        }
        if ((view2 instanceof ViewGroup) && !dz(view)) {
            a((ViewGroup) view2, specialProperty);
        }
        String str9 = null;
        boolean z3 = false;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String simpleName = null;
        String strDG = null;
        String strB = null;
        Object objDK = null;
        boolean z4 = false;
        String str14 = null;
        boolean z5 = false;
        String strValueOf2 = null;
        String simpleName2 = null;
        String str15 = null;
        AutoTraceHelper.IDataProvider iDataProvider = null;
        while (true) {
            if (view2 == null) {
                str2 = str9;
                z = z3;
                str3 = str11;
                str4 = str12;
                obj = objDK;
                break;
            }
            ViewGroup viewGroup = (view2.getParent() == null || !(view2.getParent() instanceof ViewGroup)) ? null : (ViewGroup) view2.getParent();
            if (str9 == null && (tag6 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_layout_file_id)) != null) {
                str9 = (String) tag6;
            }
            if (!z3 && str10 == null && (tag5 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_page_class_current)) != null) {
                str10 = (String) tag5;
            }
            if (!z3 && str11 == null && (tag4 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_fragment_id)) != null) {
                str11 = (String) tag4;
            }
            if (!z3 && str12 == null && (tag3 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_fragment_title)) != null) {
                str12 = (String) tag3;
            }
            if (str13 == null && (tag2 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_pop_class_name)) != null) {
                str13 = (String) tag2;
                z3 = true;
            }
            Object tag7 = view2.getTag(com.ximalaya.ting.android.xmtrace.c.a.common_key_mark_inflate_layout_name);
            if (tag7 != null) {
                String resourceEntryName = view2.getContext().getResources().getResourceEntryName(((Integer) tag7).intValue());
                if (resourceEntryName != null) {
                    str14 = resourceEntryName;
                }
                objDK = dK(view2);
            }
            if ((viewGroup instanceof com.ximalaya.ting.android.xmtrace.view.b) && simpleName == null) {
                simpleName = viewGroup.getClass().getSimpleName();
            }
            if (strDG == null) {
                strDG = dG(view2);
            }
            if (viewGroup == null) {
                str2 = str9;
                z = z3;
                str3 = str11;
                str4 = str12;
                obj = objDK;
                break;
            }
            if (iDataProvider != null || (tag = viewGroup.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_bind_page_data_callback)) == null) {
                str8 = str9;
            } else {
                str8 = str9;
                if (tag instanceof AutoTraceHelper.IDataProvider) {
                    iDataProvider = (AutoTraceHelper.IDataProvider) tag;
                }
            }
            if (!z4 && dy(viewGroup)) {
                z4 = true;
            }
            if (!z5) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        i = 0;
                        break;
                    }
                    int i2 = childCount;
                    if (viewGroup.getChildAt(i) == view2) {
                        break;
                    }
                    i++;
                    childCount = i2;
                }
                if (dw(viewGroup)) {
                    sb.insert(0, "/" + viewGroup.getClass().getSimpleName() + "[*]");
                } else {
                    sb.insert(0, "/" + viewGroup.getClass().getSimpleName() + "[" + i + "]");
                }
            }
            if ((viewGroup instanceof ViewPager) && TextUtils.isEmpty(strValueOf2)) {
                strValueOf2 = String.valueOf(((ViewPager) viewGroup).getCurrentItem());
            }
            if (viewGroup instanceof AbsListView) {
                AbsListView absListView = (AbsListView) viewGroup;
                int[] iArrB = b(absListView, view2);
                if (TextUtils.isEmpty(strB)) {
                    strB = String.valueOf(iArrB[1]);
                    c = 0;
                } else {
                    c = 0;
                }
                strValueOf = String.valueOf(iArrB[c]);
                specialProperty.position = strValueOf;
                if (simpleName2 == null) {
                    simpleName2 = absListView.getClass().getSimpleName();
                }
            } else {
                strValueOf = str15;
            }
            if (viewGroup instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) viewGroup;
                if (recyclerView.getAdapter() != null) {
                    int iCb = recyclerView.cb(view2);
                    if (TextUtils.isEmpty(strB)) {
                        strB = b(recyclerView, view2);
                    }
                    strValueOf = String.valueOf(iCb);
                }
                String simpleName3 = recyclerView.getClass().getSimpleName();
                specialProperty.position = strValueOf;
                specialProperty.index = strValueOf;
                simpleName2 = simpleName3;
                str15 = strValueOf;
            } else {
                str15 = strValueOf;
            }
            if (viewGroup.getParent() instanceof HorizontalScrollView) {
                int i3 = -1;
                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                    if (viewGroup.getChildAt(i4) == view2) {
                        i3 = i4;
                        break;
                    }
                }
                specialProperty.index = i3 >= 0 ? i3 + "" : null;
            }
            if (viewGroup.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_mark_view_is_page_root_view) != null || z3) {
                z5 = true;
            }
            str9 = str8;
            view2 = viewGroup;
            str10 = str10;
        }
        if (z) {
            if (str14 == null) {
                str14 = str13;
            }
            str6 = str14;
            str5 = null;
        } else {
            str5 = str2;
            str6 = str10;
        }
        String strA = a(str6, str5, str, z ? null : strB, sb.toString(), zDz, strDG, z4);
        if (TextUtils.isEmpty(str6)) {
            str7 = "";
        } else {
            String strSubstring = str6.substring(str6.lastIndexOf(".") + 1, str6.length());
            str7 = TextUtils.isEmpty(strSubstring) ? "" : strSubstring + strA;
        }
        return new a(str7, str3, mS(str4), str6, sb.toString(), z, obj, iDataProvider);
    }

    public static String b(RecyclerView recyclerView, View view) {
        int itemViewType = 0;
        String resourceEntryName = null;
        try {
            int iCb = recyclerView.cb(view);
            RecyclerView.a adapter = recyclerView.getAdapter();
            itemViewType = adapter != null ? adapter.getItemViewType(iCb) : 0;
            if (itemViewType != 0) {
                resourceEntryName = recyclerView.getContext().getResources().getResourceEntryName(itemViewType);
            }
        } catch (Resources.NotFoundException | Exception unused) {
        }
        if (resourceEntryName != null) {
            return resourceEntryName;
        }
        return itemViewType + "";
    }

    private static String cA(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(mVersion)) {
            return mVersion;
        }
        if (context == null) {
            return mVersion;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0)) != null) {
                mVersion = packageInfo.versionName;
            }
        } catch (Exception e) {
            e.printStackTrace();
            mVersion = "";
        }
        return mVersion;
    }

    public static String getVersion(Context context) {
        String[] strArrSplit;
        String strCA = cA(context);
        if (TextUtils.isEmpty(strCA) || (strArrSplit = strCA.split("\\.")) == null || strArrSplit.length <= 3) {
            return strCA;
        }
        StringBuilder sb = null;
        for (int i = 0; i < 3; i++) {
            String str = strArrSplit[i];
            if (!mR(str) && fK(context)) {
                throw new UnsupportedOperationException("不支持这个版本号格式，版本号命名前三段必须是数字，且用点隔开：如1.2.3.xxx");
            }
            if (sb == null) {
                sb = new StringBuilder();
                sb.append(str);
            } else {
                sb.append(".");
                sb.append(str);
            }
        }
        return sb != null ? sb.toString() : strCA;
    }

    public static boolean mR(String str) {
        for (int i = 0; i < str.length(); i++) {
            System.out.println(str.charAt(i));
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String f(byte[] bArr, String str) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            byte[] bArr2 = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i);
                try {
                    byteArrayOutputStream.close();
                    byteArrayInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            gZIPInputStream.close();
            return byteArrayOutputStream.toString(str);
        } catch (IOException e2) {
            e2.printStackTrace();
            f.e("解压gzip 数据失败： ", e2.getMessage());
            return null;
        } finally {
            byteArrayOutputStream.close();
            byteArrayInputStream.close();
        }
    }

    public static boolean B(byte[] bArr) {
        return ((bArr[1] & 255) | (bArr[0] << 8)) == 8075;
    }

    public static String dC(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean W(Activity activity) {
        if (activity == null) {
            return false;
        }
        Object tag = activity.getWindow().getDecorView().getRootView().getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_is_lock_screen);
        return (tag instanceof Boolean) && ((Boolean) tag).booleanValue();
    }

    public static String dD(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_fragment_title);
        if (tag instanceof String) {
            String str = (String) tag;
            if (!TextUtils.isEmpty(str)) {
                return mS(str);
            }
        }
        return null;
    }

    public static AutoTraceHelper.IDataProvider dE(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_bind_page_data_callback);
        if (tag instanceof AutoTraceHelper.IDataProvider) {
            return (AutoTraceHelper.IDataProvider) tag;
        }
        return null;
    }

    public static AutoTraceHelper.IDataProvider dF(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getRootView().getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_bind_page_data_callback);
        if (tag instanceof AutoTraceHelper.IDataProvider) {
            return (AutoTraceHelper.IDataProvider) tag;
        }
        return null;
    }

    public static String mS(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Constants.COLON_SEPARATOR + str + "#";
    }

    public static String dG(View view) {
        Exception e;
        String strValueOf;
        Object tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_record_module_type);
        if (tag == null) {
            return null;
        }
        try {
            strValueOf = String.valueOf(tag);
            try {
                if ("default".equals(strValueOf)) {
                    return null;
                }
                return strValueOf;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return strValueOf;
            }
        } catch (Exception e3) {
            e = e3;
            strValueOf = null;
        }
    }

    public static Map<String, String> dH(View view) {
        Object tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_log_tag);
        if (tag instanceof Map) {
            return (Map) tag;
        }
        return null;
    }

    public static boolean dI(View view) {
        if (view instanceof ViewPager) {
            return !a((ViewPager) view);
        }
        return (view instanceof AbsListView) || (view instanceof RecyclerView);
    }

    public static boolean a(ViewPager viewPager) {
        return (viewPager.getAdapter() instanceof m) || (viewPager.getAdapter() instanceof n);
    }

    public static boolean dJ(View view) {
        return (view.isClickable() && view.hasOnClickListeners()) || view.isLongClickable() || (view instanceof CompoundButton) || (view instanceof SeekBar);
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) ? false : true;
    }

    public static String mG(String str) {
        return str != null ? Pattern.compile("\n").matcher(str).replaceAll(" ") : str;
    }

    public static int[] b(AbsListView absListView, View view) {
        int[] iArr = {0, 0};
        Adapter adapter = absListView.getAdapter();
        if (adapter != null) {
            int positionForView = absListView.getPositionForView(view);
            if (adapter.getViewTypeCount() > 0) {
                iArr[1] = adapter.getItemViewType(positionForView);
            } else {
                iArr[1] = 0;
            }
            if (adapter instanceof HeaderViewListAdapter) {
                positionForView -= ((HeaderViewListAdapter) adapter).getHeadersCount();
            }
            iArr[0] = positionForView;
        }
        return iArr;
    }

    public static boolean fK(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Object dK(View view) {
        Object objA;
        Object objA2;
        Object tag = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_bind_trace_data);
        if ((view.getParent() instanceof AbsListView) && !(tag instanceof WrapModuleData)) {
            AbsListView absListView = (AbsListView) view.getParent();
            if ((absListView.getOnItemClickListener() != null || absListView.getOnItemLongClickListener() != null) && (objA2 = a(absListView, view)) != null) {
                tag = objA2;
            }
        }
        if (view.hasOnClickListeners() && (view.getParent() instanceof AbsListView) && (tag == null || ((tag instanceof String) && TextUtils.isEmpty((String) tag)))) {
            tag = a((AbsListView) view.getParent(), view);
        }
        if ((view.getParent() instanceof RecyclerView) && !(tag instanceof WrapModuleData) && (objA = a((RecyclerView) view.getParent(), view)) != null) {
            tag = objA;
        }
        if (tag == null || ((tag instanceof String) && TextUtils.isEmpty((String) tag))) {
            Object tag2 = view.getTag(com.ximalaya.ting.android.xmtrace.c.a.trace_id_key_bind_data_callback);
            if (tag2 instanceof AutoTraceHelper.IDataProvider) {
                AutoTraceHelper.IDataProvider iDataProvider = (AutoTraceHelper.IDataProvider) tag2;
                tag = new WrapModuleData(iDataProvider.getModule(), iDataProvider.getData());
            }
        }
        return tag == null ? dL(view) : tag;
    }

    public static Object dL(View view) {
        if (!(view.getParent() instanceof View)) {
            return null;
        }
        int i = 0;
        for (View view2 = view; view2.getParent() != null && (view2.getParent() instanceof View) && i < 6; view2 = (View) view2.getParent()) {
            i++;
            if (view2.getParent() instanceof AbsListView) {
                return a((AbsListView) view2.getParent(), view2);
            }
            if (view2.getParent() instanceof RecyclerView) {
                a((RecyclerView) view2.getParent(), view);
            }
        }
        return null;
    }

    public static Object[] dM(View view) {
        Object objDK = null;
        Object[] objArr = {0, null};
        Object tag = view.getTag(com.ximalaya.a.e.a.common_key_mark_inflate_layout_name);
        if (tag != null && (tag instanceof Integer)) {
            objArr[0] = Integer.valueOf(((Integer) tag).intValue());
            return objArr;
        }
        if (view instanceof ViewGroup) {
            LinkedList linkedList = new LinkedList();
            a(linkedList, (ViewGroup) view);
            while (true) {
                View view2 = (View) linkedList.poll();
                if (view2 != null) {
                    if (objDK == null) {
                        objDK = dK(view2);
                        objArr[1] = objDK;
                    }
                    Object tag2 = view2.getTag(com.ximalaya.a.e.a.common_key_mark_inflate_layout_name);
                    if (tag2 != null && (tag2 instanceof Integer)) {
                        linkedList.clear();
                        objArr[0] = Integer.valueOf(((Integer) tag2).intValue());
                        return objArr;
                    }
                    a(linkedList, view2);
                }
            }
        }
        return objArr;
    }

    public static void a(Queue<View> queue, View view) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            queue.offer(viewGroup.getChildAt(i));
            i++;
        }
    }

    public static Object[] e(View view, String str) {
        String resourceEntryName;
        Object[] objArrDM = dM(view);
        int iIntValue = ((Integer) objArrDM[0]).intValue();
        if (iIntValue != 0) {
            try {
                resourceEntryName = view.getContext().getResources().getResourceEntryName(iIntValue);
            } catch (Exception unused) {
                resourceEntryName = null;
            }
        } else {
            resourceEntryName = null;
        }
        return new Object[]{bk(resourceEntryName, str), objArrDM[1]};
    }

    public static void a(ViewGroup viewGroup, SpecialProperty specialProperty) {
        if (viewGroup.getChildCount() > 0) {
            int childCount = viewGroup.getChildCount();
            ArrayList<String[]> arrayList = new ArrayList(3);
            a(viewGroup, childCount, 0, null, arrayList);
            if (arrayList.size() > 0) {
                specialProperty.subText = new HashMap(2);
                for (String[] strArr : arrayList) {
                    if (strArr.length == 2 && strArr[0] != null) {
                        specialProperty.subText.put(strArr[0], strArr[1]);
                    }
                }
            }
        }
    }

    private static void a(ViewGroup viewGroup, int i, int i2, String str, List<String[]> list) {
        if (i2 > 2) {
            return;
        }
        int i3 = i2;
        for (int i4 = 0; i4 < i; i4++) {
            String str2 = (str == null ? "child" : str + "_child") + i4 + "";
            String string = null;
            View childAt = viewGroup.getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof TextView) {
                    string = ((TextView) childAt).getText().toString();
                } else if (childAt instanceof ViewGroup) {
                    i3++;
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        a(viewGroup2, viewGroup2.getChildCount(), i3, str2, list);
                        str = str2;
                    }
                }
                if (!TextUtils.isEmpty(string)) {
                    list.add(new String[]{str2, string});
                }
            }
        }
    }

    public static String bw(Object obj) {
        return bl(obj.getClass().getName(), obj.hashCode() + "");
    }

    private static String bl(String str, String str2) {
        return (str + "#" + str2).hashCode() + "";
    }
}
