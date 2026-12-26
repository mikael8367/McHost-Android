package cf;

import android.content.Context;
import com.mcdroid.service.ServerProcess;
import java.io.File;
import java.util.Set;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ij extends cg.i implements kg.e {
    public final /* synthetic */ xe.g C;
    public final /* synthetic */ kg.c D;
    public final /* synthetic */ jj E;
    public final /* synthetic */ Context F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f4001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f4002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jj f4003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij(xe.g gVar, kg.c cVar, jj jjVar, Context context, ag.c cVar2) {
        super(2, cVar2);
        this.C = gVar;
        this.D = cVar;
        this.E = jjVar;
        this.F = context;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new ij(this.C, this.D, this.E, this.F, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((ij) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0112  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        jj jjVar;
        File file;
        Mutex mutex;
        int i4;
        xe.g gVar;
        Mutex mutex2;
        Object objM;
        jj jjVar2;
        xe.g gVar2;
        File file2;
        xe.g gVar3;
        int iOrdinal;
        xe.g gVar4;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.f4005f;
        vf.r rVar = vf.r.f34459a;
        xe.g gVar5 = this.C;
        kg.c cVar = this.D;
        try {
            if (i10 == 0) {
                n5.y(obj);
                if (gVar5.f35958e == xe.k.f35999e) {
                    Set set = t.f4874a;
                    cVar.invoke(t.b(g.UNKNOWN));
                    return rVar;
                }
                jjVar = this.E;
                jjVar.f4085a.getClass();
                File fileW = p4.w(this.F, gVar5);
                if (gVar5.f35958e == xe.k.f35998d) {
                    cVar.invoke("Legacy Cuberite entry is no longer supported; choose complete runnable Java server files instead.");
                    return rVar;
                }
                dh.b bVar = rk.f4793a;
                this.f4000a = fileW;
                this.f4001b = bVar;
                this.f4002c = gVar5;
                this.f4003d = jjVar;
                this.f4004e = 0;
                this.f4005f = 1;
                if (bVar.I(this) != aVar) {
                    file = fileW;
                    mutex = bVar;
                    i4 = 0;
                    gVar = gVar5;
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jjVar2 = this.f4003d;
                gVar2 = this.f4002c;
                mutex2 = this.f4001b;
                file2 = this.f4000a;
                try {
                    n5.y(obj);
                    objM = obj;
                    gVar4 = (xe.g) objM;
                    if (gVar4 == null) {
                        gVar2 = gVar4;
                    }
                    jj.a(jjVar2, gVar2, file2);
                    j5.G(file2, gVar2);
                    mutex = mutex2;
                    file = file2;
                    mutex.Q(null);
                    iOrdinal = gVar5.f35958e.ordinal();
                    if (iOrdinal != 0 && iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            cVar.invoke("Legacy Minestom entry is no longer supported; choose complete runnable server files instead.");
                        } else if (iOrdinal != 3) {
                            cVar.invoke("Legacy Cuberite entry is no longer supported; choose complete runnable Java server files instead.");
                        } else if (iOrdinal != 4) {
                            Set set2 = t.f4874a;
                            cVar.invoke(t.b(g.UNKNOWN));
                        } else if (iOrdinal != 5) {
                            throw new bb.m(false);
                        }
                    }
                    hg.l.H(new File(file, ".mchost_prepared"), "preparedAt=" + System.currentTimeMillis() + '\n');
                    return rVar;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.Q(null);
                    throw th;
                }
            }
            int i11 = this.f4004e;
            jj jjVar3 = this.f4003d;
            gVar = this.f4002c;
            mutex = this.f4001b;
            file = this.f4000a;
            n5.y(obj);
            i4 = i11;
            jjVar = jjVar3;
            ServerProcess serverProcessB = rk.b();
            if (!kotlin.jvm.internal.m.a((serverProcessB == null || (gVar3 = serverProcessB.f18728a) == null) ? null : gVar3.f35954a, gVar.f35954a) || (!serverProcessB.o0() && serverProcessB.W.f36175a.getValue() != xe.i.f35981b)) {
                kj kjVar = jjVar.f4086b;
                String str = gVar.f35954a;
                this.f4000a = file;
                this.f4001b = mutex;
                this.f4002c = gVar;
                this.f4003d = jjVar;
                this.f4004e = i4;
                this.f4005f = 2;
                objM = kjVar.f4173a.m(str, this);
                if (objM != aVar) {
                    jjVar2 = jjVar;
                    gVar2 = gVar;
                    mutex2 = mutex;
                    file2 = file;
                    gVar4 = (xe.g) objM;
                    if (gVar4 == null) {
                        gVar2 = gVar4;
                    }
                    jj.a(jjVar2, gVar2, file2);
                    j5.G(file2, gVar2);
                    mutex = mutex2;
                    file = file2;
                }
                return aVar;
            }
            mutex.Q(null);
            iOrdinal = gVar5.f35958e.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 2) {
                    cVar.invoke("Legacy Minestom entry is no longer supported; choose complete runnable server files instead.");
                } else if (iOrdinal != 3) {
                    cVar.invoke("Legacy Cuberite entry is no longer supported; choose complete runnable Java server files instead.");
                } else if (iOrdinal != 4) {
                    Set set3 = t.f4874a;
                    cVar.invoke(t.b(g.UNKNOWN));
                } else if (iOrdinal != 5) {
                    throw new bb.m(false);
                }
            }
            hg.l.H(new File(file, ".mchost_prepared"), "preparedAt=" + System.currentTimeMillis() + '\n');
            return rVar;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.Q(null);
            throw th;
        }
    }
}
