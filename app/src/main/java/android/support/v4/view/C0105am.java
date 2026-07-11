package android.support.v4.view;

import android.view.VelocityTracker;

/* JADX INFO: renamed from: android.support.v4.view.am */
/* JADX INFO: loaded from: classes.dex */
class C0105am implements InterfaceC0107ao {
    C0105am() {
    }

    @Override // android.support.v4.view.InterfaceC0107ao
    /* JADX INFO: renamed from: a */
    public float mo383a(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getXVelocity();
    }

    @Override // android.support.v4.view.InterfaceC0107ao
    /* JADX INFO: renamed from: b */
    public float mo384b(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getYVelocity();
    }
}
