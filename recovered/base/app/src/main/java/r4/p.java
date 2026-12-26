package r4;

import androidx.lifecycle.g1;
import androidx.lifecycle.z0;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g4.e0 f31362b = new g4.e0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31363a = new LinkedHashMap();

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        LinkedHashMap linkedHashMap = this.f31363a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((g1) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} ViewModelStores (");
        Iterator it = this.f31363a.keySet().iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "sb.toString()");
        return string;
    }
}
