package com.ghosun.dict.p031f;

import android.content.SharedPreferences;
import java.io.File;
import p000a.p001a.p002a.C0000a;

/* JADX INFO: renamed from: com.ghosun.dict.f.l */
/* JADX INFO: loaded from: classes.dex */
public class C0572l extends C0000a {
    public String num;
    public String path;
    public int state = 0;
    public String url;

    public int freshState(SharedPreferences sharedPreferences) {
        this.state = sharedPreferences.getInt("downvoice_state_" + this.num, 0);
        if (!new File(this.path).exists()) {
            if (this.state == 2) {
                this.state = 0;
            }
            if (this.state == 4) {
                this.state = 5;
            }
        } else if (this.state == 0) {
            this.state = 2;
        }
        return this.state;
    }
}
