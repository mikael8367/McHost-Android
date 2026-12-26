package gf;

import cf.l3;
import cf.n5;
import cf.n6;
import cf.v8;
import cf.we;
import java.io.File;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22386a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v8 f22387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f22388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22389d;

    public e0(kotlin.jvm.internal.c0 c0Var, xe.g gVar) {
        this.f22389d = c0Var;
        this.f22388c = gVar;
        Object obj = c0Var.f26126a;
        kotlin.jvm.internal.m.c(obj);
        this.f22387b = (v8) obj;
    }

    @Override // cf.v8, java.lang.AutoCloseable
    public final void close() {
        switch (this.f22386a) {
            case 0:
                this.f22387b.close();
                break;
            default:
                this.f22387b.close();
                break;
        }
    }

    @Override // cf.v8
    public final n6 i() {
        switch (this.f22386a) {
            case 0:
                break;
        }
        return this.f22387b.i();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // cf.v8
    public final Object s(File file, kg.h hVar, ag.c cVar) throws Exception {
        d0 d0Var;
        Object obj;
        s0 s0Var;
        switch (this.f22386a) {
            case 0:
                if (cVar instanceof d0) {
                    d0Var = (d0) cVar;
                    int i4 = d0Var.f22373d;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        d0Var.f22373d = i4 - Integer.MIN_VALUE;
                    } else {
                        d0Var = new d0(this, cVar);
                    }
                } else {
                    d0Var = new d0(this, cVar);
                }
                Object objS = d0Var.f22371b;
                bg.a aVar = bg.a.f2840a;
                int i10 = d0Var.f22373d;
                if (i10 == 0) {
                    n5.y(objS);
                    v8 v8Var = (v8) this.f22389d;
                    d0Var.f22370a = file;
                    d0Var.f22373d = 1;
                    objS = v8Var.s(file, hVar, d0Var);
                    obj = aVar;
                    if (objS != aVar) {
                    }
                    return obj;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = d0Var.f22370a;
                n5.y(objS);
                we weVar = (we) objS;
                Path path = weVar.f5203a.getCanonicalFile().toPath();
                File parentFile = file.getParentFile();
                kotlin.jvm.internal.m.c(parentFile);
                if (!path.startsWith(parentFile.getCanonicalFile().toPath())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File file2 = weVar.f5203a;
                xe.g gVar = this.f22388c;
                l3.N(file2, gVar.f35963k, gVar.f35964l);
                obj = weVar;
                return obj;
            default:
                if (cVar instanceof s0) {
                    s0Var = (s0) cVar;
                    int i11 = s0Var.f22746c;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        s0Var.f22746c = i11 - Integer.MIN_VALUE;
                    } else {
                        s0Var = new s0(this, cVar);
                    }
                } else {
                    s0Var = new s0(this, cVar);
                }
                Object objS2 = s0Var.f22744a;
                bg.a aVar2 = bg.a.f2840a;
                int i12 = s0Var.f22746c;
                if (i12 == 0) {
                    n5.y(objS2);
                    Object obj2 = ((kotlin.jvm.internal.c0) this.f22389d).f26126a;
                    kotlin.jvm.internal.m.c(obj2);
                    s0Var.f22746c = 1;
                    objS2 = ((v8) obj2).s(file, hVar, s0Var);
                    if (objS2 == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(objS2);
                }
                we weVar2 = (we) objS2;
                File file3 = weVar2.f5203a;
                xe.g gVar2 = this.f22388c;
                l3.N(file3, gVar2.f35963k, gVar2.f35964l);
                return weVar2;
        }
    }

    @Override // cf.v8
    public final Object v(File file, kg.f fVar, ag.c cVar) {
        switch (this.f22386a) {
            case 0:
                break;
        }
        return this.f22387b.v(file, fVar, cVar);
    }

    public e0(v8 v8Var, xe.g gVar) {
        this.f22389d = v8Var;
        this.f22388c = gVar;
        this.f22387b = v8Var;
    }
}
