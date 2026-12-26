package vg;

import java.util.LinkedHashMap;
import ug.g2;
import ug.r0;
import v.a2;
import w3.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34464c;

    public /* synthetic */ c(int i4, Object obj, Object obj2) {
        this.f34462a = i4;
        this.f34463b = obj;
        this.f34464c = obj2;
    }

    @Override // ug.r0
    public final void a() {
        switch (this.f34462a) {
            case 0:
                d dVar = (d) this.f34463b;
                dVar.f34465b.removeCallbacks((g2) this.f34464c);
                return;
            default:
                String str = (String) this.f34463b;
                a2 a2Var = (a2) this.f34464c;
                synchronized (q0.f34641b) {
                    LinkedHashMap linkedHashMap = q0.f34642c;
                    q0 q0Var = (q0) linkedHashMap.get(str);
                    if (q0Var != null) {
                        q0Var.f34643a.remove(a2Var);
                        if (q0Var.f34643a.isEmpty()) {
                            linkedHashMap.remove(str);
                            q0Var.stopWatching();
                        }
                    }
                    break;
                }
                return;
        }
    }
}
