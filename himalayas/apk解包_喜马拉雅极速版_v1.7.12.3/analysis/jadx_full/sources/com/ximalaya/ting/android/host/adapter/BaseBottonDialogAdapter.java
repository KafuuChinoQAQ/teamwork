package com.ximalaya.ting.android.host.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseBottonDialogAdapter extends HolderAdapter<com.ximalaya.ting.android.host.model.j.a> {
    private List<com.ximalaya.ting.android.host.model.j.a> bEY;

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, com.ximalaya.ting.android.host.model.j.a aVar, int i, HolderAdapter.a aVar2) {
    }

    public abstract void b(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.j.a aVar2, int i);

    public BaseBottonDialogAdapter(Context context, List<com.ximalaya.ting.android.host.model.j.a> list) {
        super(context, list);
        this.bEY = list;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.host.a.f.host_item_base_bottom_dialog;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.j.a aVar2, int i) {
        a aVar3 = (a) aVar;
        if (aVar2 != null) {
            aVar3.bEZ.setTag(com.ximalaya.ting.android.host.a.e.framework_view_holder_data, aVar2);
            int i2 = aVar2.checked ? aVar2.checkedResId : aVar2.resId;
            if (i2 > 0) {
                aVar3.bzu.setImageResource(i2);
                if (aVar2.hasColorFilter) {
                    aVar3.bzu.setColorFilter(aVar2.color);
                }
            }
            String str = aVar2.checked ? aVar2.checkedTitle : aVar2.title;
            if (!TextUtils.isEmpty(str)) {
                aVar3.bzv.setText(str);
            }
        }
        b(aVar, aVar2, i);
    }

    public static class a extends HolderAdapter.a {
        public View bEZ;
        public ImageView bFa;
        public TextView bFb;
        public ImageView bzu;
        public TextView bzv;

        public a(View view) {
            this.bEZ = view;
            this.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
            this.bFb = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title_extra);
            this.bzu = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_icon);
            this.bFa = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_red_dot);
        }
    }
}
