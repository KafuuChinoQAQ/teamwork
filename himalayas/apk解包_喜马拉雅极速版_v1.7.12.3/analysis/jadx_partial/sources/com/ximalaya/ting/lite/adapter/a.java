package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.fragment.base.h;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends RecyclerView.a<C0299a> implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private List<com.ximalaya.ting.android.host.model.search.g> bEY;
    private int ddA = -1;
    private h ddz;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SearchHostConfigFilterAdapter.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.adapter.SearchHostConfigFilterAdapter", "android.view.View", "v", "", "void"), 99);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public /* synthetic */ void onBindViewHolder(RecyclerView.v vVar, int i, List list) {
        a((C0299a) vVar, i, (List<Object>) list);
    }

    public a(List<com.ximalaya.ting.android.host.model.search.g> list, h hVar, Context context) {
        this.bEY = list;
        this.ddz = hVar;
        this.mContext = context;
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0299a onCreateViewHolder(ViewGroup viewGroup, int i) {
        TextView textView = new TextView(viewGroup.getContext());
        textView.setTextColor(this.mContext.getResources().getColorStateList(com.ximalaya.ting.android.c.a.C0185a.search_text_color_ea6347_999_search_selector));
        textView.setBackgroundResource(com.ximalaya.ting.android.c.a.b.search_search_filter_background_selector);
        textView.setTextSize(14.0f);
        textView.setSingleLine();
        textView.setGravity(17);
        textView.setPadding(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 12.0f), com.ximalaya.ting.android.framework.g.b.d(this.mContext, 6.0f), com.ximalaya.ting.android.framework.g.b.d(this.mContext, 12.0f), com.ximalaya.ting.android.framework.g.b.d(this.mContext, 6.0f));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.rightMargin = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 15.0f);
        textView.setLayoutParams(marginLayoutParams);
        textView.setOnClickListener(this);
        return new C0299a(textView);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0299a c0299a, int i) {
        com.ximalaya.ting.android.host.model.search.g gVarNu = nu(i);
        if (gVarNu == null || c0299a == null || c0299a.itemView == null) {
            return;
        }
        ((TextView) c0299a.itemView).setText(a(gVarNu));
        if (gVarNu.isSelected()) {
            this.ddA = i;
            ((TextView) c0299a.itemView).setSelected(true);
        } else {
            ((TextView) c0299a.itemView).setSelected(false);
        }
        c0299a.itemView.setTag(Integer.valueOf(i));
        AutoTraceHelper.a(c0299a.itemView, "default", new AutoTraceHelper.DataWrap(i, gVarNu));
    }

    public void a(C0299a c0299a, int i, List<Object> list) {
        if (list != null && !list.isEmpty() && c0299a != null && c0299a.itemView != null) {
            Object obj = list.get(0);
            if (obj != null && (obj instanceof Boolean)) {
                ((TextView) c0299a.itemView).setSelected(((Boolean) obj).booleanValue());
                return;
            } else {
                super.onBindViewHolder(c0299a, i, list);
                return;
            }
        }
        super.onBindViewHolder(c0299a, i, list);
    }

    private com.ximalaya.ting.android.host.model.search.g nu(int i) {
        List<com.ximalaya.ting.android.host.model.search.g> list = this.bEY;
        if (list == null || l.c(list) || this.bEY.size() <= i) {
            return null;
        }
        return this.bEY.get(i);
    }

    @Override // android.support.v7.widget.RecyclerView.a
    public int getItemCount() {
        List<com.ximalaya.ting.android.host.model.search.g> list = this.bEY;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        int iIntValue;
        com.ximalaya.ting.android.host.model.search.g gVarNu;
        int i;
        if (view.getTag() == null || !(view.getTag() instanceof Integer) || (gVarNu = aVar.nu((iIntValue = ((Integer) view.getTag()).intValue()))) == null || (i = aVar.ddA) == iIntValue) {
            return;
        }
        if (i != -1) {
            com.ximalaya.ting.android.host.model.search.g gVarNu2 = aVar.nu(i);
            if (gVarNu2 != null && gVarNu2.isSelected()) {
                gVarNu2.setSelected(false);
                aVar.notifyItemChanged(aVar.ddA, false);
            }
            aVar.ddA = iIntValue;
        }
        gVarNu.setSelected(true);
        aVar.notifyItemChanged(iIntValue, true);
        h hVar = aVar.ddz;
        if (hVar != null) {
            hVar.a(iIntValue, gVarNu);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void atE() {
        this.ddA = -1;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.adapter.a$a, reason: collision with other inner class name */
    class C0299a extends RecyclerView.v {
        public C0299a(View view) {
            super(view);
        }
    }

    private String a(com.ximalaya.ting.android.host.model.search.g gVar) {
        if (gVar == null || TextUtils.isEmpty(gVar.getCategoryName())) {
            return "";
        }
        StringBuilder sb = new StringBuilder(gVar.getCategoryName());
        h hVar = this.ddz;
        if (hVar != null && hVar.atO()) {
            sb.append(" ");
            sb.append(gVar.getCount());
        }
        return sb.toString();
    }
}
