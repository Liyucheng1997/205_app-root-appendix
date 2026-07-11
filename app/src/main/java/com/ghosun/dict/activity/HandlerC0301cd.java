package com.ghosun.dict.activity;

import android.os.Handler;
import android.os.Message;
import com.ghosun.dict.p031f.C0547ad;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cd */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0301cd extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1668a;

    HandlerC0301cd(WordCardExam1Activity wordCardExam1Activity) {
        this.f1668a = wordCardExam1Activity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f1668a.f1121z.check(((C0547ad) this.f1668a.f1086D.questions.get(message.what)).q_id);
    }
}
