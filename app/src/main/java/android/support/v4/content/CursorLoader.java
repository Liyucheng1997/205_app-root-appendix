package android.support.v4.content;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader {

    /* JADX INFO: renamed from: f */
     C0067f f237f;

    /* JADX INFO: renamed from: g */
    Uri f238g;

    /* JADX INFO: renamed from: h */
    String[] f239h;

    /* JADX INFO: renamed from: i */
    String f240i;

    /* JADX INFO: renamed from: j */
    String[] f241j;

    /* JADX INFO: renamed from: k */
    String f242k;

    /* JADX INFO: renamed from: l */
    Cursor f243l;

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo230b(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (m253m()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f243l;
        this.f243l = cursor;
        if (m251k()) {
            super.mo230b((Object) cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    /* JADX INFO: renamed from: a */
    void m228a(Cursor cursor, ContentObserver contentObserver) {
        cursor.registerContentObserver(this.f237f);
    }

    @Override // android.support.v4.content.AsyncTaskLoader, android.support.v4.content.C0066e
    /* JADX INFO: renamed from: a */
    public void mo221a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo221a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f238g);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f239h));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f240i);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f241j));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f242k);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f243l);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f260s);
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo220a(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Cursor mo225d() {
        Cursor cursorQuery = m250j().getContentResolver().query(this.f238g, this.f239h, this.f240i, this.f241j, this.f242k);
        if (cursorQuery != null) {
            cursorQuery.getCount();
            m228a(cursorQuery, this.f237f);
        }
        return cursorQuery;
    }

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: g */
    protected void mo232g() {
        if (this.f243l != null) {
            mo230b(this.f243l);
        }
        if (m258r() || this.f243l == null) {
            m255o();
        }
    }

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: h */
    protected void mo233h() {
        m223b();
    }

    @Override // android.support.v4.content.C0066e
    /* JADX INFO: renamed from: i */
    protected void mo234i() {
        super.mo234i();
        mo233h();
        if (this.f243l != null && !this.f243l.isClosed()) {
            this.f243l.close();
        }
        this.f243l = null;
    }
}
