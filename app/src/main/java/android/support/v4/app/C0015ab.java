package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.app.ab */
/* JADX INFO: loaded from: classes.dex */
final class C0015ab implements Parcelable.Creator {
    C0015ab() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0014aa createFromParcel(Parcel parcel) {
        return new C0014aa(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0014aa[] newArray(int i) {
        return new C0014aa[i];
    }
}
