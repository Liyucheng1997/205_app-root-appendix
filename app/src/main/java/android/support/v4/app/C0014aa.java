package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.app.aa */
/* JADX INFO: loaded from: classes.dex */
final class C0014aa implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C0015ab();

    /* JADX INFO: renamed from: a */
    C0016ac[] f53a;

    /* JADX INFO: renamed from: b */
    int[] f54b;

    /* JADX INFO: renamed from: c */
    C0042k[] f55c;

    public C0014aa() {
    }

    public C0014aa(Parcel parcel) {
        this.f53a = (C0016ac[]) parcel.createTypedArray(C0016ac.CREATOR);
        this.f54b = parcel.createIntArray();
        this.f55c = (C0042k[]) parcel.createTypedArray(C0042k.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.f53a, i);
        parcel.writeIntArray(this.f54b);
        parcel.writeTypedArray(this.f55c, i);
    }
}
