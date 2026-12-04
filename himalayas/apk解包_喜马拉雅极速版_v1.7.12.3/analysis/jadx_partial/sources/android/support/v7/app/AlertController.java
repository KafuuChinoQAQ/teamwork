package android.support.v7.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.v4.view.t;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.LinearLayoutCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {
    ListAdapter EZ;
    final k TG;
    private final Window TH;
    private final int TI;
    private CharSequence TJ;
    ListView TK;
    private int TL;
    private int TM;
    private int TN;
    private int TO;
    private int TP;
    Button TR;
    private CharSequence TS;
    Message TT;
    private Drawable TU;
    Button TV;
    private CharSequence TW;
    Message TX;
    private Drawable TY;
    Button TZ;
    private CharSequence Ua;
    Message Ub;
    private Drawable Uc;
    NestedScrollView Ud;
    private TextView Uf;
    private View Ug;
    private int Ui;
    private int Uj;
    int Uk;
    int Ul;
    int Um;
    int Un;
    private boolean Uo;
    private TextView lr;
    private final Context mContext;
    Handler mHandler;
    private CharSequence mTitle;
    private View mV;
    private Drawable rt;
    private ImageView sB;
    private boolean TQ = false;
    private int Ue = 0;
    int Uh = -1;
    private int Up = 0;
    private final View.OnClickListener Uq = new AnonymousClass1();

    /* JADX INFO: renamed from: android.support.v7.app.AlertController$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AlertController.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.app.AlertController$1", "android.view.View", "v", "", "void"), 129);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            Message messageObtain;
            if (view == AlertController.this.TR && AlertController.this.TT != null) {
                messageObtain = Message.obtain(AlertController.this.TT);
            } else if (view == AlertController.this.TV && AlertController.this.TX != null) {
                messageObtain = Message.obtain(AlertController.this.TX);
            } else {
                messageObtain = (view != AlertController.this.TZ || AlertController.this.Ub == null) ? null : Message.obtain(AlertController.this.Ub);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController.this.mHandler.obtainMessage(1, AlertController.this.TG).sendToTarget();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new android.support.v7.app.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private static final class b extends Handler {
        private WeakReference<DialogInterface> UX;

        public b(DialogInterface dialogInterface) {
            this.UX = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                switch (i) {
                    case -3:
                    case -2:
                    case -1:
                        ((DialogInterface.OnClickListener) message.obj).onClick(this.UX.get(), message.what);
                        break;
                }
            }
            ((DialogInterface) message.obj).dismiss();
        }
    }

    private static boolean P(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public AlertController(Context context, k kVar, Window window) {
        this.mContext = context;
        this.TG = kVar;
        this.TH = window;
        this.mHandler = new b(kVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, android.support.v7.a.a.j.AlertDialog, android.support.v7.a.a.C0028a.alertDialogStyle, 0);
        this.Ui = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_android_layout, 0);
        this.Uj = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_buttonPanelSideLayout, 0);
        this.Uk = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_listLayout, 0);
        this.Ul = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_multiChoiceItemLayout, 0);
        this.Um = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_singleChoiceItemLayout, 0);
        this.Un = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AlertDialog_listItemLayout, 0);
        this.Uo = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AlertDialog_showTitle, true);
        this.TI = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.a.a.j.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        kVar.cR(1);
    }

    static boolean bt(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (bt(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public void jd() {
        this.TG.setContentView(je());
        jf();
    }

    private int je() {
        int i = this.Uj;
        if (i == 0) {
            return this.Ui;
        }
        return this.Up == 1 ? i : this.Ui;
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        TextView textView = this.Uf;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setCustomTitle(View view) {
        this.Ug = view;
    }

    public void setMessage(CharSequence charSequence) {
        this.TJ = charSequence;
        TextView textView = this.lr;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void cJ(int i) {
        this.mV = null;
        this.TL = i;
        this.TQ = false;
    }

    public void setView(View view) {
        this.mV = view;
        this.TL = 0;
        this.TQ = false;
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        this.mV = view;
        this.TL = 0;
        this.TQ = true;
        this.TM = i;
        this.TN = i2;
        this.TO = i3;
        this.TP = i4;
    }

    public void a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.mHandler.obtainMessage(i, onClickListener);
        }
        switch (i) {
            case -3:
                this.Ua = charSequence;
                this.Ub = message;
                this.Uc = drawable;
                return;
            case -2:
                this.TW = charSequence;
                this.TX = message;
                this.TY = drawable;
                return;
            case -1:
                this.TS = charSequence;
                this.TT = message;
                this.TU = drawable;
                return;
            default:
                throw new IllegalArgumentException("Button does not exist");
        }
    }

    public void setIcon(int i) {
        this.rt = null;
        this.Ue = i;
        ImageView imageView = this.sB;
        if (imageView != null) {
            if (i != 0) {
                imageView.setVisibility(0);
                this.sB.setImageResource(this.Ue);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.rt = drawable;
        this.Ue = 0;
        ImageView imageView = this.sB;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setVisibility(0);
                this.sB.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public int cK(int i) {
        TypedValue typedValue = new TypedValue();
        this.mContext.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.Ud;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.Ud;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    private ViewGroup d(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void jf() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.TH.findViewById(android.support.v7.a.a.f.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(android.support.v7.a.a.f.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(android.support.v7.a.a.f.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(android.support.v7.a.a.f.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(android.support.v7.a.a.f.customPanel);
        n(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(android.support.v7.a.a.f.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(android.support.v7.a.a.f.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(android.support.v7.a.a.f.buttonPanel);
        ViewGroup viewGroupD = d(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupD2 = d(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupD3 = d(viewFindViewById9, viewFindViewById6);
        p(viewGroupD2);
        q(viewGroupD3);
        o(viewGroupD);
        boolean z = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z2 = (viewGroupD == null || viewGroupD.getVisibility() == 8) ? 0 : 1;
        boolean z3 = (viewGroupD3 == null || viewGroupD3.getVisibility() == 8) ? false : true;
        if (!z3 && viewGroupD2 != null && (viewFindViewById2 = viewGroupD2.findViewById(android.support.v7.a.a.f.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z2 != 0) {
            NestedScrollView nestedScrollView = this.Ud;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.TJ == null && this.TK == null) ? null : viewGroupD.findViewById(android.support.v7.a.a.f.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupD2 != null && (viewFindViewById = viewGroupD2.findViewById(android.support.v7.a.a.f.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.TK;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).setHasDecor(z2, z3);
        }
        if (!z) {
            View view = this.TK;
            if (view == null) {
                view = this.Ud;
            }
            if (view != null) {
                a(viewGroupD2, view, z2 | (z3 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.TK;
        if (listView2 == null || (listAdapter = this.EZ) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i = this.Uh;
        if (i > -1) {
            listView2.setItemChecked(i, true);
            listView2.setSelection(i);
        }
    }

    private void a(ViewGroup viewGroup, View view, int i, int i2) {
        final View viewFindViewById = this.TH.findViewById(android.support.v7.a.a.f.scrollIndicatorUp);
        View viewFindViewById2 = this.TH.findViewById(android.support.v7.a.a.f.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            t.i(view, i, i2);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        final View view2 = null;
        if (viewFindViewById != null && (i & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 == null || (i & 2) != 0) {
            view2 = viewFindViewById2;
        } else {
            viewGroup.removeView(viewFindViewById2);
        }
        if (viewFindViewById == null && view2 == null) {
            return;
        }
        if (this.TJ != null) {
            this.Ud.setOnScrollChangeListener(new NestedScrollView.b() { // from class: android.support.v7.app.AlertController.2
                @Override // android.support.v4.widget.NestedScrollView.b
                public void a(NestedScrollView nestedScrollView, int i3, int i4, int i5, int i6) {
                    AlertController.a(nestedScrollView, viewFindViewById, view2);
                }
            });
            this.Ud.post(new Runnable() { // from class: android.support.v7.app.AlertController.3
                @Override // java.lang.Runnable
                public void run() {
                    AlertController.a(AlertController.this.Ud, viewFindViewById, view2);
                }
            });
            return;
        }
        ListView listView = this.TK;
        if (listView != null) {
            listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: android.support.v7.app.AlertController.4
                @Override // android.widget.AbsListView.OnScrollListener
                public void onScrollStateChanged(AbsListView absListView, int i3) {
                }

                @Override // android.widget.AbsListView.OnScrollListener
                public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
                    AlertController.a(absListView, viewFindViewById, view2);
                }
            });
            this.TK.post(new Runnable() { // from class: android.support.v7.app.AlertController.5
                @Override // java.lang.Runnable
                public void run() {
                    AlertController.a(AlertController.this.TK, viewFindViewById, view2);
                }
            });
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (view2 != null) {
            viewGroup.removeView(view2);
        }
    }

    private void n(ViewGroup viewGroup) {
        View viewInflate = this.mV;
        if (viewInflate == null) {
            viewInflate = this.TL != 0 ? LayoutInflater.from(this.mContext).inflate(this.TL, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !bt(viewInflate)) {
            this.TH.setFlags(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT, WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) this.TH.findViewById(android.support.v7.a.a.f.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (this.TQ) {
                frameLayout.setPadding(this.TM, this.TN, this.TO, this.TP);
            }
            if (this.TK != null) {
                ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams()).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void o(ViewGroup viewGroup) {
        if (this.Ug != null) {
            viewGroup.addView(this.Ug, 0, new ViewGroup.LayoutParams(-1, -2));
            this.TH.findViewById(android.support.v7.a.a.f.title_template).setVisibility(8);
            return;
        }
        this.sB = (ImageView) this.TH.findViewById(R.id.icon);
        if ((!TextUtils.isEmpty(this.mTitle)) && this.Uo) {
            this.Uf = (TextView) this.TH.findViewById(android.support.v7.a.a.f.alertTitle);
            this.Uf.setText(this.mTitle);
            int i = this.Ue;
            if (i != 0) {
                this.sB.setImageResource(i);
                return;
            }
            Drawable drawable = this.rt;
            if (drawable != null) {
                this.sB.setImageDrawable(drawable);
                return;
            } else {
                this.Uf.setPadding(this.sB.getPaddingLeft(), this.sB.getPaddingTop(), this.sB.getPaddingRight(), this.sB.getPaddingBottom());
                this.sB.setVisibility(8);
                return;
            }
        }
        this.TH.findViewById(android.support.v7.a.a.f.title_template).setVisibility(8);
        this.sB.setVisibility(8);
        viewGroup.setVisibility(8);
    }

    private void p(ViewGroup viewGroup) {
        this.Ud = (NestedScrollView) this.TH.findViewById(android.support.v7.a.a.f.scrollView);
        this.Ud.setFocusable(false);
        this.Ud.setNestedScrollingEnabled(false);
        this.lr = (TextView) viewGroup.findViewById(R.id.message);
        TextView textView = this.lr;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.TJ;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.Ud.removeView(this.lr);
        if (this.TK != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.Ud.getParent();
            int iIndexOfChild = viewGroup2.indexOfChild(this.Ud);
            viewGroup2.removeViewAt(iIndexOfChild);
            viewGroup2.addView(this.TK, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        viewGroup.setVisibility(8);
    }

    static void a(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private void q(ViewGroup viewGroup) {
        int i;
        this.TR = (Button) viewGroup.findViewById(R.id.button1);
        this.TR.setOnClickListener(this.Uq);
        if (TextUtils.isEmpty(this.TS) && this.TU == null) {
            this.TR.setVisibility(8);
            i = 0;
        } else {
            this.TR.setText(this.TS);
            Drawable drawable = this.TU;
            if (drawable != null) {
                int i2 = this.TI;
                drawable.setBounds(0, 0, i2, i2);
                this.TR.setCompoundDrawables(this.TU, null, null, null);
            }
            this.TR.setVisibility(0);
            i = 1;
        }
        this.TV = (Button) viewGroup.findViewById(R.id.button2);
        this.TV.setOnClickListener(this.Uq);
        if (TextUtils.isEmpty(this.TW) && this.TY == null) {
            this.TV.setVisibility(8);
        } else {
            this.TV.setText(this.TW);
            Drawable drawable2 = this.TY;
            if (drawable2 != null) {
                int i3 = this.TI;
                drawable2.setBounds(0, 0, i3, i3);
                this.TV.setCompoundDrawables(this.TY, null, null, null);
            }
            this.TV.setVisibility(0);
            i |= 2;
        }
        this.TZ = (Button) viewGroup.findViewById(R.id.button3);
        this.TZ.setOnClickListener(this.Uq);
        if (TextUtils.isEmpty(this.Ua) && this.Uc == null) {
            this.TZ.setVisibility(8);
        } else {
            this.TZ.setText(this.Ua);
            Drawable drawable3 = this.TU;
            if (drawable3 != null) {
                int i4 = this.TI;
                drawable3.setBounds(0, 0, i4, i4);
                this.TR.setCompoundDrawables(this.TU, null, null, null);
            }
            this.TZ.setVisibility(0);
            i |= 4;
        }
        if (P(this.mContext)) {
            if (i == 1) {
                a(this.TR);
            } else if (i == 2) {
                a(this.TV);
            } else if (i == 4) {
                a(this.TZ);
            }
        }
        if (i != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void a(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public static class RecycleListView extends ListView {
        private final int UY;
        private final int UZ;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.RecycleListView);
            this.UZ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(android.support.v7.a.a.j.RecycleListView_paddingBottomNoButtons, -1);
            this.UY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(android.support.v7.a.a.j.RecycleListView_paddingTopNoTitle, -1);
        }

        public void setHasDecor(boolean z, boolean z2) {
            if (z2 && z) {
                return;
            }
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.UY, getPaddingRight(), z2 ? getPaddingBottom() : this.UZ);
        }
    }

    public static class a {
        public ListAdapter EZ;
        public Cursor Ql;
        public final LayoutInflater RR;
        public CharSequence TJ;
        public int TL;
        public int TM;
        public int TN;
        public int TO;
        public int TP;
        public DialogInterface.OnClickListener UA;
        public CharSequence UB;
        public Drawable UC;
        public DialogInterface.OnClickListener UD;
        public DialogInterface.OnCancelListener UE;
        public DialogInterface.OnDismissListener UF;
        public DialogInterface.OnKeyListener UG;
        public CharSequence[] UH;
        public DialogInterface.OnClickListener UI;
        public boolean[] UJ;
        public boolean UK;
        public boolean UL;
        public DialogInterface.OnMultiChoiceClickListener UM;
        public String UN;
        public String UO;
        public AdapterView.OnItemSelectedListener UP;
        public InterfaceC0029a UQ;
        public View Ug;
        public CharSequence Uv;
        public Drawable Uw;
        public DialogInterface.OnClickListener Ux;
        public CharSequence Uy;
        public Drawable Uz;
        public final Context mContext;
        public CharSequence mTitle;
        public View mV;
        public Drawable rt;
        public int Ue = 0;
        public int Uu = 0;
        public boolean TQ = false;
        public int Uh = -1;
        public boolean UR = true;
        public boolean mY = true;

        /* JADX INFO: renamed from: android.support.v7.app.AlertController$a$a, reason: collision with other inner class name */
        public interface InterfaceC0029a {
            void b(ListView listView);
        }

        public a(Context context) {
            this.mContext = context;
            this.RR = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void a(AlertController alertController) {
            View view = this.Ug;
            if (view != null) {
                alertController.setCustomTitle(view);
            } else {
                CharSequence charSequence = this.mTitle;
                if (charSequence != null) {
                    alertController.setTitle(charSequence);
                }
                Drawable drawable = this.rt;
                if (drawable != null) {
                    alertController.setIcon(drawable);
                }
                int i = this.Ue;
                if (i != 0) {
                    alertController.setIcon(i);
                }
                int i2 = this.Uu;
                if (i2 != 0) {
                    alertController.setIcon(alertController.cK(i2));
                }
            }
            CharSequence charSequence2 = this.TJ;
            if (charSequence2 != null) {
                alertController.setMessage(charSequence2);
            }
            if (this.Uv != null || this.Uw != null) {
                alertController.a(-1, this.Uv, this.Ux, null, this.Uw);
            }
            if (this.Uy != null || this.Uz != null) {
                alertController.a(-2, this.Uy, this.UA, null, this.Uz);
            }
            if (this.UB != null || this.UC != null) {
                alertController.a(-3, this.UB, this.UD, null, this.UC);
            }
            if (this.UH != null || this.Ql != null || this.EZ != null) {
                b(alertController);
            }
            View view2 = this.mV;
            if (view2 != null) {
                if (this.TQ) {
                    alertController.setView(view2, this.TM, this.TN, this.TO, this.TP);
                    return;
                } else {
                    alertController.setView(view2);
                    return;
                }
            }
            int i3 = this.TL;
            if (i3 != 0) {
                alertController.cJ(i3);
            }
        }

        private void b(final AlertController alertController) {
            int i;
            ListAdapter cVar;
            final RecycleListView recycleListView = (RecycleListView) this.RR.inflate(alertController.Uk, (ViewGroup) null);
            if (this.UK) {
                Cursor cursor = this.Ql;
                if (cursor == null) {
                    cVar = new ArrayAdapter<CharSequence>(this.mContext, alertController.Ul, R.id.text1, this.UH) { // from class: android.support.v7.app.AlertController.a.1
                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i2, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i2, view, viewGroup);
                            if (a.this.UJ != null && a.this.UJ[i2]) {
                                recycleListView.setItemChecked(i2, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    cVar = new CursorAdapter(this.mContext, cursor, false) { // from class: android.support.v7.app.AlertController.a.2
                        private final int UU;
                        private final int UV;

                        {
                            Cursor cursor2 = getCursor();
                            this.UU = cursor2.getColumnIndexOrThrow(a.this.UN);
                            this.UV = cursor2.getColumnIndexOrThrow(a.this.UO);
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor2) {
                            ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor2.getString(this.UU));
                            recycleListView.setItemChecked(cursor2.getPosition(), cursor2.getInt(this.UV) == 1);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor2, ViewGroup viewGroup) {
                            return a.this.RR.inflate(alertController.Ul, viewGroup, false);
                        }
                    };
                }
            } else {
                if (this.UL) {
                    i = alertController.Um;
                } else {
                    i = alertController.Un;
                }
                Cursor cursor2 = this.Ql;
                if (cursor2 != null) {
                    cVar = new SimpleCursorAdapter(this.mContext, i, cursor2, new String[]{this.UN}, new int[]{R.id.text1});
                } else {
                    cVar = this.EZ;
                    if (cVar == null) {
                        cVar = new c(this.mContext, i, R.id.text1, this.UH);
                    }
                }
            }
            InterfaceC0029a interfaceC0029a = this.UQ;
            if (interfaceC0029a != null) {
                interfaceC0029a.b(recycleListView);
            }
            alertController.EZ = cVar;
            alertController.Uh = this.Uh;
            if (this.UI != null) {
                recycleListView.setOnItemClickListener(new AnonymousClass3(alertController));
            } else if (this.UM != null) {
                recycleListView.setOnItemClickListener(new AnonymousClass4(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.UP;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.UL) {
                recycleListView.setChoiceMode(1);
            } else if (this.UK) {
                recycleListView.setChoiceMode(2);
            }
            alertController.TK = recycleListView;
        }

        /* JADX INFO: renamed from: android.support.v7.app.AlertController$a$3, reason: invalid class name */
        class AnonymousClass3 implements AdapterView.OnItemClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ AlertController UW;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("AlertController.java", AnonymousClass3.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.app.AlertController$AlertParams$3", "android.widget.AdapterView:android.view.View:int:long", "parent:v:position:id", "", "void"), 1067);
            }

            AnonymousClass3(AlertController alertController) {
                this.UW = alertController;
            }

            static final void a(AnonymousClass3 anonymousClass3, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
                a.this.UI.onClick(anonymousClass3.UW.TG, i);
                if (a.this.UL) {
                    return;
                }
                anonymousClass3.UW.TG.dismiss();
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
                PluginAgent.aspectOf().onItemLick(aVarA);
                com.ximalaya.a.f.Hn().c(new android.support.v7.app.b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        /* JADX INFO: renamed from: android.support.v7.app.AlertController$a$4, reason: invalid class name */
        class AnonymousClass4 implements AdapterView.OnItemClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ RecycleListView US;
            final /* synthetic */ AlertController UW;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("AlertController.java", AnonymousClass4.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.app.AlertController$AlertParams$4", "android.widget.AdapterView:android.view.View:int:long", "parent:v:position:id", "", "void"), 1077);
            }

            AnonymousClass4(RecycleListView recycleListView, AlertController alertController) {
                this.US = recycleListView;
                this.UW = alertController;
            }

            static final void a(AnonymousClass4 anonymousClass4, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
                if (a.this.UJ != null) {
                    a.this.UJ[i] = anonymousClass4.US.isItemChecked(i);
                }
                a.this.UM.onClick(anonymousClass4.UW.TG, i, anonymousClass4.US.isItemChecked(i));
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
                PluginAgent.aspectOf().onItemLick(aVarA);
                com.ximalaya.a.f.Hn().c(new android.support.v7.app.c(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
            }
        }
    }

    private static class c extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public c(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }
    }
}
