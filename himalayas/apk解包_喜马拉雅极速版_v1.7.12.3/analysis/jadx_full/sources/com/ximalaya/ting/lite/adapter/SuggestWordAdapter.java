package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.AbstractAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.adapter.album.BaseAlbumAdapter;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestWordAdapter extends AbstractAdapter<Object> {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private List<ImageView> ddF;
    private String ddG;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SuggestWordAdapter.java", SuggestWordAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 112);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_6);
        aJs = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4);
        bsq = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 192);
    }

    public SuggestWordAdapter(Context context, List<Object> list) {
        super(context, list);
        this.ddF = new ArrayList();
        this.mContext = context;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Object obj = this.listData.get(i);
        if (obj instanceof com.ximalaya.ting.android.host.model.search.a) {
            return a(i, (com.ximalaya.ting.android.host.model.search.a) obj, view, viewGroup);
        }
        if (obj instanceof com.ximalaya.ting.android.host.model.search.f) {
            return a(i, (com.ximalaya.ting.android.host.model.search.f) obj, view, viewGroup);
        }
        if (obj instanceof com.ximalaya.ting.android.host.model.search.b) {
            return a(i, (com.ximalaya.ting.android.host.model.search.b) obj, view, viewGroup);
        }
        if (obj instanceof com.ximalaya.ting.android.host.model.search.c) {
            return a(i, (com.ximalaya.ting.android.host.model.search.c) obj, view, viewGroup);
        }
        return null;
    }

    private View a(int i, com.ximalaya.ting.android.host.model.search.a aVar, View view, ViewGroup viewGroup) {
        if (view == null || !(view.getTag() instanceof com.ximalaya.ting.android.host.model.search.a)) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int i2 = com.ximalaya.ting.android.c.a.d.search_item_search_suggest_album;
            view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view.setTag(aVar);
        }
        h.bZ(this.context).a((ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_cover), aVar.getCoverUrlSmall(), com.ximalaya.ting.android.c.a.b.host_default_album_73);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(com.ximalaya.ting.android.c.a.c.search_sub_layout);
        linearLayout.removeAllViews();
        new LinearLayout.LayoutParams(-2, -2).rightMargin = com.ximalaya.ting.android.framework.g.b.d(this.context, 10.0f);
        BaseAlbumAdapter.a(this.context, linearLayout, com.ximalaya.ting.android.c.a.b.search_search_play_count, x.aw(aVar.getPlay()), Color.parseColor("#999999"), 11);
        BaseAlbumAdapter.a(this.context, linearLayout, com.ximalaya.ting.android.c.a.b.search_ic_track_count, x.jv(aVar.getTracks()) + "集", Color.parseColor("#999999"), 11);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_item_search_sa_title);
        if (!TextUtils.isEmpty(aVar.getHightlightAlbumTitle())) {
            textView.setText(bm(aVar.getHightlightAlbumTitle(), this.ddG));
        }
        return view;
    }

    static final View a(SuggestWordAdapter suggestWordAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private String mZ(String str) {
        return str.replaceAll("<em>(.*?)</em>", "<font color=\"#EA6347\">$1</font>");
    }

    private View a(int i, com.ximalaya.ting.android.host.model.search.f fVar, View view, ViewGroup viewGroup) {
        if (view == null || !(view.getTag() instanceof com.ximalaya.ting.android.host.model.search.f)) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int i2 = com.ximalaya.ting.android.c.a.d.search_item_search_suggest;
            view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view.setTag(fVar);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(com.ximalaya.ting.android.c.a.c.search_rl_search_suggest);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.setMargins(0, com.ximalaya.ting.android.framework.g.b.d(this.context, 12.0f), 0, com.ximalaya.ting.android.framework.g.b.d(this.context, 12.0f));
        relativeLayout.setLayoutParams(layoutParams);
        ((ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_cover)).setImageResource(com.ximalaya.ting.android.c.a.b.search_square_search);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_item_search_suggest_title);
        if (!TextUtils.isEmpty(fVar.getHighlightKeyword())) {
            textView.setText(Html.fromHtml(mZ(fVar.getHighlightKeyword())));
        }
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_category);
        if (fVar.getRecallCount() > 0) {
            textView2.setText("约" + fVar.getRecallCount() + "个结果");
        } else {
            textView2.setText("");
        }
        return view;
    }

    static final View b(SuggestWordAdapter suggestWordAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private View a(int i, com.ximalaya.ting.android.host.model.search.b bVar, View view, ViewGroup viewGroup) {
        if (view == null || !(view.getTag() instanceof com.ximalaya.ting.android.host.model.search.b)) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int i2 = com.ximalaya.ting.android.c.a.d.search_item_search_suggest_category;
            view = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(aJs, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view.setTag(bVar);
        }
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_item_search_suggest_title);
        if (!TextUtils.isEmpty(bVar.getHighlightKeyword())) {
            textView.setText(Html.fromHtml(mZ(bVar.getHighlightKeyword())));
        }
        ((TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_album_count)).setText(bVar.getAlbumCount() + "张专辑");
        return view;
    }

    static final View c(SuggestWordAdapter suggestWordAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private View a(int i, com.ximalaya.ting.android.host.model.search.c cVar, View view, ViewGroup viewGroup) {
        if (view == null || !(view.getTag() instanceof com.ximalaya.ting.android.host.model.search.c)) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            int i2 = com.ximalaya.ting.android.c.a.d.search_item_search_suggest_delivery;
            view = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false), org.a.b.b.b.a(bsq, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(i2), viewGroup, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            view.setTag(cVar);
        }
        ImageView imageView = (ImageView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_iv_cover);
        if (!TextUtils.isEmpty(cVar.getIcon())) {
            h.bZ(this.context).a(imageView, cVar.getIcon(), -1);
        }
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_item_search_suggest_title);
        if (!TextUtils.isEmpty(cVar.getTitle())) {
            textView.setText(cVar.getTitle());
        }
        TextView textView2 = (TextView) view.findViewById(com.ximalaya.ting.android.c.a.c.search_subtitle);
        if (!TextUtils.isEmpty(cVar.getSubTitle())) {
            textView2.setText(cVar.getSubTitle());
        }
        return view;
    }

    static final View d(SuggestWordAdapter suggestWordAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    public void na(String str) {
        this.ddG = str;
    }

    private SpannableString bm(String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
            int iIndexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(com.ximalaya.ting.android.c.a.C0185a.search_color_ea6347)), iIndexOf, str2.length() + iIndexOf, 17);
        }
        return spannableString;
    }
}
