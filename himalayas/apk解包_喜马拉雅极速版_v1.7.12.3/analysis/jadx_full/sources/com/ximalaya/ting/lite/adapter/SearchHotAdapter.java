package com.ximalaya.ting.lite.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.android.host.view.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.lite.b.r;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SearchHotAdapter extends HolderAdapter<SearchHotWord> {
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, SearchHotWord searchHotWord, int i, HolderAdapter.a aVar) {
    }

    public SearchHotAdapter(Context context, List<SearchHotWord> list) {
        super(context, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.c.a.d.search_item_search_hot_word;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, SearchHotWord searchHotWord, int i) {
        a aVar2 = (a) aVar;
        CharSequence charSequenceL = "";
        aVar2.bzv.setTextColor(this.context.getResources().getColorStateList(com.ximalaya.ting.android.c.a.C0185a.search_text_light_selector));
        ViewGroup.LayoutParams layoutParams = aVar2.bzv.getLayoutParams();
        layoutParams.width = -1;
        switch (searchHotWord.getDisplayType()) {
            case 0:
                charSequenceL = L(i + 1, searchHotWord.getSearchWord());
                break;
            case 1:
                charSequenceL = searchHotWord.getSearchWord();
                r.a(aVar2.bzv, 0, com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.c.a.b.host_ic_search_hot));
                break;
            case 2:
                charSequenceL = searchHotWord.getSearchWord();
                r.a(aVar2.bzv, 0, com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.c.a.b.host_ic_search_hot));
                break;
            case 3:
                charSequenceL = L(i + 1, searchHotWord.getSearchWord());
                layoutParams.width = -2;
                aVar2.bzv.setCompoundDrawables(null, null, com.ximalaya.ting.android.host.util.e.b.k(this.context, com.ximalaya.ting.android.c.a.b.search_search_live), null);
                break;
        }
        aVar2.bzv.setLayoutParams(layoutParams);
        aVar2.bzv.setText(charSequenceL);
        AutoTraceHelper.a((View) aVar2.bzv, "default", new AutoTraceHelper.DataWrap(i, searchHotWord));
    }

    class a extends HolderAdapter.a {
        private TextView bzv;

        public a(View view) {
            this.bzv = (TextView) view;
        }
    }

    private CharSequence L(int i, String str) {
        SpannableStringBuilder spannableStringBuilderA = a(a(new SpannableStringBuilder(), "" + i, new ForegroundColorSpan(Color.parseColor("#999999")), 17), " ", new m(com.ximalaya.ting.android.framework.g.b.d(this.context, 9.0f)), 17);
        spannableStringBuilderA.append((CharSequence) str);
        return spannableStringBuilderA;
    }

    private static SpannableStringBuilder a(SpannableStringBuilder spannableStringBuilder, String str, Object obj, int i) {
        if (TextUtils.isEmpty(str)) {
            return spannableStringBuilder;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), i);
        return spannableStringBuilder;
    }
}
