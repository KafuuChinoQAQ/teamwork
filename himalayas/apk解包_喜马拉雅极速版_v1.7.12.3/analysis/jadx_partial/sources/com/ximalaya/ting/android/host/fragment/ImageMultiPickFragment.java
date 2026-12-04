package com.ximalaya.ting.android.host.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.adapter.BucketAdapter;
import com.ximalaya.ting.android.host.adapter.ImageGridAdapter;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.widget.BasePopupWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ImageMultiPickFragment extends BaseFragment2 implements View.OnClickListener, ImageGridAdapter.a, com.ximalaya.ting.android.host.b.f, com.ximalaya.ting.android.host.b.j {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView bHa;
    private int bHb;
    private GridView bHc;
    private a bHd;
    private View bHe;
    private TextView bHf;
    private HolderAdapter bHg;
    private TextView bHh;
    private String bHj;
    private String bHk;
    private final String bGY = System.currentTimeMillis() + "temp.jpg";
    private final List<com.ximalaya.ting.android.host.model.m.b> bEY = new ArrayList();
    private final List<com.ximalaya.ting.android.host.model.m.b> bGZ = new ArrayList();
    private List<com.ximalaya.ting.android.host.model.m.a> bHi = new ArrayList();
    private boolean bHl = false;
    private boolean bHm = true;
    private boolean bHn = false;
    private boolean bHo = false;
    private boolean bHp = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickFragment.java", ImageMultiPickFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "showAtLocation", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$PopupWindows", "android.view.View:int:int:int", "parent:gravity:x:y", "", "void"), 394);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment", "android.view.View", "v", "", "void"), 373);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "图片选择页面";
    }

    @Override // com.ximalaya.ting.android.host.b.j
    public void ND() {
    }

    @Override // com.ximalaya.ting.android.host.b.j
    public void NE() {
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void dc(View view) {
    }

    public static ImageMultiPickFragment a(int i, int i2, boolean z, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("can_add_size", i2);
        bundle.putInt("max_size", i);
        bundle.putString("confirm_action_label", str);
        bundle.putBoolean("image_select_show_camera", z);
        ImageMultiPickFragment imageMultiPickFragment = new ImageMultiPickFragment();
        imageMultiPickFragment.setArguments(bundle);
        return imageMultiPickFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.host.a.e.host_rl_top_bar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        fVar.jY("back");
        fVar.a(com.ximalaya.ting.android.host.util.e.f.a.agj(), new AnonymousClass1());
        AutoTraceHelper.d(fVar.jX("back"), "");
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a("tagFinish", 1, com.ximalaya.ting.android.host.a.h.host_imge_picker_finish, 0, com.ximalaya.ting.android.host.a.d.host_titlebar_send_btn_text_color, TextView.class);
        aVar.lb(16);
        fVar.a(aVar, new AnonymousClass2());
        AutoTraceHelper.d(fVar.jX("tagFinish"), "");
        fVar.update();
        this.bHf = (TextView) fVar.jX("tagFinish");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$1", "android.view.View", "v", "", "void"), 159);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            ImageMultiPickFragment.this.bHn = true;
            ImageMultiPickFragment.this.ID();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            ImageMultiPickFragment.this.bHm = false;
            ImageMultiPickFragment.this.ID();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("选择图片");
        this.bHh = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_btn_select_bucket);
        if (getArguments() != null) {
            this.bHb = getArguments().getInt("can_add_size");
            this.bHj = getArguments().getString("confirm_action_label");
            this.bHl = getArguments().getBoolean("need_local_bucket_name");
            this.bHo = getArguments().getBoolean("image_select_show_camera", false);
            this.bHp = getArguments().getBoolean("should_finish_in_zoom_fragment", false);
        }
        if (!this.bHl) {
            this.bHk = "所有图片";
        } else {
            this.bHk = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getString("image_bucket_name");
        }
        if (TextUtils.isEmpty(this.bHk)) {
            this.bHk = "所有图片";
        }
        this.bHh.setText(this.bHk);
        this.bHa = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.host_btn_preview);
        this.bHc = (GridView) findViewById(com.ximalaya.ting.android.host.a.e.host_gridview);
        this.bHc.setSelector(new ColorDrawable(0));
        this.bHg = new ImageGridAdapter(this.mContext, this.bEY, this.bHo, this);
        this.bHc.setAdapter((ListAdapter) this.bHg);
        this.bHe = findViewById(com.ximalaya.ting.android.host.a.e.host_bg_dim);
        NB();
        initListener();
    }

    private void initListener() {
        this.bHa.setOnClickListener(this);
        this.bHh.setOnClickListener(this);
        AutoTraceHelper.d(this.bHa, "");
        AutoTraceHelper.d(this.bHh, "");
        this.bHc.setOnItemClickListener(new AnonymousClass3());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$3, reason: invalid class name */
    class AnonymousClass3 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$3", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            if (!ImageMultiPickFragment.this.bHo) {
                ImageMultiPickZoomFragment imageMultiPickZoomFragmentA = ImageMultiPickZoomFragment.a(ImageMultiPickFragment.this.bHp, i, ImageMultiPickFragment.this.bGZ.size(), ImageMultiPickFragment.this.bHb, (List<com.ximalaya.ting.android.host.model.m.b>) ImageMultiPickFragment.this.bEY, ImageMultiPickFragment.this.bHj);
                imageMultiPickZoomFragmentA.a((com.ximalaya.ting.android.host.b.f) ImageMultiPickFragment.this);
                ImageMultiPickFragment.this.a(imageMultiPickZoomFragmentA, view);
            } else {
                if (i == 0) {
                    if (ImageMultiPickFragment.this.bGZ.size() < ImageMultiPickFragment.this.bHb) {
                        ImageMultiPickFragment.this.NC();
                        return;
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("最多选择" + ImageMultiPickFragment.this.bHb + "张图片");
                    return;
                }
                ImageMultiPickZoomFragment imageMultiPickZoomFragmentA2 = ImageMultiPickZoomFragment.a(ImageMultiPickFragment.this.bHp, i - 1, ImageMultiPickFragment.this.bGZ.size(), ImageMultiPickFragment.this.bHb, (List<com.ximalaya.ting.android.host.model.m.b>) ImageMultiPickFragment.this.bEY, ImageMultiPickFragment.this.bHj);
                imageMultiPickZoomFragmentA2.a((com.ximalaya.ting.android.host.b.f) ImageMultiPickFragment.this);
                ImageMultiPickFragment.this.a(imageMultiPickZoomFragmentA2, view);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new h(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        a(new HashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.4
            {
                put("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_read_sdcard));
            }
        }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.5
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void MW() {
                new com.ximalaya.ting.android.opensdk.util.j<Void, Void, List<com.ximalaya.ting.android.host.model.m.a>>() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.5.1
                    com.ximalaya.ting.android.framework.view.dialog.j bHr;

                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        if (ImageMultiPickFragment.this.eY() == null) {
                            return;
                        }
                        if (this.bHr == null) {
                            this.bHr = new com.ximalaya.ting.android.framework.view.dialog.j(ImageMultiPickFragment.this.eY());
                            this.bHr.setIndeterminate(true);
                            this.bHr.setCancelable(true);
                        }
                        this.bHr.setMessage("加载中");
                        this.bHr.Lk();
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                    public List<com.ximalaya.ting.android.host.model.m.a> doInBackground(Void... voidArr) {
                        return com.ximalaya.ting.android.host.util.i.dZ(ImageMultiPickFragment.this.mContext).Zs();
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public void onPostExecute(List<com.ximalaya.ting.android.host.model.m.a> list) {
                        super.onPostExecute(list);
                        ImageMultiPickFragment.this.bHi = list;
                        ImageMultiPickFragment.this.bEY.clear();
                        if (!ImageMultiPickFragment.this.bHi.isEmpty()) {
                            com.ximalaya.ting.android.host.model.m.a aVarB = ImageMultiPickFragment.this.b(list, ImageMultiPickFragment.this.bHk);
                            if (aVarB == null) {
                                ImageMultiPickFragment.this.bEY.addAll(((com.ximalaya.ting.android.host.model.m.a) ImageMultiPickFragment.this.bHi.get(0)).getImageList());
                            } else {
                                ImageMultiPickFragment.this.bEY.addAll(aVarB.getImageList());
                            }
                        }
                        ImageMultiPickFragment.this.bHg.notifyDataSetChanged();
                        com.ximalaya.ting.android.framework.view.dialog.j jVar = this.bHr;
                        if (jVar != null) {
                            jVar.dismiss();
                            this.bHr = null;
                        }
                    }
                }.o(new Void[0]);
            }

            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void v(Map<String, Integer> map) {
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_deny_perm_read_sdcard);
                ImageMultiPickFragment.this.ID();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ximalaya.ting.android.host.model.m.a b(List<com.ximalaya.ting.android.host.model.m.a> list, String str) {
        for (com.ximalaya.ting.android.host.model.m.a aVar : list) {
            if (TextUtils.equals(aVar.getBucketName(), str)) {
                return aVar;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_fra_image_picker;
    }

    private void NB() {
        this.bHa.setEnabled(this.bGZ.size() != 0);
        this.bHf.setEnabled(this.bGZ.size() != 0);
        if (this.bGZ.size() == 0) {
            this.bHf.setTextColor(Color.parseColor("#bdc6d6"));
        } else {
            this.bHf.setTextColor(Color.parseColor("#000000"));
        }
        if (TextUtils.isEmpty(this.bHj)) {
            this.bHf.setText("完成  (" + this.bGZ.size() + "/" + this.bHb + ")");
            return;
        }
        this.bHf.setText(this.bHj);
    }

    static final void a(ImageMultiPickFragment imageMultiPickFragment, View view, org.a.a.a aVar) {
        if (com.ximalaya.ting.android.framework.g.q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.host.a.e.host_btn_preview) {
                ImageMultiPickZoomFragment imageMultiPickZoomFragmentA = ImageMultiPickZoomFragment.a(imageMultiPickFragment.bHp, 0, imageMultiPickFragment.bGZ.size(), imageMultiPickFragment.bHb, imageMultiPickFragment.bGZ, imageMultiPickFragment.bHj);
                imageMultiPickZoomFragmentA.a((com.ximalaya.ting.android.host.b.f) imageMultiPickFragment);
                imageMultiPickFragment.a(imageMultiPickZoomFragmentA, view);
                return;
            }
            if (id == com.ximalaya.ting.android.host.a.e.host_btn_select_bucket) {
                a aVar2 = imageMultiPickFragment.bHd;
                if (aVar2 != null && aVar2.isShowing()) {
                    imageMultiPickFragment.bHd.dismiss();
                    return;
                }
                a aVar3 = imageMultiPickFragment.bHd;
                if (aVar3 == null) {
                    imageMultiPickFragment.bHd = imageMultiPickFragment.new a(imageMultiPickFragment.eY(), imageMultiPickFragment.bHc, imageMultiPickFragment.bHi);
                } else {
                    aVar3.setFocusable(true);
                }
                imageMultiPickFragment.bHe.setVisibility(0);
                a aVar4 = imageMultiPickFragment.bHd;
                GridView gridView = imageMultiPickFragment.bHc;
                int iD = com.ximalaya.ting.android.framework.g.b.d(imageMultiPickFragment.mContext, 50.0f);
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) imageMultiPickFragment, (Object) aVar4, new Object[]{gridView, org.a.b.a.b.pc(80), org.a.b.a.b.pc(0), org.a.b.a.b.pc(iD)});
                try {
                    aVar4.showAtLocation(gridView, 80, 0, iD);
                } finally {
                    PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // com.ximalaya.ting.android.host.b.f
    public void a(Class<?> cls, int i, Object... objArr) {
        if (cls == ImageMultiPickZoomFragment.class && objArr != null && objArr.length == 1 && (objArr[0] instanceof List)) {
            M((List) objArr[0]);
            this.bHg.notifyDataSetChanged();
            NB();
        } else if (cls == ImageMultiPickZoomFragment.class && objArr != null && objArr.length == 2 && (objArr[0] instanceof List) && (objArr[1] instanceof Boolean) && ((Boolean) objArr[1]).booleanValue()) {
            this.bHm = false;
            M((List) objArr[0]);
            finish();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        this.bHn = true;
        return super.jE();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (this.bHm && this.bHn) {
            this.bGZ.clear();
        }
        h(this.bGZ);
        super.onDestroy();
    }

    private void M(List<com.ximalaya.ting.android.host.model.m.b> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        com.ximalaya.ting.android.host.model.m.a aVar = this.bHi.get(0);
        int size2 = aVar.getImageList().size();
        for (int i = 0; i < size; i++) {
            for (int i2 = 0; i2 < size2; i2++) {
                if (i2 < aVar.getImageList().size() && i < list.size() && aVar.getImageList().get(i2) != null && list.get(i) != null && aVar.getImageList().get(i2).equals(list.get(i))) {
                    aVar.getImageList().get(i2).setSelected(list.get(i).isSelected());
                    if (list.get(i).isSelected()) {
                        aVar.getImageList().get(i2).setSelected(true);
                        if (!this.bGZ.contains(list.get(i))) {
                            this.bGZ.add(list.get(i));
                            break;
                        }
                        break;
                    }
                    aVar.getImageList().get(i2).setSelected(false);
                    this.bGZ.remove(list.get(i));
                    break;
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.adapter.ImageGridAdapter.a
    public void jO(int i) {
        int i2;
        if (i < 0 || (i2 = i + 1) > this.bEY.size()) {
            return;
        }
        com.ximalaya.ting.android.host.model.m.b bVar = this.bEY.get(i);
        if (bVar.isSelected()) {
            bVar.setSelected(false);
            this.bGZ.remove(bVar);
        } else {
            if (this.bGZ.size() >= this.bHb) {
                com.ximalaya.ting.android.framework.g.g.fz("最多选择" + this.bHb + "张图片");
                return;
            }
            bVar.setSelected(true);
            this.bGZ.add(bVar);
        }
        NB();
        if (this.bHc != null) {
            if (this.bHo) {
                i = i2;
            }
            int firstVisiblePosition = this.bHc.getFirstVisiblePosition();
            int lastVisiblePosition = this.bHc.getLastVisiblePosition();
            if (i < firstVisiblePosition || i > lastVisiblePosition) {
                return;
            }
            this.bHg.updateViewItem(this.bHc.getChildAt(i - firstVisiblePosition), i);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38388;
        super.IJ();
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).a(this);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (eY() != null && (eY() instanceof MainActivity)) {
            ((MainActivity) eY()).b(this);
        }
        HolderAdapter holderAdapter = this.bHg;
        if (holderAdapter != null && (holderAdapter instanceof ImageGridAdapter)) {
            ((ImageGridAdapter) holderAdapter).a(null);
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NC() {
        com.ximalaya.ting.android.host.util.a.c.a(this.mActivity, com.ximalaya.ting.android.framework.g.j.fromFile(com.ximalaya.ting.android.host.util.a.l.jR(this.bGY)), 10);
    }

    @Override // com.ximalaya.ting.android.host.b.j
    public void c(int i, Intent intent) {
        if (i == 10 && this.bHo) {
            com.ximalaya.ting.android.host.model.m.b bVar = new com.ximalaya.ting.android.host.model.m.b();
            if (com.ximalaya.ting.android.host.util.a.l.jR(this.bGY) != null) {
                bVar.setPath(com.ximalaya.ting.android.host.util.a.l.jR(this.bGY).getAbsolutePath());
            }
            this.bGZ.add(bVar);
            this.bHm = false;
            ID();
        }
    }

    public class a extends BasePopupWindow {
        final BucketAdapter bHt;
        final ListView bHu;

        public a(Context context, View view, List<com.ximalaya.ting.android.host.model.m.a> list) {
            super(context, (AttributeSet) null, com.ximalaya.ting.android.host.a.i.host_popup_window_animation_fade);
            View viewInflate = View.inflate(context, com.ximalaya.ting.android.host.a.f.host_item_bucket_popup, null);
            this.bHu = (ListView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.main_listview_popup);
            this.bHt = new BucketAdapter(context, list);
            this.bHu.setAdapter((ListAdapter) this.bHt);
            this.bHu.setOnItemClickListener(new AnonymousClass1(ImageMultiPickFragment.this, list, context));
            this.bHu.setOnKeyListener(new View.OnKeyListener() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.a.2
                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    a.this.dismiss();
                    return false;
                }
            });
            setWidth(-1);
            setHeight((com.ximalaya.ting.android.framework.g.b.cn(context) / 3) * 2);
            setFocusable(true);
            setOutsideTouchable(true);
            setContentView(viewInflate);
            setAnimationStyle(com.ximalaya.ting.android.host.a.i.host_popup_window_animation_fade);
            update();
            getContentView().setOnTouchListener(new View.OnTouchListener() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.a.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    a.this.setFocusable(false);
                    a.this.dismiss();
                    return true;
                }
            });
            setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment.a.4
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    ImageMultiPickFragment.this.bHe.setVisibility(8);
                }
            });
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$a$1, reason: invalid class name */
        class AnonymousClass1 implements AdapterView.OnItemClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ ImageMultiPickFragment bHv;
            final /* synthetic */ List bHw;
            final /* synthetic */ Context bHx;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("ImageMultiPickFragment.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment$PopupWindows$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 588);
            }

            AnonymousClass1(ImageMultiPickFragment imageMultiPickFragment, List list, Context context) {
                this.bHv = imageMultiPickFragment;
                this.bHw = list;
                this.bHx = context;
            }

            static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
                if (i - a.this.bHu.getHeaderViewsCount() < 0 || (i + 1) - a.this.bHu.getHeaderViewsCount() > anonymousClass1.bHw.size()) {
                    return;
                }
                com.ximalaya.ting.android.host.model.m.a aVar2 = (com.ximalaya.ting.android.host.model.m.a) anonymousClass1.bHw.get(i - a.this.bHu.getHeaderViewsCount());
                ImageMultiPickFragment.this.bHh.setText(aVar2.getBucketName());
                ImageMultiPickFragment.this.bEY.clear();
                ImageMultiPickFragment.this.bEY.addAll(aVar2.getImageList());
                ImageMultiPickFragment.this.bHg.notifyDataSetChanged();
                if (ImageMultiPickFragment.this.bHl) {
                    com.ximalaya.ting.android.opensdk.util.m.fr(anonymousClass1.bHx).av("image_bucket_name", aVar2.getBucketName());
                }
                a.this.dismiss();
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
                PluginAgent.aspectOf().onItemLick(aVarA);
                com.ximalaya.a.f.Hn().c(new j(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
            }
        }
    }
}
