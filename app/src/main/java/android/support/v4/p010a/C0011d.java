package android.support.v4.p010a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.a.d */
/* JADX INFO: loaded from: classes.dex */
class C0011d implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0010c f10a;

    public C0011d(InterfaceC0010c interfaceC0010c) {
        this.f10a = interfaceC0010c;
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return this.f10a.mo8a(parcel, null);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.f10a.mo8a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i) {
        return this.f10a.mo9a(i);
    }
}
