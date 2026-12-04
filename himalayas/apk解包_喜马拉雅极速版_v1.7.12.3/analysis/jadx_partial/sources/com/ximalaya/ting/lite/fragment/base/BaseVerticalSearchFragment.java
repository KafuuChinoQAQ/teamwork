package com.ximalaya.ting.lite.fragment.base;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.b.m;
import com.ximalaya.ting.lite.b.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseVerticalSearchFragment<T, E> extends BaseSearchFragment<T> implements TextWatcher, View.OnClickListener, AdapterView.OnItemClickListener, TextView.OnEditorActionListener, com.ximalaya.ting.android.framework.view.refreshload.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    protected EditText deW;
    protected ImageView deX;
    protected TextView deY;
    protected ImageView deZ;
    protected RefreshLoadMoreListView dfa;
    protected HolderAdapter<E> dfb;
    protected String keyword;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseVerticalSearchFragment.java", BaseVerticalSearchFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 180);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment", "android.view.View", "v", "", "void"), 242);
    }

    protected void M(Bundle bundle) {
    }

    protected abstract void a(int i, View view, E e);

    public abstract HolderAdapter<E> atS();

    protected void atT() {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    protected void nc(String str) {
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected T nf(String str) {
        return null;
    }

    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public BaseVerticalSearchFragment() {
        super(true, null);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        if (getArguments() != null) {
            M(getArguments());
        }
        atR();
    }

    protected void atR() {
        this.deW = (EditText) findViewById(com.ximalaya.ting.android.c.a.c.search_search_et);
        this.deX = (ImageView) findViewById(com.ximalaya.ting.android.c.a.c.search_back_btn);
        this.deX.setOnClickListener(this);
        this.deZ = (ImageView) findViewById(com.ximalaya.ting.android.c.a.c.search_clear_search_text);
        this.deZ.setOnClickListener(this);
        this.deW.addTextChangedListener(new com.ximalaya.ting.lite.b.e(this));
        this.deW.setOnEditorActionListener(new com.ximalaya.ting.lite.b.i(this));
        this.deY = (TextView) findViewById(com.ximalaya.ting.android.c.a.c.search_search_cancle);
        this.deY.setOnClickListener(this);
        this.dfa = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.c.a.c.search_lv_in_search_content);
        this.dfa.setMode(PullToRefreshBase.Mode.DISABLED);
        this.dfa.setOnItemClickListener(new com.ximalaya.ting.lite.b.j(this));
        this.dfa.setOnRefreshLoadMoreListener(new m(this));
        this.dfb = atS();
        this.dfa.setAdapter(this.dfb);
        a(this.dfa);
    }

    protected void bw(final long j) {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment.1
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (BaseVerticalSearchFragment.this.deW != null) {
                    BaseVerticalSearchFragment.this.deW.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.fragment.base.BaseVerticalSearchFragment.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseVerticalSearchFragment.this.auu();
                        }
                    }, j);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.framework.view.refreshload.a
    public void onMore() {
        if (this.deG) {
            return;
        }
        this.deG = true;
        this.deE++;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dd(View view) {
        dP(view);
    }

    protected void dP(View view) {
        if (view != null && (view instanceof TextView)) {
            TextView textView = (TextView) view;
            textView.setTextSize(2, 15.0f);
            textView.setLineSpacing(0.0f, 1.2f);
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 40.0f);
            textView.setPadding(iD, 0, iD, 0);
            textView.setGravity(17);
            textView.setVisibility(0);
            if (!TextUtils.isEmpty(this.keyword)) {
                String str = this.keyword;
                if (str.length() > 16) {
                    str = str.substring(0, 16) + "...";
                }
                SpannableString spannableString = new SpannableString(nb(str));
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#666666"));
                AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(com.ximalaya.ting.android.framework.g.b.d(getContext(), 15.0f));
                spannableString.setSpan(foregroundColorSpan, 0, str.length() + 2, 18);
                spannableString.setSpan(absoluteSizeSpan, 0, str.length() + 2, 18);
                textView.setText(spannableString);
                return;
            }
            textView.setText(getString(com.ximalaya.ting.android.c.a.e.search_no_content_hint));
        }
    }

    protected String nb(String str) {
        return getString(com.ximalaya.ting.android.c.a.e.search_in_search_no_content_format, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void a(BaseVerticalSearchFragment baseVerticalSearchFragment, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
        int iF = i - r.f(baseVerticalSearchFragment.dfa);
        HolderAdapter<E> holderAdapter = baseVerticalSearchFragment.dfb;
        baseVerticalSearchFragment.a(iF, view, holderAdapter != null ? holderAdapter.getItem(iF) : null);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
        PluginAgent.aspectOf().onItemLick(aVarA);
        com.ximalaya.a.f.Hn().c(new f(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        bw(100L);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        bw(100L);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        aut();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            bw(100L);
        } else {
            aut();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        aut();
        return super.jE();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.c.a.d.search_fra_in_search;
    }

    protected void aut() {
        r.a(this, this.deW);
    }

    protected void auu() {
        r.b(this, this.deW);
    }

    protected void fQ(boolean z) {
        this.hasMore = z;
        RefreshLoadMoreListView refreshLoadMoreListView = this.dfa;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setHasMore(z);
        }
    }

    static final void a(BaseVerticalSearchFragment baseVerticalSearchFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.c.a.c.search_back_btn) {
                baseVerticalSearchFragment.auw();
            } else if (id == com.ximalaya.ting.android.c.a.c.search_search_cancle) {
                baseVerticalSearchFragment.aux();
            } else if (id == com.ximalaya.ting.android.c.a.c.search_clear_search_text) {
                baseVerticalSearchFragment.auv();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    protected void auv() {
        r.d(this.deW);
        a(BaseFragment.a.OK);
        auu();
    }

    protected void auw() {
        aut();
        finish();
    }

    protected void aux() {
        aut();
        finish();
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a M(int i, String str) {
        HolderAdapter<E> holderAdapter = this.dfb;
        if (holderAdapter != null) {
            holderAdapter.clear();
        }
        RefreshLoadMoreListView refreshLoadMoreListView = this.dfa;
        if (refreshLoadMoreListView != null) {
            refreshLoadMoreListView.setHasMore(false);
        }
        return super.M(i, str);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.length() == 0) {
            this.deE = 1;
            this.deD = 1;
            HolderAdapter<E> holderAdapter = this.dfb;
            if (holderAdapter != null) {
                holderAdapter.clear();
            }
            this.keyword = null;
            r.a(8, this.deZ);
            RefreshLoadMoreListView refreshLoadMoreListView = this.dfa;
            if (refreshLoadMoreListView != null) {
                refreshLoadMoreListView.setHasMore(false);
            }
            atT();
            return;
        }
        r.a(0, this.deZ);
        r.e(this.dfa);
        this.keyword = editable.toString();
        this.deE = 1;
        this.deD = 1;
        this.deF = true;
        nc(this.keyword);
    }
}
