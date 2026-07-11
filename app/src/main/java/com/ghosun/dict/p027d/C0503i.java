package com.ghosun.dict.p027d;

import android.content.Context;
import android.content.SharedPreferences;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0234k;
import com.ghosun.dict.p023a.C0236m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import p000a.p001a.p002a.C0000a;

/* JADX INFO: renamed from: com.ghosun.dict.d.i */
/* JADX INFO: loaded from: classes.dex */
public class C0503i {

    /* JADX INFO: renamed from: c */
    public static int f2062c;

    /* JADX INFO: renamed from: d */
    public static boolean f2063d;

    /* JADX INFO: renamed from: a */
    public int f2064a;

    /* JADX INFO: renamed from: b */
    public int f2065b;

    /* JADX INFO: renamed from: e */
    public List f2066e;

    /* JADX INFO: renamed from: f */
    public List f2067f;

    /* JADX INFO: renamed from: a */
    public static void m1406a(int i) {
        f2062c = i;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putInt("sort_type", f2062c);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: e */
    public static int m1407e() {
        return f2062c;
    }

    /* JADX INFO: renamed from: f */
    public static void m1408f() {
        f2062c = (f2062c % 3) + 1;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putInt("sort_type", f2062c);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: g */
    public static void m1409g() {
        f2063d = !f2063d;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putBoolean("word_show_meaning", f2063d);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m1410a() {
        SharedPreferences sharedPreferences = MyApplication.f546b;
        this.f2064a = sharedPreferences.getInt("word_show_remember_type", 0);
        this.f2065b = sharedPreferences.getInt("word_show_remember_id", -1);
        f2062c = sharedPreferences.getInt("sort_type", 0);
        f2063d = sharedPreferences.getBoolean("word_show_meaning", false);
    }

    /* JADX INFO: renamed from: a */
    public void m1411a(int i, int i2) {
        this.f2064a = i;
        this.f2065b = i2;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putInt("word_show_remember_type", this.f2064a);
        editorEdit.putInt("word_show_remember_id", this.f2065b);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m1412a(Context context) {
        this.f2066e = new C0236m(context).m863a();
        C0234k c0234k = new C0234k(context);
        c0234k.m832c();
        this.f2067f = c0234k.m828a();
    }

    /* JADX INFO: renamed from: b */
    public void m1413b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f2066e);
        this.f2066e.clear();
        for (int size = arrayList.size(); size > 0; size = arrayList.size()) {
            int iNextInt = new Random().nextInt(size);
            this.f2066e.add((C0000a) arrayList.get(iNextInt));
            arrayList.remove(iNextInt);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1414c() {
        Collections.sort(this.f2066e, new C0505k(this, null));
    }

    /* JADX INFO: renamed from: d */
    public void m1415d() {
        Collections.sort(this.f2066e, new C0504j(this, null));
    }

    /* JADX INFO: renamed from: h */
    public void m1416h() {
        this.f2067f.clear();
    }

    /* JADX INFO: renamed from: i */
    public void m1417i() {
        this.f2066e.clear();
    }
}
