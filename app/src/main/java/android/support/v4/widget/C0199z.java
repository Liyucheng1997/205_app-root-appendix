package android.support.v4.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.widget.z */
/* JADX INFO: loaded from: classes.dex */
class C0199z extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR = new C0167aa();

    /* JADX INFO: renamed from: a */
    boolean f524a;

    C0199z(Parcel parcel) {
        super(parcel);
        this.f524a = parcel.readInt() != 0;
    }

    C0199z(Parcelable parcelable) {
        super(parcelable);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f524a ? 1 : 0);
    }
}
