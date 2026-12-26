package cf;

import java.util.List;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class nk extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ qk D;
    public final /* synthetic */ String E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ List G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f4465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public qk f4466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f4468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4470f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(qk qkVar, String str, boolean z2, List list, ag.c cVar) {
        super(2, cVar);
        this.D = qkVar;
        this.E = str;
        this.F = z2;
        this.G = list;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new nk(this.D, this.E, this.F, this.G, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((nk) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        qk qkVar;
        String str;
        List list;
        boolean z2;
        int i4;
        Mutex mutex2;
        Throwable th2;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.C;
        try {
            if (i10 == 0) {
                n5.y(obj);
                mutex = rk.f4793a;
                this.f4465a = mutex;
                qkVar = this.D;
                this.f4466b = qkVar;
                str = this.E;
                this.f4467c = str;
                list = this.G;
                this.f4468d = list;
                boolean z8 = this.F;
                this.f4469e = z8;
                this.f4470f = 0;
                this.C = 1;
                if (mutex.I(this) != aVar) {
                    z2 = z8;
                    i4 = 0;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = this.f4465a;
                try {
                    n5.y(obj);
                    xe.g gVar = (xe.g) obj;
                    mutex2.Q(null);
                    return gVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = this.f4470f;
            z2 = this.f4469e;
            list = this.f4468d;
            str = this.f4467c;
            qkVar = this.f4466b;
            Mutex mutex3 = this.f4465a;
            n5.y(obj);
            mutex = mutex3;
            this.f4465a = mutex;
            this.f4466b = null;
            this.f4467c = null;
            this.f4468d = null;
            this.f4470f = i4;
            this.C = 2;
            Object objA = qk.a(qkVar, str, z2, list, this);
            if (objA != aVar) {
                mutex2 = mutex;
                obj = objA;
                xe.g gVar2 = (xe.g) obj;
                mutex2.Q(null);
                return gVar2;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }
}
