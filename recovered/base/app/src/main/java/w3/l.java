package w3;

import cf.n5;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends cg.i implements kg.c {
    public int C;
    public final /* synthetic */ x D;
    public final /* synthetic */ ic.v E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f34595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f34598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x xVar, ic.v vVar, ag.c cVar) {
        super(1, cVar);
        this.D = xVar;
        this.E = vVar;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new l(this.D, this.E, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((l) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a1->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Mutex bVar;
        kotlin.jvm.internal.x xVar;
        kotlin.jvm.internal.c0 c0Var;
        kotlin.jvm.internal.c0 c0Var2;
        Mutex mutex;
        Iterator it;
        Mutex mutex2;
        kotlin.jvm.internal.x xVar2;
        kotlin.jvm.internal.c0 c0Var3;
        k kVar;
        kotlin.jvm.internal.c0 c0Var4;
        kotlin.jvm.internal.x xVar3;
        kg.e eVar;
        Object obj2;
        int iHashCode;
        Object objD;
        int i4;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.C;
        ic.v vVar = this.E;
        x xVar4 = this.D;
        if (i10 == 0) {
            n5.y(obj);
            bVar = new dh.b();
            xVar = new kotlin.jvm.internal.x();
            c0Var = new kotlin.jvm.internal.c0();
            this.f34594a = bVar;
            this.f34595b = xVar;
            this.f34596c = c0Var;
            this.f34597d = c0Var;
            this.C = 1;
            obj = x.f(xVar4, true, this);
            if (obj != aVar) {
                c0Var2 = c0Var;
            }
            return aVar;
        }
        if (i10 == 1) {
            c0Var = (kotlin.jvm.internal.c0) this.f34597d;
            c0Var2 = (kotlin.jvm.internal.c0) this.f34596c;
            xVar = (kotlin.jvm.internal.x) this.f34595b;
            bVar = (Mutex) this.f34594a;
            n5.y(obj);
        } else {
            if (i10 == 2) {
                it = this.f34598e;
                kVar = (k) this.f34597d;
                c0Var3 = (kotlin.jvm.internal.c0) this.f34596c;
                xVar2 = (kotlin.jvm.internal.x) this.f34595b;
                mutex2 = (Mutex) this.f34594a;
                n5.y(obj);
                while (it.hasNext()) {
                    eVar = (kg.e) it.next();
                    this.f34594a = mutex2;
                    this.f34595b = xVar2;
                    this.f34596c = c0Var3;
                    this.f34597d = kVar;
                    this.f34598e = it;
                    this.C = 2;
                    if (eVar.invoke(kVar, this) == aVar) {
                        return aVar;
                    }
                }
                c0Var2 = c0Var3;
                xVar = xVar2;
                mutex = mutex2;
                vVar.f23815d = null;
                this.f34594a = xVar;
                this.f34595b = c0Var2;
                this.f34596c = mutex;
                this.f34597d = null;
                this.f34598e = null;
                this.C = 3;
                if (mutex.I(this) != aVar) {
                    c0Var4 = c0Var2;
                    xVar3 = xVar;
                    xVar3.f26132a = true;
                    mutex.Q(null);
                    obj2 = c0Var4.f26126a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    i0 i0VarG = xVar4.g();
                    this.f34594a = obj2;
                    this.f34595b = null;
                    this.f34596c = null;
                    this.f34599f = iHashCode;
                    this.C = 4;
                    objD = i0VarG.d(this);
                    if (objD != aVar) {
                        i4 = iHashCode;
                        obj = objD;
                    }
                }
                return aVar;
            }
            if (i10 == 3) {
                mutex = (Mutex) this.f34596c;
                c0Var4 = (kotlin.jvm.internal.c0) this.f34595b;
                xVar3 = (kotlin.jvm.internal.x) this.f34594a;
                n5.y(obj);
                try {
                    xVar3.f26132a = true;
                    mutex.Q(null);
                    obj2 = c0Var4.f26126a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    i0 i0VarG2 = xVar4.g();
                    this.f34594a = obj2;
                    this.f34595b = null;
                    this.f34596c = null;
                    this.f34599f = iHashCode;
                    this.C = 4;
                    objD = i0VarG2.d(this);
                    if (objD != aVar) {
                        i4 = iHashCode;
                        obj = objD;
                    }
                    return aVar;
                } catch (Throwable th2) {
                    mutex.Q(null);
                    throw th2;
                }
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.f34599f;
            obj2 = this.f34594a;
            n5.y(obj);
        }
        return new d(obj2, i4, ((Number) obj).intValue());
        c0Var.f26126a = ((d) obj).f34547b;
        k kVar2 = new k(bVar, xVar, c0Var2, xVar4);
        List list = (List) vVar.f23815d;
        if (list != null) {
            it = list.iterator();
            mutex2 = bVar;
            xVar2 = xVar;
            c0Var3 = c0Var2;
            kVar = kVar2;
            while (it.hasNext()) {
                eVar = (kg.e) it.next();
                this.f34594a = mutex2;
                this.f34595b = xVar2;
                this.f34596c = c0Var3;
                this.f34597d = kVar;
                this.f34598e = it;
                this.C = 2;
                if (eVar.invoke(kVar, this) == aVar) {
                    return aVar;
                }
            }
            c0Var2 = c0Var3;
            xVar = xVar2;
            mutex = mutex2;
        } else {
            mutex = bVar;
        }
        vVar.f23815d = null;
        this.f34594a = xVar;
        this.f34595b = c0Var2;
        this.f34596c = mutex;
        this.f34597d = null;
        this.f34598e = null;
        this.C = 3;
        if (mutex.I(this) != aVar) {
            c0Var4 = c0Var2;
            xVar3 = xVar;
            xVar3.f26132a = true;
            mutex.Q(null);
            obj2 = c0Var4.f26126a;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            i0 i0VarG3 = xVar4.g();
            this.f34594a = obj2;
            this.f34595b = null;
            this.f34596c = null;
            this.f34599f = iHashCode;
            this.C = 4;
            objD = i0VarG3.d(this);
            if (objD != aVar) {
                i4 = iHashCode;
                obj = objD;
                return new d(obj2, i4, ((Number) obj).intValue());
            }
        }
        return aVar;
    }
}
