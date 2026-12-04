package com.ximalaya.ting.android.host.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.host.util.a.l;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BucketAdapter extends HolderAdapter<com.ximalaya.ting.android.host.model.m.a> {
    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, com.ximalaya.ting.android.host.model.m.a aVar, int i, HolderAdapter.a aVar2) {
    }

    public BucketAdapter(Context context, List<com.ximalaya.ting.android.host.model.m.a> list) {
        super(context, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.host.a.f.host_item_bucket_list;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        a aVar = new a();
        aVar.bFc = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.iv_cover);
        aVar.bFc.setTag(com.ximalaya.ting.android.host.a.e.framework_default_in_src, true);
        aVar.bFc.setScaleType(ImageView.ScaleType.CENTER_CROP);
        aVar.bzb = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
        aVar.bFd = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.main_tv_count);
        return aVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.m.a aVar2, int i) {
        a aVar3 = (a) aVar;
        aVar3.bzb.setText(aVar2.getBucketName() == null ? "" : aVar2.getBucketName());
        aVar3.bFd.setText(aVar2.getCount() + "张");
        if (aVar2.getImageList().isEmpty()) {
            return;
        }
        String thumbPath = aVar2.getImageList().get(0).getThumbPath();
        if (TextUtils.isEmpty(thumbPath)) {
            thumbPath = aVar2.getImageList().get(0).getPath();
        }
        h.bZ(this.context).a(aVar3.bFc, l.jM(thumbPath), com.ximalaya.ting.android.host.a.d.host_default_album_145, b.d(this.context, 60.0f), b.d(this.context, 60.0f));
    }

    private class a extends HolderAdapter.a {
        private ImageView bFc;
        private TextView bFd;
        private TextView bzb;

        private a() {
        }
    }
}
