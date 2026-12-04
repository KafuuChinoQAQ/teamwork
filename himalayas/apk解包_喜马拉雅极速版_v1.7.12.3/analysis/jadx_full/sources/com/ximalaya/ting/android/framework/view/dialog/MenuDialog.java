package com.ximalaya.ting.android.framework.view.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MenuDialog extends l {
    protected ListView TK;
    private TextView Uf;
    protected Activity bzl;
    protected List<String> bzm;
    protected MenuAdapter bzn;
    private AdapterView.OnItemClickListener bzo;
    protected a bzp;
    protected int bzq;
    protected boolean bzr;
    protected int bzs;
    protected String mTitle;

    public interface a {
        void b(String str, b bVar);
    }

    public abstract class MenuAdapter extends BaseAdapter {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("MenuDialog.java", MenuAdapter.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 74);
        }

        public abstract void a(String str, b bVar);

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        public MenuAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return MenuDialog.this.bzm.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return MenuDialog.this.bzm.get(i);
        }

        static final View a(MenuAdapter menuAdapter, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            if (view == null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(MenuDialog.this.bzl);
                int iLj = MenuDialog.this.Lj();
                view = (View) com.ximalaya.a.c.Hm().a(new i(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iLj), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(iLj), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                bVar = MenuDialog.this.new b();
                view.setTag(bVar);
                bVar.bzv = (TextView) view.findViewById(com.ximalaya.ting.android.framework.c.g.group_item);
                bVar.bzu = (ImageView) view.findViewById(com.ximalaya.ting.android.framework.c.g.new_feature);
                switch (MenuDialog.this.bzq) {
                    case 0:
                        bVar.bzu.setImageResource(com.ximalaya.ting.android.framework.c.f.framework_new_img);
                        break;
                    case 1:
                        bVar.bzu.setImageResource(com.ximalaya.ting.android.framework.c.f.framework_wifi_device_selected);
                        break;
                }
            } else {
                bVar = (b) view.getTag();
            }
            bVar.bzv.setText(MenuDialog.this.bzm.get(i));
            if (i == MenuDialog.this.bzs) {
                bVar.bzu.setVisibility(0);
            } else {
                bVar.bzu.setVisibility(8);
            }
            a(MenuDialog.this.bzm.get(i), bVar);
            return view;
        }
    }

    public class b {
        public ImageView bzu;
        public TextView bzv;

        public b() {
        }
    }

    public MenuDialog(Activity activity, List<String> list) {
        this(activity, list, false, null, null);
    }

    public MenuDialog(Activity activity, List<String> list, boolean z, AdapterView.OnItemClickListener onItemClickListener, a aVar) {
        super(activity, com.ximalaya.ting.android.framework.c.k.menuDialog);
        this.mTitle = "请选择需要的操作";
        this.bzq = 0;
        this.bzr = false;
        this.bzs = -1;
        this.bzl = activity;
        this.bzm = list;
        this.bzo = onItemClickListener;
        this.bzp = aVar;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(getLayoutId());
        if (this.bzr) {
            LinearLayout linearLayout = (LinearLayout) findViewById(com.ximalaya.ting.android.framework.c.g.context_ll);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = com.ximalaya.ting.android.framework.g.b.d(getContext(), 350.0f);
            linearLayout.setLayoutParams(layoutParams);
        }
        this.TK = (ListView) findViewById(com.ximalaya.ting.android.framework.c.g.listview);
        this.Uf = (TextView) findViewById(com.ximalaya.ting.android.framework.c.g.title_tv);
        this.Uf.setText(this.mTitle);
        this.bzn = new MenuAdapter() { // from class: com.ximalaya.ting.android.framework.view.dialog.MenuDialog.1
            @Override // com.ximalaya.ting.android.framework.view.dialog.MenuDialog.MenuAdapter
            public void a(String str, b bVar) {
                if (MenuDialog.this.bzp != null) {
                    MenuDialog.this.bzp.b(str, bVar);
                }
            }
        };
        this.TK.setAdapter((ListAdapter) this.bzn);
    }

    public void L(List<String> list) {
        this.bzm = list;
        MenuAdapter menuAdapter = this.bzn;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.bzo = onItemClickListener;
    }

    @Override // com.ximalaya.ting.android.framework.view.dialog.l, com.ximalaya.ting.android.firework.dialog.a, android.app.Dialog
    public void show() {
        super.show();
        this.TK.setOnItemClickListener(this.bzo);
    }

    protected int Lj() {
        return com.ximalaya.ting.android.framework.c.i.framework_menu_dialog_item;
    }

    protected int getLayoutId() {
        return com.ximalaya.ting.android.framework.c.i.framework_menu_dialog;
    }
}
