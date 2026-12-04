package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TTDislikeListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f1976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1977b;
    private AdapterView.OnItemClickListener c;

    public TTDislikeListView(Context context) {
        super(context);
        this.c = new AnonymousClass1();
        a();
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new AnonymousClass1();
        a();
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new AnonymousClass1();
        a();
    }

    public void setMaterialMeta(k kVar) {
        this.f1976a = kVar;
    }

    private void a() {
        super.setOnItemClickListener(this.c);
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1977b = onItemClickListener;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView$1$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass1.onItemClick_aroundBody0((AnonymousClass1) objArr2[0], (AdapterView) objArr2[1], (View) objArr2[2], org.a.b.a.b.bM(objArr2[3]), org.a.b.a.b.bN(objArr2[4]), (org.a.a.a) objArr2[5]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TTDislikeListView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.bytedance.sdk.openadsdk.dislike.TTDislikeListView$1", "android.widget.AdapterView:android.view.View:int:long", "arg0:arg1:arg2:arg3", "", "void"), 57);
        }

        AnonymousClass1() {
        }

        static final void onItemClick_aroundBody0(AnonymousClass1 anonymousClass1, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            if (TTDislikeListView.this.getAdapter() != null && TTDislikeListView.this.getAdapter().getItem(i) != null && (TTDislikeListView.this.getAdapter().getItem(i) instanceof FilterWord)) {
                FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i);
                if (!filterWord.hasSecondOptions()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(filterWord);
                    if (TTDislikeListView.this.f1976a != null) {
                        d.a(TTDislikeListView.this.f1976a, arrayList);
                    }
                }
                try {
                    if (TTDislikeListView.this.f1977b != null) {
                        TTDislikeListView.this.f1977b.onItemClick(adapterView, view, i, j);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new AjcClosure1(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }
}
