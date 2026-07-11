package android.support.v4.widget;

import android.view.View;

/* JADX INFO: renamed from: android.support.v4.widget.h */
/* JADX INFO: loaded from: classes.dex */
class C0181h extends AbstractC0174ah {

    /* JADX INFO: renamed from: a */
     /* synthetic */ DrawerLayout f509a;

    /* JADX INFO: renamed from: b */
    private  int f510b;

    /* JADX INFO: renamed from: c */
    private C0172af f511c;

    /* JADX INFO: renamed from: d */
    private  Runnable f512d;

    /* JADX INFO: renamed from: b */
    private void m605b() {
        View viewM511a = this.f509a.m511a(this.f510b == 3 ? 5 : 3);
        if (viewM511a != null) {
            this.f509a.m526i(viewM511a);
        }
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public int mo590a(View view) {
        return view.getWidth();
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public int mo591a(View view, int i, int i2) {
        if (this.f509a.m516a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = this.f509a.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    /* JADX INFO: renamed from: a */
    public void m606a() {
        this.f509a.removeCallbacks(this.f512d);
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public void mo592a(int i) {
        this.f509a.m513a(this.f510b, i, this.f511c.m581c());
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public void mo593a(int i, int i2) {
        this.f509a.postDelayed(this.f512d, 160L);
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public void mo594a(View view, float f, float f2) {
        int width;
        float fM521d = this.f509a.m521d(view);
        int width2 = view.getWidth();
        if (this.f509a.m516a(view, 3)) {
            width = (f > 0.0f || (f == 0.0f && fM521d > 0.5f)) ? 0 : -width2;
        } else {
            width = this.f509a.getWidth();
            if (f < 0.0f || (f == 0.0f && fM521d < 0.5f)) {
                width -= width2;
            }
        }
        this.f511c.m571a(width, view.getTop());
        this.f509a.invalidate();
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public void mo595a(View view, int i, int i2, int i3, int i4) {
        int width = view.getWidth();
        float width2 = this.f509a.m516a(view, 3) ? (width + i) / width : (this.f509a.getWidth() - i) / width;
        this.f509a.m519b(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        this.f509a.invalidate();
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: a */
    public boolean mo596a(View view, int i) {
        return this.f509a.m524g(view) && this.f509a.m516a(view, this.f510b) && this.f509a.m509a(view) == 0;
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: b */
    public int mo598b(View view, int i, int i2) {
        return view.getTop();
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: b */
    public void mo599b(int i, int i2) {
        View viewM511a = (i & 1) == 1 ? this.f509a.m511a(3) : this.f509a.m511a(5);
        if (viewM511a == null || this.f509a.m509a(viewM511a) != 0) {
            return;
        }
        this.f511c.m569a(viewM511a, i2);
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: b */
    public void mo600b(View view, int i) {
        ((C0178e) view.getLayoutParams()).f504c = false;
        m605b();
    }

    @Override // android.support.v4.widget.AbstractC0174ah
    /* JADX INFO: renamed from: b */
    public boolean mo601b(int i) {
        return false;
    }
}
