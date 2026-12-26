package t0;

import d1.u;
import f0.c0;
import j0.s4;
import java.io.Serializable;
import java.util.ArrayList;
import kg.g;
import kg.h;
import kg.i;
import kg.j;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.m;
import l0.i1;
import l0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements kg.e, kg.f, g, h, i, j, vf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1 f32497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f32498e;

    public a(int i4, Object obj, boolean z2) {
        this.f32494a = i4;
        this.f32495b = z2;
        this.f32496c = obj;
    }

    @Override // kg.h
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        return d(obj, obj2, obj3, (o) obj4, ((Number) serializable).intValue());
    }

    public final Object b(Float f10, u uVar, u uVar2, Float f11, Float f12, o oVar, int i4) throws Throwable {
        oVar.X(this.f32494a);
        i(oVar);
        int iA = oVar.g(this) ? f.a(2, 5) : f.a(1, 5);
        Object obj = this.f32496c;
        m.d(obj, "null cannot be cast to non-null type kotlin.Function7<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(7, obj);
        Object objG = ((j) obj).g(f10, uVar, uVar2, f11, f12, oVar, Integer.valueOf(i4 | iA));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s4(this, f10, uVar, uVar2, f11, f12, i4);
        }
        return objG;
    }

    public final Object c(Object obj, Object obj2, Object obj3, Object obj4, o oVar, int i4) throws Throwable {
        oVar.X(this.f32494a);
        i(oVar);
        int iA = oVar.g(this) ? f.a(2, 4) : f.a(1, 4);
        Object obj5 = this.f32496c;
        m.d(obj5, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(6, obj5);
        Object objInvoke = ((i) obj5).invoke(obj, obj2, obj3, obj4, oVar, Integer.valueOf(i4 | iA));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f6.d(this, obj, obj2, obj3, obj4, i4, 2);
        }
        return objInvoke;
    }

    public final Object d(Object obj, Object obj2, Object obj3, o oVar, int i4) throws Throwable {
        oVar.X(this.f32494a);
        i(oVar);
        int iA = oVar.g(this) ? f.a(2, 3) : f.a(1, 3);
        Object obj4 = this.f32496c;
        m.d(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(5, obj4);
        Object objA = ((h) obj4).a(obj, obj2, obj3, oVar, Integer.valueOf(iA | i4));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c0(this, obj, obj2, obj3, i4);
        }
        return objA;
    }

    public final Object e(Object obj, Object obj2, o oVar, int i4) throws Throwable {
        oVar.X(this.f32494a);
        i(oVar);
        int iA = oVar.g(this) ? f.a(2, 2) : f.a(1, 2);
        Object obj3 = this.f32496c;
        m.d(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(4, obj3);
        Object objF = ((g) obj3).f(obj, obj2, oVar, Integer.valueOf(iA | i4));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a(this, obj, obj2, i4);
        }
        return objF;
    }

    @Override // kg.g
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        return e(obj, obj2, (o) obj3, ((Number) obj4).intValue());
    }

    @Override // kg.j
    public final /* bridge */ /* synthetic */ Object g(Float f10, u uVar, u uVar2, Float f11, Float f12, o oVar, Integer num) {
        return b(f10, uVar, uVar2, f11, f12, oVar, num.intValue());
    }

    public final Object h(Object obj, o oVar, int i4) throws Throwable {
        oVar.X(this.f32494a);
        i(oVar);
        int iA = oVar.g(this) ? f.a(2, 1) : f.a(1, 1);
        Object obj2 = this.f32496c;
        m.d(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(3, obj2);
        Object objInvoke = ((kg.f) obj2).invoke(obj, oVar, Integer.valueOf(iA | i4));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(this, i4, 6, obj);
        }
        return objInvoke;
    }

    public final void i(o oVar) {
        i1 i1VarB;
        if (!this.f32495b || (i1VarB = oVar.B()) == null) {
            return;
        }
        oVar.getClass();
        i1VarB.f26293a |= 1;
        if (f.c(this.f32497d, i1VarB)) {
            this.f32497d = i1VarB;
            return;
        }
        ArrayList arrayList = this.f32498e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f32498e = arrayList2;
            arrayList2.add(i1VarB);
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (f.c((i1) arrayList.get(i4), i1VarB)) {
                arrayList.set(i4, i1VarB);
                return;
            }
        }
        arrayList.add(i1VarB);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        o oVar = (o) obj;
        int iIntValue = ((Number) obj2).intValue();
        oVar.X(this.f32494a);
        i(oVar);
        int iA = iIntValue | (oVar.g(this) ? f.a(2, 0) : f.a(1, 0));
        Object obj3 = this.f32496c;
        m.d(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        f0.c(2, obj3);
        Object objInvoke = ((kg.e) obj3).invoke(oVar, Integer.valueOf(iA));
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            f0.c(2, this);
            i1VarW.f26296d = this;
        }
        return objInvoke;
    }

    @Override // kg.f
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return h(obj, (o) obj2, ((Number) obj3).intValue());
    }

    @Override // kg.i
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return c(obj, obj2, obj3, obj4, (o) obj5, ((Number) obj6).intValue());
    }
}
