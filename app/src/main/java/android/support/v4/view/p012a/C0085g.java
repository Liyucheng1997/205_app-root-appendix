package android.support.v4.view.p012a;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.view.a.g */
/* JADX INFO: loaded from: classes.dex */
public class C0085g {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC0086h f378a;

    /* JADX INFO: renamed from: b */
    private final Object f379b;

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            f378a = new C0087i();
        } else {
            f378a = new C0089k();
        }
    }

    public C0085g() {
        this.f379b = f378a.mo343a(this);
    }

    public C0085g(Object obj) {
        this.f379b = obj;
    }

    /* JADX INFO: renamed from: a */
    public C0079a m339a(int i) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Object m340a() {
        return this.f379b;
    }

    /* JADX INFO: renamed from: a */
    public List m341a(String str, int i) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m342a(int i, int i2, Bundle bundle) {
        return false;
    }
}
