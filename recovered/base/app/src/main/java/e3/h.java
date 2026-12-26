package e3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f20558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f20559b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f20560c = new HashMap();

    public h(Runnable runnable) {
        this.f20558a = runnable;
    }

    public final boolean a() {
        Iterator it = this.f20559b.iterator();
        while (it.hasNext()) {
            if (((g4.u) ((i) it.next())).f22051a.o()) {
                return true;
            }
        }
        return false;
    }

    public final void b(i iVar) {
        this.f20559b.remove(iVar);
        g gVar = (g) this.f20560c.remove(iVar);
        if (gVar != null) {
            gVar.f20551a.c(gVar.f20552b);
            gVar.f20552b = null;
        }
        this.f20558a.run();
    }
}
