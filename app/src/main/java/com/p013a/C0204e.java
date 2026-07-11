package com.p013a;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.a.e */
/* JADX INFO: loaded from: classes.dex */
public class C0204e {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x000a, code lost:
    
        r0 = r2.length();
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m663a(String str, int i) {
        int length;
        try {
            if (i >= str.length()) {
                length = str.length();
            } else {
                length = i;
                while (length < str.length()) {
                    if (Character.isLetter(str.charAt(length))) {
                        length++;
                    }
                }
                length = str.length();
            }
        } catch (Exception e) {
            length = str.length();
        }
        return length;
    }

    /* JADX INFO: renamed from: a */
    public static String m664a(long j) {
        long j2 = 1024 * 1024;
        long j3 = j2 * 1024;
        if (j >= j3) {
            return String.format("%.1f GB", Float.valueOf(j / j3));
        }
        if (j >= j2) {
            float f = j / j2;
            return String.format(f > 100.0f ? "%.0f MB" : "%.1f MB", Float.valueOf(f));
        }
        if (j < 1024) {
            return String.format("%d B", Long.valueOf(j));
        }
        float f2 = j / 1024;
        return String.format(f2 > 100.0f ? "%.0f KB" : "%.1f KB", Float.valueOf(f2));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m665a(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return obj == obj2;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m666a(String str) {
        return str == null || str.length() <= 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m667b(String str, int i) {
        int length = 0;
        try {
            if (i >= str.length()) {
                length = str.length();
            } else {
                while (i >= 0 && i != 0) {
                    if (!Character.isLetter(str.charAt(i))) {
                        length = i + 1;
                        break;
                    }
                    i--;
                }
            }
        } catch (Exception e) {
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m668b(String str) {
        try {
            if (m666a(str)) {
                return false;
            }
            return Pattern.compile("[a-zA-Z]*").matcher(str).matches();
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m669c(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = charArray[i] == 12288 ? ' ' : (charArray[i] <= 65280 || charArray[i] >= 65375) ? charArray[i] : (char) (charArray[i] - 65248);
        }
        return new String(charArray);
    }
}
