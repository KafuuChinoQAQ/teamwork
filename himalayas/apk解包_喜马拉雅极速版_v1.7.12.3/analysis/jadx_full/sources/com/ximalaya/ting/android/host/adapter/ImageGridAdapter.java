package com.ximalaya.ting.android.host.adapter;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.util.a.l;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ImageGridAdapter extends HolderAdapter<com.ximalaya.ting.android.host.model.m.b> {
    private a bFf;
    private boolean bFg;
    private final int width;

    public interface a {
        void jO(int i);
    }

    public ImageGridAdapter(Context context, List<com.ximalaya.ting.android.host.model.m.b> list, boolean z, a aVar) {
        super(context, list);
        this.bFf = aVar;
        this.bFg = z;
        this.width = com.ximalaya.ting.android.framework.g.b.d(context, 100.0f);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, com.ximalaya.ting.android.host.model.m.b bVar, int i, HolderAdapter.a aVar) {
        a aVar2;
        if (!q.KC().cV(view) || (aVar2 = this.bFf) == null) {
            return;
        }
        if (this.bFg) {
            aVar2.jO(i - 1);
        } else {
            aVar2.jO(i);
        }
    }

    @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
    public int getCount() {
        return this.bFg ? super.getCount() + 1 : super.getCount();
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.host.a.f.host_item_image;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        b bVar = new b();
        bVar.bFh = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_iv);
        bVar.bFi = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_selected_tag);
        bVar.bFk = (RelativeLayout) view.findViewById(com.ximalaya.ting.android.host.a.e.host_rl_selected_tag);
        bVar.bFj = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_image_select_camera);
        ViewGroup.LayoutParams layoutParams = bVar.bFh.getLayoutParams();
        layoutParams.width = (com.ximalaya.ting.android.framework.g.b.cm(this.context) - (com.ximalaya.ting.android.framework.g.b.d(this.context, 1.0f) * 4)) / 3;
        layoutParams.height = layoutParams.width;
        bVar.bFh.setScaleType(ImageView.ScaleType.CENTER_CROP);
        bVar.bFh.setLayoutParams(layoutParams);
        return bVar;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
    public Object getItem(int i) {
        if (!this.bFg) {
            return super.getItem(i);
        }
        if (i == 0) {
            return null;
        }
        return super.getItem(i - 1);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.m.b bVar, int i) {
        if (this.bFg && i == 0) {
            b bVar2 = (b) aVar;
            bVar2.bFj.setVisibility(0);
            bVar2.bFk.setVisibility(8);
            bVar2.bFh.setImageDrawable(this.context.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_image_camera_bg));
            return;
        }
        b bVar3 = (b) aVar;
        h hVarBZ = h.bZ(this.context);
        ImageView imageView = bVar3.bFh;
        String strJM = l.jM((TextUtils.isEmpty(bVar.getThumbPath()) || !new File(bVar.getThumbPath()).exists()) ? bVar.getPath() : bVar.getThumbPath());
        int i2 = com.ximalaya.ting.android.host.a.d.host_default_album_145;
        int i3 = this.width;
        hVarBZ.a(null, imageView, strJM, i2, -1, i3, i3, null, null, false);
        a(bVar3.bFk, bVar, i, (HolderAdapter.a) bVar3);
        bVar3.bFk.setVisibility(0);
        bVar3.bFj.setVisibility(8);
        bVar3.bFi.setImageResource(bVar.isSelected() ? com.ximalaya.ting.android.host.a.d.host_img_selected_small : com.ximalaya.ting.android.host.a.d.host_img_unselected_small);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(bVar.isSelected() ? new float[]{1.0f, 0.0f, 0.0f, 0.0f, -60.0f, 0.0f, 1.0f, 0.0f, 0.0f, -60.0f, 0.0f, 0.0f, 1.0f, 0.0f, -60.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f} : new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        bVar3.bFh.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        bVar3.bFh.postInvalidate();
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void updateViewItem(View view, int i) {
        if (view == null || i < 0) {
            return;
        }
        a((HolderAdapter.a) view.getTag(), (com.ximalaya.ting.android.host.model.m.b) getItem(i), i);
    }

    public void a(a aVar) {
        this.bFf = aVar;
    }

    private class b extends HolderAdapter.a {
        private ImageView bFh;
        private ImageView bFi;
        private TextView bFj;
        private RelativeLayout bFk;

        private b() {
        }
    }
}
