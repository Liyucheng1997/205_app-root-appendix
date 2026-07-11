package com.p021b.p022a;

import android.content.SharedPreferences;
import com.android.application.RootApplication;
import com.tencent.p037mm.sdk.ConstantsUI;
import p000a.p001a.p002a.C0000a;

/* JADX INFO: renamed from: com.b.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0222a {
    /* JADX INFO: renamed from: a */
    public static boolean m751a(C0000a c0000a, String str) {
        if (RootApplication.f546b == null) {
            return false;
        }
        return m752a(c0000a, str.split(","));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m752a(C0000a c0000a, String[] strArr) {
        if (RootApplication.f546b == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = RootApplication.f546b.edit();
        for (String str : strArr) {
            try {
                String strTrim = str.trim();
                editorEdit.putString(strTrim, String.valueOf(c0000a.getFieldValue(strTrim)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        editorEdit.commit();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m753a(String str, C0000a c0000a) {
        if (RootApplication.f546b == null) {
            return false;
        }
        return m755a(str.split(","), c0000a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m754a(String str, Object obj) {
        if (RootApplication.f546b == null) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = RootApplication.f546b.edit();
            editorEdit.putString(str, String.valueOf(obj));
            editorEdit.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m755a(String[] strArr, C0000a c0000a) {
        if (RootApplication.f546b == null) {
            return false;
        }
        for (String str : strArr) {
            try {
                String strTrim = str.trim();
                c0000a.setFieldValue(strTrim, RootApplication.f546b.getString(strTrim, ConstantsUI.PREF_FILE_PATH));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return true;
    }
}
