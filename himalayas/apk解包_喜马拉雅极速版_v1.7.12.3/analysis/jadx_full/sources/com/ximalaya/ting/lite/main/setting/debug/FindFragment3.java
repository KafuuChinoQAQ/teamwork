package com.ximalaya.ting.lite.main.setting.debug;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Process;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.other.BaseCustomDialogFragment;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FindFragment3 {

    public static class b {
        public int from = 0;
        public String key;
        public Object value;
    }

    private static class a extends BaseAdapter {
        ArrayList<b> dCh;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        private a() {
            this.dCh = new ArrayList<>();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.dCh.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            if (i < 0 || i >= this.dCh.size()) {
                return null;
            }
            return this.dCh.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            c cVar;
            View view2;
            ArrayList<b> arrayList;
            if (view == null) {
                LinearLayout linearLayout = new LinearLayout(MainApplication.getTopActivity());
                linearLayout.setOrientation(1);
                cVar = new c();
                int iD = com.ximalaya.ting.android.framework.g.b.d(MainApplication.mAppInstance, 10.0f);
                int iD2 = com.ximalaya.ting.android.framework.g.b.d(MainApplication.mAppInstance, 5.0f);
                TextView textView = new TextView(MainApplication.getTopActivity());
                linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
                textView.setGravity(16);
                textView.setTextColor(Color.parseColor("#111111"));
                textView.setPadding(iD2, iD, 0, 0);
                TextView textView2 = new TextView(MainApplication.getTopActivity());
                textView2.setGravity(16);
                textView2.setTextColor(Color.parseColor("#999999"));
                textView2.setPadding(iD2, 0, 0, iD);
                cVar.dCq = textView2;
                cVar.dCr = textView;
                linearLayout.addView(textView);
                linearLayout.addView(textView2);
                linearLayout.setTag(cVar);
                view2 = linearLayout;
            } else {
                cVar = (c) view.getTag();
                view2 = view;
            }
            if (i >= 0 && (arrayList = this.dCh) != null && i < arrayList.size()) {
                cVar.dCr.setText(this.dCh.get(i).key);
                cVar.dCq.setText("" + this.dCh.get(i).value);
            }
            return view2;
        }
    }

    private static class c {
        public TextView dCq;
        public TextView dCr;

        private c() {
        }
    }

    public static class ClearSpDialog extends BaseCustomDialogFragment {
        ListView TK;
        a dCi;
        private String dCj;
        ArrayList<b> dCk;

        @Override // com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment
        public int Iy() {
            return com.ximalaya.ting.android.a.a.h.main_fra_list;
        }

        @Override // com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment
        protected void e(View view, Bundle bundle) {
            RefreshLoadMoreListView refreshLoadMoreListView = (RefreshLoadMoreListView) findViewById(com.ximalaya.ting.android.a.a.f.main_listview);
            this.TK = new ListView(this.mActivity);
            com.ximalaya.ting.lite.main.view.e.a(8, findViewById(com.ximalaya.ting.android.a.a.f.main_title_bar));
            ViewGroup viewGroup = (ViewGroup) refreshLoadMoreListView.getParent();
            viewGroup.setBackgroundColor(-1);
            viewGroup.removeView(refreshLoadMoreListView);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 70.0f);
            viewGroup.addView(this.TK, layoutParams);
            e((FrameLayout) viewGroup);
            this.TK.setDivider(new ColorDrawable(Color.parseColor("#cccccc")));
            this.TK.setOnItemClickListener(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.debug.FindFragment3$ClearSpDialog$1, reason: invalid class name */
        class AnonymousClass1 implements AdapterView.OnItemClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("FindFragment3.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.lite.main.setting.debug.FindFragment3$ClearSpDialog$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_4);
            }

            AnonymousClass1() {
            }

            static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
                if (i < 0 || i >= ClearSpDialog.this.dCi.dCh.size()) {
                    return;
                }
                final b bVar = ClearSpDialog.this.dCi.dCh.get(i);
                PopupMenu popupMenu = new PopupMenu(ClearSpDialog.this.mActivity, view);
                popupMenu.getMenu().add(0, 0, 0, "删除");
                popupMenu.getMenu().add(0, 1, 1, "删除并退出");
                popupMenu.getMenu().add(0, 2, 2, "清空");
                popupMenu.show();
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.ximalaya.ting.lite.main.setting.debug.FindFragment3.ClearSpDialog.1.1
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        if (menuItem.getItemId() == 0) {
                            if (bVar.from == 1) {
                                com.ximalaya.ting.android.host.util.database.c.ex(MainApplication.mAppInstance).jW(bVar.key);
                                g.fA("removed sp " + bVar.key);
                                ClearSpDialog.this.dCi.dCh.remove(bVar);
                                ClearSpDialog.this.dCi.notifyDataSetChanged();
                                return false;
                            }
                            m.fr(MainApplication.mAppInstance).jW(bVar.key);
                            g.fA("removed sp " + bVar.key);
                            ClearSpDialog.this.dCi.dCh.remove(bVar);
                            ClearSpDialog.this.dCi.notifyDataSetChanged();
                            return false;
                        }
                        if (menuItem.getItemId() == 1) {
                            if (bVar.from == 1) {
                                com.ximalaya.ting.android.host.util.database.c.ex(MainApplication.mAppInstance).jW(bVar.key);
                                g.fA("removed sp " + bVar.key);
                                ClearSpDialog.this.dCi.dCh.remove(bVar);
                                ClearSpDialog.this.dCi.notifyDataSetChanged();
                            } else {
                                m.fr(MainApplication.mAppInstance).jW(bVar.key);
                                g.fA("removed sp " + bVar.key);
                                ClearSpDialog.this.dCi.dCh.remove(bVar);
                                ClearSpDialog.this.dCi.notifyDataSetChanged();
                            }
                            com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.lite.main.setting.debug.FindFragment3.ClearSpDialog.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Process.killProcess(Process.myPid());
                                }
                            }, 500L);
                            return false;
                        }
                        for (b bVar2 : ClearSpDialog.this.dCk) {
                            if (bVar2.from == 1) {
                                com.ximalaya.ting.android.host.util.database.c.ex(MainApplication.mAppInstance).jW(bVar2.key);
                            } else {
                                m.fr(MainApplication.mAppInstance).jW(bVar2.key);
                            }
                        }
                        ClearSpDialog.this.dCk.clear();
                        ClearSpDialog.this.dCi.notifyDataSetChanged();
                        g.fA("clear success");
                        return false;
                    }
                });
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
                PluginAgent.aspectOf().onItemLick(aVarA);
                f.Hn().c(new com.ximalaya.ting.lite.main.setting.debug.a(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        private void e(FrameLayout frameLayout) {
            FrameLayout frameLayout2 = new FrameLayout(this.mActivity);
            frameLayout2.setBackgroundResource(com.ximalaya.ting.android.a.a.e.main_card_bg);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 50.0f));
            layoutParams.gravity = 3;
            frameLayout.addView(frameLayout2, layoutParams);
            EditText editText = new EditText(this.mActivity);
            editText.setBackgroundColor(Color.parseColor("#eeeeee"));
            editText.setHint("search");
            frameLayout2.addView(editText);
            ImageView imageView = new ImageView(this.mActivity);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            imageView.setImageResource(com.ximalaya.ting.android.a.a.e.main_icon_clear_input);
            layoutParams2.gravity = 5;
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 10.0f);
            layoutParams2.rightMargin = com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 30.0f);
            imageView.setPadding(0, iD, 0, iD);
            frameLayout2.addView(imageView, layoutParams2);
            imageView.setOnClickListener(new AnonymousClass2(editText));
            AutoTraceHelper.d(imageView, "");
            editText.addTextChangedListener(new TextWatcher() { // from class: com.ximalaya.ting.lite.main.setting.debug.FindFragment3.ClearSpDialog.3
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    String string = editable.toString();
                    if (!TextUtils.isEmpty(ClearSpDialog.this.dCj) && !TextUtils.isEmpty(string) && !string.toLowerCase().equals(ClearSpDialog.this.dCj.toLowerCase())) {
                        ArrayList<b> arrayList = ClearSpDialog.this.dCk;
                        ArrayList<b> arrayList2 = new ArrayList<>();
                        for (b bVar : arrayList) {
                            if (bVar.key.toLowerCase().contains(string.toLowerCase())) {
                                arrayList2.add(bVar);
                            }
                        }
                        ClearSpDialog.this.dCi.dCh = arrayList2;
                        ClearSpDialog.this.dCi.notifyDataSetChanged();
                    } else if (ClearSpDialog.this.dCi.dCh != ClearSpDialog.this.dCk) {
                        ClearSpDialog.this.dCi.dCh = ClearSpDialog.this.dCk;
                        ClearSpDialog.this.dCi.notifyDataSetChanged();
                    }
                    ClearSpDialog.this.dCj = string;
                }
            });
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.debug.FindFragment3$ClearSpDialog$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ EditText dCp;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("FindFragment3.java", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.debug.FindFragment3$ClearSpDialog$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL);
            }

            AnonymousClass2(EditText editText) {
                this.dCp = editText;
            }

            static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
                anonymousClass2.dCp.setText("");
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                f.Hn().b(new com.ximalaya.ting.lite.main.setting.debug.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        @Override // com.ximalaya.ting.android.host.fragment.other.BaseCustomDialogFragment
        public BaseCustomDialogFragment.b NJ() {
            BaseCustomDialogFragment.b bVarNJ = super.NJ();
            bVarNJ.width = com.ximalaya.ting.android.framework.g.b.cm(this.mActivity);
            bVarNJ.height = com.ximalaya.ting.android.framework.g.b.cn(this.mActivity) - com.ximalaya.ting.android.framework.g.b.d(this.mActivity, 100.0f);
            bVarNJ.gravity = 80;
            return bVarNJ;
        }

        @Override // com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment
        protected void loadData() {
            this.dCk = new ArrayList<>();
            for (Map.Entry<String, ?> entry : m.fr(this.mActivity).getAll().entrySet()) {
                b bVar = new b();
                bVar.key = entry.getKey();
                bVar.value = entry.getValue();
                this.dCk.add(bVar);
            }
            for (Map.Entry<String, ?> entry2 : com.ximalaya.ting.android.host.util.database.c.ex(this.mActivity).getAll().entrySet()) {
                b bVar2 = new b();
                bVar2.key = entry2.getKey();
                bVar2.value = entry2.getValue();
                bVar2.from = 1;
                this.dCk.add(bVar2);
            }
            this.dCi = new a();
            a aVar = this.dCi;
            aVar.dCh = this.dCk;
            this.TK.setAdapter((ListAdapter) aVar);
        }
    }
}
