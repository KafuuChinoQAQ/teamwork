package android.support.v4.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ListFragment extends Fragment {
    ListAdapter EZ;
    ListView Fa;
    TextView Fb;
    View Fc;
    View Fd;
    CharSequence Fe;
    boolean Ff;
    View mEmptyView;
    private final Handler mHandler = new Handler();
    private final Runnable EX = new Runnable() { // from class: android.support.v4.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListFragment.this.Fa.focusableViewAvailable(ListFragment.this.Fa);
        }
    };
    private final AdapterView.OnItemClickListener EY = new AnonymousClass2();

    public void onListItemClick(ListView listView, View view, int i, long j) {
    }

    /* JADX INFO: renamed from: android.support.v4.app.ListFragment$2, reason: invalid class name */
    class AnonymousClass2 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ListFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "android.support.v4.app.ListFragment$2", "android.widget.AdapterView:android.view.View:int:long", "parent:v:position:id", "", "void"), 62);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            ListFragment.this.onListItemClick((ListView) adapterView, view, i, j);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new s(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(context, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(context);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(context);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        this.mHandler.removeCallbacks(this.EX);
        this.Fa = null;
        this.Ff = false;
        this.Fd = null;
        this.Fc = null;
        this.mEmptyView = null;
        this.Fb = null;
        super.onDestroyView();
    }

    public void setListAdapter(ListAdapter listAdapter) {
        boolean z = this.EZ != null;
        this.EZ = listAdapter;
        ListView listView = this.Fa;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.Ff || z) {
                return;
            }
            e(true, getView().getWindowToken() != null);
        }
    }

    private void e(boolean z, boolean z2) {
        gh();
        View view = this.Fc;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.Ff == z) {
            return;
        }
        this.Ff = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.Fd.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.Fd.clearAnimation();
            }
            this.Fc.setVisibility(8);
            this.Fd.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.Fd.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.Fd.clearAnimation();
        }
        this.Fc.setVisibility(0);
        this.Fd.setVisibility(8);
    }

    private void gh() {
        if (this.Fa != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.Fa = (ListView) view;
        } else {
            this.Fb = (TextView) view.findViewById(16711681);
            TextView textView = this.Fb;
            if (textView == null) {
                this.mEmptyView = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.Fc = view.findViewById(16711682);
            this.Fd = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById == null) {
                    throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                }
                throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
            }
            this.Fa = (ListView) viewFindViewById;
            View view2 = this.mEmptyView;
            if (view2 != null) {
                this.Fa.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.Fe;
                if (charSequence != null) {
                    this.Fb.setText(charSequence);
                    this.Fa.setEmptyView(this.Fb);
                }
            }
        }
        this.Ff = true;
        this.Fa.setOnItemClickListener(this.EY);
        ListAdapter listAdapter = this.EZ;
        if (listAdapter != null) {
            this.EZ = null;
            setListAdapter(listAdapter);
        } else if (this.Fc != null) {
            e(false, false);
        }
        this.mHandler.post(this.EX);
    }
}
