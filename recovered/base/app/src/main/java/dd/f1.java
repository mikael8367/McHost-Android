package dd;

import android.util.Log;
import cf.n5;
import cf.th;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gd.j f19581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f19582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f19583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k1 f19584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w3.g f19585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f19586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ag.h f19587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i0 f19588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19589i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f19590k;

    public f1(gd.j sessionsSettings, v0 sessionGenerator, q0 sessionFirelogPublisher, k1 timeProvider, w3.g sessionDataStore, e0 processDataManager, ag.h backgroundDispatcher) {
        kotlin.jvm.internal.m.f(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.m.f(sessionGenerator, "sessionGenerator");
        kotlin.jvm.internal.m.f(sessionFirelogPublisher, "sessionFirelogPublisher");
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(sessionDataStore, "sessionDataStore");
        kotlin.jvm.internal.m.f(processDataManager, "processDataManager");
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        this.f19581a = sessionsSettings;
        this.f19582b = sessionGenerator;
        this.f19583c = sessionFirelogPublisher;
        this.f19584d = timeProvider;
        this.f19585e = sessionDataStore;
        this.f19586f = processDataManager;
        this.f19587g = backgroundDispatcher;
        c1 c1Var = c1.f19542a;
        this.f19590k = "";
        ug.e0.D(ug.e0.b(backgroundDispatcher), null, null, new b1(this, null, 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(f1 f1Var, String str, c1 c1Var, ag.c cVar) {
        e1 e1Var;
        String str2;
        if (cVar instanceof e1) {
            e1Var = (e1) cVar;
            int i4 = e1Var.f19571e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e1Var.f19571e = i4 - Integer.MIN_VALUE;
            } else {
                e1Var = new e1(f1Var, cVar);
            }
        } else {
            e1Var = new e1(f1Var, cVar);
        }
        Object objB = e1Var.f19569c;
        bg.a aVar = bg.a.f2840a;
        int i10 = e1Var.f19571e;
        if (i10 == 0) {
            n5.y(objB);
            if (kotlin.jvm.internal.m.a(f1Var.f19590k, str)) {
                return vf.r.f34459a;
            }
            f1Var.f19590k = str;
            ed.c cVar2 = ed.c.f20872a;
            e1Var.f19567a = str;
            e1Var.f19568b = c1Var;
            e1Var.f19571e = 1;
            objB = cVar2.b(e1Var);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1Var = e1Var.f19568b;
            str = e1Var.f19567a;
            n5.y(objB);
        }
        for (hb.i iVar : ((Map) objB).values()) {
            ed.e eVar = new ed.e(str);
            iVar.getClass();
            String str3 = "App Quality Sessions session changed: " + eVar;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
            hb.h hVar = iVar.f23280b;
            synchronized (hVar) {
                if (!Objects.equals(hVar.f23278c, str)) {
                    hb.h.a(hVar.f23276a, hVar.f23277b, str);
                    hVar.f23278c = str;
                }
            }
            int iOrdinal = c1Var.ordinal();
            if (iOrdinal == 0) {
                str2 = "Notified " + ed.d.f20874a + " of new session " + str;
            } else {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                str2 = "Notified " + ed.d.f20874a + " of new fallback session " + str;
            }
            Log.d("FirebaseSessions", str2);
        }
        return vf.r.f34459a;
    }

    public final void b() {
        this.f19589i = false;
        if (this.f19588h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f19586f.a());
        ug.e0.D(ug.e0.b(this.f19587g), null, null, new b1(this, null, 1), 3);
    }

    public final void c() {
        this.f19589i = true;
        i0 i0Var = this.f19588h;
        if (i0Var == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        ag.c cVar = null;
        if (i0Var == null) {
            kotlin.jvm.internal.m.l("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f19586f.a());
        if (e(i0Var) || d(i0Var)) {
            ug.e0.D(ug.e0.b(this.f19587g), null, null, new a0.k(this, i0Var, cVar, 23), 3);
        }
    }

    public final boolean d(i0 i0Var) {
        Map map = i0Var.f19630c;
        boolean z2 = true;
        e0 e0Var = this.f19586f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + e0Var.a());
            return true;
        }
        e0Var.getClass();
        c0 c0Var = (c0) map.get(e0Var.a());
        if (c0Var != null && c0Var.f19540a == e0Var.f19563c && kotlin.jvm.internal.m.a(c0Var.f19541b, (String) e0Var.f19564d.getValue())) {
            z2 = false;
        }
        if (z2) {
            Log.d("FirebaseSessions", "Process " + e0Var.a() + " is stale");
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public final boolean e(i0 i0Var) {
        tg.a aVarB;
        long jO;
        j1 j1Var = i0Var.f19629b;
        n0 n0Var = i0Var.f19628a;
        if (j1Var == null) {
            Log.d("FirebaseSessions", "Session " + n0Var.f19654a + " has not backgrounded yet");
            return false;
        }
        j1 j1VarA = this.f19584d.a();
        tg.g gVar = tg.a.f33001b;
        long jP = th.P(j1VarA.f19637a - j1Var.f19637a, tg.c.MILLISECONDS);
        gd.j jVar = this.f19581a;
        tg.a aVarB2 = jVar.f22258a.b();
        if (aVarB2 != null) {
            jO = aVarB2.f33004a;
            if (jO <= 0 || tg.a.e(jO)) {
                aVarB = jVar.f22259b.b();
                if (aVarB != null) {
                    jO = aVarB.f33004a;
                    if (jO > 0 || tg.a.e(jO)) {
                        jO = th.O(30, tg.c.MINUTES);
                    }
                } else {
                    jO = th.O(30, tg.c.MINUTES);
                }
            }
        } else {
            aVarB = jVar.f22259b.b();
            if (aVarB != null) {
                jO = aVarB.f33004a;
                if (jO > 0) {
                    jO = th.O(30, tg.c.MINUTES);
                } else {
                    jO = th.O(30, tg.c.MINUTES);
                }
            } else {
                jO = th.O(30, tg.c.MINUTES);
            }
        }
        boolean z2 = tg.a.c(jP, jO) > 0;
        if (z2) {
            Log.d("FirebaseSessions", "Session " + n0Var.f19654a + " is expired");
        }
        return z2;
    }
}
