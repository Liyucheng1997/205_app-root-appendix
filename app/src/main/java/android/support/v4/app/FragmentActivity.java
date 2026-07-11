package android.support.v4.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends Activity {

    /* JADX INFO: renamed from: a */
    final Handler f27a = new HandlerC0047p(this);

    /* JADX INFO: renamed from: b */
    final C0054w f28b = new C0054w();

    /* JADX INFO: renamed from: c */
    final InterfaceC0051t f29c = new C0048q(this);

    /* JADX INFO: renamed from: d */
    boolean f30d;

    /* JADX INFO: renamed from: e */
    boolean f31e;

    /* JADX INFO: renamed from: f */
    boolean f32f;

    /* JADX INFO: renamed from: g */
    boolean f33g;

    /* JADX INFO: renamed from: h */
    boolean f34h;

    /* JADX INFO: renamed from: i */
    boolean f35i;

    /* JADX INFO: renamed from: j */
    boolean f36j;

    /* JADX INFO: renamed from: k */
    boolean f37k;

    /* JADX INFO: renamed from: l */
    HashMap f38l;

    /* JADX INFO: renamed from: m */
    C0023aj f39m;

    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x00ed. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    private static String m27a(View view) {
        String resourcePackageName;
        StringBuilder sb = new StringBuilder(128);
        sb.append(view.getClass().getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(view)));
        sb.append(' ');
        switch (view.getVisibility()) {
            case 0:
                sb.append('V');
                break;
            case 4:
                sb.append('I');
                break;
            case 8:
                sb.append('G');
                break;
            default:
                sb.append('.');
                break;
        }
        sb.append(view.isFocusable() ? 'F' : '.');
        sb.append(view.isEnabled() ? 'E' : '.');
        sb.append(view.willNotDraw() ? '.' : 'D');
        sb.append(view.isHorizontalScrollBarEnabled() ? 'H' : '.');
        sb.append(view.isVerticalScrollBarEnabled() ? 'V' : '.');
        sb.append(view.isClickable() ? 'C' : '.');
        sb.append(view.isLongClickable() ? 'L' : '.');
        sb.append(' ');
        sb.append(view.isFocused() ? 'F' : '.');
        sb.append(view.isSelected() ? 'S' : '.');
        sb.append(view.isPressed() ? 'P' : '.');
        sb.append(' ');
        sb.append(view.getLeft());
        sb.append(',');
        sb.append(view.getTop());
        sb.append('-');
        sb.append(view.getRight());
        sb.append(',');
        sb.append(view.getBottom());
        int id = view.getId();
        if (id != -1) {
            sb.append(" #");
            sb.append(Integer.toHexString(id));
            Resources resources = view.getResources();
            if (id != 0 && resources != null) {
                switch ((-16777216) & id) {
                    case 16777216:
                        resourcePackageName = "android";
                        String resourceTypeName = resources.getResourceTypeName(id);
                        String resourceEntryName = resources.getResourceEntryName(id);
                        sb.append(" ");
                        sb.append(resourcePackageName);
                        sb.append(":");
                        sb.append(resourceTypeName);
                        sb.append(FilePathGenerator.ANDROID_DIR_SEP);
                        sb.append(resourceEntryName);
                        break;
                    case 2130706432:
                        resourcePackageName = "app";
                        String resourceTypeName2 = resources.getResourceTypeName(id);
                        String resourceEntryName2 = resources.getResourceEntryName(id);
                        sb.append(" ");
                        sb.append(resourcePackageName);
                        sb.append(":");
                        sb.append(resourceTypeName2);
                        sb.append(FilePathGenerator.ANDROID_DIR_SEP);
                        sb.append(resourceEntryName2);
                        break;
                    default:
                        try {
                            resourcePackageName = resources.getResourcePackageName(id);
                            String resourceTypeName3 = resources.getResourceTypeName(id);
                            String resourceEntryName3 = resources.getResourceEntryName(id);
                            sb.append(" ");
                            sb.append(resourcePackageName);
                            sb.append(":");
                            sb.append(resourceTypeName3);
                            sb.append(FilePathGenerator.ANDROID_DIR_SEP);
                            sb.append(resourceEntryName3);
                        } catch (Resources.NotFoundException e) {
                        }
                        break;
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m28a(String str, PrintWriter printWriter, View view) {
        ViewGroup viewGroup;
        int childCount;
        printWriter.print(str);
        if (view == null) {
            printWriter.println("null");
            return;
        }
        printWriter.println(m27a(view));
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        String str2 = str + "  ";
        for (int i = 0; i < childCount; i++) {
            m28a(str2, printWriter, viewGroup.getChildAt(i));
        }
    }

    /* JADX INFO: renamed from: a */
    C0023aj m29a(String str, boolean z, boolean z2) {
        if (this.f38l == null) {
            this.f38l = new HashMap();
        }
        C0023aj c0023aj = (C0023aj) this.f38l.get(str);
        if (c0023aj != null) {
            c0023aj.m55a(this);
            return c0023aj;
        }
        if (!z2) {
            return c0023aj;
        }
        C0023aj c0023aj2 = new C0023aj(str, this, z);
        this.f38l.put(str, c0023aj2);
        return c0023aj2;
    }

    /* JADX INFO: renamed from: a */
    protected void m30a() {
        this.f28b.m190m();
    }

    /* JADX INFO: renamed from: a */
    public void m31a(ComponentCallbacksC0044m componentCallbacksC0044m) {
    }

    /* JADX INFO: renamed from: a */
    void m32a(String str) {
        C0023aj c0023aj;
        if (this.f38l == null || (c0023aj = (C0023aj) this.f38l.get(str)) == null || c0023aj.f75g) {
            return;
        }
        c0023aj.m64h();
        this.f38l.remove(str);
    }

    /* JADX INFO: renamed from: a */
    void m33a(boolean z) {
        if (this.f33g) {
            return;
        }
        this.f33g = true;
        this.f34h = z;
        this.f27a.removeMessages(1);
        m36d();
    }

    /* JADX INFO: renamed from: b */
    public Object m34b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m35c() {
        if (Build.VERSION.SDK_INT >= 11) {
            C0039h.m79a(this);
        } else {
            this.f35i = true;
        }
    }

    /* JADX INFO: renamed from: d */
    void m36d() {
        if (this.f37k) {
            this.f37k = false;
            if (this.f39m != null) {
                if (this.f34h) {
                    this.f39m.m60d();
                } else {
                    this.f39m.m59c();
                }
            }
        }
        this.f28b.m193p();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 11) {
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f30d);
        printWriter.print("mResumed=");
        printWriter.print(this.f31e);
        printWriter.print(" mStopped=");
        printWriter.print(this.f32f);
        printWriter.print(" mReallyStopped=");
        printWriter.println(this.f33g);
        printWriter.print(str2);
        printWriter.print("mLoadersStarted=");
        printWriter.println(this.f37k);
        if (this.f39m != null) {
            printWriter.print(str);
            printWriter.print("Loader Manager ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this.f39m)));
            printWriter.println(":");
            this.f39m.m57a(str + "  ", fileDescriptor, printWriter, strArr);
        }
        this.f28b.m161a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.println("View Hierarchy:");
        m28a(str + "  ", printWriter, getWindow().getDecorView());
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.f28b.m186i();
        int i3 = i >> 16;
        if (i3 == 0) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i4 = i3 - 1;
        if (this.f28b.f197f == null || i4 < 0 || i4 >= this.f28b.f197f.size()) {
            Log.w("FragmentActivity", "Activity result fragment index out of range: 0x" + Integer.toHexString(i));
            return;
        }
        ComponentCallbacksC0044m componentCallbacksC0044m = (ComponentCallbacksC0044m) this.f28b.f197f.get(i4);
        if (componentCallbacksC0044m == null) {
            Log.w("FragmentActivity", "Activity result no fragment exists for index: 0x" + Integer.toHexString(i));
        } else {
            componentCallbacksC0044m.m93a(65535 & i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f28b.m175c()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f28b.m152a(configuration);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f28b.m155a(this, this.f29c, (ComponentCallbacksC0044m) null);
        if (getLayoutInflater().getFactory() == null) {
            getLayoutInflater().setFactory(this);
        }
        super.onCreate(bundle);
        C0050s c0050s = (C0050s) getLastNonConfigurationInstance();
        if (c0050s != null) {
            this.f38l = c0050s.f187e;
        }
        if (bundle != null) {
            this.f28b.m154a(bundle.getParcelable("android:support:fragments"), c0050s != null ? c0050s.f186d : null);
        }
        this.f28b.m187j();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i, menu) | this.f28b.m164a(menu, getMenuInflater());
        if (Build.VERSION.SDK_INT >= 11) {
            return zOnCreatePanelMenu;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        Object[] objArr = null;
        if (!"fragment".equals(str)) {
            return super.onCreateView(str, context, attributeSet);
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0049r.f182a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        int id = 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        ComponentCallbacksC0044m componentCallbacksC0044mM145a = resourceId != -1 ? this.f28b.m145a(resourceId) : null;
        if (componentCallbacksC0044mM145a == null && string != null) {
            componentCallbacksC0044mM145a = this.f28b.m147a(string);
        }
        if (componentCallbacksC0044mM145a == null && id != -1) {
            componentCallbacksC0044mM145a = this.f28b.m145a(id);
        }
        if (C0054w.f191a) {
            Log.v("FragmentActivity", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + componentCallbacksC0044mM145a);
        }
        if (componentCallbacksC0044mM145a == null) {
            ComponentCallbacksC0044m componentCallbacksC0044mM90a = ComponentCallbacksC0044m.m90a(this, attributeValue);
            componentCallbacksC0044mM90a.f176x = true;
            componentCallbacksC0044mM90a.f143F = resourceId != 0 ? resourceId : id;
            componentCallbacksC0044mM90a.f144G = id;
            componentCallbacksC0044mM90a.f145H = string;
            componentCallbacksC0044mM90a.f177y = true;
            componentCallbacksC0044mM90a.f139B = this.f28b;
            componentCallbacksC0044mM90a.m95a(this, attributeSet, componentCallbacksC0044mM90a.f165m);
            this.f28b.m159a(componentCallbacksC0044mM90a, true);
            componentCallbacksC0044mM145a = componentCallbacksC0044mM90a;
        } else {
            if (componentCallbacksC0044mM145a.f177y) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            componentCallbacksC0044mM145a.f177y = true;
            if (!componentCallbacksC0044mM145a.f149L) {
                componentCallbacksC0044mM145a.m95a(this, attributeSet, componentCallbacksC0044mM145a.f165m);
            }
            this.f28b.m168b(componentCallbacksC0044mM145a);
        }
        if (componentCallbacksC0044mM145a.f155R == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            componentCallbacksC0044mM145a.f155R.setId(resourceId);
        }
        if (componentCallbacksC0044mM145a.f155R.getTag() == null) {
            componentCallbacksC0044mM145a.f155R.setTag(string);
        }
        return componentCallbacksC0044mM145a.f155R;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m33a(false);
        this.f28b.m195r();
        if (this.f39m != null) {
            this.f39m.m64h();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 5 || i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f28b.m196s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        switch (i) {
            case 0:
                return this.f28b.m165a(menuItem);
            case 6:
                return this.f28b.m172b(menuItem);
            default:
                return false;
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f28b.m186i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        switch (i) {
            case 0:
                this.f28b.m170b(menu);
                break;
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f31e = false;
        if (this.f27a.hasMessages(2)) {
            this.f27a.removeMessages(2);
            m30a();
        }
        this.f28b.m191n();
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        this.f27a.removeMessages(2);
        m30a();
        this.f28b.m181e();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0 || menu == null) {
            return super.onPreparePanel(i, view, menu);
        }
        if (this.f35i) {
            this.f35i = false;
            menu.clear();
            onCreatePanelMenu(i, menu);
        }
        return (super.onPreparePanel(i, view, menu) || this.f28b.m163a(menu)) && menu.hasVisibleItems();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f27a.sendEmptyMessage(2);
        this.f31e = true;
        this.f28b.m181e();
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        int i = 0;
        if (this.f32f) {
            m33a(true);
        }
        Object objM34b = m34b();
        ArrayList arrayListM184g = this.f28b.m184g();
        if (this.f38l != null) {
            C0023aj[] c0023ajArr = new C0023aj[this.f38l.size()];
            this.f38l.values().toArray(c0023ajArr);
            if (c0023ajArr != null) {
                int i2 = 0;
                while (i < c0023ajArr.length) {
                    C0023aj c0023aj = c0023ajArr[i];
                    if (c0023aj.f75g) {
                        i2 = 1;
                    } else {
                        c0023aj.m64h();
                        this.f38l.remove(c0023aj.f72d);
                    }
                    i++;
                }
                i = i2;
            }
        }
        if (arrayListM184g == null && i == 0 && objM34b == null) {
            return null;
        }
        C0050s c0050s = new C0050s();
        c0050s.f183a = null;
        c0050s.f184b = objM34b;
        c0050s.f185c = null;
        c0050s.f186d = arrayListM184g;
        c0050s.f187e = this.f38l;
        return c0050s;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Parcelable parcelableM185h = this.f28b.m185h();
        if (parcelableM185h != null) {
            bundle.putParcelable("android:support:fragments", parcelableM185h);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f32f = false;
        this.f33g = false;
        this.f27a.removeMessages(1);
        if (!this.f30d) {
            this.f30d = true;
            this.f28b.m188k();
        }
        this.f28b.m186i();
        this.f28b.m181e();
        if (!this.f37k) {
            this.f37k = true;
            if (this.f39m != null) {
                this.f39m.m58b();
            } else if (!this.f36j) {
                this.f39m = m29a((String) null, this.f37k, false);
                if (this.f39m != null && !this.f39m.f74f) {
                    this.f39m.m58b();
                }
            }
            this.f36j = true;
        }
        this.f28b.m189l();
        if (this.f38l != null) {
            C0023aj[] c0023ajArr = new C0023aj[this.f38l.size()];
            this.f38l.values().toArray(c0023ajArr);
            if (c0023ajArr != null) {
                for (C0023aj c0023aj : c0023ajArr) {
                    c0023aj.m61e();
                    c0023aj.m63g();
                }
            }
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f32f = true;
        this.f27a.sendEmptyMessage(1);
        this.f28b.m192o();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        if (i != -1 && ((-65536) & i) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
        super.startActivityForResult(intent, i);
    }
}
