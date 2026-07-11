package com.android.p014a;

import android.app.Activity;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.android.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0206a extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public Activity f532a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f533b;

    /* JADX INFO: renamed from: c */
    public Resources f534c;

    /* JADX INFO: renamed from: d */
    public View f535d;

    /* JADX INFO: renamed from: e */
    public int f536e;

    /* JADX INFO: renamed from: f */
    public Map f537f;

    /* JADX INFO: renamed from: g */
    private int f538g;

    /* JADX INFO: renamed from: h */
    private List f539h;

    /* JADX INFO: renamed from: i */
    private List f540i;

    /* JADX INFO: renamed from: j */
    private List f541j;

    public C0206a(Activity activity, View view, int i) {
        this(activity, view, null, i);
    }

    public C0206a(Activity activity, View view, Class cls) {
        this(activity, view, cls, 1);
    }

    private C0206a(Activity activity, View view, Class cls, int i) {
        this.f536e = 0;
        this.f538g = 1;
        this.f541j = new ArrayList(10);
        this.f532a = activity;
        this.f533b = LayoutInflater.from(activity);
        this.f534c = activity.getResources();
        this.f535d = view;
        this.f538g = i;
        this.f539h = new ArrayList(i);
        if (cls != null) {
            this.f539h.add(cls);
        }
        if (i > 1) {
            this.f540i = new ArrayList(10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Class m671a(int i) {
        return (Class) this.f539h.get(getItemViewType(i));
    }

    /* JADX INFO: renamed from: a */
    public void m672a() {
        this.f541j.clear();
        if (this.f540i != null) {
            this.f540i.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m673a(int i, Object obj) {
        if (i >= this.f541j.size()) {
            i = this.f541j.size();
        }
        this.f541j.add(i, obj);
    }

    /* JADX INFO: renamed from: a */
    public void m674a(Object obj) {
        this.f541j.add(obj);
    }

    /* JADX INFO: renamed from: a */
    public void m675a(Object obj, Class cls) {
        int iIndexOf = this.f539h.indexOf(cls);
        if (iIndexOf == -1) {
            this.f539h.add(cls);
            iIndexOf = this.f539h.indexOf(cls);
        }
        this.f541j.add(obj);
        this.f540i.add(Integer.valueOf(iIndexOf));
    }

    /* JADX INFO: renamed from: a */
    public void m676a(List list) {
        this.f541j.clear();
        m681b(list);
    }

    /* JADX INFO: renamed from: b */
    public void m677b() {
        m672a();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public void m678b(int i) {
        this.f541j.remove(i);
        if (this.f540i != null) {
            this.f540i.remove(i);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m679b(int i, Object obj) {
        m673a(i, obj);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public void m680b(Object obj) {
        m674a(obj);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public void m681b(List list) {
        this.f541j.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: c */
    public void m682c() {
        if (this.f537f == null) {
            return;
        }
        this.f537f.clear();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: c */
    public void m683c(int i) {
        m678b(i);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: c */
    public void m684c(Object obj) {
        int iIndexOf = this.f541j.indexOf(obj);
        if (iIndexOf < 0) {
            return;
        }
        this.f541j.remove(iIndexOf);
        if (this.f540i != null) {
            this.f540i.remove(iIndexOf);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m685d() {
        switch (this.f536e) {
            case 2:
                int size = this.f541j.size();
                for (int i = 0; i < size; i++) {
                    if (this.f537f.get(Integer.valueOf(i)) == null) {
                        this.f537f.put(Integer.valueOf(i), true);
                    }
                }
                break;
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: d */
    public boolean m686d(int i) {
        return this.f537f.get(Integer.valueOf(i)) != null;
    }

    /* JADX INFO: renamed from: e */
    public void m687e(int i) {
        switch (this.f536e) {
            case 1:
                this.f537f.clear();
                this.f537f.put(Integer.valueOf(i), true);
                break;
            case 2:
                if (this.f537f.get(Integer.valueOf(i)) == null) {
                    this.f537f.put(Integer.valueOf(i), true);
                } else {
                    this.f537f.remove(Integer.valueOf(i));
                }
                break;
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: f */
    public void m688f(int i) {
        this.f536e = i;
        if (i != 0) {
            this.f537f = new HashMap(10);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f541j.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f541j.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (this.f538g == 1) {
            return 0;
        }
        return ((Integer) this.f540i.get(i)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.android.a.b] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.a.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        AbstractC0207b r0;
        View r6;
        AbstractC0207b r1;
        int itemViewType = getItemViewType(i);
        if (view == null) {
            try {
                r0 = (AbstractC0207b) Class.forName(((Class) this.f539h.get(itemViewType)).getName()).newInstance();
            } catch (Exception e) {
                e.printStackTrace();
                r0 = null;
            }
            r0.f542a = this;
            View Inflate = this.f533b.inflate(r0.mo689a(), (ViewGroup) null);
            r0.mo690a(Inflate);
            Inflate.setTag(r0);
            r1 = r0;
            r6 = Inflate;
        } else {
            r1 = (AbstractC0207b) view.getTag();
            r6 = view;
        }
        r1.f543b = i;
        r1.f544c = getItem(i);
        r1.mo691b();
        return r6;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.f538g;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }
}
