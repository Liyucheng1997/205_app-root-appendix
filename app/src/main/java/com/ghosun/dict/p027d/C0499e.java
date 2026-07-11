package com.ghosun.dict.p027d;

import android.content.SharedPreferences;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.d.e */
/* JADX INFO: loaded from: classes.dex */
public class C0499e {

    /* JADX INFO: renamed from: a */
    public int f2038a;

    /* JADX INFO: renamed from: b */
    public int f2039b;

    /* JADX INFO: renamed from: c */
    public int f2040c;

    /* JADX INFO: renamed from: d */
    public int f2041d;

    /* JADX INFO: renamed from: e */
    public int f2042e;

    /* JADX INFO: renamed from: f */
    private int f2043f;

    /* JADX INFO: renamed from: g */
    private boolean f2044g;

    /* JADX INFO: renamed from: a */
    public final int m1380a() {
        return this.f2043f;
    }

    /* JADX INFO: renamed from: a */
    public void m1381a(int i, SharedPreferences sharedPreferences) {
        this.f2038a = i;
        int[] iArrM1383a = m1383a(i);
        if (i == 7) {
            this.f2040c = R.color.list_divider_7;
        } else {
            this.f2040c = R.color.list_divider_13;
        }
        this.f2042e = iArrM1383a[0];
        this.f2041d = iArrM1383a[1];
        this.f2039b = iArrM1383a[2];
        if (i == 7) {
            this.f2044g = true;
        } else {
            this.f2044g = false;
        }
        this.f2043f = this.f2044g ? R.color.nightbackground : R.color.white;
        m1384b(sharedPreferences);
    }

    /* JADX INFO: renamed from: a */
    public void m1382a(SharedPreferences sharedPreferences) {
        this.f2038a = sharedPreferences.getInt("skinId", 0);
        this.f2044g = sharedPreferences.getBoolean("mode_night", false);
        this.f2043f = this.f2044g ? R.color.nightbackground : R.color.white;
    }

    /* JADX INFO: renamed from: a */
    public int[] m1383a(int i) {
        int[] iArr = new int[3];
        switch (i) {
            case 2:
                iArr[0] = R.drawable.level_2;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_2;
                iArr[2] = R.color.list_divider_2;
                return iArr;
            case 3:
                iArr[0] = R.drawable.level_3;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_3;
                iArr[2] = R.color.list_divider_3;
                return iArr;
            case 4:
                iArr[0] = R.drawable.level_4;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_4;
                iArr[2] = R.color.list_divider_4;
                return iArr;
            case 5:
                iArr[0] = R.drawable.level_5;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_5;
                iArr[2] = R.color.list_divider_5;
                return iArr;
            case 6:
                iArr[0] = R.drawable.level_6;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_6;
                iArr[2] = R.color.list_divider_6;
                return iArr;
            case 7:
                iArr[0] = R.drawable.level_7;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_7;
                iArr[2] = R.color.list_divider_7;
                return iArr;
            case 8:
                iArr[0] = R.drawable.level_8;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_8;
                iArr[2] = R.color.list_divider_8;
                return iArr;
            case 9:
                iArr[0] = R.drawable.level_9;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_9;
                iArr[2] = R.color.list_divider_9;
                return iArr;
            case 10:
                iArr[0] = R.drawable.level_10;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_10;
                iArr[2] = R.color.list_divider_10;
                return iArr;
            case 11:
                iArr[0] = R.drawable.level_11;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_11;
                iArr[2] = R.color.list_divider_11;
                return iArr;
            case 12:
                iArr[0] = R.drawable.level_12;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_12;
                iArr[2] = R.color.list_divider_12;
                return iArr;
            default:
                iArr[0] = R.drawable.level_1;
                iArr[1] = R.drawable.setting_ibtn_bg_selector_1;
                iArr[2] = R.color.list_divider_1;
                return iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1384b(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("skinId", this.f2038a);
        editorEdit.putBoolean("mode_night", this.f2044g);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public boolean m1385b() {
        return this.f2044g;
    }

    /* JADX INFO: renamed from: c */
    public int m1386c() {
        return this.f2044g ? R.color.listdividercolor : this.f2039b;
    }

    /* JADX INFO: renamed from: c */
    public void m1387c(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (this.f2043f == R.color.white) {
            this.f2043f = R.color.gray;
            editorEdit.putBoolean("mode_night", true);
        } else {
            this.f2043f = R.color.white;
            editorEdit.putBoolean("mode_night", false);
        }
        editorEdit.commit();
    }
}
