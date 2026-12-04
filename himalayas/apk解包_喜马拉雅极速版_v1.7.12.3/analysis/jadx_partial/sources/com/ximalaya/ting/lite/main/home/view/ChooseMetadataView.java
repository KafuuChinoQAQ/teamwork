package com.ximalaya.ting.lite.main.home.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.view.HorizontalScrollViewInSlideView;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ChooseMetadataView extends LinearLayout implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final Map<String, String> duL;
    private int SM;
    private String bVV;
    private String dso;
    private final List<String> duA;
    private String duB;
    private List<a> duC;
    private FrameLayout duD;
    private TextView duE;
    private String duF;
    private View.OnClickListener duG;
    private boolean duH;
    private Map<com.ximalaya.ting.android.host.model.f.a, HorizontalScrollView> duI;
    private View duJ;
    private boolean duK;
    private String duw;
    private boolean dux;
    private List<com.ximalaya.ting.android.host.model.f.a> duy;
    private View duz;
    private boolean mShowDivider;

    public interface a {
        void u(String str, String str2, String str3);
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ChooseMetadataView.java", ChooseMetadataView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.view.ChooseMetadataView", "android.view.View", "v", "", "void"), 635);
    }

    public void setCategoryId(String str) {
        this.bVV = str;
    }

    public void setFrom(int i) {
        this.SM = i;
    }

    public void setKeywordId(String str) {
        this.duw = str;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.view.ChooseMetadataView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ChooseMetadataView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.view.ChooseMetadataView$1", "android.view.View", "v", "", "void"), 85);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            String str;
            com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
            if (ChooseMetadataView.this.SM == 1) {
                str = "全部分类页";
            } else {
                str = "hotword";
                bVar.setSrcPageId(ChooseMetadataView.this.duw);
            }
            bVar.setSrcPage(str).setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(ChooseMetadataView.this.dux ? "筛选" : "收起").setCategory(ChooseMetadataView.this.bVV).statIting("lite-event", "categoryPageClick");
            ChooseMetadataView.this.axD();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.lite.main.home.view.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public ChooseMetadataView(Context context) throws Exception {
        super(context);
        this.SM = 1;
        this.dux = false;
        this.duA = new ArrayList();
        this.dso = "hot";
        this.duC = new ArrayList();
        this.duG = new AnonymousClass1();
        this.duH = true;
        this.duI = new HashMap();
        this.duK = true;
        this.mShowDivider = false;
        init();
    }

    private void d(List<com.ximalaya.ting.android.host.model.f.a> list, String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length >= 2) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            for (com.ximalaya.ting.android.host.model.f.a aVar : list) {
                if (aVar.getId() == i) {
                    if (aVar.getMetadataValues() != null) {
                        for (com.ximalaya.ting.android.host.model.f.b bVar : aVar.getMetadataValues()) {
                            if (bVar.getId() == i2) {
                                aVar.setChosed(false);
                                bVar.setChosed(true);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public ChooseMetadataView(Context context, AttributeSet attributeSet) throws Exception {
        super(context, attributeSet);
        this.SM = 1;
        this.dux = false;
        this.duA = new ArrayList();
        this.dso = "hot";
        this.duC = new ArrayList();
        this.duG = new AnonymousClass1();
        this.duH = true;
        this.duI = new HashMap();
        this.duK = true;
        this.mShowDivider = false;
        init();
    }

    public ChooseMetadataView(Context context, AttributeSet attributeSet, int i) throws Exception {
        super(context, attributeSet, i);
        this.SM = 1;
        this.dux = false;
        this.duA = new ArrayList();
        this.dso = "hot";
        this.duC = new ArrayList();
        this.duG = new AnonymousClass1();
        this.duH = true;
        this.duI = new HashMap();
        this.duK = true;
        this.mShowDivider = false;
        init();
    }

    public void setSlideView(View view) {
        this.duz = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axD() {
        if (this.dux) {
            this.dux = false;
            this.duE.setText("收起");
            d(this.duy, this.duF);
            a(this, this.duy);
            if (this.duK) {
                y(this);
                return;
            }
            return;
        }
        this.dux = true;
        this.duE.setText("筛选");
        int i = this.mShowDivider ? 2 : 1;
        if (getChildCount() > i) {
            removeViews(i, getChildCount() - i);
        }
    }

    public void setFold(boolean z) {
        if (this.dux != z) {
            axD();
        }
    }

    public void gg(boolean z) {
        this.duH = z && !l.c(this.duy);
        if (this.duH) {
            this.duE.setVisibility(0);
        } else {
            this.duE.setVisibility(4);
        }
    }

    private void init() throws Exception {
        setOrientation(1);
        setFocusable(false);
        setFocusableInTouchMode(false);
        this.duA.add(nu(this.dso));
        this.duE = new TextView(getContext());
        if (this.dux) {
            this.duE.setText("筛选");
        } else {
            this.duE.setText("收起");
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 5;
        layoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 15.0f);
        this.duE.setLayoutParams(layoutParams);
        this.duE.setTextSize(13.0f);
        this.duE.setTextColor(getResources().getColorStateList(com.ximalaya.ting.android.a.a.c.main_text_gray_clickable));
        this.duE.setCompoundDrawablePadding(com.ximalaya.ting.android.framework.g.b.d(getContext(), 2.0f));
        this.duE.setCompoundDrawables(com.ximalaya.ting.android.host.util.e.b.k(getContext(), com.ximalaya.ting.android.a.a.e.main_ic_category_filter_new), null, null, null);
        this.duE.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_corner_ccf3f4f5);
        this.duE.setPadding(com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkO, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkK, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkO, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkK);
        this.duE.setOnClickListener(this.duG);
        AutoTraceHelper.d(this.duE, "");
        this.duD = new FrameLayout(getContext());
        this.duD.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.duD.addView(this.duE);
    }

    public void setMetadata(List<com.ximalaya.ting.android.host.model.f.a> list) {
        setMetadata(list, -1, -1);
    }

    private com.ximalaya.ting.android.host.model.f.b k(List<com.ximalaya.ting.android.host.model.f.a> list, int i) {
        Iterator<com.ximalaya.ting.android.host.model.f.a> it = list.iterator();
        com.ximalaya.ting.android.host.model.f.b bVarK = null;
        while (it.hasNext()) {
            List<com.ximalaya.ting.android.host.model.f.b> metadataValues = it.next().getMetadataValues();
            if (!l.c(metadataValues)) {
                for (com.ximalaya.ting.android.host.model.f.b bVar : metadataValues) {
                    if (bVar.getId() == i) {
                        return bVar;
                    }
                    if (!l.c(bVar.getMetadatas()) && (bVarK = k(bVar.getMetadatas(), i)) != null) {
                        return bVarK;
                    }
                }
            }
        }
        return bVarK;
    }

    private void a(com.ximalaya.ting.android.host.model.f.b bVar) {
        com.ximalaya.ting.android.host.model.f.b parentMetadataValue;
        bF(bVar);
        com.ximalaya.ting.android.host.model.f.a parentMetadata = bVar.getParentMetadata();
        if (parentMetadata == null || (parentMetadataValue = parentMetadata.getParentMetadataValue()) == null) {
            return;
        }
        a(parentMetadataValue);
    }

    public void setMetadata(List<com.ximalaya.ting.android.host.model.f.a> list, int i, int i2) {
        com.ximalaya.ting.android.host.model.f.b bVarK;
        if (i2 != -1 && !l.c(list) && (bVarK = k(list, i2)) != null) {
            a(bVarK);
        }
        this.duy = list;
        b(this, list);
        axE();
        axF();
        gg(true);
    }

    private HorizontalScrollView a(com.ximalaya.ting.android.host.model.f.a aVar) {
        HorizontalScrollView horizontalScrollViewInSlideView = this.duI.get(aVar);
        if (horizontalScrollViewInSlideView == null) {
            horizontalScrollViewInSlideView = new HorizontalScrollViewInSlideView(getContext());
            horizontalScrollViewInSlideView.setPadding(com.ximalaya.ting.android.framework.g.b.d(getContext(), 15.0f), com.ximalaya.ting.android.framework.g.b.d(getContext(), 6.0f), 0, com.ximalaya.ting.android.framework.g.b.d(getContext(), 6.0f));
            View view = this.duz;
            if (view != null) {
                ((HorizontalScrollViewInSlideView) horizontalScrollViewInSlideView).setDisallowInterceptTouchEventView((ViewGroup) view);
            }
            horizontalScrollViewInSlideView.setTag(aVar);
            horizontalScrollViewInSlideView.requestDisallowInterceptTouchEvent(true);
            horizontalScrollViewInSlideView.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            horizontalScrollViewInSlideView.addView(linearLayout);
            this.duI.put(aVar, horizontalScrollViewInSlideView);
        }
        return horizontalScrollViewInSlideView;
    }

    private void a(ViewGroup viewGroup, List<com.ximalaya.ting.android.host.model.f.a> list) {
        TextView textViewB;
        final TextView textViewA;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (com.ximalaya.ting.android.host.model.f.a aVar : list) {
            com.ximalaya.ting.android.xmutil.d.log("Metadata___" + aVar.getDisplayName());
            final HorizontalScrollView horizontalScrollViewA = a(aVar);
            viewGroup.addView(horizontalScrollViewA);
            AutoTraceHelper.dt(viewGroup);
            int i = 0;
            LinearLayout linearLayout = (LinearLayout) horizontalScrollViewA.getChildAt(0);
            AutoTraceHelper.dt(linearLayout);
            if (linearLayout.getChildAt(0) == null) {
                textViewB = b(aVar);
                linearLayout.addView(textViewB);
            } else {
                textViewB = (TextView) linearLayout.getChildAt(0);
                if (aVar.isChosed()) {
                    textViewB.setTextColor(Color.parseColor("#E83F46"));
                    textViewB.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_metadata_item);
                    textViewB.setOnClickListener(null);
                } else {
                    textViewB.setTextColor(Color.parseColor("#999999"));
                    textViewB.setBackground(null);
                    textViewB.setOnClickListener(this);
                    HashMap map = new HashMap();
                    map.put("rowID", Integer.valueOf(aVar.getId()));
                    AutoTraceHelper.a(textViewB, "default", map);
                }
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 2.0f);
            layoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 2.0f);
            for (com.ximalaya.ting.android.host.model.f.b bVar : aVar.getMetadataValues()) {
                i++;
                if (i < linearLayout.getChildCount() && linearLayout.getChildAt(i) != null) {
                    textViewA = (TextView) linearLayout.getChildAt(i);
                    if (bVar.isChosed()) {
                        textViewA.setTextColor(Color.parseColor("#E83F46"));
                        textViewA.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_metadata_item);
                        textViewA.setOnClickListener(null);
                    } else {
                        textViewA.setTextColor(Color.parseColor("#999999"));
                        textViewA.setBackground(null);
                        textViewA.setOnClickListener(this);
                        HashMap map2 = new HashMap();
                        map2.put("rowID", Integer.valueOf(aVar.getId()));
                        map2.put("columnID", Integer.valueOf(bVar.getId()));
                        AutoTraceHelper.a(textViewB, "default", map2);
                    }
                } else {
                    textViewA = a(bVar, aVar);
                    linearLayout.addView(textViewA, layoutParams);
                }
                if (bVar.isChosed()) {
                    horizontalScrollViewA.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ximalaya.ting.lite.main.home.view.ChooseMetadataView.2
                        @Override // android.view.View.OnLayoutChangeListener
                        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            ChooseMetadataView.this.removeOnLayoutChangeListener(this);
                            ChooseMetadataView.this.a(horizontalScrollViewA, textViewA);
                        }
                    });
                }
            }
            if (!aVar.isChosed() && aVar.getMetadataValues() != null) {
                for (com.ximalaya.ting.android.host.model.f.b bVar2 : aVar.getMetadataValues()) {
                    if (bVar2.isChosed()) {
                        a(viewGroup, bVar2.getMetadatas());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HorizontalScrollView horizontalScrollView, TextView textView) {
        int[] iArr = new int[2];
        textView.getLocationOnScreen(iArr);
        if (iArr[0] > com.ximalaya.ting.android.framework.g.b.cm(getContext())) {
            horizontalScrollView.scrollTo(iArr[0] - (textView.getWidth() / 2), iArr[1]);
        }
    }

    private TextView b(com.ximalaya.ting.android.host.model.f.a aVar) {
        TextView textView = new TextView(getContext());
        textView.setText(aVar.getDisplayName());
        textView.setTextSize(13.0f);
        textView.setPadding(com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkR, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkL, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkR, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkL);
        if (aVar.isChosed()) {
            textView.setTextColor(Color.parseColor("#E83F46"));
            textView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_metadata_item);
            textView.setOnClickListener(null);
        } else {
            textView.setTextColor(Color.parseColor("#999999"));
            textView.setBackground(null);
            textView.setOnClickListener(this);
            HashMap map = new HashMap();
            map.put("rowID", Integer.valueOf(aVar.getId()));
            AutoTraceHelper.a(textView, "default", map);
        }
        textView.setTag(aVar);
        return textView;
    }

    private TextView a(com.ximalaya.ting.android.host.model.f.b bVar, com.ximalaya.ting.android.host.model.f.a aVar) {
        TextView textView = new TextView(getContext());
        textView.setText(bVar.getDisplayName());
        textView.setTextSize(13.0f);
        textView.setPadding(com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkQ, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkP, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkQ, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkP);
        if (bVar.isChosed()) {
            textView.setTextColor(Color.parseColor("#E83F46"));
            textView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_metadata_item);
            textView.setOnClickListener(null);
        } else {
            textView.setTextColor(Color.parseColor("#999999"));
            textView.setBackground(null);
            textView.setOnClickListener(this);
            HashMap map = new HashMap();
            map.put("rowID", Integer.valueOf(aVar.getId()));
            map.put("columnID", Integer.valueOf(bVar.getId()));
            AutoTraceHelper.a(textView, "default", map);
        }
        textView.setTag(bVar);
        return textView;
    }

    private void bF(Object obj) {
        if (obj instanceof com.ximalaya.ting.android.host.model.f.a) {
            com.ximalaya.ting.android.host.model.f.a aVar = (com.ximalaya.ting.android.host.model.f.a) obj;
            aVar.setChosed(true);
            Iterator<com.ximalaya.ting.android.host.model.f.b> it = aVar.getMetadataValues().iterator();
            while (it.hasNext()) {
                it.next().setChosed(false);
            }
            return;
        }
        if (obj instanceof com.ximalaya.ting.android.host.model.f.b) {
            com.ximalaya.ting.android.host.model.f.b bVar = (com.ximalaya.ting.android.host.model.f.b) obj;
            bVar.getParentMetadata().setChosed(false);
            for (com.ximalaya.ting.android.host.model.f.b bVar2 : bVar.getParentMetadata().getMetadataValues()) {
                if (bVar2.getId() == bVar.getId()) {
                    bVar2.setChosed(true);
                } else {
                    bVar2.setChosed(false);
                }
            }
        }
    }

    private void b(ViewGroup viewGroup, List<com.ximalaya.ting.android.host.model.f.a> list) {
        viewGroup.removeAllViews();
        z(viewGroup);
        if (this.mShowDivider) {
            x(viewGroup);
        }
        a(viewGroup, list);
        y(viewGroup);
    }

    private void x(ViewGroup viewGroup) {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 10.0f);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        viewGroup.addView(view);
    }

    private void y(ViewGroup viewGroup) {
        this.duJ = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(getContext(), 1.0f));
        layoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 10.0f);
        layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 10.0f);
        this.duJ.setLayoutParams(layoutParams);
        this.duJ.setBackgroundColor(Color.parseColor("#f3f4f5"));
        viewGroup.addView(this.duJ);
    }

    public void gh(boolean z) {
        this.duK = z;
        View view = this.duJ;
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(ViewGroup viewGroup) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 15.0f);
        layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 15.0f);
        layoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 6.0f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(layoutParams);
        for (String str : new String[]{"hot", "classic", "recent"}) {
            String strNu = nu(str);
            TextView textView = new TextView(getContext());
            textView.setText(strNu);
            textView.setTextSize(13.0f);
            textView.setPadding(com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkR, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkL, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkR, com.ximalaya.ting.lite.main.a.a.fR(getContext()).dkL);
            if (this.duA.contains(strNu)) {
                textView.setTextColor(Color.parseColor("#E83F46"));
                textView.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_category_metadata_item);
            } else {
                textView.setTextColor(Color.parseColor("#999999"));
                textView.setBackground(null);
                textView.setOnClickListener(new AnonymousClass3(strNu, str));
                AutoTraceHelper.dt(linearLayout);
                AutoTraceHelper.a(textView, "default", "");
            }
            linearLayout.addView(textView);
        }
        if (this.duD.getParent() != null) {
            ((ViewGroup) this.duD.getParent()).removeView(this.duD);
        }
        linearLayout.addView(this.duD);
        viewGroup.addView(linearLayout, 0);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.home.view.ChooseMetadataView$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ String duO;
        final /* synthetic */ String duP;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ChooseMetadataView.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.view.ChooseMetadataView$3", "android.view.View", "v", "", "void"), 585);
        }

        AnonymousClass3(String str, String str2) {
            this.duO = str;
            this.duP = str2;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            String str;
            com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
            if (ChooseMetadataView.this.SM == 2) {
                str = "hotword";
                bVar.setSrcPageId(ChooseMetadataView.this.duw);
            } else {
                str = "全部分类页";
            }
            bVar.setSrcPage(str).setSrcModule("排序").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(anonymousClass3.duO).setCategory(ChooseMetadataView.this.bVV).statIting("lite-event", "categoryPageClick");
            if (com.ximalaya.ting.android.host.util.c.c.eB(ChooseMetadataView.this.getContext().getApplicationContext())) {
                ChooseMetadataView.this.duA.remove(ChooseMetadataView.nu(ChooseMetadataView.this.dso));
                ChooseMetadataView.this.duA.add(0, anonymousClass3.duO);
                ChooseMetadataView.this.removeViewAt(0);
                ChooseMetadataView chooseMetadataView = ChooseMetadataView.this;
                chooseMetadataView.z(chooseMetadataView);
                ChooseMetadataView.this.dso = anonymousClass3.duP;
                ChooseMetadataView.this.axF();
                return;
            }
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_exeption_toast);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    static final void a(ChooseMetadataView chooseMetadataView, View view, org.a.a.a aVar) {
        String str;
        if (!com.ximalaya.ting.android.host.util.c.c.eB(chooseMetadataView.getContext().getApplicationContext())) {
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_exeption_toast);
            return;
        }
        TextView textView = (TextView) view;
        textView.setClickable(false);
        Object tag = textView.getTag();
        List<com.ximalaya.ting.android.host.model.f.a> list = chooseMetadataView.duy;
        chooseMetadataView.bF(tag);
        chooseMetadataView.b(chooseMetadataView, list);
        chooseMetadataView.axE();
        com.ximalaya.ting.android.host.xdcs.a.b bVar = new com.ximalaya.ting.android.host.xdcs.a.b();
        if (chooseMetadataView.SM == 1) {
            str = "全部分类页";
        } else {
            str = "hotword";
            bVar.setSrcPageId(chooseMetadataView.duw);
        }
        bVar.setSrcPage(str).setSrcModule("类目搜索").setCategory(chooseMetadataView.bVV).setMetaData(chooseMetadataView.duB).statIting("lite-event", "categoryPageClick");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    private void axE() {
        this.duA.clear();
        this.duA.add(nu(this.dso));
        StringBuilder sb = new StringBuilder();
        a(this.duy, sb, this.duA);
        if (sb.length() > 0) {
            this.duB = sb.substring(0, sb.length() - 1);
        } else {
            this.duB = "";
        }
        axF();
    }

    private void a(List<com.ximalaya.ting.android.host.model.f.a> list, StringBuilder sb, List<String> list2) {
        if (list == null || sb == null || list2 == null) {
            return;
        }
        for (com.ximalaya.ting.android.host.model.f.a aVar : list) {
            for (com.ximalaya.ting.android.host.model.f.b bVar : aVar.getMetadataValues()) {
                if (bVar.isChosed() && bVar.getParentMetadata().getId() != 0) {
                    sb.append(bVar.getParentMetadata().getId());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(bVar.getId());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    list2.add(bVar.getDisplayName());
                }
            }
            if (!aVar.isChosed() && aVar.getMetadataValues() != null) {
                for (com.ximalaya.ting.android.host.model.f.b bVar2 : aVar.getMetadataValues()) {
                    if (bVar2.isChosed()) {
                        a(bVar2.getMetadatas(), sb, list2);
                    }
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int iCn = (com.ximalaya.ting.android.framework.g.b.cn(getContext()) / 3) * 2;
        if (iCn < size) {
            i2 = View.MeasureSpec.makeMeasureSpec(iCn, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.duC.add(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axF() {
        String strAT = aT(this.duA);
        Iterator<a> it = this.duC.iterator();
        while (it.hasNext()) {
            it.next().u(this.dso, this.duB, strAT);
        }
    }

    private String aT(List<String> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(" · ");
        }
        String string = sb.toString();
        return string.substring(0, string.length() - 2);
    }

    static {
        ajc$preClinit();
        duL = new HashMap<String, String>() { // from class: com.ximalaya.ting.lite.main.home.view.ChooseMetadataView.4
            {
                put("classic", "播放最多");
                put("hot", "综合排序");
                put("recent", "最近更新");
            }
        };
    }

    public static String nu(String str) {
        return duL.get(str);
    }
}
