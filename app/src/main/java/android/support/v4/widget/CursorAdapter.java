package android.support.v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements InterfaceC0176c, Filterable {

    /* JADX INFO: renamed from: a */
    protected boolean f416a;

    /* JADX INFO: renamed from: b */
    protected boolean f417b;

    /* JADX INFO: renamed from: c */
    protected Cursor f418c;

    /* JADX INFO: renamed from: d */
    protected Context f419d;

    /* JADX INFO: renamed from: e */
    protected int f420e;

    /* JADX INFO: renamed from: f */
    protected C0166a f421f;

    /* JADX INFO: renamed from: g */
    protected DataSetObserver f422g;

    /* JADX INFO: renamed from: h */
    protected C0175b f423h;

    /* JADX INFO: renamed from: i */
    protected FilterQueryProvider f424i;

    @Override // android.support.v4.widget.InterfaceC0176c
    /* JADX INFO: renamed from: a */
    public Cursor mo494a() {
        return this.f418c;
    }

    @Override // android.support.v4.widget.InterfaceC0176c
    /* JADX INFO: renamed from: a */
    public Cursor mo495a(CharSequence charSequence) {
        return this.f424i != null ? this.f424i.runQuery(charSequence) : this.f418c;
    }

    /* JADX INFO: renamed from: a */
    public abstract View mo496a(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.support.v4.widget.InterfaceC0176c
    /* JADX INFO: renamed from: a */
    public void mo497a(Cursor cursor) {
        Cursor cursorMo499b = mo499b(cursor);
        if (cursorMo499b != null) {
            cursorMo499b.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo498a(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: b */
    public Cursor mo499b(Cursor cursor) {
        if (cursor == this.f418c) {
            return null;
        }
        Cursor cursor2 = this.f418c;
        if (cursor2 != null) {
            if (this.f421f != null) {
                cursor2.unregisterContentObserver(this.f421f);
            }
            if (this.f422g != null) {
                cursor2.unregisterDataSetObserver(this.f422g);
            }
        }
        this.f418c = cursor;
        if (cursor == null) {
            this.f420e = -1;
            this.f416a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        if (this.f421f != null) {
            cursor.registerContentObserver(this.f421f);
        }
        if (this.f422g != null) {
            cursor.registerDataSetObserver(this.f422g);
        }
        this.f420e = cursor.getColumnIndexOrThrow("_id");
        this.f416a = true;
        notifyDataSetChanged();
        return cursor2;
    }

    /* JADX INFO: renamed from: b */
    public View mo500b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo496a(context, cursor, viewGroup);
    }

    /* JADX INFO: renamed from: b */
    protected void m501b() {
        if (!this.f417b || this.f418c == null || this.f418c.isClosed()) {
            return;
        }
        this.f416a = this.f418c.requery();
    }

    @Override // android.support.v4.widget.InterfaceC0176c
    /* JADX INFO: renamed from: c */
    public CharSequence mo502c(Cursor cursor) {
        return cursor == null ? ConstantsUI.PREF_FILE_PATH : cursor.toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (!this.f416a || this.f418c == null) {
            return 0;
        }
        return this.f418c.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f416a) {
            return null;
        }
        this.f418c.moveToPosition(i);
        if (view == null) {
            view = mo500b(this.f419d, this.f418c, viewGroup);
        }
        mo498a(view, this.f419d, this.f418c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f423h == null) {
            this.f423h = new C0175b(this);
        }
        return this.f423h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (!this.f416a || this.f418c == null) {
            return null;
        }
        this.f418c.moveToPosition(i);
        return this.f418c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (this.f416a && this.f418c != null && this.f418c.moveToPosition(i)) {
            return this.f418c.getLong(this.f420e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f416a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f418c.moveToPosition(i)) {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        if (view == null) {
            view = mo496a(this.f419d, this.f418c, viewGroup);
        }
        mo498a(view, this.f419d, this.f418c);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
