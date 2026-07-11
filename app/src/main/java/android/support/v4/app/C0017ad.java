package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: android.support.v4.app.ad */
/* JADX INFO: loaded from: classes.dex */
final class C0017ad implements Parcelable.Creator {
    C0017ad() {
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0016ac createFromParcel(Parcel parcel) {
        return new C0016ac(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0016ac[] newArray(int i) {
        return new C0016ac[i];
    }
}
