package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.app.l */
/* JADX INFO: loaded from: classes.dex */
final class C0043l implements Parcelable.Creator {
    C0043l() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0042k createFromParcel(Parcel parcel) {
        return new C0042k(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0042k[] newArray(int i) {
        return new C0042k[i];
    }
}
