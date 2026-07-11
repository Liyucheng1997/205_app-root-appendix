package com.android.p016c;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.view.Window;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: com.android.c.b */
/* JADX INFO: loaded from: classes.dex */
class DialogC0211b extends Dialog {

    /* JADX INFO: renamed from: a */
    DialogInterface.OnCancelListener f571a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractAsyncTaskC0210a f572b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC0211b(AbstractAsyncTaskC0210a abstractAsyncTaskC0210a, Context context) {
        super(context);
        this.f572b = abstractAsyncTaskC0210a;
        this.f571a = new DialogInterfaceOnCancelListenerC0212c(this);
        Window window = getWindow();
        window.setBackgroundDrawable(new BitmapDrawable());
        window.setGravity(17);
        setCancelable(true);
        setContentView(new ProgressBar(context));
        m715a(abstractAsyncTaskC0210a.f559c);
    }

    /* JADX INFO: renamed from: a */
    public void m715a(boolean z) {
        setOnCancelListener(z ? this.f571a : null);
    }
}
