package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {
    PopupWindow.OnDismissListener abk;
    final a aeY;
    private final b aeZ;
    private final View afa;
    private final Drawable afb;
    final FrameLayout afc;
    private final ImageView afd;
    final FrameLayout afe;
    private final ImageView aff;
    private final int afg;
    android.support.v4.view.b afh;
    final DataSetObserver afi;
    private final ViewTreeObserver.OnGlobalLayoutListener afj;
    private ListPopupWindow afk;
    boolean afl;
    int afm;
    private int afn;
    private boolean oW;

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.afi = new DataSetObserver() { // from class: android.support.v7.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.aeY.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.aeY.notifyDataSetInvalidated();
            }
        };
        this.afj = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: android.support.v7.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (ActivityChooserView.this.mA()) {
                    if (!ActivityChooserView.this.isShown()) {
                        ActivityChooserView.this.getListPopupWindow().dismiss();
                        return;
                    }
                    ActivityChooserView.this.getListPopupWindow().show();
                    if (ActivityChooserView.this.afh != null) {
                        ActivityChooserView.this.afh.V(true);
                    }
                }
            }
        };
        this.afm = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.ActivityChooserView, i, 0);
        this.afm = typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(android.support.v7.a.a.j.ActivityChooserView_expandActivityOverflowButtonDrawable);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(android.support.v7.a.a.g.abc_activity_chooser_view, (ViewGroup) this, true);
        this.aeZ = new b();
        this.afa = findViewById(android.support.v7.a.a.f.activity_chooser_view_content);
        this.afb = this.afa.getBackground();
        this.afe = (FrameLayout) findViewById(android.support.v7.a.a.f.default_activity_button);
        this.afe.setOnClickListener(this.aeZ);
        this.afe.setOnLongClickListener(this.aeZ);
        this.aff = (ImageView) this.afe.findViewById(android.support.v7.a.a.f.image);
        FrameLayout frameLayout = (FrameLayout) findViewById(android.support.v7.a.a.f.expand_activities_button);
        frameLayout.setOnClickListener(this.aeZ);
        frameLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: android.support.v7.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                android.support.v4.view.a.b.a(accessibilityNodeInfo).setCanOpenPopup(true);
            }
        });
        frameLayout.setOnTouchListener(new ah(frameLayout) { // from class: android.support.v7.widget.ActivityChooserView.4
            @Override // android.support.v7.widget.ah
            public android.support.v7.view.menu.v lb() {
                return ActivityChooserView.this.getListPopupWindow();
            }

            @Override // android.support.v7.widget.ah
            protected boolean lc() {
                ActivityChooserView.this.my();
                return true;
            }

            @Override // android.support.v7.widget.ah
            protected boolean mj() {
                ActivityChooserView.this.mz();
                return true;
            }
        });
        this.afc = frameLayout;
        this.afd = (ImageView) frameLayout.findViewById(android.support.v7.a.a.f.image);
        this.afd.setImageDrawable(drawable);
        this.aeY = new a();
        this.aeY.registerDataSetObserver(new DataSetObserver() { // from class: android.support.v7.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.mB();
            }
        });
        Resources resources = context.getResources();
        this.afg = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_config_prefDialogWidth));
    }

    public void setActivityChooserModel(e eVar) {
        this.aeY.a(eVar);
        if (mA()) {
            mz();
            my();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.afd.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.afd.setContentDescription(getContext().getString(i));
    }

    public void setProvider(android.support.v4.view.b bVar) {
        this.afh = bVar;
    }

    public boolean my() {
        if (mA() || !this.oW) {
            return false;
        }
        this.afl = false;
        dt(this.afm);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void dt(int i) {
        if (this.aeY.getDataModel() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.afj);
        ?? r0 = this.afe.getVisibility() == 0 ? 1 : 0;
        int iMp = this.aeY.mp();
        if (i != Integer.MAX_VALUE && iMp > i + r0) {
            this.aeY.az(true);
            this.aeY.du(i - 1);
        } else {
            this.aeY.az(false);
            this.aeY.du(i);
        }
        ListPopupWindow listPopupWindow = getListPopupWindow();
        if (listPopupWindow.isShowing()) {
            return;
        }
        if (this.afl || r0 == 0) {
            this.aeY.g(true, r0);
        } else {
            this.aeY.g(false, false);
        }
        listPopupWindow.setContentWidth(Math.min(this.aeY.mC(), this.afg));
        listPopupWindow.show();
        android.support.v4.view.b bVar = this.afh;
        if (bVar != null) {
            bVar.V(true);
        }
        listPopupWindow.getListView().setContentDescription(getContext().getString(android.support.v7.a.a.h.abc_activitychooserview_choose_application));
        listPopupWindow.getListView().setSelector(new ColorDrawable(0));
    }

    public boolean mz() {
        if (!mA()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.afj);
        return true;
    }

    public boolean mA() {
        return getListPopupWindow().isShowing();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        e dataModel = this.aeY.getDataModel();
        if (dataModel != null) {
            dataModel.registerObserver(this.afi);
        }
        this.oW = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e dataModel = this.aeY.getDataModel();
        if (dataModel != null) {
            dataModel.unregisterObserver(this.afi);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.afj);
        }
        if (mA()) {
            mz();
        }
        this.oW = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.afa;
        if (this.afe.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.afa.layout(0, 0, i3 - i, i4 - i2);
        if (mA()) {
            return;
        }
        mz();
    }

    public e getDataModel() {
        return this.aeY.getDataModel();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.abk = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.afm = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.afn = i;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.afk == null) {
            this.afk = new ListPopupWindow(getContext());
            this.afk.setAdapter(this.aeY);
            this.afk.setAnchorView(this);
            this.afk.setModal(true);
            this.afk.setOnItemClickListener(this.aeZ);
            this.afk.setOnDismissListener(this.aeZ);
        }
        return this.afk;
    }

    void mB() {
        if (this.aeY.getCount() > 0) {
            this.afc.setEnabled(true);
        } else {
            this.afc.setEnabled(false);
        }
        int iMp = this.aeY.mp();
        int historySize = this.aeY.getHistorySize();
        if (iMp == 1 || (iMp > 1 && historySize > 0)) {
            this.afe.setVisibility(0);
            ResolveInfo resolveInfoMq = this.aeY.mq();
            PackageManager packageManager = getContext().getPackageManager();
            this.aff.setImageDrawable(resolveInfoMq.loadIcon(packageManager));
            if (this.afn != 0) {
                this.afe.setContentDescription(getContext().getString(this.afn, resolveInfoMq.loadLabel(packageManager)));
            }
        } else {
            this.afe.setVisibility(8);
        }
        if (this.afe.getVisibility() == 0) {
            this.afa.setBackgroundDrawable(this.afb);
        } else {
            this.afa.setBackgroundDrawable(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ActivityChooserView.java", b.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.widget.ActivityChooserView$Callbacks", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 580);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.ActivityChooserView$Callbacks", "android.view.View", "view", "", "void"), 612);
        }

        b() {
        }

        static final void a(b bVar, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            switch (((a) adapterView.getAdapter()).getItemViewType(i)) {
                case 0:
                    ActivityChooserView.this.mz();
                    if (ActivityChooserView.this.afl) {
                        if (i > 0) {
                            ActivityChooserView.this.aeY.getDataModel().ds(i);
                            return;
                        }
                        return;
                    }
                    if (!ActivityChooserView.this.aeY.mD()) {
                        i++;
                    }
                    Intent intentDr = ActivityChooserView.this.aeY.getDataModel().dr(i);
                    if (intentDr != null) {
                        intentDr.addFlags(524288);
                        ActivityChooserView.this.getContext().startActivity(intentDr);
                        return;
                    }
                    return;
                case 1:
                    ActivityChooserView.this.dt(Integer.MAX_VALUE);
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new f(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }

        static final void a(b bVar, View view, org.a.a.a aVar) {
            if (view == ActivityChooserView.this.afe) {
                ActivityChooserView.this.mz();
                Intent intentDr = ActivityChooserView.this.aeY.getDataModel().dr(ActivityChooserView.this.aeY.getDataModel().b(ActivityChooserView.this.aeY.mq()));
                if (intentDr != null) {
                    intentDr.addFlags(524288);
                    ActivityChooserView.this.getContext().startActivity(intentDr);
                    return;
                }
                return;
            }
            if (view == ActivityChooserView.this.afc) {
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                activityChooserView.afl = false;
                activityChooserView.dt(activityChooserView.afm);
                return;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == ActivityChooserView.this.afe) {
                if (ActivityChooserView.this.aeY.getCount() > 0) {
                    ActivityChooserView activityChooserView = ActivityChooserView.this;
                    activityChooserView.afl = true;
                    activityChooserView.dt(activityChooserView.afm);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            mE();
            if (ActivityChooserView.this.afh != null) {
                ActivityChooserView.this.afh.V(false);
            }
        }

        private void mE() {
            if (ActivityChooserView.this.abk != null) {
                ActivityChooserView.this.abk.onDismiss();
            }
        }
    }

    private class a extends BaseAdapter {
        private e afp;
        private int afq = 4;
        private boolean afr;
        private boolean afs;
        private boolean aft;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        a() {
        }

        public void a(e eVar) {
            e dataModel = ActivityChooserView.this.aeY.getDataModel();
            if (dataModel != null && ActivityChooserView.this.isShown()) {
                dataModel.unregisterObserver(ActivityChooserView.this.afi);
            }
            this.afp = eVar;
            if (eVar != null && ActivityChooserView.this.isShown()) {
                eVar.registerObserver(ActivityChooserView.this.afi);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.aft && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iMp = this.afp.mp();
            if (!this.afr && this.afp.mq() != null) {
                iMp--;
            }
            int iMin = Math.min(iMp, this.afq);
            return this.aft ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            switch (getItemViewType(i)) {
                case 0:
                    if (!this.afr && this.afp.mq() != null) {
                        i++;
                    }
                    return this.afp.dq(i);
                case 1:
                    return null;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            switch (getItemViewType(i)) {
                case 0:
                    if (view == null || view.getId() != android.support.v7.a.a.f.list_item) {
                        view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(android.support.v7.a.a.g.abc_activity_chooser_view_list_item, viewGroup, false);
                    }
                    PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
                    ImageView imageView = (ImageView) view.findViewById(android.support.v7.a.a.f.icon);
                    ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
                    imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
                    ((TextView) view.findViewById(android.support.v7.a.a.f.title)).setText(resolveInfo.loadLabel(packageManager));
                    if (this.afr && i == 0 && this.afs) {
                        view.setActivated(true);
                    } else {
                        view.setActivated(false);
                    }
                    return view;
                case 1:
                    if (view != null && view.getId() == 1) {
                        return view;
                    }
                    View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(android.support.v7.a.a.g.abc_activity_chooser_view_list_item, viewGroup, false);
                    viewInflate.setId(1);
                    ((TextView) viewInflate.findViewById(android.support.v7.a.a.f.title)).setText(ActivityChooserView.this.getContext().getString(android.support.v7.a.a.h.abc_activity_chooser_view_see_all));
                    return viewInflate;
                default:
                    throw new IllegalArgumentException();
            }
        }

        public int mC() {
            int i = this.afq;
            this.afq = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            View view = null;
            int iMax = 0;
            for (int i2 = 0; i2 < count; i2++) {
                view = getView(i2, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.afq = i;
            return iMax;
        }

        public void du(int i) {
            if (this.afq != i) {
                this.afq = i;
                notifyDataSetChanged();
            }
        }

        public ResolveInfo mq() {
            return this.afp.mq();
        }

        public void az(boolean z) {
            if (this.aft != z) {
                this.aft = z;
                notifyDataSetChanged();
            }
        }

        public int mp() {
            return this.afp.mp();
        }

        public int getHistorySize() {
            return this.afp.getHistorySize();
        }

        public e getDataModel() {
            return this.afp;
        }

        public void g(boolean z, boolean z2) {
            if (this.afr == z && this.afs == z2) {
                return;
            }
            this.afr = z;
            this.afs = z2;
            notifyDataSetChanged();
        }

        public boolean mD() {
            return this.afr;
        }
    }

    public static class InnerLayout extends LinearLayout {
        private static final int[] abs = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            be beVarA = be.a(context, attributeSet, abs);
            setBackgroundDrawable(beVarA.getDrawable(0));
            beVarA.recycle();
        }
    }
}
