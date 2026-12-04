package com.ximalaya.ting.lite.main.tab;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.ac;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.j;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.util.e.f;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.b.g;
import com.ximalaya.ting.lite.main.play.fragment.OneKeyPlayNewPlusFragment;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ListenRadioFragment extends BaseFragment2 implements i, com.ximalaya.ting.android.opensdk.player.service.c, g.a, com.ximalaya.ting.lite.main.radio.a.b {
    private RecyclerView dDV;
    private com.ximalaya.ting.lite.main.radio.a dDW;
    private com.ximalaya.ting.android.host.model.g.c dDX;
    private boolean isRefreshing;

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "ListenRadio";
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    public ListenRadioFragment() {
        super(true, null);
        this.dDX = null;
        this.isRefreshing = false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.aye().init(this.mContext);
        g.aye().a(this);
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
    }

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
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("随便听听");
        this.dDV = (RecyclerView) findViewById(com.ximalaya.ting.android.a.a.f.main_rv_radio_list);
        this.dDV.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        ac acVar = new ac(this.mContext, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(0, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 16.0f));
        acVar.setDrawable(gradientDrawable);
        this.dDV.a(acVar);
        this.dDW = new com.ximalaya.ting.lite.main.radio.a(this.mContext);
        this.dDV.setAdapter(this.dDW);
        this.dDW.a(this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).b(this);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (com.ximalaya.ting.android.host.manager.g.St().getBoolean("should_refresh_when_resume")) {
            com.ximalaya.ting.android.host.manager.g.St().j("should_refresh_when_resume", false);
            loadData();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(this);
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        a(BaseFragment.a.LOADING);
        new a(this).o(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.ximalaya.ting.android.host.model.g.c cVar) {
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.tab.ListenRadioFragment.1
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (ListenRadioFragment.this.IX()) {
                    com.ximalaya.ting.android.host.model.g.c cVar2 = cVar;
                    if (cVar2 == null || cVar2.data == null) {
                        ListenRadioFragment.this.a(BaseFragment.a.NETWOEKERROR);
                        return;
                    }
                    ListenRadioFragment.this.a(BaseFragment.a.OK);
                    ListenRadioFragment.this.dDW.aV(cVar.data);
                    ListenRadioFragment.this.dDW.notifyDataSetChanged();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aAX() {
        com.ximalaya.ting.lite.main.d.a.h(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.g.c>() { // from class: com.ximalaya.ting.lite.main.tab.ListenRadioFragment.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final com.ximalaya.ting.android.host.model.g.c cVar) {
                ListenRadioFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.tab.ListenRadioFragment.2.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (!ListenRadioFragment.this.IX()) {
                            ListenRadioFragment.this.isRefreshing = false;
                            return;
                        }
                        if (cVar == null) {
                            if (ListenRadioFragment.this.dDW == null || ListenRadioFragment.this.dDW.getItemCount() == 0) {
                                ListenRadioFragment.this.a(BaseFragment.a.NOCONTENT);
                            }
                            ListenRadioFragment.this.isRefreshing = false;
                            return;
                        }
                        if (m.fr(ListenRadioFragment.this.mContext).getBoolean("has_sort_channel", false)) {
                            if (ListenRadioFragment.this.a(ListenRadioFragment.this.dDX, cVar)) {
                                ListenRadioFragment.this.a(cVar);
                                ListenRadioFragment.this.b(cVar);
                            }
                        } else {
                            ListenRadioFragment.this.a(cVar);
                        }
                        ListenRadioFragment.this.a(BaseFragment.a.OK);
                        ListenRadioFragment.this.isRefreshing = false;
                    }
                });
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                ListenRadioFragment.this.isRefreshing = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.ximalaya.ting.android.host.model.g.c cVar) {
        if (cVar == null) {
            return;
        }
        m.fr(this.mContext).av("local_store_radio_channel_list", new Gson().toJson(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.ximalaya.ting.android.host.model.g.c cVar, com.ximalaya.ting.android.host.model.g.c cVar2) {
        boolean z;
        if (cVar2 == null) {
            return false;
        }
        if (cVar == null) {
            return true;
        }
        if (cVar2.data == null) {
            return false;
        }
        if (cVar.data == null || cVar.data.size() != cVar2.data.size()) {
            return true;
        }
        for (com.ximalaya.ting.android.host.model.g.b bVar : cVar2.data) {
            Iterator<com.ximalaya.ting.android.host.model.g.b> it = cVar.data.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (bVar.channelId == it.next().channelId) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_tab_listen_radio;
    }

    private void awm() {
        RecyclerView recyclerView;
        if (this.dDW == null || (recyclerView = this.dDV) == null || recyclerView.getScrollState() != 0) {
            return;
        }
        this.dDW.notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.lite.main.radio.a.b
    public void a(com.ximalaya.ting.android.host.model.g.b bVar, int i) {
        if (bVar == null) {
            return;
        }
        OneKeyPlayNewPlusFragment.a(this, bVar.channelId);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        awm();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        awm();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        awm();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        awm();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        awm();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        awm();
        return false;
    }

    @Override // com.ximalaya.ting.lite.main.b.g.a
    public void bK(long j) {
        com.ximalaya.ting.lite.main.radio.a aVar = this.dDW;
        if (aVar == null) {
            return;
        }
        List<com.ximalaya.ting.android.host.model.g.b> listBS = aVar.bS(j);
        awm();
        if (listBS == null) {
            return;
        }
        com.ximalaya.ting.android.host.model.g.c cVar = new com.ximalaya.ting.android.host.model.g.c();
        cVar.data = listBS;
        b(cVar);
        m.fr(this.mContext).j("has_sort_channel", true);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        loadData();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(f fVar) throws Exception {
        super.a(fVar);
        f.a aVar = new f.a(com.ximalaya.ting.android.hybridview.e.a.ACTION, 1, com.ximalaya.ting.android.a.a.i.main_string_empty_str, com.ximalaya.ting.android.a.a.e.main_icon_title_bar_right_search_black, com.ximalaya.ting.android.a.a.c.main_color_999999, TextView.class);
        aVar.lb(14);
        fVar.a(aVar, new AnonymousClass3());
        fVar.update();
        View viewJX = fVar.jX(com.ximalaya.ting.android.hybridview.e.a.ACTION);
        if (viewJX != null) {
            viewJX.setVisibility(0);
            viewJX.setPadding(com.ximalaya.ting.android.framework.g.b.d(eY(), 7.0f), 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 5.0f), 0);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.tab.ListenRadioFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ListenRadioFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.tab.ListenRadioFragment$3", "android.view.View", "v", "", "void"), 450);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                BaseFragment baseFragmentA = j.UX().UY() != null ? j.UX().UY().a(1, com.ximalaya.ting.lite.main.b.a.ayc(), null) : null;
                if (baseFragmentA != null) {
                    ListenRadioFragment.this.F(baseFragmentA);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    private static class a extends com.ximalaya.ting.android.opensdk.util.j<Void, Void, com.ximalaya.ting.android.host.model.g.c> {
        private WeakReference<ListenRadioFragment> crP;

        public a(ListenRadioFragment listenRadioFragment) {
            this.crP = new WeakReference<>(listenRadioFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public com.ximalaya.ting.android.host.model.g.c doInBackground(Void... voidArr) {
            ListenRadioFragment listenRadioFragment = this.crP.get();
            if (listenRadioFragment == null) {
                return null;
            }
            String string = m.fr(listenRadioFragment.mContext).getString("local_store_radio_channel_list");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                return (com.ximalaya.ting.android.host.model.g.c) new Gson().fromJson(string, com.ximalaya.ting.android.host.model.g.c.class);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(com.ximalaya.ting.android.host.model.g.c cVar) {
            ListenRadioFragment listenRadioFragment = this.crP.get();
            if (listenRadioFragment == null) {
                return;
            }
            if (cVar != null) {
                listenRadioFragment.dDX = cVar;
                listenRadioFragment.a(cVar);
            }
            listenRadioFragment.aAX();
        }
    }
}
