package android.support.v4.content;

import android.database.ContentObserver;

/* JADX INFO: renamed from: android.support.v4.content.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0067f extends ContentObserver {
    C0067f(C0066e x) { super(null); this.f261a = x; }


    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0066e f261a;

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        this.f261a.m259s();
    }
}
