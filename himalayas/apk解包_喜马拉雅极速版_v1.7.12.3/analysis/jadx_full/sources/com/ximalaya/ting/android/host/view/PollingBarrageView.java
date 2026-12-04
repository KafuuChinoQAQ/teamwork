package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PollingBarrageView extends RelativeLayout {
    private ListView TK;
    private List<com.ximalaya.ting.android.host.model.ad.m> crT;
    private List<com.ximalaya.ting.android.host.model.ad.m> crU;
    private BarrageAdapter crV;
    private Context mContext;
    private Handler mHandler;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public PollingBarrageView(Context context) {
        this(context, null);
    }

    public PollingBarrageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PollingBarrageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        init();
    }

    private void init() {
        this.TK = new ListView(this.mContext);
        this.TK.setLayoutParams(new RelativeLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 63.0f)));
        this.TK.setDivider(new ColorDrawable(0));
        this.TK.setDividerHeight(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 8.0f));
        addView(this.TK);
        this.crV = new BarrageAdapter(this.mContext, null);
        this.TK.setAdapter((ListAdapter) this.crV);
        this.mHandler = new b(com.ximalaya.ting.android.framework.g.b.d(this.mContext, 50.0f));
        this.TK.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.ximalaya.ting.android.host.view.PollingBarrageView.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                View childAt = PollingBarrageView.this.TK.getChildAt(0);
                if (childAt != null) {
                    childAt.setAlpha(((childAt.getBottom() - com.ximalaya.ting.android.framework.g.b.d(PollingBarrageView.this.mContext, 10.0f)) * 1.0f) / childAt.getHeight());
                }
            }
        });
    }

    public void setDataForView(List<com.ximalaya.ting.android.host.model.ad.m> list) {
        if (com.ximalaya.ting.android.host.util.a.l.c(list)) {
            return;
        }
        this.crT = new ArrayList();
        this.crU = new ArrayList();
        this.crT.addAll(list);
        int size = this.crT.size();
        if (size < 3) {
            int i = 3 - size;
            for (int i2 = 0; i2 < i; i2++) {
                this.crT.add(null);
            }
        }
        for (int i3 = 0; i3 < 3; i3++) {
            this.crU.add(null);
        }
        this.crU.addAll(this.crT);
        this.crV.H(this.crU);
        this.crV.notifyDataSetChanged();
        cancel();
        this.mHandler.sendEmptyMessage(136);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        cancel();
        super.onDetachedFromWindow();
    }

    public void cancel() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(136);
        }
    }

    public void setShaderView(int i) {
        ImageView imageView = new ImageView(this.mContext);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 5.0f)));
        imageView.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i, 16777215}));
        addView(imageView);
    }

    class BarrageAdapter extends HolderAdapter<com.ximalaya.ting.android.host.model.ad.m> {
        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(View view, com.ximalaya.ting.android.host.model.ad.m mVar, int i, HolderAdapter.a aVar) {
        }

        @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
        public int getCount() {
            return Integer.MAX_VALUE;
        }

        public BarrageAdapter(Context context, List<com.ximalaya.ting.android.host.model.ad.m> list) {
            super(context, list);
        }

        @Override // com.ximalaya.ting.android.framework.adapter.AbstractAdapter, android.widget.Adapter
        public Object getItem(int i) {
            if (com.ximalaya.ting.android.host.util.a.l.c(PollingBarrageView.this.crU) || PollingBarrageView.this.crU.size() < 6 || i < 3) {
                return null;
            }
            return PollingBarrageView.this.crT.get((i - 3) % PollingBarrageView.this.crT.size());
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public int IC() {
            return com.ximalaya.ting.android.host.a.f.host_pk_barrage_item;
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public HolderAdapter.a buildHolder(View view) {
            return new a(view);
        }

        @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
        public void a(HolderAdapter.a aVar, com.ximalaya.ting.android.host.model.ad.m mVar, int i) {
            if (aVar instanceof a) {
                a aVar2 = (a) aVar;
                aVar2.crZ.setAlpha(1.0f);
                if (mVar != null) {
                    aVar2.crZ.setVisibility(0);
                    com.ximalaya.ting.android.framework.c.h.bZ(PollingBarrageView.this.mContext).a(aVar2.crX, mVar.getLogo(), com.ximalaya.ting.android.host.a.d.host_default_avatar_88);
                    aVar2.crY.setText(mVar.getNickName());
                    return;
                }
                aVar2.crZ.setVisibility(4);
            }
        }
    }

    private static class a extends HolderAdapter.a {
        RoundImageView crX;
        TextView crY;
        RelativeLayout crZ;

        public a(View view) {
            this.crX = (RoundImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_barrage_mate_ic);
            this.crY = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_barrage_name_view);
            this.crZ = (RelativeLayout) view.findViewById(com.ximalaya.ting.android.host.a.e.host_barrage_item_layout);
        }
    }

    static class b extends Handler {
        private WeakReference<PollingBarrageView> mReference;
        private int step;

        private b(PollingBarrageView pollingBarrageView, int i) {
            this.mReference = new WeakReference<>(pollingBarrageView);
            this.step = i;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PollingBarrageView pollingBarrageView;
            WeakReference<PollingBarrageView> weakReference = this.mReference;
            if (weakReference == null || (pollingBarrageView = weakReference.get()) == null) {
                return;
            }
            pollingBarrageView.TK.smoothScrollBy(this.step, 2000);
            pollingBarrageView.mHandler.sendEmptyMessageDelayed(136, 2000L);
        }
    }
}
