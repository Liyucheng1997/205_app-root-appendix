package android.support.v4.view;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.p010a.C0008a;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.bt */
/* JADX INFO: loaded from: classes.dex */
public class C0139bt extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR = C0008a.m7a(new C0140bu());

    /* JADX INFO: renamed from: a */
    int f404a;

    /* JADX INFO: renamed from: b */
    Parcelable f405b;

    /* JADX INFO: renamed from: c */
    ClassLoader f406c;

    C0139bt(Parcel parcel, ClassLoader classLoader) {
        super(parcel);
        classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
        this.f404a = parcel.readInt();
        this.f405b = parcel.readParcelable(classLoader);
        this.f406c = classLoader;
    }

    public C0139bt(Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f404a + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f404a);
        parcel.writeParcelable(this.f405b, i);
    }
}
