package android.support.v4.p010a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.a.b */
/* JADX INFO: loaded from: classes.dex */
class C0009b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    final InterfaceC0010c f9a;

    public C0009b(InterfaceC0010c interfaceC0010c) {
        this.f9a = interfaceC0010c;
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return this.f9a.mo8a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i) {
        return this.f9a.mo9a(i);
    }
}
