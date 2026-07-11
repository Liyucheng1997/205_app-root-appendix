package android.support.v4.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: renamed from: android.support.v4.widget.b */
/* JADX INFO: loaded from: classes.dex */
class C0175b extends Filter {

    /* JADX INFO: renamed from: a */
    InterfaceC0176c f501a;

    C0175b(InterfaceC0176c interfaceC0176c) {
        this.f501a = interfaceC0176c;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f501a.mo502c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo495a = this.f501a.mo495a(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo495a != null) {
            filterResults.count = cursorMo495a.getCount();
            filterResults.values = cursorMo495a;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo494a = this.f501a.mo494a();
        if (filterResults.values == null || filterResults.values == cursorMo494a) {
            return;
        }
        this.f501a.mo497a((Cursor) filterResults.values);
    }
}
