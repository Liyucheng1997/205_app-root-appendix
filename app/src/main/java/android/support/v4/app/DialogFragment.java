package android.support.v4.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends ComponentCallbacksC0044m implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    int f18a = 0;

    /* JADX INFO: renamed from: b */
    int f19b = 0;

    /* JADX INFO: renamed from: c */
    boolean f20c = true;

    /* JADX INFO: renamed from: d */
    boolean f21d = true;

    /* JADX INFO: renamed from: e */
    int f22e = -1;

    /* JADX INFO: renamed from: f */
    Dialog f23f;

    /* JADX INFO: renamed from: g */
    boolean f24g;

    /* JADX INFO: renamed from: h */
    boolean f25h;

    /* JADX INFO: renamed from: i */
    boolean f26i;

    /* JADX INFO: renamed from: a */
    public int m15a() {
        return this.f19b;
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: a */
    public void mo16a(Activity activity) {
        super.mo16a(activity);
        if (this.f26i) {
            return;
        }
        this.f25h = false;
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: a */
    public void mo17a(Bundle bundle) {
        super.mo17a(bundle);
        this.f21d = this.f144G == 0;
        if (bundle != null) {
            this.f18a = bundle.getInt("android:style", 0);
            this.f19b = bundle.getInt("android:theme", 0);
            this.f20c = bundle.getBoolean("android:cancelable", true);
            this.f21d = bundle.getBoolean("android:showsDialog", this.f21d);
            this.f22e = bundle.getInt("android:backStackId", -1);
        }
    }

    /* JADX INFO: renamed from: a */
    void m18a(boolean z) {
        if (this.f25h) {
            return;
        }
        this.f25h = true;
        this.f26i = false;
        if (this.f23f != null) {
            this.f23f.dismiss();
            this.f23f = null;
        }
        this.f24g = true;
        if (this.f22e >= 0) {
            m116i().mo136a(this.f22e, 1);
            this.f22e = -1;
            return;
        }
        AbstractC0018ae abstractC0018aeMo135a = m116i().mo135a();
        abstractC0018aeMo135a.mo49a(this);
        if (z) {
            abstractC0018aeMo135a.mo50b();
        } else {
            abstractC0018aeMo135a.mo48a();
        }
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: b */
    public LayoutInflater mo19b(Bundle bundle) {
        if (!this.f21d) {
            return super.mo19b(bundle);
        }
        this.f23f = m21c(bundle);
        switch (this.f18a) {
            case 3:
                this.f23f.getWindow().addFlags(24);
            case 1:
            case 2:
                this.f23f.requestWindowFeature(1);
                break;
        }
        return this.f23f != null ? (LayoutInflater) this.f23f.getContext().getSystemService("layout_inflater") : (LayoutInflater) this.f140C.getSystemService("layout_inflater");
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: b */
    public void mo20b() {
        super.mo20b();
        if (this.f26i || this.f25h) {
            return;
        }
        this.f25h = true;
    }

    /* JADX INFO: renamed from: c */
    public Dialog m21c(Bundle bundle) {
        return new Dialog(m112g(), m15a());
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: c */
    public void mo22c() {
        super.mo22c();
        if (this.f23f != null) {
            this.f24g = false;
            this.f23f.show();
        }
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: d */
    public void mo23d() {
        super.mo23d();
        if (this.f23f != null) {
            this.f23f.hide();
        }
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: d */
    public void mo24d(Bundle bundle) {
        Bundle bundle2;
        super.mo24d(bundle);
        if (this.f21d) {
            View viewJ = m118j();
            if (viewJ != null) {
                if (viewJ.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                this.f23f.setContentView(viewJ);
            }
            this.f23f.setOwnerActivity(m112g());
            this.f23f.setCancelable(this.f20c);
            this.f23f.setOnCancelListener(this);
            this.f23f.setOnDismissListener(this);
            if (bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
                return;
            }
            this.f23f.onRestoreInstanceState(bundle2);
        }
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: e */
    public void mo25e() {
        super.mo25e();
        if (this.f23f != null) {
            this.f24g = true;
            this.f23f.dismiss();
            this.f23f = null;
        }
    }

    @Override // android.support.v4.app.ComponentCallbacksC0044m
    /* JADX INFO: renamed from: e */
    public void mo26e(Bundle bundle) {
        Bundle bundleOnSaveInstanceState;
        super.mo26e(bundle);
        if (this.f23f != null && (bundleOnSaveInstanceState = this.f23f.onSaveInstanceState()) != null) {
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        if (this.f18a != 0) {
            bundle.putInt("android:style", this.f18a);
        }
        if (this.f19b != 0) {
            bundle.putInt("android:theme", this.f19b);
        }
        if (!this.f20c) {
            bundle.putBoolean("android:cancelable", this.f20c);
        }
        if (!this.f21d) {
            bundle.putBoolean("android:showsDialog", this.f21d);
        }
        if (this.f22e != -1) {
            bundle.putInt("android:backStackId", this.f22e);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f24g) {
            return;
        }
        m18a(true);
    }
}
