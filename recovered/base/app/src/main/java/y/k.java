package y;

import cf.nj;
import com.google.android.gms.common.api.internal.j0;
import j0.u5;
import l0.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f36291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f36292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f36293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f36294d;

    public k(v vVar, f fVar, c cVar, j0 j0Var) {
        this.f36291a = vVar;
        this.f36292b = fVar;
        this.f36293c = cVar;
        this.f36294d = j0Var;
    }

    public final void a(int i4, Object obj, l0.o oVar, int i10) throws Throwable {
        oVar.X(-462424778);
        nj.a(obj, i4, this.f36291a.f36371t, t0.f.b(oVar, -824725566, new u5(this, i4, 2)), oVar, 3592);
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new j(this, i4, obj, i10);
        }
    }

    public final Object b(int i4) {
        f fVar = this.f36292b;
        fVar.getClass();
        z.f fVarL = fVar.f36282a.l(i4);
        return ((kg.c) fVarL.f36820c.f25507c).invoke(Integer.valueOf(i4 - fVarL.f36818a));
    }

    public final int c() {
        f fVar = this.f36292b;
        fVar.getClass();
        return fVar.f36282a.f6013b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(int i4) {
        Object obj;
        Object objInvoke;
        j0 j0Var = this.f36294d;
        Object[] objArr = (Object[]) j0Var.f6015d;
        int i10 = i4 - j0Var.f6013b;
        if (i10 >= 0) {
            kotlin.jvm.internal.m.f(objArr, "<this>");
            if (i10 <= objArr.length - 1) {
                obj = objArr[i10];
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        f fVar = this.f36292b;
        fVar.getClass();
        z.f fVarL = fVar.f36282a.l(i4);
        int i11 = i4 - fVarL.f36818a;
        kg.c cVar = (kg.c) fVarL.f36820c.f25506b;
        return (cVar == null || (objInvoke = cVar.invoke(Integer.valueOf(i11))) == null) ? new z.d(i4) : objInvoke;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        return kotlin.jvm.internal.m.a(this.f36292b, ((k) obj).f36292b);
    }

    public final int hashCode() {
        return this.f36292b.hashCode();
    }
}
