package android.support.v4.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: android.support.v4.app.g */
/* JADX INFO: loaded from: classes.dex */
class C0038g {

    /* JADX INFO: renamed from: a */
    public Method f97a;

    /* JADX INFO: renamed from: b */
    public Method f98b;

    /* JADX INFO: renamed from: c */
    public ImageView f99c;

    C0038g(Activity activity) {
        try {
            this.f97a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
            this.f98b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            View viewFindViewById = activity.findViewById(R.id.home);
            if (viewFindViewById != null) {
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                if (viewGroup.getChildCount() == 2) {
                    View childAt = viewGroup.getChildAt(0);
                    View childAt2 = childAt.getId() != 16908332 ? childAt : viewGroup.getChildAt(1);
                    if (childAt2 instanceof ImageView) {
                        this.f99c = (ImageView) childAt2;
                    }
                }
            }
        }
    }
}
