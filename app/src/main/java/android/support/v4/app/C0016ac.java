package android.support.v4.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: renamed from: android.support.v4.app.ac */
/* JADX INFO: loaded from: classes.dex */
final class C0016ac implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C0017ad();

    /* JADX INFO: renamed from: a */
    final String f56a;

    /* JADX INFO: renamed from: b */
    final int f57b;

    /* JADX INFO: renamed from: c */
    final boolean f58c;

    /* JADX INFO: renamed from: d */
    final int f59d;

    /* JADX INFO: renamed from: e */
    final int f60e;

    /* JADX INFO: renamed from: f */
    final String f61f;

    /* JADX INFO: renamed from: g */
    final boolean f62g;

    /* JADX INFO: renamed from: h */
    final boolean f63h;

    /* JADX INFO: renamed from: i */
    final Bundle f64i;

    /* JADX INFO: renamed from: j */
    Bundle f65j;

    /* JADX INFO: renamed from: k */
    ComponentCallbacksC0044m f66k;

    public C0016ac(Parcel parcel) {
        this.f56a = parcel.readString();
        this.f57b = parcel.readInt();
        this.f58c = parcel.readInt() != 0;
        this.f59d = parcel.readInt();
        this.f60e = parcel.readInt();
        this.f61f = parcel.readString();
        this.f62g = parcel.readInt() != 0;
        this.f63h = parcel.readInt() != 0;
        this.f64i = parcel.readBundle();
        this.f65j = parcel.readBundle();
    }

    public C0016ac(ComponentCallbacksC0044m componentCallbacksC0044m) {
        this.f56a = componentCallbacksC0044m.getClass().getName();
        this.f57b = componentCallbacksC0044m.f167o;
        this.f58c = componentCallbacksC0044m.f176x;
        this.f59d = componentCallbacksC0044m.f143F;
        this.f60e = componentCallbacksC0044m.f144G;
        this.f61f = componentCallbacksC0044m.f145H;
        this.f62g = componentCallbacksC0044m.f148K;
        this.f63h = componentCallbacksC0044m.f147J;
        this.f64i = componentCallbacksC0044m.f169q;
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC0044m m45a(FragmentActivity fragmentActivity, ComponentCallbacksC0044m componentCallbacksC0044m) {
        if (this.f66k != null) {
            return this.f66k;
        }
        if (this.f64i != null) {
            this.f64i.setClassLoader(fragmentActivity.getClassLoader());
        }
        this.f66k = ComponentCallbacksC0044m.m91a(fragmentActivity, this.f56a, this.f64i);
        if (this.f65j != null) {
            this.f65j.setClassLoader(fragmentActivity.getClassLoader());
            this.f66k.f165m = this.f65j;
        }
        this.f66k.m94a(this.f57b, componentCallbacksC0044m);
        this.f66k.f176x = this.f58c;
        this.f66k.f178z = true;
        this.f66k.f143F = this.f59d;
        this.f66k.f144G = this.f60e;
        this.f66k.f145H = this.f61f;
        this.f66k.f148K = this.f62g;
        this.f66k.f147J = this.f63h;
        this.f66k.f139B = fragmentActivity.f28b;
        if (C0054w.f191a) {
            Log.v("FragmentManager", "Instantiated fragment " + this.f66k);
        }
        return this.f66k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f56a);
        parcel.writeInt(this.f57b);
        parcel.writeInt(this.f58c ? 1 : 0);
        parcel.writeInt(this.f59d);
        parcel.writeInt(this.f60e);
        parcel.writeString(this.f61f);
        parcel.writeInt(this.f62g ? 1 : 0);
        parcel.writeInt(this.f63h ? 1 : 0);
        parcel.writeBundle(this.f64i);
        parcel.writeBundle(this.f65j);
    }
}
