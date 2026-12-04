package com.ximalaya.ting.android.framework.adapter;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SampleHolderAdapter extends HolderAdapter<String> {
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return R.layout.activity_list_item;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, String str, int i, HolderAdapter.a aVar) {
    }

    public SampleHolderAdapter(Context context, List<String> list) {
        super(context, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        a aVar = new a();
        aVar.brE = (TextView) view.findViewById(R.id.text1);
        return aVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, String str, int i) {
        a aVar2 = (a) aVar;
        a(aVar2.brE, str, i, (HolderAdapter.a) aVar2);
        aVar2.brE.setText(str);
    }

    private static class a extends HolderAdapter.a {
        TextView brE;

        private a() {
        }
    }
}
