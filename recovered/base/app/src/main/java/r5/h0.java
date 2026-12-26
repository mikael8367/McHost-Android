package r5;

import cf.l3;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UUID f31458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a6.r f31459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f31460d;

    public h0(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.m.e(uuidRandomUUID, "randomUUID()");
        this.f31458b = uuidRandomUUID;
        String string = this.f31458b.toString();
        kotlin.jvm.internal.m.e(string, "id.toString()");
        this.f31459c = new a6.r(string, (e0) null, cls.getName(), (String) null, (i) null, (i) null, 0L, 0L, 0L, (e) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, (String) null, 16777210);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(wf.a0.j0(1));
        wf.l.R(strArr, linkedHashSet);
        this.f31460d = linkedHashSet;
    }

    public final i0 a() {
        i0 i0VarB = b();
        e eVar = this.f31459c.j;
        boolean z2 = eVar.b() || eVar.f31429e || eVar.f31427c || eVar.f31428d;
        a6.r rVar = this.f31459c;
        if (rVar.f237q) {
            if (z2) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (rVar.f228g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        if (rVar.f244x == null) {
            List listH0 = sg.k.H0(rVar.f224c, new String[]{"."});
            String strT0 = listH0.size() == 1 ? (String) listH0.get(0) : (String) wf.m.t0(listH0);
            if (strT0.length() > 127) {
                strT0 = sg.k.T0(127, strT0);
            }
            rVar.f244x = strT0;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.m.e(uuidRandomUUID, "randomUUID()");
        this.f31458b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        kotlin.jvm.internal.m.e(string, "id.toString()");
        a6.r other = this.f31459c;
        kotlin.jvm.internal.m.f(other, "other");
        this.f31459c = new a6.r(string, other.f223b, other.f224c, other.f225d, new i(other.f226e), new i(other.f227f), other.f228g, other.f229h, other.f230i, new e(other.j), other.f231k, other.f232l, other.f233m, other.f234n, other.f235o, other.f236p, other.f237q, other.f238r, other.f239s, other.f241u, other.f242v, other.f243w, other.f244x, 524288);
        return i0VarB;
    }

    public abstract i0 b();

    public abstract h0 c();

    public final h0 d(long j, TimeUnit timeUnit) {
        com.google.android.recaptcha.internal.a.r(1, "backoffPolicy");
        kotlin.jvm.internal.m.f(timeUnit, "timeUnit");
        this.f31457a = true;
        a6.r rVar = this.f31459c;
        rVar.f232l = 1;
        long millis = timeUnit.toMillis(j);
        String str = a6.r.f220y;
        if (millis > 18000000) {
            v.e().h(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            v.e().h(str, "Backoff delay duration less than minimum value");
        }
        rVar.f233m = l3.o(millis, 10000L, 18000000L);
        return c();
    }

    public final h0 e(e constraints) {
        kotlin.jvm.internal.m.f(constraints, "constraints");
        this.f31459c.j = constraints;
        return c();
    }

    public final h0 f(long j, TimeUnit timeUnit) {
        kotlin.jvm.internal.m.f(timeUnit, "timeUnit");
        this.f31459c.f228g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > this.f31459c.f228g) {
            return c();
        }
        throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
    }

    public final h0 g(i inputData) {
        kotlin.jvm.internal.m.f(inputData, "inputData");
        this.f31459c.f226e = inputData;
        return c();
    }
}
