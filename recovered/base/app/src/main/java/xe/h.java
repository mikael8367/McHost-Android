package xe;

import f0.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.r;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f35979a = new h();

    public static boolean a(g config) {
        kotlin.jvm.internal.m.f(config, "config");
        if (config.E != null) {
            return !wf.m.e0(wf.l.W(new String[]{"FAILED", "CANCELLED", "UNSUPPORTED", "INTERRUPTED"}), config.F);
        }
        String str = config.f35955b;
        k kVar = config.f35958e;
        return (kVar == k.f35999e || !(wf.l.W(new k[]{k.f35997c, k.f35998d}).contains(kVar) || r.R(str, "Server needs JAR") || r.R(str, "Paper server needs JAR"))) && !wf.m.e0(wf.l.W(new String[]{"FAILED", "CANCELLED"}), config.f35978z);
    }

    public static Set b(int i4, List servers) {
        kotlin.jvm.internal.m.f(servers, "servers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : servers) {
            if (a((g) obj)) {
                arrayList.add(obj);
            }
        }
        List listH0 = wf.m.H0(arrayList, new u0(new a2.f(14), 5));
        if (i4 < 0) {
            i4 = 0;
        }
        List listI0 = wf.m.I0(listH0, i4);
        ArrayList arrayList2 = new ArrayList(n.T(listI0, 10));
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            arrayList2.add(((g) it.next()).f35954a);
        }
        return wf.m.S0(arrayList2);
    }
}
