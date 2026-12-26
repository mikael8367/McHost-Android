package g4;

import android.util.Log;
import androidx.lifecycle.g1;
import androidx.lifecycle.z0;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends z0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e0 f21962g = new e0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21966d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f21963a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f21964b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f21965c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21967e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21968f = false;

    public f0(boolean z2) {
        this.f21966d = z2;
    }

    public final void a(m mVar) {
        if (c0.G(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + mVar);
        }
        b(mVar.f22025e);
    }

    public final void b(String str) {
        HashMap map = this.f21964b;
        f0 f0Var = (f0) map.get(str);
        if (f0Var != null) {
            f0Var.onCleared();
            map.remove(str);
        }
        HashMap map2 = this.f21965c;
        g1 g1Var = (g1) map2.get(str);
        if (g1Var != null) {
            g1Var.a();
            map2.remove(str);
        }
    }

    public final void c(m mVar) {
        if (this.f21968f) {
            if (c0.G(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f21963a.remove(mVar.f22025e) == null || !c0.G(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + mVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.class == obj.getClass()) {
            f0 f0Var = (f0) obj;
            if (this.f21963a.equals(f0Var.f21963a) && this.f21964b.equals(f0Var.f21964b) && this.f21965c.equals(f0Var.f21965c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21965c.hashCode() + ((this.f21964b.hashCode() + (this.f21963a.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        if (c0.G(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f21967e = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f21963a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f21964b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f21965c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
