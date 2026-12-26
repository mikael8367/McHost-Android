package dd;

import android.content.Context;
import android.util.Log;
import cf.n5;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends cg.i implements kg.e {
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19667a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f19672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, n0 n0Var, ag.c cVar) {
        super(2, cVar);
        this.f19671e = t0Var;
        this.E = n0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19667a) {
            case 0:
                return new r0((t0) this.f19671e, (n0) this.E, cVar);
            default:
                return new r0((List) this.f19670d, (Context) this.f19671e, (File) this.f19672f, (List) this.C, (l0.x0) this.D, (l0.t0) this.E, (l0.x0) this.F, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19667a) {
            case 0:
                break;
        }
        return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x013c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:44:0x014c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0159  */
    /* JADX WARN: Code duplicated, block: B:49:0x015d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0165  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        vf.r rVar;
        Object objA2;
        y yVar;
        p0 p0Var;
        ra.e firebaseApp;
        n0 sessionDetails;
        gd.j jVar;
        Object objB;
        gd.j sessionsSettings;
        hb.i iVar;
        j jVar2;
        hb.i iVar2;
        j jVar3;
        l0.x0 x0Var;
        Object objP;
        int i4 = this.f19667a;
        vf.r rVar2 = vf.r.f34459a;
        Object obj2 = this.E;
        Object obj3 = this.f19671e;
        switch (i4) {
            case 0:
                t0 t0Var = (t0) obj3;
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f19668b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f19668b = 1;
                    objA = t0.a(t0Var, this);
                    if (objA != aVar) {
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    n5.y(obj);
                    objA = obj;
                } else {
                    if (i10 == 2) {
                        n5.y(obj);
                        objA2 = obj;
                        yVar = (y) objA2;
                        p0Var = p0.f19662a;
                        firebaseApp = t0Var.f19684a;
                        sessionDetails = (n0) obj2;
                        jVar = t0Var.f19686c;
                        ed.c cVar = ed.c.f20872a;
                        this.f19669c = yVar;
                        this.f19670d = t0Var;
                        this.f19672f = p0Var;
                        this.C = firebaseApp;
                        this.D = sessionDetails;
                        this.F = jVar;
                        this.f19668b = 3;
                        objB = cVar.b(this);
                        if (objB != aVar) {
                            sessionsSettings = jVar;
                        }
                        return aVar;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sessionsSettings = (gd.j) this.F;
                    sessionDetails = (n0) this.D;
                    ra.e eVar = (ra.e) this.C;
                    p0Var = (p0) this.f19672f;
                    t0 t0Var2 = (t0) this.f19670d;
                    yVar = (y) this.f19669c;
                    n5.y(obj);
                    firebaseApp = eVar;
                    t0Var = t0Var2;
                    objB = obj;
                }
                Map subscribers = (Map) objB;
                String str = yVar.f19717a;
                String firebaseAuthenticationToken = yVar.f19718b;
                p0Var.getClass();
                kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
                kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
                kotlin.jvm.internal.m.f(sessionsSettings, "sessionsSettings");
                kotlin.jvm.internal.m.f(subscribers, "subscribers");
                kotlin.jvm.internal.m.f(firebaseAuthenticationToken, "firebaseAuthenticationToken");
                n nVar = n.SESSION_START;
                String str2 = sessionDetails.f19654a;
                String str3 = sessionDetails.f19655b;
                int i11 = sessionDetails.f19656c;
                long j = sessionDetails.f19657d;
                iVar = (hb.i) subscribers.get(ed.d.f20875b);
                if (iVar == null) {
                    jVar2 = j.COLLECTION_SDK_NOT_INSTALLED;
                } else if (iVar.f23279a.a()) {
                    jVar2 = j.COLLECTION_ENABLED;
                } else {
                    jVar2 = j.COLLECTION_DISABLED;
                }
                gd.j jVar4 = sessionsSettings;
                iVar2 = (hb.i) subscribers.get(ed.d.f20874a);
                if (iVar2 == null) {
                    jVar3 = j.COLLECTION_SDK_NOT_INSTALLED;
                } else if (iVar2.f23279a.a()) {
                    jVar3 = j.COLLECTION_ENABLED;
                } else {
                    jVar3 = j.COLLECTION_DISABLED;
                }
                rVar = rVar2;
                o0 o0Var = new o0(new x0(str2, str3, i11, j, new k(jVar2, jVar3, jVar4.a()), str, firebaseAuthenticationToken), p0.a(firebaseApp));
                int i12 = t0.f19683g;
                t0Var.getClass();
                try {
                    t0Var.f19687d.a(o0Var);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                    break;
                } catch (RuntimeException e10) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e10);
                }
                return rVar;
                if (((Boolean) objA).booleanValue()) {
                    cc.d dVar = t0Var.f19685b;
                    this.f19668b = 2;
                    objA2 = y.f19716c.a(dVar, this);
                    if (objA2 != aVar) {
                        yVar = (y) objA2;
                        p0Var = p0.f19662a;
                        firebaseApp = t0Var.f19684a;
                        sessionDetails = (n0) obj2;
                        jVar = t0Var.f19686c;
                        ed.c cVar2 = ed.c.f20872a;
                        this.f19669c = yVar;
                        this.f19670d = t0Var;
                        this.f19672f = p0Var;
                        this.C = firebaseApp;
                        this.D = sessionDetails;
                        this.F = jVar;
                        this.f19668b = 3;
                        objB = cVar2.b(this);
                        if (objB != aVar) {
                            sessionsSettings = jVar;
                            Map subscribers2 = (Map) objB;
                            String str4 = yVar.f19717a;
                            String firebaseAuthenticationToken2 = yVar.f19718b;
                            p0Var.getClass();
                            kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
                            kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
                            kotlin.jvm.internal.m.f(sessionsSettings, "sessionsSettings");
                            kotlin.jvm.internal.m.f(subscribers2, "subscribers");
                            kotlin.jvm.internal.m.f(firebaseAuthenticationToken2, "firebaseAuthenticationToken");
                            n nVar2 = n.SESSION_START;
                            String str5 = sessionDetails.f19654a;
                            String str6 = sessionDetails.f19655b;
                            int i13 = sessionDetails.f19656c;
                            long j10 = sessionDetails.f19657d;
                            iVar = (hb.i) subscribers2.get(ed.d.f20875b);
                            if (iVar == null) {
                                jVar2 = j.COLLECTION_SDK_NOT_INSTALLED;
                            } else if (iVar.f23279a.a()) {
                                jVar2 = j.COLLECTION_ENABLED;
                            } else {
                                jVar2 = j.COLLECTION_DISABLED;
                            }
                            gd.j jVar5 = sessionsSettings;
                            iVar2 = (hb.i) subscribers2.get(ed.d.f20874a);
                            if (iVar2 == null) {
                                jVar3 = j.COLLECTION_SDK_NOT_INSTALLED;
                            } else if (iVar2.f23279a.a()) {
                                jVar3 = j.COLLECTION_ENABLED;
                            } else {
                                jVar3 = j.COLLECTION_DISABLED;
                            }
                            rVar = rVar2;
                            o0 o0Var2 = new o0(new x0(str5, str6, i13, j10, new k(jVar2, jVar3, jVar5.a()), str4, firebaseAuthenticationToken2), p0.a(firebaseApp));
                            int i14 = t0.f19683g;
                            t0Var.getClass();
                            t0Var.f19687d.a(o0Var2);
                            Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        }
                        break;
                    }
                    return aVar;
                }
                rVar = rVar2;
                return rVar;
            default:
                l0.x0 x0Var2 = (l0.x0) this.F;
                bg.a aVar2 = bg.a.f2840a;
                int i15 = this.f19668b;
                if (i15 == 0) {
                    n5.y(obj);
                    x0Var = (l0.x0) this.D;
                    bh.e eVar2 = ug.p0.f33590a;
                    bh.d dVar2 = bh.d.f2868b;
                    a0.l lVar = new a0.l((List) this.f19670d, (Context) obj3, (File) this.f19672f, (List) this.C, (ag.c) null, 1);
                    this.f19669c = x0Var;
                    this.f19668b = 1;
                    objP = ug.e0.P(dVar2, lVar, this);
                    if (objP == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l0.x0 x0Var3 = (l0.x0) this.f19669c;
                    n5.y(obj);
                    x0Var = x0Var3;
                    objP = obj;
                }
                x0Var.i(((Number) objP).intValue());
                ((l0.t0) obj2).setValue(Boolean.FALSE);
                x0Var2.i(x0Var2.h() + 1);
                return rVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(List list, Context context, File file, List list2, l0.x0 x0Var, l0.t0 t0Var, l0.x0 x0Var2, ag.c cVar) {
        super(2, cVar);
        this.f19670d = list;
        this.f19671e = context;
        this.f19672f = file;
        this.C = list2;
        this.D = x0Var;
        this.E = t0Var;
        this.F = x0Var2;
    }
}
