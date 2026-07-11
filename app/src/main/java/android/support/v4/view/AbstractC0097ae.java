package android.support.v4.view;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: android.support.v4.view.ae */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0097ae {

    /* JADX INFO: renamed from: a */
    private DataSetObservable f383a = new DataSetObservable();

    /* JADX INFO: renamed from: a */
    public abstract int mo358a();

    /* JADX INFO: renamed from: a */
    public int mo359a(Object obj) {
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m360a(int i) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Object mo361a(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* JADX INFO: renamed from: a */
    public Object m362a(ViewGroup viewGroup, int i) {
        return mo361a((View) viewGroup, i);
    }

    /* JADX INFO: renamed from: a */
    public void m363a(DataSetObserver dataSetObserver) {
        this.f383a.registerObserver(dataSetObserver);
    }

    /* JADX INFO: renamed from: a */
    public void m364a(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* JADX INFO: renamed from: a */
    public void m365a(View view) {
    }

    /* JADX INFO: renamed from: a */
    public void m366a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* JADX INFO: renamed from: a */
    public void m367a(ViewGroup viewGroup) {
        m365a((View) viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public void mo368a(ViewGroup viewGroup, int i, Object obj) {
        m366a((View) viewGroup, i, obj);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo369a(View view, Object obj);

    /* JADX INFO: renamed from: b */
    public float m370b(int i) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public Parcelable m371b() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m372b(DataSetObserver dataSetObserver) {
        this.f383a.unregisterObserver(dataSetObserver);
    }

    /* JADX INFO: renamed from: b */
    public void m373b(View view) {
    }

    /* JADX INFO: renamed from: b */
    public void m374b(View view, int i, Object obj) {
    }

    /* JADX INFO: renamed from: b */
    public void m375b(ViewGroup viewGroup) {
        m373b((View) viewGroup);
    }

    /* JADX INFO: renamed from: b */
    public void m376b(ViewGroup viewGroup, int i, Object obj) {
        m374b((View) viewGroup, i, obj);
    }

    /* JADX INFO: renamed from: c */
    public void m377c() {
        this.f383a.notifyChanged();
    }
}
