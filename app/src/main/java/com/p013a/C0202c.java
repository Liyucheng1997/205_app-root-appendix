package com.p013a;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.a.c */
/* JADX INFO: loaded from: classes.dex */
public class C0202c {
    /* JADX WARN: Code duplicated, block: B:39:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static long m661a(File file) throws Throwable {
        Exception e = null;
        Throwable th = null;
        FileInputStream fileInputStream = null;
        long jAvailable = 0;
        if (file.exists()) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    jAvailable += m661a(file2);
                }
            } else {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            jAvailable = fileInputStream.available();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception eL) {
                                    e.printStackTrace();
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    } catch (Throwable thL) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            }
        }
        return jAvailable;
    }
}
