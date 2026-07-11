package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: android.support.v4.app.k */
/* JADX INFO: loaded from: classes.dex */
final class C0042k implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C0043l();

    /* JADX INFO: renamed from: a */
    final int[] f128a;

    /* JADX INFO: renamed from: b */
    final int f129b;

    /* JADX INFO: renamed from: c */
    final int f130c;

    /* JADX INFO: renamed from: d */
    final String f131d;

    /* JADX INFO: renamed from: e */
    final int f132e;

    /* JADX INFO: renamed from: f */
    final int f133f;

    /* JADX INFO: renamed from: g */
    final CharSequence f134g;

    /* JADX INFO: renamed from: h */
    final int f135h;

    /* JADX INFO: renamed from: i */
    final CharSequence f136i;

    public C0042k(Parcel parcel) {
        this.f128a = parcel.createIntArray();
        this.f129b = parcel.readInt();
        this.f130c = parcel.readInt();
        this.f131d = parcel.readString();
        this.f132e = parcel.readInt();
        this.f133f = parcel.readInt();
        this.f134g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f135h = parcel.readInt();
        this.f136i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
    }

    public C0042k(C0054w c0054w, RunnableC0040i runnableC0040i) {
        int size = 0;
        for (C0041j c0041j = runnableC0040i.f101b; c0041j != null; c0041j = c0041j.f119a) {
            if (c0041j.f127i != null) {
                size += c0041j.f127i.size();
            }
        }
        this.f128a = new int[size + (runnableC0040i.f103d * 7)];
        if (!runnableC0040i.f110k) {
            throw new IllegalStateException("Not on back stack");
        }
        int i = 0;
        for (C0041j c0041j2 = runnableC0040i.f101b; c0041j2 != null; c0041j2 = c0041j2.f119a) {
            int i2 = i + 1;
            this.f128a[i] = c0041j2.f121c;
            int i3 = i2 + 1;
            this.f128a[i2] = c0041j2.f122d != null ? c0041j2.f122d.f167o : -1;
            int i4 = i3 + 1;
            this.f128a[i3] = c0041j2.f123e;
            int i5 = i4 + 1;
            this.f128a[i4] = c0041j2.f124f;
            int i6 = i5 + 1;
            this.f128a[i5] = c0041j2.f125g;
            int i7 = i6 + 1;
            this.f128a[i6] = c0041j2.f126h;
            if (c0041j2.f127i != null) {
                int size2 = c0041j2.f127i.size();
                int i8 = i7 + 1;
                this.f128a[i7] = size2;
                int i9 = 0;
                while (i9 < size2) {
                    this.f128a[i8] = ((ComponentCallbacksC0044m) c0041j2.f127i.get(i9)).f167o;
                    i9++;
                    i8++;
                }
                i = i8;
            } else {
                i = i7 + 1;
                this.f128a[i7] = 0;
            }
        }
        this.f129b = runnableC0040i.f108i;
        this.f130c = runnableC0040i.f109j;
        this.f131d = runnableC0040i.f112m;
        this.f132e = runnableC0040i.f114o;
        this.f133f = runnableC0040i.f115p;
        this.f134g = runnableC0040i.f116q;
        this.f135h = runnableC0040i.f117r;
        this.f136i = runnableC0040i.f118s;
    }

    /* JADX INFO: renamed from: a */
    public RunnableC0040i m87a(C0054w c0054w) {
        RunnableC0040i runnableC0040i = new RunnableC0040i(c0054w);
        int i = 0;
        int i2 = 0;
        while (i2 < this.f128a.length) {
            C0041j c0041j = new C0041j();
            int i3 = i2 + 1;
            c0041j.f121c = this.f128a[i2];
            if (C0054w.f191a) {
                Log.v("FragmentManager", "Instantiate " + runnableC0040i + " op #" + i + " base fragment #" + this.f128a[i3]);
            }
            int i4 = i3 + 1;
            int i5 = this.f128a[i3];
            if (i5 >= 0) {
                c0041j.f122d = (ComponentCallbacksC0044m) c0054w.f197f.get(i5);
            } else {
                c0041j.f122d = null;
            }
            int i6 = i4 + 1;
            c0041j.f123e = this.f128a[i4];
            int i7 = i6 + 1;
            c0041j.f124f = this.f128a[i6];
            int i8 = i7 + 1;
            c0041j.f125g = this.f128a[i7];
            int i9 = i8 + 1;
            c0041j.f126h = this.f128a[i8];
            int i10 = i9 + 1;
            int i11 = this.f128a[i9];
            if (i11 > 0) {
                c0041j.f127i = new ArrayList(i11);
                int i12 = 0;
                while (i12 < i11) {
                    if (C0054w.f191a) {
                        Log.v("FragmentManager", "Instantiate " + runnableC0040i + " set remove fragment #" + this.f128a[i10]);
                    }
                    c0041j.f127i.add((ComponentCallbacksC0044m) c0054w.f197f.get(this.f128a[i10]));
                    i12++;
                    i10++;
                }
            }
            runnableC0040i.m82a(c0041j);
            i++;
            i2 = i10;
        }
        runnableC0040i.f108i = this.f129b;
        runnableC0040i.f109j = this.f130c;
        runnableC0040i.f112m = this.f131d;
        runnableC0040i.f114o = this.f132e;
        runnableC0040i.f110k = true;
        runnableC0040i.f115p = this.f133f;
        runnableC0040i.f116q = this.f134g;
        runnableC0040i.f117r = this.f135h;
        runnableC0040i.f118s = this.f136i;
        runnableC0040i.m81a(1);
        return runnableC0040i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f128a);
        parcel.writeInt(this.f129b);
        parcel.writeInt(this.f130c);
        parcel.writeString(this.f131d);
        parcel.writeInt(this.f132e);
        parcel.writeInt(this.f133f);
        TextUtils.writeToParcel(this.f134g, parcel, 0);
        parcel.writeInt(this.f135h);
        TextUtils.writeToParcel(this.f136i, parcel, 0);
    }
}
