package com.ghosun.dict.activity;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ej */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0361ej extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ViewOnClickListenerC0360ei f1766a;

    HandlerC0361ej(ViewOnClickListenerC0360ei viewOnClickListenerC0360ei) {
        this.f1766a = viewOnClickListenerC0360ei;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        this.f1766a.f1764b = false;
        this.f1766a.f1765c.m1154a(this.f1766a.f1765c.f1385c + 1);
    }
}
