package g4;

import android.util.Log;
import android.view.ViewGroup;
import com.fatfrog.mchost.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f21957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21958b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f21959c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21960d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21961e = false;

    public f(ViewGroup viewGroup) {
        this.f21957a = viewGroup;
    }

    public static f d(ViewGroup viewGroup, oc.b bVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof f) {
            return (f) tag;
        }
        bVar.getClass();
        f fVar = new f(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, fVar);
        return fVar;
    }

    public final void a(ArrayList arrayList, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            ((l0) it.next()).getClass();
            throw null;
        }
        if (c0.G(2)) {
            Log.v("FragmentManager", "Executing operations from null to null");
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(arrayList);
        ((l0) l.c.d(1, arrayList)).getClass();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            ((l0) it2.next()).getClass();
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            ((l0) it3.next()).b();
            throw null;
        }
        HashMap map = new HashMap();
        if (arrayList3.size() > 0) {
            ((e) arrayList3.get(0)).getClass();
            throw null;
        }
        if (arrayList3.size() > 0) {
            ((e) arrayList3.get(0)).getClass();
            map.put(null, Boolean.FALSE);
            throw null;
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        this.f21957a.getContext();
        ArrayList arrayList5 = new ArrayList();
        if (arrayList2.size() > 0) {
            ((d) arrayList2.get(0)).getClass();
            throw null;
        }
        if (arrayList5.size() > 0) {
            ((d) arrayList5.get(0)).getClass();
            if (!zContainsValue || !c0.G(2)) {
                throw null;
            }
            Log.v("FragmentManager", "Ignoring Animation set on null as Animations cannot run alongside Transitions.");
            throw null;
        }
        if (arrayList4.size() > 0) {
            ((l0) arrayList4.get(0)).getClass();
            throw null;
        }
        arrayList4.clear();
        if (c0.G(2)) {
            Log.v("FragmentManager", "Completed executing operations from null to null");
        }
    }

    public final void b() {
        if (this.f21961e) {
            return;
        }
        ViewGroup viewGroup = this.f21957a;
        Field field = e3.e0.f20544a;
        if (!viewGroup.isAttachedToWindow()) {
            c();
            this.f21960d = false;
            return;
        }
        synchronized (this.f21958b) {
            try {
                if (!this.f21958b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f21959c);
                    this.f21959c.clear();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        l0 l0Var = (l0) obj;
                        if (c0.G(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + l0Var);
                        }
                        l0Var.a();
                        this.f21959c.add(l0Var);
                    }
                    e();
                    ArrayList arrayList2 = new ArrayList(this.f21958b);
                    this.f21958b.clear();
                    this.f21959c.addAll(arrayList2);
                    if (c0.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        ((l0) obj2).b();
                    }
                    a(arrayList2, this.f21960d);
                    this.f21960d = false;
                    if (c0.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        String str;
        String str2;
        if (c0.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f21957a;
        Field field = e3.e0.f20544a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f21958b) {
            try {
                e();
                ArrayList arrayList = this.f21958b;
                int size = arrayList.size();
                int i4 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((l0) obj).b();
                }
                ArrayList arrayList2 = new ArrayList(this.f21959c);
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    l0 l0Var = (l0) obj2;
                    if (c0.G(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f21957a + " is not attached to window. ";
                        }
                        sb2.append(str2);
                        sb2.append("Cancelling running operation ");
                        sb2.append(l0Var);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    l0Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.f21958b);
                int size3 = arrayList3.size();
                while (i4 < size3) {
                    Object obj3 = arrayList3.get(i4);
                    i4++;
                    l0 l0Var2 = (l0) obj3;
                    if (c0.G(2)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f21957a + " is not attached to window. ";
                        }
                        sb3.append(str);
                        sb3.append("Cancelling pending operation ");
                        sb3.append(l0Var2);
                        Log.v("FragmentManager", sb3.toString());
                    }
                    l0Var2.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.f21958b;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((l0) obj).getClass();
        }
    }
}
