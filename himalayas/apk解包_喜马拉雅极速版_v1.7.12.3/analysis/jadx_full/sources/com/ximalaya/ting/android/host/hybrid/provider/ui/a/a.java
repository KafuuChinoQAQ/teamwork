package com.ximalaya.ting.android.host.hybrid.provider.ui.a;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.f.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a extends l {
    private com.ximalaya.ting.android.hybridview.e.d.a bPy;
    private List<j<String, String>> list;

    public a(Context context) {
        super(context);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(com.ximalaya.ting.android.host.a.f.component_actionsheet_dialog);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setGravity(80);
        window.setAttributes(attributes);
        window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.ComponentPopupWindowAnimation);
        LH();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a x(Map<String, String> map) throws Exception {
        this.list = new ArrayList();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.list.add(new j<>(entry.getKey(), entry.getValue()));
            }
            return this;
        }
        throw new Exception("empty data");
    }

    public a b(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        this.bPy = aVar;
        return this;
    }

    private void LH() {
        ListView listView = (ListView) findViewById(com.ximalaya.ting.android.host.a.e.lv_content_base_dialog);
        View viewFindViewById = findViewById(com.ximalaya.ting.android.host.a.e.tv_edit_dialog);
        listView.setAdapter((ListAdapter) new C0217a(this.list.size(), this.list, LayoutInflater.from(getContext())));
        listView.setOnItemClickListener(new AnonymousClass1());
        viewFindViewById.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(viewFindViewById, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ActionSheetDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.actionsheet.ActionSheetDialog$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 87);
        }

        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new b(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }

        static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            TextView textView;
            if (view != null && (textView = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title)) != null && textView.getTag() != null) {
                String str = (String) textView.getTag();
                if (a.this.bPy != null) {
                    a.this.bPy.b(z.bp(str));
                }
            }
            a.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.a.a$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ActionSheetDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.actionsheet.ActionSheetDialog$2", "android.view.View", "v", "", "void"), 104);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            a.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.a.a$a, reason: collision with other inner class name */
    class C0217a extends BaseAdapter {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private LayoutInflater RR;
        private List<j<String, String>> bPA;
        private int cs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ActionSheetDialog.java", C0217a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        public C0217a(int i, List<j<String, String>> list, LayoutInflater layoutInflater) {
            this.cs = 0;
            this.bPA = null;
            this.RR = null;
            this.cs = i;
            this.bPA = list;
            this.RR = layoutInflater;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.cs;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater layoutInflater = this.RR;
            if (layoutInflater == null) {
                return view;
            }
            int i2 = com.ximalaya.ting.android.host.a.f.component_actionsheet_item;
            View view2 = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            TextView textView = (TextView) view2.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
            textView.setText(this.bPA.get(i).first);
            textView.setTag(this.bPA.get(i).second);
            return view2;
        }

        static final View a(C0217a c0217a, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
            return layoutInflater.inflate(i, viewGroup);
        }
    }
}
