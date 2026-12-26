package q1;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f30248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f30249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f30251e;

    public /* synthetic */ z(i0 i0Var, d0 d0Var, int i4, i0 i0Var2, int i10) {
        this.f30247a = i10;
        this.f30249c = d0Var;
        this.f30250d = i4;
        this.f30251e = i0Var2;
        this.f30248b = i0Var;
    }

    @Override // q1.i0
    public final Map a() {
        switch (this.f30247a) {
            case 0:
                break;
        }
        return this.f30248b.a();
    }

    @Override // q1.i0
    public final void b() {
        switch (this.f30247a) {
            case 0:
                int i4 = this.f30250d;
                d0 d0Var = this.f30249c;
                d0Var.f30175e = i4;
                this.f30251e.b();
                Set setEntrySet = d0Var.H.entrySet();
                b0.d dVar = new b0.d(d0Var, 16);
                kotlin.jvm.internal.m.f(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    if (((Boolean) dVar.invoke(it.next())).booleanValue()) {
                        it.remove();
                    }
                }
                break;
            default:
                int i10 = this.f30250d;
                d0 d0Var2 = this.f30249c;
                d0Var2.f30174d = i10;
                this.f30251e.b();
                d0Var2.a(d0Var2.f30174d);
                break;
        }
    }

    @Override // q1.i0
    public final int getHeight() {
        switch (this.f30247a) {
            case 0:
                break;
        }
        return this.f30248b.getHeight();
    }

    @Override // q1.i0
    public final int getWidth() {
        switch (this.f30247a) {
            case 0:
                break;
        }
        return this.f30248b.getWidth();
    }
}
