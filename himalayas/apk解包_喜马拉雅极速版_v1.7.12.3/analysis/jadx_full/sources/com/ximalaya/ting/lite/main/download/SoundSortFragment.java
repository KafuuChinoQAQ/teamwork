package com.ximalaya.ting.lite.main.download;

import android.R;
import android.content.ContentValues;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.view.list.draglist.DragSortListView;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SoundSortFragment extends BaseFragment2 implements DragSortListView.h {
    private List<Track> cqG;
    private DragSortListView dnY;
    private SoundSortAdapter dnZ;
    private boolean doa;
    private boolean dob;

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    public SoundSortFragment() {
        super(true, null);
        this.cqG = new ArrayList();
        this.doa = false;
    }

    public static SoundSortFragment a(ArrayList<Track> arrayList, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("list", arrayList);
        bundle.putBoolean("update_position_for_album", z);
        SoundSortFragment soundSortFragment = new SoundSortFragment();
        soundSortFragment.setArguments(bundle);
        return soundSortFragment;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_top_layout;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dnY = (DragSortListView) findViewById(R.id.list);
        this.dnY.setDragEnabled(true);
        com.ximalaya.ting.android.host.view.list.draglist.a aVar = new com.ximalaya.ting.android.host.view.list.draglist.a(this.dnY);
        aVar.lF(0);
        aVar.lH(com.ximalaya.ting.android.a.a.f.main_iv_drag_sort);
        aVar.eE(true);
        aVar.setBackgroundColor(0);
        this.dnY.setFloatViewManager(aVar);
        this.dnY.setOnTouchListener(aVar);
        this.dnY.setDropListener(this);
        setTitle("手动排序");
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) throws Exception {
        super.a(fVar);
        fVar.jY("back");
        com.ximalaya.ting.android.host.util.e.f.a aVar = new com.ximalaya.ting.android.host.util.e.f.a("cancel", -1, 0, 0, 0, TextView.class);
        aVar.jZ("取消");
        aVar.lb(14);
        fVar.a(aVar, new AnonymousClass1());
        com.ximalaya.ting.android.host.util.e.f.a aVar2 = new com.ximalaya.ting.android.host.util.e.f.a(com.ximalaya.ting.android.host.data.model.e.b.TYPE_CONFIRM, 1, 0, 0, 0, TextView.class);
        aVar2.jZ("完成");
        aVar2.lb(14);
        fVar.a(aVar2, new AnonymousClass2());
        fVar.update();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.SoundSortFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SoundSortFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.SoundSortFragment$1", "android.view.View", "v", "", "void"), 101);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            SoundSortFragment.this.ID();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new s(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.download.SoundSortFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SoundSortFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.download.SoundSortFragment$2", "android.view.View", "v", "", "void"), 112);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            SoundSortFragment.this.awN();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new t(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        if (getArguments() != null && getArguments().getSerializable("list") != null) {
            this.cqG = new ArrayList((List) getArguments().getSerializable("list"));
            this.dob = getArguments().getBoolean("update_position_for_album");
        }
        if (this.cqG == null) {
            this.cqG = new ArrayList();
        }
        if (this.dob) {
            this.dnZ = new SoundSortAdapter(this.mContext, this.cqG, false);
        } else {
            this.dnZ = new SoundSortAdapter(this.mContext, this.cqG, true);
        }
        this.dnY.setAdapter((ListAdapter) this.dnZ);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_sound_sort;
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.h
    public void ce(int i, int i2) {
        SoundSortAdapter soundSortAdapter = this.dnZ;
        if (soundSortAdapter == null || soundSortAdapter.isEmpty() || i == i2) {
            return;
        }
        this.dnZ.getListData().add(i2, this.dnZ.getListData().remove(i));
        this.dnZ.notifyDataSetChanged();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38484;
        super.IJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awN() {
        this.doa = true;
        final com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(this.mActivity);
        jVar.setIndeterminate(true);
        jVar.setCancelable(true);
        jVar.setMessage("排序中···");
        jVar.Lk();
        List<Track> listData = this.dnZ.getListData();
        for (int i = 0; i < listData.size(); i++) {
            if (this.dob) {
                listData.get(i).setOrderPositionInAlbum(i + 1);
            } else {
                listData.get(i).setOrderPositon(i);
            }
        }
        this.dnZ.notifyDataSetChanged();
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.lite.main.download.SoundSortFragment.3
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                if (SoundSortFragment.this.cqG == null || SoundSortFragment.this.cqG.size() == 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(SoundSortFragment.this.cqG);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ContentValues contentValues = new ContentValues();
                    if (SoundSortFragment.this.dob) {
                        contentValues.put("orderpositioninalbum", Integer.valueOf(i2 + 1));
                    } else {
                        contentValues.put("orderpositon", Integer.valueOf(i2));
                    }
                    com.ximalaya.ting.android.downloadservice.a.c.a((Track) arrayList.get(i2), contentValues);
                }
                return null;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r4) {
                if (SoundSortFragment.this.IX()) {
                    jVar.cancel();
                    SoundSortFragment.this.h(true);
                    SoundSortFragment.this.finish();
                }
            }
        }.o(new Void[0]);
    }
}
