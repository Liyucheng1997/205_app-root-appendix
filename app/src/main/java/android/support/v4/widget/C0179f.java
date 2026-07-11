package android.support.v4.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.widget.f */
/* JADX INFO: loaded from: classes.dex */
public class C0179f extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR = new C0180g();

    /* JADX INFO: renamed from: a */
    int f506a;

    /* JADX INFO: renamed from: b */
    int f507b;

    /* JADX INFO: renamed from: c */
    int f508c;

    public C0179f(Parcel parcel) {
        super(parcel);
        this.f506a = 0;
        this.f507b = 0;
        this.f508c = 0;
        this.f506a = parcel.readInt();
    }

    public C0179f(Parcelable parcelable) {
        super(parcelable);
        this.f506a = 0;
        this.f507b = 0;
        this.f508c = 0;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f506a);
    }
}
