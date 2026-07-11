package android.support.v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {

    /* JADX INFO: renamed from: j */
    private int f446j;

    /* JADX INFO: renamed from: k */
    private int f447k;

    /* JADX INFO: renamed from: l */
    private LayoutInflater f448l;

    @Override // android.support.v4.widget.CursorAdapter
    /* JADX INFO: renamed from: a */
    public View mo496a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f448l.inflate(this.f446j, viewGroup, false);
    }

    @Override // android.support.v4.widget.CursorAdapter
    /* JADX INFO: renamed from: b */
    public View mo500b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f448l.inflate(this.f447k, viewGroup, false);
    }
}
