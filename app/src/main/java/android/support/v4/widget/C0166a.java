package android.support.v4.widget;

import android.database.ContentObserver;

/* JADX INFO: renamed from: android.support.v4.widget.a */
/* JADX INFO: loaded from: classes.dex */
class C0166a extends ContentObserver {
    C0166a(CursorAdapter x) { super(null); this.f475a = x; }


    /* JADX INFO: renamed from: a */
    final /* synthetic */ CursorAdapter f475a;

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        this.f475a.m501b();
    }
}
