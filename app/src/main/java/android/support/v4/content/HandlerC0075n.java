package android.support.v4.content;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: android.support.v4.content.n */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0075n extends Handler {
    private HandlerC0075n() {
    }

    /* synthetic */ HandlerC0075n(ThreadFactoryC0070i threadFactoryC0070i) {
        this();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C0074m c0074m = (C0074m) message.obj;
        switch (message.what) {
            case 1:
                c0074m.f275a.m266e(c0074m.f276b[0]);
                break;
            case 2:
                c0074m.f275a.m271b(c0074m.f276b);
                break;
        }
    }
}
