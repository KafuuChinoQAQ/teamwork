package com.ximalaya.ting.lite.main.play.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter;
import com.ximalaya.ting.android.host.model.j.a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ChooseTrackQualityAdapter extends BaseBottonDialogAdapter {
    @Override // com.ximalaya.ting.android.host.adapter.BaseBottonDialogAdapter
    public void b(HolderAdapter.a aVar, a aVar2, int i) {
    }

    public ChooseTrackQualityAdapter(Context context, List<a> list) {
        super(context, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (i == 0) {
            TextView textView = new TextView(this.context);
            textView.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            textView.setText("可在账号-设置里修改");
            textView.setTextColor(-678365);
            textView.setTextSize(2, 12.0f);
            textView.setPadding(0, 0, 0, b.d(this.context, 5.0f));
            textView.setGravity(17);
            return textView;
        }
        a aVar = (a) this.listData.get(i - 1);
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_bg_list_selector);
        int iD = b.d(this.context, 20.0f);
        TextView textView2 = new TextView(this.context);
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setText(aVar.title);
        textView2.setTextSize(2, 16.0f);
        textView2.setPadding(iD, b.d(this.context, 5.0f), 0, 0);
        if (aVar.resId > 0) {
            textView2.setCompoundDrawables(null, null, com.ximalaya.ting.android.host.util.e.b.k(this.context, aVar.resId), null);
            textView2.setCompoundDrawablePadding(b.d(this.context, 5.0f));
        }
        linearLayout.addView(textView2);
        if (aVar.extra instanceof String) {
            String str = (String) aVar.extra;
            TextView textView3 = new TextView(this.context);
            textView3.setText(str);
            textView3.setTextSize(2, 12.0f);
            textView3.setTextColor(Color.parseColor("#999999"));
            textView3.setPadding(iD, b.d(this.context, 3.0f), 0, b.d(this.context, 10.0f));
            linearLayout.addView(textView3);
        }
        return linearLayout;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
    public int getCount() {
        return super.getCount() + 1;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
    public Object getItem(int i) {
        if (i >= 1) {
            return super.getItem(i - 1);
        }
        return super.getItem(i);
    }
}
