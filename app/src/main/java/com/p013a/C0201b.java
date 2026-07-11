package com.p013a;

import com.tencent.p037mm.sdk.platformtools.Util;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C0201b {

    /* JADX INFO: renamed from: a */
    public final long f527a = 1000;

    /* JADX INFO: renamed from: b */
    public final long f528b = Util.MILLSECONDS_OF_MINUTE;

    /* JADX INFO: renamed from: c */
    public final long f529c = Util.MILLSECONDS_OF_HOUR;

    /* JADX INFO: renamed from: d */
    public final long f530d = Util.MILLSECONDS_OF_DAY;

    /* JADX INFO: renamed from: e */
    private Calendar f531e;

    public C0201b() {
        m659a();
    }

    public C0201b(long j) {
        m659a().setTimeInMillis(j);
    }

    public C0201b(Date date) {
        m659a().setTime(date);
    }

    /* JADX INFO: renamed from: a */
    public C0201b m656a(int i) {
        m659a().add(5, i);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C0201b m657a(int i, int i2, int i3) {
        m659a();
        if (i >= 0) {
            this.f531e.set(11, i);
        }
        if (i2 >= 0) {
            this.f531e.set(12, i2);
        }
        if (i3 >= 0) {
            this.f531e.set(13, i3);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m658a(String str) {
        if (str == null) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return new SimpleDateFormat(str).format(m659a().getTime());
    }

    /* JADX INFO: renamed from: a */
    public Calendar m659a() {
        if (this.f531e == null) {
            this.f531e = Calendar.getInstance();
        }
        return this.f531e;
    }

    /* JADX INFO: renamed from: b */
    public long m660b() {
        return m659a().getTimeInMillis();
    }
}
