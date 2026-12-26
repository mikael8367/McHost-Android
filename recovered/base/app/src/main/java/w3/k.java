package w3;

import af.f1;
import cf.n5;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mutex f34586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f34587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f34588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f34589d;

    public k(Mutex mutex, kotlin.jvm.internal.x xVar, kotlin.jvm.internal.c0 c0Var, x xVar2) {
        this.f34586a = mutex;
        this.f34587b = xVar;
        this.f34588c = c0Var;
        this.f34589d = xVar2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00ac, B:38:0x00b4), top: B:54:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(f1 f1Var, cg.c cVar) throws Throwable {
        j jVar;
        Mutex mutex;
        x xVar;
        kotlin.jvm.internal.x xVar2;
        kotlin.jvm.internal.c0 c0Var;
        kg.e eVar;
        Mutex mutex2;
        Mutex mutex3;
        x xVar3;
        Object obj;
        kotlin.jvm.internal.c0 c0Var2;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.D = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj2 = jVar.f34581f;
        bg.a aVar = bg.a.f2840a;
        int i10 = jVar.D;
        try {
            if (i10 == 0) {
                n5.y(obj2);
                jVar.f34576a = f1Var;
                mutex = this.f34586a;
                jVar.f34577b = mutex;
                kotlin.jvm.internal.x xVar4 = this.f34587b;
                jVar.f34578c = xVar4;
                kotlin.jvm.internal.c0 c0Var3 = this.f34588c;
                jVar.f34579d = c0Var3;
                xVar = this.f34589d;
                jVar.f34580e = xVar;
                jVar.D = 1;
                if (mutex.I(jVar) != aVar) {
                    xVar2 = xVar4;
                    c0Var = c0Var3;
                    eVar = f1Var;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = jVar.f34578c;
                    c0Var2 = (kotlin.jvm.internal.c0) jVar.f34577b;
                    mutex2 = (Mutex) jVar.f34576a;
                    try {
                        n5.y(obj2);
                        c0Var2.f26126a = obj;
                        c0Var = c0Var2;
                        Object obj3 = c0Var.f26126a;
                        mutex2.Q(null);
                        return obj3;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.Q(null);
                        throw th;
                    }
                }
                xVar3 = (x) jVar.f34578c;
                c0Var = (kotlin.jvm.internal.c0) jVar.f34577b;
                mutex3 = (Mutex) jVar.f34576a;
                try {
                    n5.y(obj2);
                    if (!kotlin.jvm.internal.m.a(obj2, c0Var.f26126a)) {
                        jVar.f34576a = mutex3;
                        jVar.f34577b = c0Var;
                        jVar.f34578c = obj2;
                        jVar.D = 3;
                        if (xVar3.j(obj2, false, jVar) != aVar) {
                            obj = obj2;
                            c0Var2 = c0Var;
                            mutex2 = mutex3;
                            c0Var2.f26126a = obj;
                            c0Var = c0Var2;
                        }
                        return aVar;
                    }
                    mutex2 = mutex3;
                    Object obj4 = c0Var.f26126a;
                    mutex2.Q(null);
                    return obj4;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = mutex3;
                    mutex2.Q(null);
                    throw th;
                }
            }
            x xVar5 = jVar.f34580e;
            c0Var = jVar.f34579d;
            xVar2 = (kotlin.jvm.internal.x) jVar.f34578c;
            Mutex mutex4 = (Mutex) jVar.f34577b;
            kg.e eVar2 = (kg.e) jVar.f34576a;
            n5.y(obj2);
            xVar = xVar5;
            eVar = eVar2;
            mutex = mutex4;
            if (xVar2.f26132a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = c0Var.f26126a;
            jVar.f34576a = mutex;
            jVar.f34577b = c0Var;
            jVar.f34578c = xVar;
            jVar.f34579d = null;
            jVar.f34580e = null;
            jVar.D = 2;
            Object objInvoke = eVar.invoke(obj5, jVar);
            if (objInvoke != aVar) {
                mutex3 = mutex;
                obj2 = objInvoke;
                xVar3 = xVar;
                if (!kotlin.jvm.internal.m.a(obj2, c0Var.f26126a)) {
                    jVar.f34576a = mutex3;
                    jVar.f34577b = c0Var;
                    jVar.f34578c = obj2;
                    jVar.D = 3;
                    if (xVar3.j(obj2, false, jVar) != aVar) {
                        obj = obj2;
                        c0Var2 = c0Var;
                        mutex2 = mutex3;
                        c0Var2.f26126a = obj;
                        c0Var = c0Var2;
                    }
                } else {
                    mutex2 = mutex3;
                }
                Object obj6 = c0Var.f26126a;
                mutex2.Q(null);
                return obj6;
            }
            return aVar;
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
            mutex2.Q(null);
            throw th;
        }
    }
}
