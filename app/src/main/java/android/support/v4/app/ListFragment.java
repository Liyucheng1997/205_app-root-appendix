package android.support.v4.app;

import android.R;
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

/* JADX INFO: loaded from: classes.dex */
public class ListFragment extends ComponentCallbacksC0044m {

    /* JADX INFO: renamed from: a */
    ListAdapter f42a;

    /* JADX INFO: renamed from: b */
    ListView f43b;

    /* JADX INFO: renamed from: c */
    View f44c;

    /* JADX INFO: renamed from: d */
    TextView f45d;

    /* JADX INFO: renamed from: e */
    View f46e;

    /* JADX INFO: renamed from: f */
    View f47f;

    /* JADX INFO: renamed from: g */
    CharSequence f48g;

    /* JADX INFO: renamed from: h */
    boolean f49h;

    /* JADX INFO: renamed from: i */
    private final Handler f50i = new Handler();

    /* JADX INFO: renamed from: Y */
    private final Runnable f40Y = new RunnableC0019af(this);

    /* JADX INFO: renamed from: Z */
    private final AdapterView.OnItemClickListener f41Z = new C0020ag(this);

    /* JADX INFO: renamed from: a */
    private void m37a() {
        if (this.f43b != null) {
            return;
        }
        View viewJ = m118j();
        if (viewJ == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (viewJ instanceof ListView) {
            this.f43b = (ListView) viewJ;
        } else {
            this.f45d = (TextView) viewJ.findViewById(16711681);
            if (this.f45d == null) {
                this.f44c = viewJ.findViewById(R.id.empty);
            } else {
                this.f45d.setVisibility(8);
            }
            this.f46e = viewJ.findViewById(16711682);
            this.f47f = viewJ.findViewById(16711683);
            View viewFindViewById = viewJ.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            this.f43b = (ListView) viewFindViewById;
            if (this.f44c != null) {
                this.f43b.setEmptyView(this.f44c);
            } else if (this.f48g != null) {
                this.f45d.setText(this.f48g);
                this.f43b.setEmptyView(this.f45d);
            }
        }
        this.f49h = true;
        this.f43b.setOnItemClickListener(this.f41Z);
        if (this.f42a != null) {
            ListAdapter listAdapter = this.f42a;
            this.f42a = null;
            m41a(listAdapter);
        } else if (this.f46e != null) {
            m38a(false, false);
        }
        this.f50i.post(this.f40Y);
    }

    /* JADX INFO: renamed from: a */
    private void m38a(boolean z, boolean z2) {
        m37a();
        if (this.f46e == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f49h == z) {
            return;
        }
        this.f49h = z;
        if (z) {
            if (z2) {
                this.f46e.startAnimation(AnimationUtils.loadAnimation(m112g(), R.anim.fade_out));
                this.f47f.startAnimation(AnimationUtils.loadAnimation(m112g(), R.anim.fade_in));
            } else {
                this.f46e.clearAnimation();
                this.f47f.clearAnimation();
            }
            this.f46e.setVisibility(8);
            this.f47f.setVisibility(0);
            return;
        }
        if (z2) {
            this.f46e.startAnimation(AnimationUtils.loadAnimation(m112g(), R.anim.fade_in));
            this.f47f.startAnimation(AnimationUtils.loadAnimation(m112g(), R.anim.fade_out));
        } else {
            this.f46e.clearAnimation();
            this.f47f.clearAnimation();
        }
        this.f46e.setVisibility(0);
        this.f47f.setVisibility(8);
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: a */
    public View mo39a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity fragmentActivityG = m112g();
        FrameLayout frameLayout = new FrameLayout(fragmentActivityG);
        LinearLayout linearLayout = new LinearLayout(fragmentActivityG);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(fragmentActivityG, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(fragmentActivityG);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(m112g());
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(m112g());
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: a */
    public void mo40a(View view, Bundle bundle) {
        super.mo40a(view, bundle);
        m37a();
    }

    /* JADX INFO: renamed from: a */
    public void m41a(ListAdapter listAdapter) {
        boolean z = this.f42a != null;
        this.f42a = listAdapter;
        if (this.f43b != null) {
            this.f43b.setAdapter(listAdapter);
            if (this.f49h || z) {
                return;
            }
            m38a(true, m118j().getWindowToken() != null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42a(ListView listView, View view, int i, long j) {
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: e */
    public void mo25e() {
        this.f50i.removeCallbacks(this.f40Y);
        this.f43b = null;
        this.f49h = false;
        this.f47f = null;
        this.f46e = null;
        this.f44c = null;
        this.f45d = null;
        super.mo25e();
    }
}
