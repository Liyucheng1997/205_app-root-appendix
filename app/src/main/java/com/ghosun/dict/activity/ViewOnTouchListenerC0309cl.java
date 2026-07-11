package com.ghosun.dict.activity;

import android.view.MotionEvent;
import android.view.View;
import com.ghosun.dict.activity.p024a.DialogC0240a;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cl */
/* JADX INFO: loaded from: classes.dex */
class ViewOnTouchListenerC0309cl implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1677a;

    ViewOnTouchListenerC0309cl(WordCardExamActivity wordCardExamActivity) {
        this.f1677a = wordCardExamActivity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        String strSubstring;
        switch (motionEvent.getAction()) {
            case 0:
                this.f1677a.f1135b = (int) motionEvent.getX();
                this.f1677a.f1136c = (int) motionEvent.getY();
                return false;
            case 1:
                if (Math.abs(motionEvent.getY() - this.f1677a.f1136c) <= 10.0f && Math.abs(motionEvent.getX() - this.f1677a.f1135b) <= 10.0f) {
                    try {
                        if (this.f1677a.f1153t.getSelectionStart() >= 0 && this.f1677a.f1153t.getSelectionEnd() >= 0 && this.f1677a.f1153t.getSelectionStart() < this.f1677a.f1153t.getSelectionEnd()) {
                            String strTrim = this.f1677a.f1153t.getText().subSequence(this.f1677a.f1153t.getSelectionStart(), this.f1677a.f1153t.getSelectionEnd()).toString().trim();
                            if (C0204e.m668b(strTrim)) {
                                strSubstring = strTrim;
                            } else {
                                int length = strTrim.length();
                                int i = 0;
                                int i2 = -1;
                                for (int i3 = 0; i3 < length; i3++) {
                                    if (Character.isLetter(strTrim.charAt(i3))) {
                                        if (i2 == -1) {
                                            i2 = i3;
                                        } else {
                                            i = i3;
                                        }
                                        if (i == length - 1) {
                                            i = length;
                                        }
                                    } else if (i2 != -1) {
                                        i = i3;
                                        strSubstring = strTrim.substring(i2, i);
                                    }
                                }
                                strSubstring = strTrim.substring(i2, i);
                            }
                            DialogC0240a dialogC0240a = new DialogC0240a(this.f1677a);
                            dialogC0240a.f1570c = strSubstring;
                            dialogC0240a.f1569b = -1;
                            dialogC0240a.show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                return false;
            default:
                return false;
        }
        return false;
    }
}
