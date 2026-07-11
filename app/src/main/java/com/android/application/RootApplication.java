package com.android.application;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class RootApplication extends Application {

    /* JADX INFO: renamed from: a */
    public static DisplayMetrics f545a = new DisplayMetrics();

    /* JADX INFO: renamed from: b */
    public static SharedPreferences f546b;

    /* JADX INFO: renamed from: c */
    public static String f547c;

    /* JADX INFO: renamed from: d */
    public static String f548d;

    /* JADX INFO: renamed from: e */
    public static String f549e;

    /* JADX INFO: renamed from: f */
    public static String f550f;

    /* JADX INFO: renamed from: g */
    public static String f551g;

    /* JADX INFO: renamed from: h */
    public static String f552h;

    /* JADX INFO: renamed from: i */
    public static String f553i;

    /* JADX INFO: renamed from: j */
    public static String f554j;

    /* JADX INFO: renamed from: k */
    public static String f555k;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f547c = getApplicationContext().getFilesDir().getAbsolutePath();
        f548d = getApplicationContext().getCacheDir().getAbsolutePath();
        f555k = String.valueOf(f547c) + "/dict";
        f549e = String.valueOf(f548d) + "/piccache/";
        f550f = String.valueOf(f548d) + "/wordcardpiccache/";
        f551g = String.valueOf(f547c) + "/sound/";
        f552h = String.valueOf(f547c) + "/books/";
        f553i = String.valueOf(f547c) + "/readeveryday/";
        f554j = String.valueOf(f547c) + "/down_voices/";
        new File(f549e).mkdirs();
        new File(f550f).mkdirs();
        new File(f551g).mkdirs();
        new File(f552h).mkdirs();
        new File(f553i).mkdirs();
        new File(f554j).mkdirs();
        f546b = getSharedPreferences("ghosundict_sp", 0);
    }
}
