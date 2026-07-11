package android.support.v4.app;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: android.support.v4.app.p */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0047p extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ FragmentActivity f180a;

    HandlerC0047p(FragmentActivity fragmentActivity) {
        this.f180a = fragmentActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                if (this.f180a.f32f) {
                    this.f180a.m33a(false);
                }
                break;
            case 2:
                this.f180a.m30a();
                this.f180a.f28b.m181e();
                break;
            default:
                super.handleMessage(message);
                break;
        }
    }
}
