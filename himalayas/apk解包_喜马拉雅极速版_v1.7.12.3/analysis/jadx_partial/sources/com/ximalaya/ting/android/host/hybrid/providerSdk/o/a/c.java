package com.ximalaya.ting.android.host.hybrid.providerSdk.o.a;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.view.dialog.l;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c extends l {
    private com.ximalaya.ting.android.hybridview.e.d.a bPy;
    private String bSf;
    private String bSg;
    private boolean bSh;
    private List<JSONObject> list;

    public c(Context context) {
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
        window.setWindowAnimations(com.ximalaya.ting.android.host.a.i.host_popup_window_from_bottom_animation);
        LH();
    }

    public c T(List<JSONObject> list) throws Exception {
        this.list = new ArrayList();
        if (list != null) {
            this.list.addAll(list);
            return this;
        }
        throw new Exception("empty data");
    }

    public c d(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        this.bPy = aVar;
        return this;
    }

    public c dL(boolean z) {
        this.bSh = z;
        return this;
    }

    public c he(String str) {
        this.bSg = str;
        return this;
    }

    public c hf(String str) {
        this.bSf = str;
        return this;
    }

    private void LH() {
        ListView listView = (ListView) findViewById(com.ximalaya.ting.android.host.a.e.lv_content_base_dialog);
        TextView textView = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.tv_edit_dialog);
        TextView textView2 = (TextView) findViewById(com.ximalaya.ting.android.host.a.e.title);
        if (!TextUtils.isEmpty(this.bSg)) {
            textView.setText(this.bSg);
        }
        if (!TextUtils.isEmpty(this.bSf)) {
            textView2.setVisibility(0);
            textView2.setText(this.bSf);
        }
        listView.setAdapter((ListAdapter) new a(this.list.size(), this.list, LayoutInflater.from(getContext())));
        listView.setOnItemClickListener(new AnonymousClass1());
        textView.setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("JsSdkActionSheetDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.JsSdkActionSheetDialog$1", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 119);
        }

        AnonymousClass1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new d(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }

        static final void a(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            TextView textView;
            if (view != null && (textView = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title)) != null && textView.getTag() != null) {
                String str = (String) textView.getTag();
                if (c.this.bPy != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (c.this.bSh) {
                            jSONObject.put("id", str);
                        } else {
                            jSONObject.put("buttonIndex", str);
                        }
                        c.this.bPy.b(z.bp(jSONObject));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            c.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.o.a.c$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("JsSdkActionSheetDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.providerSdk.ui.dialog.JsSdkActionSheetDialog$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_8);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (c.this.bPy != null && !c.this.bSh) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("buttonIndex", "-1");
                    c.this.bPy.b(z.bp(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            c.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    class a extends BaseAdapter {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private LayoutInflater RR;
        private List<JSONObject> bPA;
        private int cs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("JsSdkActionSheetDialog.java", a.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 196);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        public a(int i, List<JSONObject> list, LayoutInflater layoutInflater) {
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
            if (layoutInflater != null) {
                int i2 = com.ximalaya.ting.android.host.a.f.host_component_actionsheet_item;
                view = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i2), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
                TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_title);
                ImageView imageView = (ImageView) view.findViewById(com.ximalaya.ting.android.host.a.e.iv_icon);
                String strOptString = this.bPA.get(i).optString("icon");
                if (!TextUtils.isEmpty(strOptString)) {
                    c.this.a(imageView, strOptString);
                } else {
                    imageView.setVisibility(8);
                }
                String strOptString2 = this.bPA.get(i).optString("color");
                if (!TextUtils.isEmpty(strOptString2)) {
                    try {
                        textView.setTextColor(Color.parseColor(strOptString2));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                textView.setText(this.bPA.get(i).optString("text"));
                textView.setTag(this.bPA.get(i).optString("id"));
            }
            return view;
        }

        static final View a(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar2) {
            return layoutInflater.inflate(i, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            com.ximalaya.ting.android.framework.c.h.bZ(getContext()).a(imageView, str, com.ximalaya.ting.android.host.a.d.host_image_default_145, com.ximalaya.ting.android.framework.g.b.d(getContext(), 30.0f), com.ximalaya.ting.android.framework.g.b.d(getContext(), 30.0f));
        } else {
            imageView.setImageResource(com.ximalaya.ting.android.hybridview.f.aC(str, "drawable"));
        }
    }
}
