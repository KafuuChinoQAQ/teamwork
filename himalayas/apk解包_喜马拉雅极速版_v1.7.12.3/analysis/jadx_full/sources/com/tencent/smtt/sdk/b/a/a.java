package com.tencent.smtt.sdk.b.a;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.ValueCallback;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends ArrayAdapter<e> implements View.OnClickListener, ListAdapter {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<e> f3734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f3735b;
    private Intent c;
    private WeakReference<ListView> d;
    private WeakReference<f> e;
    private e f;
    private Handler g;
    private String[] h;
    private a i;
    private ValueCallback<String> j;
    private Map<String, Drawable> k;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            a.onClick_aroundBody0((a) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    public a(Context context, Intent intent, e eVar, e eVar2, f fVar, ListView listView, ValueCallback<String> valueCallback) {
        super(context, 0);
        this.f3735b = null;
        this.c = null;
        this.h = null;
        this.i = this;
        a(fVar);
        a(listView);
        this.c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || com.tencent.smtt.sdk.a.d.b(context)) {
            this.f = null;
        } else {
            this.f = eVar;
        }
        this.j = valueCallback;
        this.g = new b(this);
        this.h = new String[2];
        this.h[0] = i.b("x5_tbs_activity_picker_recommend_to_trim");
        this.h[1] = i.b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        a(context, eVar2);
    }

    private int a(float f) {
        f fVar = this.e.get();
        return fVar == null ? (int) f : fVar.a(f);
    }

    private View a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, a(64.0f)));
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a(48.0f), a(48.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        int iA = a(8.0f);
        layoutParams.setMargins(iA, iA, iA, iA);
        imageView.setLayoutParams(layoutParams);
        imageView.setId(101);
        relativeLayout.addView(imageView);
        LinearLayout linearLayout2 = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 101);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setTextColor(Color.rgb(29, 29, 29));
        textView.setTextSize(1, 17.0f);
        textView.setId(102);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView2.setText(i.b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.rgb(TbsListener.ErrorCode.INCR_UPDATE_FAIL, TbsListener.ErrorCode.INCR_UPDATE_FAIL, TbsListener.ErrorCode.INCR_UPDATE_FAIL));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(a(24.0f), a(24.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, a(14.0f), 0);
        imageView2.setLayoutParams(layoutParams3);
        imageView2.setImageDrawable(i.a("x5_tbs_activity_picker_check"));
        imageView2.setId(104);
        relativeLayout.addView(imageView2);
        Button button = new Button(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, a(31.0f));
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        layoutParams4.setMargins(0, 0, a(8.0f), 0);
        button.setLayoutParams(layoutParams4);
        button.setTextColor(Color.rgb(50, 50, 50));
        button.setTextSize(1, 14.0f);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        float fA = a(2.0f);
        RoundRectShape roundRectShape = new RoundRectShape(new float[]{fA, fA, fA, fA, fA, fA, fA, fA}, null, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(roundRectShape);
        shapeDrawable.getPaint().setColor(Color.argb(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, 69, 192, 26));
        stateListDrawable2.addState(new int[]{-16842910}, shapeDrawable);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(roundRectShape);
        shapeDrawable2.getPaint().setColor(Color.rgb(41, 132, 9));
        stateListDrawable2.addState(new int[]{R.attr.state_pressed}, shapeDrawable2);
        ShapeDrawable shapeDrawable3 = new ShapeDrawable(roundRectShape);
        shapeDrawable3.getPaint().setColor(Color.rgb(69, 192, 26));
        stateListDrawable2.addState(new int[]{-16842919}, shapeDrawable3);
        button.setBackgroundDrawable(stateListDrawable2);
        button.setId(107);
        button.setPadding(a(8.0f), 0, a(8.0f), 0);
        relativeLayout.addView(button);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    private void a(e eVar, View view) {
        ?? r3;
        if (view == null || eVar == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(101);
        TextView textView = (TextView) view.findViewById(102);
        TextView textView2 = (TextView) view.findViewById(103);
        ImageView imageView2 = (ImageView) view.findViewById(104);
        View viewFindViewById = view.findViewById(105);
        View viewFindViewById2 = view.findViewById(106);
        Button button = (Button) view.findViewById(107);
        ProgressBar progressBar = (ProgressBar) view.findViewById(108);
        imageView.setImageDrawable(eVar.a(this.k));
        String strReplaceAll = eVar.a().trim().replaceAll(" ", "");
        String strReplaceAll2 = strReplaceAll;
        for (String str : this.h) {
            if (str != null && str.length() > 0) {
                strReplaceAll2 = strReplaceAll2.replaceAll(str, "");
            }
        }
        textView.setText(strReplaceAll2);
        if (eVar.b() == null) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.c, 65536)) {
                if (eVar.c().equals(resolveInfo.activityInfo.packageName)) {
                    eVar.a(resolveInfo);
                    break;
                }
            }
        }
        viewFindViewById.setOnClickListener(new c(this));
        if (TbsConfig.APP_QB.equals(eVar.c())) {
            r3 = 0;
            textView2.setVisibility(0);
        } else {
            r3 = 0;
            textView2.setVisibility(8);
        }
        if (eVar.b() != null) {
            viewFindViewById.setClickable(r3);
            viewFindViewById.setEnabled(r3);
            if (eVar == this.f3735b) {
                imageView2.setVisibility(r3);
                if (viewFindViewById2 != 0) {
                    viewFindViewById2.setVisibility(r3);
                }
            } else {
                imageView2.setVisibility(8);
                if (viewFindViewById2 != 0) {
                    viewFindViewById2.setVisibility(8);
                }
            }
            button.setVisibility(8);
            button.setOnClickListener(null);
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } else {
            viewFindViewById.setClickable(true);
            viewFindViewById.setEnabled(true);
            imageView2.setVisibility(8);
            if (viewFindViewById2 != 0) {
                viewFindViewById2.setVisibility(8);
            }
            button.setVisibility(0);
            button.setText(i.b("x5_tbs_wechat_activity_picker_label_download"));
            button.setEnabled(true);
            button.setOnClickListener(new d(this));
        }
        view.setTag(eVar);
        view.setOnClickListener(this);
    }

    private void a(boolean z) {
        f fVar;
        WeakReference<f> weakReference = this.e;
        if (weakReference == null || (fVar = weakReference.get()) == null) {
            return;
        }
        fVar.a(z);
    }

    public static boolean a(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.tencent.smtt.sdk.b.a.a", "android.view.View", "arg0", "", "void"), 0);
    }

    private void b(Context context, e eVar) {
        this.f3735b = eVar;
        a(this.f3735b != null && a(context, eVar.c()));
    }

    static final void onClick_aroundBody0(a aVar, View view, org.a.a.a aVar2) {
        e eVar;
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof e) || (eVar = (e) tag) == aVar.f3735b) {
            return;
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        e eVar2 = aVar.f3735b;
        aVar.b(view.getContext(), eVar);
        aVar.a(eVar2, view2.findViewWithTag(eVar2));
        aVar.a(aVar.f3735b, view);
    }

    public e a() {
        return this.f3735b;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e getItem(int i) {
        if (i < 0 || i >= this.f3734a.size()) {
            return null;
        }
        return this.f3734a.get(i);
    }

    void a(Context context, e eVar) {
        e eVar2;
        this.f3734a = new ArrayList<>();
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.c, 65536)) {
            if (e.a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                e eVar3 = new e(context, resolveInfo);
                e eVar4 = this.f;
                if (eVar4 != null && eVar4.c().equals(resolveInfo.activityInfo.packageName)) {
                    this.f3734a.add(0, eVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    this.f3734a.add(0, eVar3);
                } else {
                    this.f3734a.add(eVar3);
                }
                if (!z2 && eVar != null && eVar3.c().equals(eVar.c())) {
                    b(context, eVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (eVar2 = this.f) != null) {
            this.f3734a.add(0, eVar2);
        }
        if (z2 || this.f3734a.size() <= 0) {
            return;
        }
        b(context, this.f3734a.get(0));
    }

    void a(ListView listView) {
        this.d = new WeakReference<>(listView);
    }

    void a(f fVar) {
        this.e = new WeakReference<>(fVar);
    }

    void b() {
        View viewFindViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.g.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.d.get();
        if (listView == null || (viewFindViewWithTag = listView.findViewWithTag(this.f)) == null) {
            return;
        }
        a(this.f, viewFindViewWithTag);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f3734a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        e item = getItem(i);
        if (item == null) {
            return null;
        }
        if (view == null) {
            view = a(getContext());
        }
        a(item, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
