package android.support.v4.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {

    /* JADX INFO: renamed from: j */
    protected int[] f449j;

    /* JADX INFO: renamed from: k */
    protected int[] f450k;

    /* JADX INFO: renamed from: l */
    String[] f451l;

    /* JADX INFO: renamed from: m */
    private int f452m;

    /* JADX INFO: renamed from: n */
    private InterfaceC0193t f453n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0194u f454o;

    /* JADX INFO: renamed from: a */
    private void m528a(String[] strArr) {
        if (this.f418c == null) {
            this.f449j = null;
            return;
        }
        int length = strArr.length;
        if (this.f449j == null || this.f449j.length != length) {
            this.f449j = new int[length];
        }
        for (int i = 0; i < length; i++) {
            this.f449j[i] = this.f418c.getColumnIndexOrThrow(strArr[i]);
        }
    }

    @Override // android.support.v4.widget.CursorAdapter
    /* JADX INFO: renamed from: a */
    public void mo498a(View view, Context context, Cursor cursor) {
        InterfaceC0194u interfaceC0194u = this.f454o;
        int length = this.f450k.length;
        int[] iArr = this.f449j;
        int[] iArr2 = this.f450k;
        for (int i = 0; i < length; i++) {
            View viewFindViewById = view.findViewById(iArr2[i]);
            if (viewFindViewById != null) {
                if (interfaceC0194u != null ? interfaceC0194u.m652a(viewFindViewById, cursor, iArr[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr[i]);
                    if (string == null) {
                        string = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (viewFindViewById instanceof TextView) {
                        m530a((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                        }
                        m529a((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m529a(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m530a(TextView textView, String str) {
        textView.setText(str);
    }

    @Override // android.support.v4.widget.CursorAdapter
    /* JADX INFO: renamed from: b */
    public Cursor mo499b(Cursor cursor) {
        Cursor cursorB = super.mo499b(cursor);
        m528a(this.f451l);
        return cursorB;
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.InterfaceC0176c
    /* JADX INFO: renamed from: c */
    public CharSequence mo502c(Cursor cursor) {
        if (this.f453n != null) {
            return this.f453n.m651a(cursor);
        }
        return this.f452m > -1 ? cursor.getString(this.f452m) : super.mo502c(cursor);
    }
}
