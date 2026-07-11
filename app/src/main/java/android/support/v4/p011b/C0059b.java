package android.support.v4.p011b;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: android.support.v4.b.b */
/* JADX INFO: loaded from: classes.dex */
public class C0059b extends Writer {

    /* JADX INFO: renamed from: a */
    private final String f223a;

    /* JADX INFO: renamed from: b */
    private StringBuilder f224b = new StringBuilder(128);

    public C0059b(String str) {
        this.f223a = str;
    }

    /* JADX INFO: renamed from: a */
    private void m198a() {
        if (this.f224b.length() > 0) {
            Log.d(this.f223a, this.f224b.toString());
            this.f224b.delete(0, this.f224b.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m198a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m198a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m198a();
            } else {
                this.f224b.append(c);
            }
        }
    }
}
