package com.ghosun.dict.activity;

import android.view.MotionEvent;
import android.view.View;
import com.ghosun.dict.activity.p024a.DialogC0240a;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cc */
/* JADX INFO: loaded from: classes.dex */
class ViewOnTouchListenerC0300cc implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1667a;

    ViewOnTouchListenerC0300cc(WordCardExam1Activity wordCardExam1Activity) {
        this.f1667a = wordCardExam1Activity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        String strSubstring;
        switch (motionEvent.getAction()) {
            case 0:
                this.f1667a.f1097b = (int) motionEvent.getX();
                this.f1667a.f1098c = (int) motionEvent.getY();
                return false;
            case 1:
                if (Math.abs(motionEvent.getY() - this.f1667a.f1098c) <= 10.0f && Math.abs(motionEvent.getX() - this.f1667a.f1097b) <= 10.0f) {
                    try {
                        if (this.f1667a.f1115t.getSelectionStart() >= 0 && this.f1667a.f1115t.getSelectionEnd() >= 0 && this.f1667a.f1115t.getSelectionStart() < this.f1667a.f1115t.getSelectionEnd()) {
                            String strTrim = this.f1667a.f1115t.getText().subSequence(this.f1667a.f1115t.getSelectionStart(), this.f1667a.f1115t.getSelectionEnd()).toString().trim();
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
                            DialogC0240a dialogC0240a = new DialogC0240a(this.f1667a);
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
