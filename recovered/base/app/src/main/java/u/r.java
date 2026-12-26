package u;

import android.view.KeyEvent;
import cf.pj;
import com.google.android.gms.internal.ads.w00;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends s1.n implements s1.f1, l1.c {
    public w.k L;
    public boolean M;
    public kg.a N;
    public final w00 O;
    public final u P;
    public final t Q;

    public r(w.k kVar, boolean z2, String str, y1.g gVar, kg.a aVar) {
        this.L = kVar;
        this.M = z2;
        this.N = aVar;
        w00 w00Var = new w00(2);
        this.O = w00Var;
        u uVar = new u();
        uVar.J = z2;
        uVar.K = str;
        uVar.L = gVar;
        uVar.M = aVar;
        z0(uVar);
        this.P = uVar;
        t tVar = new t(z2, kVar, aVar, w00Var);
        z0(tVar);
        this.Q = tVar;
    }

    public final void A0() {
        w00 w00Var = this.O;
        w.m mVar = (w.m) w00Var.f14026c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) w00Var.f14025b;
        if (mVar != null) {
            this.L.b(new w.l(mVar));
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            this.L.b(new w.l((w.m) it.next()));
        }
        w00Var.f14026c = null;
        linkedHashMap.clear();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    @Override // l1.c
    public final boolean B(KeyEvent keyEvent) {
        int iE;
        w.m mVar;
        int iE2;
        boolean z2 = this.M;
        int i4 = 0;
        int i10 = 1;
        ag.c cVar = null;
        w00 w00Var = this.O;
        if (z2) {
            int i11 = v.f33174b;
            if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) == 2 && ((iE2 = (int) (pj.e(keyEvent.getKeyCode()) >> 32)) == 23 || iE2 == 66 || iE2 == 160)) {
                if (!((LinkedHashMap) w00Var.f14025b).containsKey(new l1.a(pj.e(keyEvent.getKeyCode())))) {
                    w.m mVar2 = new w.m(w00Var.f14024a);
                    ((LinkedHashMap) w00Var.f14025b).put(new l1.a(pj.e(keyEvent.getKeyCode())), mVar2);
                    ug.e0.D(o0(), null, null, new a(this, mVar2, cVar, i4), 3);
                    return true;
                }
            } else if (this.M) {
                int i12 = v.f33174b;
                if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) == 1) {
                    iE = (int) (pj.e(keyEvent.getKeyCode()) >> 32);
                    if (iE == 23 && iE != 66 && iE != 160) {
                        return false;
                    }
                    mVar = (w.m) ((LinkedHashMap) w00Var.f14025b).remove(new l1.a(pj.e(keyEvent.getKeyCode())));
                    if (mVar != null) {
                        ug.e0.D(o0(), null, null, new a(this, mVar, cVar, i10), 3);
                    }
                    this.N.invoke();
                    return true;
                }
            }
        } else if (this.M) {
            int i13 = v.f33174b;
            if (androidx.datastore.preferences.protobuf.l1.m(keyEvent) == 1) {
                iE = (int) (pj.e(keyEvent.getKeyCode()) >> 32);
                if (iE == 23) {
                }
                mVar = (w.m) ((LinkedHashMap) w00Var.f14025b).remove(new l1.a(pj.e(keyEvent.getKeyCode())));
                if (mVar != null) {
                    ug.e0.D(o0(), null, null, new a(this, mVar, cVar, i10), 3);
                }
                this.N.invoke();
                return true;
            }
        }
        return false;
    }

    @Override // s1.f1
    public final void F() {
        this.Q.F();
    }

    @Override // s1.f1
    public final void X(n1.h hVar, n1.i iVar, long j) {
        this.Q.X(hVar, iVar, j);
    }

    @Override // l1.c
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // x0.n
    public final void t0() {
        A0();
    }
}
