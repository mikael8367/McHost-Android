package e0;

import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import com.google.android.gms.internal.ads.e6;
import f0.b1;
import f0.d1;
import java.util.LinkedHashMap;
import l0.n1;
import n1.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1 f20406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f20408d = j.f20416c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0.o f20409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x0.o f20410f;

    public h(long j, b1 b1Var, long j10) {
        this.f20405a = j;
        this.f20406b = b1Var;
        this.f20407c = j10;
        g gVar = new g(this, 0);
        i iVar = new i(gVar, b1Var, j);
        e6 e6Var = new e6();
        e6Var.f7565c = gVar;
        e6Var.f7566d = b1Var;
        e6Var.f7564b = j;
        e6Var.f7563a = c1.c.f2936b;
        a0.j jVar = new a0.j(e6Var, iVar, (ag.c) null, 22);
        n1.h hVar = x.f28351a;
        this.f20410f = new SuspendPointerInputElement(e6Var, iVar, jVar, 4).j(new PointerHoverIconModifierElement());
    }

    @Override // l0.n1
    public final void a() {
        f0.o oVar = this.f20409e;
        if (oVar != null) {
            ((d1) this.f20406b).d(oVar);
            this.f20409e = null;
        }
    }

    @Override // l0.n1
    public final void e() {
        f0.o oVar = this.f20409e;
        if (oVar != null) {
            ((d1) this.f20406b).d(oVar);
            this.f20409e = null;
        }
    }

    @Override // l0.n1
    public final void g() {
        g gVar = new g(this, 1);
        g gVar2 = new g(this, 2);
        long j = this.f20405a;
        f0.o oVar = new f0.o(j, gVar, gVar2);
        d1 d1Var = (d1) this.f20406b;
        LinkedHashMap linkedHashMap = d1Var.f21283c;
        if (j == 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "The selectable contains an invalid id: ").toString());
        }
        if (linkedHashMap.containsKey(Long.valueOf(j))) {
            throw new IllegalArgumentException(("Another selectable with the id: " + oVar + ".selectableId has already subscribed.").toString());
        }
        linkedHashMap.put(Long.valueOf(j), oVar);
        d1Var.f21282b.add(oVar);
        d1Var.f21281a = false;
        this.f20409e = oVar;
    }
}
