package com.ghosun.ecreader.p033b;

import android.speech.tts.TextToSpeech;
import java.util.Locale;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.f */
/* JADX INFO: loaded from: classes.dex */
class C0608f implements TextToSpeech.OnInitListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0607e f2442a;

    C0608f(DialogC0607e dialogC0607e) {
        this.f2442a = dialogC0607e;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i) {
        if (i == 0) {
            int language = this.f2442a.f2439v.setLanguage(Locale.ENGLISH);
            if (language != -1 && language != -2) {
                this.f2442a.f2430m.setClickable(true);
            } else {
                this.f2442a.f2430m.setVisibility(8);
                this.f2442a.f2439v = null;
            }
        }
    }
}
