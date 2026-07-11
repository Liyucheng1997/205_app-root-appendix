package org.codehaus.jettison.json;

/* JADX INFO: loaded from: classes.dex */
public class JSONException extends Exception {

    /* JADX INFO: renamed from: a */
    private Throwable f2674a;

    public JSONException(String str) {
        super(str);
    }

    public JSONException(Throwable th) {
        super(th.getMessage());
        this.f2674a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f2674a;
    }
}
