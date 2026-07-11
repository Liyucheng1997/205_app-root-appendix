package android.support.v4.app;

import android.app.Activity;
import android.os.Build;
import android.support.v4.widget.InterfaceC0177d;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarDrawerToggle implements InterfaceC0177d {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC0033b f11a;

    /* JADX INFO: renamed from: b */
    private  Activity f12b;

    /* JADX INFO: renamed from: c */
    private boolean f13c;

    /* JADX INFO: renamed from: d */
    private C0036e f14d;

    /* JADX INFO: renamed from: e */
    private  int f15e;

    /* JADX INFO: renamed from: f */
    private  int f16f;

    /* JADX INFO: renamed from: g */
    private Object f17g;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f11a = new C0035d();
        } else {
            f11a = new C0034c();
        }
    }

    @Override // android.support.v4.widget.InterfaceC0177d
    /* JADX INFO: renamed from: a */
    public void mo11a(int i) {
    }

    @Override // android.support.v4.widget.InterfaceC0177d
    /* JADX INFO: renamed from: a */
    public void mo12a(View view) {
        this.f14d.m77a(1.0f);
        if (this.f13c) {
            this.f17g = f11a.mo75a(this.f17g, this.f12b, this.f15e);
        }
    }

    @Override // android.support.v4.widget.InterfaceC0177d
    /* JADX INFO: renamed from: a */
    public void mo13a(View view, float f) {
        float fM76a = this.f14d.m76a();
        this.f14d.m77a(f > 0.5f ? Math.max(fM76a, Math.max(0.0f, f - 0.5f) * 2.0f) : Math.min(fM76a, f * 2.0f));
    }

    @Override // android.support.v4.widget.InterfaceC0177d
    /* JADX INFO: renamed from: b */
    public void mo14b(View view) {
        this.f14d.m77a(0.0f);
        if (this.f13c) {
            this.f17g = f11a.mo75a(this.f17g, this.f12b, this.f16f);
        }
    }
}
