package android.support.v7.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v4.widget.CursorAdapter;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements android.support.v7.view.c {
    static final a apF = new a();
    private final AdapterView.OnItemSelectedListener UP;
    final SearchAutoComplete aoP;
    private final View aoQ;
    private final View aoR;
    private final View aoS;
    final ImageView aoT;
    final ImageView aoU;
    final ImageView aoV;
    final ImageView aoW;
    private final View aoX;
    private e aoY;
    private Rect aoZ;
    private CharSequence apA;
    private boolean apB;
    private int apC;
    SearchableInfo apD;
    private Bundle apE;
    private final Runnable apG;
    private Runnable apH;
    private final WeakHashMap<String, Drawable.ConstantState> apI;
    View.OnKeyListener apJ;
    private final TextView.OnEditorActionListener apK;
    private TextWatcher apL;
    private Rect apa;
    private int[] apb;
    private int[] apc;
    private final ImageView apd;
    private final Drawable ape;
    private final int apf;
    private final int apg;
    private final Intent aph;
    private final Intent apj;
    private final CharSequence apl;
    private c apm;
    private b apn;
    View.OnFocusChangeListener apo;
    private d app;
    private View.OnClickListener apq;
    private boolean apr;
    private boolean aps;
    CursorAdapter apt;
    private boolean apu;
    private CharSequence apv;
    private boolean apw;
    private boolean apx;
    private boolean apy;
    private CharSequence apz;
    private int cD;
    private final View.OnClickListener kr;
    private final AdapterView.OnItemClickListener mOnItemClickListener;

    public interface b {
        boolean onClose();
    }

    public interface c {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public interface d {
        boolean onSuggestionClick(int i);

        boolean onSuggestionSelect(int i);
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aoZ = new Rect();
        this.apa = new Rect();
        this.apb = new int[2];
        this.apc = new int[2];
        this.apG = new Runnable() { // from class: android.support.v7.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.qb();
            }
        };
        this.apH = new Runnable() { // from class: android.support.v7.widget.SearchView.3
            @Override // java.lang.Runnable
            public void run() {
                if (SearchView.this.apt == null || !(SearchView.this.apt instanceof ax)) {
                    return;
                }
                SearchView.this.apt.changeCursor(null);
            }
        };
        this.apI = new WeakHashMap<>();
        this.kr = new AnonymousClass6();
        this.apJ = new View.OnKeyListener() { // from class: android.support.v7.widget.SearchView.7
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (SearchView.this.apD == null) {
                    return false;
                }
                if (SearchView.this.aoP.isPopupShowing() && SearchView.this.aoP.getListSelection() != -1) {
                    return SearchView.this.a(view, i2, keyEvent);
                }
                if (SearchView.this.aoP.isEmpty() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i2 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView = SearchView.this;
                searchView.b(0, null, searchView.aoP.getText().toString());
                return true;
            }
        };
        this.apK = new TextView.OnEditorActionListener() { // from class: android.support.v7.widget.SearchView.8
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                SearchView.this.qe();
                return true;
            }
        };
        this.mOnItemClickListener = new AnonymousClass9();
        this.UP = new AdapterView.OnItemSelectedListener() { // from class: android.support.v7.widget.SearchView.10
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                SearchView.this.eo(i2);
            }
        };
        this.apL = new TextWatcher() { // from class: android.support.v7.widget.SearchView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                SearchView.this.u(charSequence);
            }
        };
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.SearchView, i, 0);
        LayoutInflater.from(context).inflate(beVarA.getResourceId(android.support.v7.a.a.j.SearchView_layout, android.support.v7.a.a.g.abc_search_view), (ViewGroup) this, true);
        this.aoP = (SearchAutoComplete) findViewById(android.support.v7.a.a.f.search_src_text);
        this.aoP.setSearchView(this);
        this.aoQ = findViewById(android.support.v7.a.a.f.search_edit_frame);
        this.aoR = findViewById(android.support.v7.a.a.f.search_plate);
        this.aoS = findViewById(android.support.v7.a.a.f.submit_area);
        this.aoT = (ImageView) findViewById(android.support.v7.a.a.f.search_button);
        this.aoU = (ImageView) findViewById(android.support.v7.a.a.f.search_go_btn);
        this.aoV = (ImageView) findViewById(android.support.v7.a.a.f.search_close_btn);
        this.aoW = (ImageView) findViewById(android.support.v7.a.a.f.search_voice_btn);
        this.apd = (ImageView) findViewById(android.support.v7.a.a.f.search_mag_icon);
        android.support.v4.view.t.setBackground(this.aoR, beVarA.getDrawable(android.support.v7.a.a.j.SearchView_queryBackground));
        android.support.v4.view.t.setBackground(this.aoS, beVarA.getDrawable(android.support.v7.a.a.j.SearchView_submitBackground));
        this.aoT.setImageDrawable(beVarA.getDrawable(android.support.v7.a.a.j.SearchView_searchIcon));
        this.aoU.setImageDrawable(beVarA.getDrawable(android.support.v7.a.a.j.SearchView_goIcon));
        this.aoV.setImageDrawable(beVarA.getDrawable(android.support.v7.a.a.j.SearchView_closeIcon));
        this.aoW.setImageDrawable(beVarA.getDrawable(android.support.v7.a.a.j.SearchView_voiceIcon));
        this.apd.setImageDrawable(beVarA.getDrawable(android.support.v7.a.a.j.SearchView_searchIcon));
        this.ape = beVarA.getDrawable(android.support.v7.a.a.j.SearchView_searchHintIcon);
        bi.a(this.aoT, getResources().getString(android.support.v7.a.a.h.abc_searchview_description_search));
        this.apf = beVarA.getResourceId(android.support.v7.a.a.j.SearchView_suggestionRowLayout, android.support.v7.a.a.g.abc_search_dropdown_item_icons_2line);
        this.apg = beVarA.getResourceId(android.support.v7.a.a.j.SearchView_commitIcon, 0);
        this.aoT.setOnClickListener(this.kr);
        this.aoV.setOnClickListener(this.kr);
        this.aoU.setOnClickListener(this.kr);
        this.aoW.setOnClickListener(this.kr);
        this.aoP.setOnClickListener(this.kr);
        this.aoP.addTextChangedListener(this.apL);
        this.aoP.setOnEditorActionListener(this.apK);
        this.aoP.setOnItemClickListener(this.mOnItemClickListener);
        this.aoP.setOnItemSelectedListener(this.UP);
        this.aoP.setOnKeyListener(this.apJ);
        this.aoP.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: android.support.v7.widget.SearchView.4
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (SearchView.this.apo != null) {
                    SearchView.this.apo.onFocusChange(SearchView.this, z);
                }
            }
        });
        setIconifiedByDefault(beVarA.getBoolean(android.support.v7.a.a.j.SearchView_iconifiedByDefault, true));
        int dimensionPixelSize = beVarA.getDimensionPixelSize(android.support.v7.a.a.j.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.apl = beVarA.getText(android.support.v7.a.a.j.SearchView_defaultQueryHint);
        this.apv = beVarA.getText(android.support.v7.a.a.j.SearchView_queryHint);
        int i2 = beVarA.getInt(android.support.v7.a.a.j.SearchView_android_imeOptions, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = beVarA.getInt(android.support.v7.a.a.j.SearchView_android_inputType, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(beVarA.getBoolean(android.support.v7.a.a.j.SearchView_android_focusable, true));
        beVarA.recycle();
        this.aph = new Intent("android.speech.action.WEB_SEARCH");
        this.aph.addFlags(268435456);
        this.aph.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.apj = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.apj.addFlags(268435456);
        this.aoX = findViewById(this.aoP.getDropDownAnchor());
        View view = this.aoX;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: android.support.v7.widget.SearchView.5
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    SearchView.this.qk();
                }
            });
        }
        aJ(this.apr);
        qc();
    }

    int getSuggestionRowLayout() {
        return this.apf;
    }

    int getSuggestionCommitIconResId() {
        return this.apg;
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.apD = searchableInfo;
        if (this.apD != null) {
            qd();
            qc();
        }
        this.apy = pW();
        if (this.apy) {
            this.aoP.setPrivateImeOptions("nm");
        }
        aJ(isIconified());
    }

    public void setAppSearchData(Bundle bundle) {
        this.apE = bundle;
    }

    public void setImeOptions(int i) {
        this.aoP.setImeOptions(i);
    }

    public int getImeOptions() {
        return this.aoP.getImeOptions();
    }

    public void setInputType(int i) {
        this.aoP.setInputType(i);
    }

    public int getInputType() {
        return this.aoP.getInputType();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.apx || !isFocusable()) {
            return false;
        }
        if (!isIconified()) {
            boolean zRequestFocus = this.aoP.requestFocus(i, rect);
            if (zRequestFocus) {
                aJ(false);
            }
            return zRequestFocus;
        }
        return super.requestFocus(i, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.apx = true;
        super.clearFocus();
        this.aoP.clearFocus();
        this.aoP.setImeVisibility(false);
        this.apx = false;
    }

    public void setOnQueryTextListener(c cVar) {
        this.apm = cVar;
    }

    public void setOnCloseListener(b bVar) {
        this.apn = bVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.apo = onFocusChangeListener;
    }

    public void setOnSuggestionListener(d dVar) {
        this.app = dVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.apq = onClickListener;
    }

    public CharSequence getQuery() {
        return this.aoP.getText();
    }

    public void setQuery(CharSequence charSequence, boolean z) {
        this.aoP.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.aoP;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.apA = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        qe();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.apv = charSequence;
        qc();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.apv;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.apD;
        if (searchableInfo != null && searchableInfo.getHintId() != 0) {
            return getContext().getText(this.apD.getHintId());
        }
        return this.apl;
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.apr == z) {
            return;
        }
        this.apr = z;
        aJ(z);
        qc();
    }

    public void setIconified(boolean z) {
        if (z) {
            qg();
        } else {
            qh();
        }
    }

    public boolean isIconified() {
        return this.aps;
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.apu = z;
        aJ(isIconified());
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.apw = z;
        CursorAdapter cursorAdapter = this.apt;
        if (cursorAdapter instanceof ax) {
            ((ax) cursorAdapter).eR(z ? 2 : 1);
        }
    }

    public void setSuggestionsAdapter(CursorAdapter cursorAdapter) {
        this.apt = cursorAdapter;
        this.aoP.setAdapter(this.apt);
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.apt;
    }

    public void setMaxWidth(int i) {
        this.cD = i;
        requestLayout();
    }

    public int getMaxWidth() {
        return this.cD;
    }

    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        if (isIconified()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.cD;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.cD;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.cD) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            j(this.aoP, this.aoZ);
            this.apa.set(this.aoZ.left, 0, this.aoZ.right, i4 - i2);
            e eVar = this.aoY;
            if (eVar == null) {
                this.aoY = new e(this.apa, this.aoZ, this.aoP);
                setTouchDelegate(this.aoY);
            } else {
                eVar.a(this.apa, this.aoZ);
            }
        }
    }

    private void j(View view, Rect rect) {
        view.getLocationInWindow(this.apb);
        getLocationInWindow(this.apc);
        int[] iArr = this.apb;
        int i = iArr[1];
        int[] iArr2 = this.apc;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(android.support.v7.a.a.d.abc_search_view_preferred_width);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(android.support.v7.a.a.d.abc_search_view_preferred_height);
    }

    private void aJ(boolean z) {
        this.aps = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean z2 = !TextUtils.isEmpty(this.aoP.getText());
        this.aoT.setVisibility(i2);
        aK(z2);
        this.aoQ.setVisibility(z ? 8 : 0);
        if (this.apd.getDrawable() != null && !this.apr) {
            i = 0;
        }
        this.apd.setVisibility(i);
        pZ();
        aL(z2 ? false : true);
        pY();
    }

    private boolean pW() {
        SearchableInfo searchableInfo = this.apD;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = null;
            if (this.apD.getVoiceSearchLaunchWebSearch()) {
                intent = this.aph;
            } else if (this.apD.getVoiceSearchLaunchRecognizer()) {
                intent = this.apj;
            }
            return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        return false;
    }

    private boolean pX() {
        return (this.apu || this.apy) && !isIconified();
    }

    private void aK(boolean z) {
        this.aoU.setVisibility((this.apu && pX() && hasFocus() && (z || !this.apy)) ? 0 : 8);
    }

    private void pY() {
        this.aoS.setVisibility((pX() && (this.aoU.getVisibility() == 0 || this.aoW.getVisibility() == 0)) ? 0 : 8);
    }

    private void pZ() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.aoP.getText());
        if (!z2 && (!this.apr || this.apB)) {
            z = false;
        }
        this.aoV.setVisibility(z ? 0 : 8);
        Drawable drawable = this.aoV.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ENABLED_STATE_SET : EMPTY_STATE_SET);
        }
    }

    private void qa() {
        post(this.apG);
    }

    void qb() {
        int[] iArr = this.aoP.hasFocus() ? FOCUSED_STATE_SET : EMPTY_STATE_SET;
        Drawable background = this.aoR.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.aoS.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.apG);
        post(this.apH);
        super.onDetachedFromWindow();
    }

    void s(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: android.support.v7.widget.SearchView$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SearchView.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.SearchView$5", "android.view.View", "v", "", "void"), 977);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            if (view == SearchView.this.aoT) {
                SearchView.this.qh();
                return;
            }
            if (view == SearchView.this.aoV) {
                SearchView.this.qg();
                return;
            }
            if (view == SearchView.this.aoU) {
                SearchView.this.qe();
            } else if (view == SearchView.this.aoW) {
                SearchView.this.qi();
            } else if (view == SearchView.this.aoP) {
                SearchView.this.ql();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new au(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    boolean a(View view, int i, KeyEvent keyEvent) {
        if (this.apD != null && this.apt != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return e(this.aoP.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.aoP.setSelection(i == 21 ? 0 : this.aoP.length());
                this.aoP.setListSelection(0);
                this.aoP.clearListSelection();
                apF.a(this.aoP, true);
                return true;
            }
            if (i != 19 || this.aoP.getListSelection() == 0) {
                return false;
            }
        }
        return false;
    }

    private CharSequence t(CharSequence charSequence) {
        if (!this.apr || this.ape == null) {
            return charSequence;
        }
        double textSize = this.aoP.getTextSize();
        Double.isNaN(textSize);
        int i = (int) (textSize * 1.25d);
        this.ape.setBounds(0, 0, i, i);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.ape), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private void qc() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.aoP;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(t(queryHint));
    }

    private void qd() {
        this.aoP.setThreshold(this.apD.getSuggestThreshold());
        this.aoP.setImeOptions(this.apD.getImeOptions());
        int inputType = this.apD.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.apD.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.aoP.setInputType(inputType);
        CursorAdapter cursorAdapter = this.apt;
        if (cursorAdapter != null) {
            cursorAdapter.changeCursor(null);
        }
        if (this.apD.getSuggestAuthority() != null) {
            this.apt = new ax(getContext(), this, this.apD, this.apI);
            this.aoP.setAdapter(this.apt);
            ((ax) this.apt).eR(this.apw ? 2 : 1);
        }
    }

    private void aL(boolean z) {
        int i;
        if (this.apy && !isIconified() && z) {
            i = 0;
            this.aoU.setVisibility(8);
        } else {
            i = 8;
        }
        this.aoW.setVisibility(i);
    }

    void u(CharSequence charSequence) {
        Editable text = this.aoP.getText();
        this.apA = text;
        boolean z = !TextUtils.isEmpty(text);
        aK(z);
        aL(z ? false : true);
        pZ();
        pY();
        if (this.apm != null && !TextUtils.equals(charSequence, this.apz)) {
            this.apm.onQueryTextChange(charSequence.toString());
        }
        this.apz = charSequence.toString();
    }

    void qe() {
        Editable text = this.aoP.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        c cVar = this.apm;
        if (cVar == null || !cVar.onQueryTextSubmit(text.toString())) {
            if (this.apD != null) {
                b(0, null, text.toString());
            }
            this.aoP.setImeVisibility(false);
            qf();
        }
    }

    private void qf() {
        this.aoP.dismissDropDown();
    }

    void qg() {
        if (TextUtils.isEmpty(this.aoP.getText())) {
            if (this.apr) {
                b bVar = this.apn;
                if (bVar == null || !bVar.onClose()) {
                    clearFocus();
                    aJ(true);
                    return;
                }
                return;
            }
            return;
        }
        this.aoP.setText("");
        this.aoP.requestFocus();
        this.aoP.setImeVisibility(true);
    }

    void qh() {
        aJ(false);
        this.aoP.requestFocus();
        this.aoP.setImeVisibility(true);
        View.OnClickListener onClickListener = this.apq;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void qi() {
        SearchableInfo searchableInfo = this.apD;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(a(this.aph, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(b(this.apj, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    void qj() {
        aJ(isIconified());
        qa();
        if (this.aoP.hasFocus()) {
            ql();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        qa();
    }

    @Override // android.support.v7.view.c
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        aJ(true);
        this.aoP.setImeOptions(this.apC);
        this.apB = false;
    }

    @Override // android.support.v7.view.c
    public void onActionViewExpanded() {
        if (this.apB) {
            return;
        }
        this.apB = true;
        this.apC = this.aoP.getImeOptions();
        this.aoP.setImeOptions(this.apC | 33554432);
        this.aoP.setText("");
        setIconified(false);
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v7.widget.SearchView.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eq, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean apQ;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.apQ = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.apQ));
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.apQ + "}";
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.apQ = isIconified();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        aJ(savedState.apQ);
        requestLayout();
    }

    void qk() {
        int i;
        if (this.aoX.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.aoR.getPaddingLeft();
            Rect rect = new Rect();
            boolean zCN = bo.cN(this);
            int dimensionPixelSize = this.apr ? resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_dropdownitem_text_padding_left) : 0;
            this.aoP.getDropDownBackground().getPadding(rect);
            if (zCN) {
                i = -rect.left;
            } else {
                i = paddingLeft - (rect.left + dimensionPixelSize);
            }
            this.aoP.setDropDownHorizontalOffset(i);
            this.aoP.setDropDownWidth((((this.aoX.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    boolean e(int i, int i2, String str) {
        d dVar = this.app;
        if (dVar != null && dVar.onSuggestionClick(i)) {
            return false;
        }
        f(i, 0, null);
        this.aoP.setImeVisibility(false);
        qf();
        return true;
    }

    boolean eo(int i) {
        d dVar = this.app;
        if (dVar != null && dVar.onSuggestionSelect(i)) {
            return false;
        }
        ep(i);
        return true;
    }

    /* JADX INFO: renamed from: android.support.v7.widget.SearchView$9, reason: invalid class name */
    class AnonymousClass9 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SearchView.java", AnonymousClass9.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v7.widget.SearchView$8", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 1413);
        }

        AnonymousClass9() {
        }

        static final void a(AnonymousClass9 anonymousClass9, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            SearchView.this.e(i, 0, null);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new av(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void ep(int i) {
        Editable text = this.aoP.getText();
        Cursor cursor = this.apt.getCursor();
        if (cursor == null) {
            return;
        }
        if (cursor.moveToPosition(i)) {
            CharSequence charSequenceConvertToString = this.apt.convertToString(cursor);
            if (charSequenceConvertToString != null) {
                setQuery(charSequenceConvertToString);
                return;
            } else {
                setQuery(text);
                return;
            }
        }
        setQuery(text);
    }

    private boolean f(int i, int i2, String str) {
        Cursor cursor = this.apt.getCursor();
        if (cursor == null || !cursor.moveToPosition(i)) {
            return false;
        }
        i(a(cursor, i2, str));
        return true;
    }

    private void i(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e2) {
            Log.e("SearchView", "Failed launch activity: " + intent, e2);
        }
    }

    private void setQuery(CharSequence charSequence) {
        this.aoP.setText(charSequence);
        this.aoP.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void b(int i, String str, String str2) {
        getContext().startActivity(a("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    private Intent a(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.apA);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.apE;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.apD.getSearchActivity());
        return intent;
    }

    private Intent a(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private Intent b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.apE;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent a(Cursor cursor, int i, String str) {
        int position;
        String strA;
        try {
            String strA2 = ax.a(cursor, "suggest_intent_action");
            if (strA2 == null) {
                strA2 = this.apD.getSuggestIntentAction();
            }
            String str2 = strA2 == null ? "android.intent.action.SEARCH" : strA2;
            String strA3 = ax.a(cursor, "suggest_intent_data");
            if (strA3 == null) {
                strA3 = this.apD.getSuggestIntentData();
            }
            if (strA3 != null && (strA = ax.a(cursor, "suggest_intent_data_id")) != null) {
                strA3 = strA3 + "/" + Uri.encode(strA);
            }
            return a(str2, strA3 == null ? null : Uri.parse(strA3), ax.a(cursor, "suggest_intent_extra_data"), ax.a(cursor, "suggest_intent_query"), i, str);
        } catch (RuntimeException e2) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e2);
            return null;
        }
    }

    void ql() {
        apF.a(this.aoP);
        apF.b(this.aoP);
    }

    static boolean Z(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private static class e extends TouchDelegate {
        private final View apW;
        private final Rect apX;
        private final Rect apY;
        private final Rect apZ;
        private final int aqa;
        private boolean aqb;

        public e(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.aqa = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.apX = new Rect();
            this.apZ = new Rect();
            this.apY = new Rect();
            a(rect, rect2);
            this.apW = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.apX.set(rect);
            this.apZ.set(rect);
            Rect rect3 = this.apZ;
            int i = this.aqa;
            rect3.inset(-i, -i);
            this.apY.set(rect2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:14:0x0033  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            boolean z2 = true;
            switch (motionEvent.getAction()) {
                case 0:
                    if (!this.apX.contains(x, y)) {
                        z = false;
                    } else {
                        this.aqb = true;
                        z = true;
                    }
                    break;
                case 1:
                case 2:
                    z = this.aqb;
                    if (z && !this.apZ.contains(x, y)) {
                        z2 = false;
                    }
                    break;
                case 3:
                    z = this.aqb;
                    this.aqb = false;
                    break;
                default:
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            if (z2 && !this.apY.contains(x, y)) {
                motionEvent.setLocation(this.apW.getWidth() / 2, this.apW.getHeight() / 2);
            } else {
                motionEvent.setLocation(x - this.apY.left, y - this.apY.top);
            }
            return this.apW.dispatchTouchEvent(motionEvent);
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        private int apR;
        private SearchView apS;
        private boolean apT;
        final Runnable apU;

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, android.support.v7.a.a.C0028a.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.apU = new Runnable() { // from class: android.support.v7.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.qm();
                }
            };
            this.apR = getThreshold();
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        void setSearchView(SearchView searchView) {
            this.apS = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.apR = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isEmpty() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.apS.hasFocus() && getVisibility() == 0) {
                this.apT = true;
                if (SearchView.Z(getContext())) {
                    SearchView.apF.a(this, true);
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.apS.qj();
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.apR <= 0 || super.enoughToFilter();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.apS.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i >= 600) {
                return 192;
            }
            if (i < 640 || i2 < 480) {
                return TbsListener.ErrorCode.STARTDOWNLOAD_1;
            }
            return 192;
        }

        @Override // android.support.v7.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.apT) {
                removeCallbacks(this.apU);
                post(this.apU);
            }
            return inputConnectionOnCreateInputConnection;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qm() {
            if (this.apT) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.apT = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.apT = false;
                removeCallbacks(this.apU);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (inputMethodManager.isActive(this)) {
                    this.apT = false;
                    removeCallbacks(this.apU);
                    inputMethodManager.showSoftInput(this, 0);
                    return;
                }
                this.apT = true;
            }
        }
    }

    private static class a {
        private Method apN;
        private Method apO;
        private Method apP;

        a() {
            try {
                this.apN = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.apN.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                this.apO = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.apO.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                this.apP = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.apP.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.apN;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            Method method = this.apO;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView, boolean z) {
            Method method = this.apP;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.valueOf(z));
                } catch (Exception unused) {
                }
            }
        }
    }
}
