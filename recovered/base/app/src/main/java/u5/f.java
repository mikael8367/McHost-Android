package u5;

import a6.j;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.room.a1;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b6.l;
import b6.q;
import b6.r;
import b6.s;
import m.u;
import r5.v;
import s.f0;
import ug.b2;
import ug.y;
import w5.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements w5.f, q {
    public static final String K = v.g("DelayMetCommandHandler");
    public int C;
    public final a1 D;
    public final c6.b E;
    public PowerManager.WakeLock F;
    public boolean G;
    public final s5.h H;
    public final y I;
    public volatile b2 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f33247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f33248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.g f33249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f33250f;

    public f(Context context, int i4, h hVar, s5.h hVar2) {
        this.f33245a = context;
        this.f33246b = i4;
        this.f33248d = hVar;
        this.f33247c = hVar2.f32003a;
        this.H = hVar2;
        y5.j jVar = hVar.f33257e.j;
        c6.c cVar = (c6.c) hVar.f33254b;
        this.D = cVar.f2971a;
        this.E = cVar.f2974d;
        this.I = cVar.f2972b;
        this.f33249e = new h1.g(jVar);
        this.G = false;
        this.C = 0;
        this.f33250f = new Object();
    }

    public static void a(f fVar) {
        int i4 = fVar.f33246b;
        c6.b bVar = fVar.E;
        Context context = fVar.f33245a;
        h hVar = fVar.f33248d;
        j jVar = fVar.f33247c;
        String str = jVar.f195a;
        int i10 = fVar.C;
        String str2 = K;
        if (i10 >= 2) {
            v.e().a(str2, "Already stopped work for " + str);
            return;
        }
        fVar.C = 2;
        v.e().a(str2, "Stopping work for WorkSpec " + str);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        b.c(intent, jVar);
        bVar.execute(new u(hVar, i4, 2, intent));
        if (!hVar.f33256d.e(jVar.f195a)) {
            v.e().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        v.e().a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        b.c(intent2, jVar);
        bVar.execute(new u(hVar, i4, 2, intent2));
    }

    public static void b(f fVar) {
        if (fVar.C != 0) {
            v.e().a(K, "Already started work for " + fVar.f33247c);
            return;
        }
        fVar.C = 1;
        v.e().a(K, "onAllConstraintsMet for " + fVar.f33247c);
        if (!fVar.f33248d.f33256d.h(fVar.H, null)) {
            fVar.c();
            return;
        }
        s sVar = fVar.f33248d.f33255c;
        j jVar = fVar.f33247c;
        synchronized (sVar.f2172d) {
            v.e().a(s.f2168e, "Starting timer for " + jVar);
            sVar.a(jVar);
            r rVar = new r(sVar, jVar);
            sVar.f2170b.put(jVar, rVar);
            sVar.f2171c.put(jVar, fVar);
            ((Handler) sVar.f2169a.f28400a).postDelayed(rVar, 600000L);
        }
    }

    public final void c() {
        synchronized (this.f33250f) {
            try {
                if (this.J != null) {
                    this.J.cancel(null);
                }
                this.f33248d.f33255c.a(this.f33247c);
                PowerManager.WakeLock wakeLock = this.F;
                if (wakeLock != null && wakeLock.isHeld()) {
                    v.e().a(K, "Releasing wakelock " + this.F + "for WorkSpec " + this.f33247c);
                    this.F.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() throws Throwable {
        String str = this.f33247c.f195a;
        Context context = this.f33245a;
        StringBuilder sbR = f0.r(str, " (");
        sbR.append(this.f33246b);
        sbR.append(")");
        this.F = l.a(context, sbR.toString());
        v vVarE = v.e();
        String str2 = K;
        vVarE.a(str2, "Acquiring wakelock " + this.F + "for WorkSpec " + str);
        this.F.acquire();
        a6.r rVarJ = ((a6.v) this.f33248d.f33257e.f32026c.workSpecDao()).j(str);
        if (rVarJ == null) {
            this.D.execute(new e(this, 0));
            return;
        }
        boolean zB = rVarJ.b();
        this.G = zB;
        if (zB) {
            this.J = i.a(this.f33249e, rVarJ, this.I, this);
        } else {
            v.e().a(str2, "No constraints for ".concat(str));
            this.D.execute(new e(this, 1));
        }
    }

    @Override // w5.f
    public final void e(a6.r rVar, w5.c cVar) {
        boolean z2 = cVar instanceof w5.a;
        a1 a1Var = this.D;
        if (z2) {
            a1Var.execute(new e(this, 1));
        } else {
            a1Var.execute(new e(this, 0));
        }
    }

    public final void f(boolean z2) {
        v vVarE = v.e();
        StringBuilder sb2 = new StringBuilder("onExecuted ");
        j jVar = this.f33247c;
        sb2.append(jVar);
        sb2.append(", ");
        sb2.append(z2);
        vVarE.a(K, sb2.toString());
        c();
        int i4 = this.f33246b;
        h hVar = this.f33248d;
        c6.b bVar = this.E;
        Context context = this.f33245a;
        if (z2) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            b.c(intent, jVar);
            bVar.execute(new u(hVar, i4, 2, intent));
        }
        if (this.G) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            bVar.execute(new u(hVar, i4, 2, intent2));
        }
    }
}
