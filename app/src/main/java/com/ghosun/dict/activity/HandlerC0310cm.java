package com.ghosun.dict.activity;

import android.os.Handler;
import android.os.Message;
import com.ghosun.dict.p031f.C0547ad;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cm */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0310cm extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1678a;

    HandlerC0310cm(WordCardExamActivity wordCardExamActivity) {
        this.f1678a = wordCardExamActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f1678a.f1159z.check(((C0547ad) this.f1678a.f1125D.questions.get(message.what)).q_id);
    }
}
