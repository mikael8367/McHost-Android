package df;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import cf.n5;
import com.mcdroid.MainActivity;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.TimeZone;
import qf.c5;
import qf.h5;
import qf.w4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f19931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f19932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i3(Context context, boolean z2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19929a = i4;
        this.f19932d = context;
        this.f19931c = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19929a) {
            case 0:
                return new i3((ServerService) this.f19932d, this.f19931c, cVar, 0);
            case 1:
                return new i3(this.f19932d, this.f19931c, cVar, 1);
            default:
                i3 i3Var = new i3((MainActivity) this.f19932d, cVar);
                i3Var.f19931c = ((Boolean) obj).booleanValue();
                return i3Var;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19929a) {
            case 0:
                return ((i3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((i3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((i3) create(bool, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0198  */
    /* JADX WARN: Code duplicated, block: B:103:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:105:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:111:0x0203  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:70:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x015b  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x0178  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Activity activity;
        boolean z2;
        long j;
        Object objI;
        long j10;
        boolean z8;
        Object objI2;
        fa.d dVar;
        Object objI3;
        Context applicationContext;
        long j11;
        hf.l lVarA;
        long j12;
        Long lValueOf;
        long jFloorDiv;
        int i4 = this.f19929a;
        vf.r rVar = vf.r.f34459a;
        Context baseContext = this.f19932d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f19930b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                ServerService serverService = (ServerService) baseContext;
                ze.i0 i0Var = ze.i0.f37328d;
                Boolean boolValueOf = Boolean.valueOf(this.f19931c);
                this.f19930b = 1;
                return ServerService.G(serverService, null, null, 0L, i0Var, boolValueOf, this, 15) == aVar ? aVar : rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f19930b;
                if (i11 == 0) {
                    n5.y(obj);
                    this.f19930b = 1;
                    if (ug.e0.n(1500L, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                    } else if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                if (activity == null || !activity.hasWindowFocus()) {
                    return rVar;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (hf.i.f23412a) {
                    j = 86400000;
                } else {
                    hf.l lVarA2 = hf.i.a(activity, jCurrentTimeMillis);
                    w4 w4Var = w4.f31098a;
                    long j13 = activity.getSharedPreferences("retention_signals", 0).getLong("friends_moment_at", 0L);
                    if (j13 <= 0 || jCurrentTimeMillis - j13 <= 86400000) {
                        try {
                            z2 = true;
                            try {
                                j = 86400000;
                                try {
                                    objI = Long.valueOf(activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).firstInstallTime);
                                } catch (Throwable th2) {
                                    th = th2;
                                    objI = n5.i(th);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = 86400000;
                                objI = n5.i(th);
                                if (objI instanceof vf.h) {
                                    objI = Long.MAX_VALUE;
                                }
                                long jLongValue = ((Number) objI).longValue();
                                w4 w4Var2 = w4.f31098a;
                                j10 = activity.getSharedPreferences("retention_signals", 0).getLong("problem_at", 0L);
                                xg.h1 h1Var = qf.b3.f30540a;
                                if (activity.getSharedPreferences("premium_nudge", 0).getLong("shown_day", -1L) == System.currentTimeMillis() / j) {
                                    z8 = z2;
                                } else {
                                    z8 = false;
                                }
                                if (hf.a.h(jCurrentTimeMillis, j13, lVarA2, j10)) {
                                    try {
                                        applicationContext = activity.getApplicationContext();
                                        if (applicationContext != null) {
                                            applicationContext = activity;
                                        }
                                        objI2 = new fa.d(new fa.g(applicationContext));
                                    } catch (Throwable th4) {
                                        objI2 = n5.i(th4);
                                    }
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    dVar = (fa.d) objI2;
                                    if (dVar != null) {
                                        hf.i.f23412a = z2;
                                        try {
                                            objI3 = dVar.b().addOnCompleteListener(new cb.b(activity, lVarA2, jCurrentTimeMillis, dVar, 2));
                                            break;
                                        } catch (Throwable th5) {
                                            objI3 = n5.i(th5);
                                        }
                                        if (vf.i.b(objI3) != null) {
                                            return rVar;
                                        }
                                        hf.i.f23412a = false;
                                        hf.i.f23413b = SystemClock.elapsedRealtime() + 600000;
                                        return rVar;
                                    }
                                    break;
                                }
                                if (!this.f19931c) {
                                    return rVar;
                                }
                                w4 w4Var3 = w4.f31098a;
                                j11 = activity.getSharedPreferences("retention_signals", 0).getLong("first_game_at", 0L);
                                if (j11 > 0) {
                                    return rVar;
                                }
                                xg.h1 h1Var2 = qf.b3.f30540a;
                                if (activity.getSharedPreferences("premium_nudge", 0).getBoolean("first_game_done", false)) {
                                    return rVar;
                                }
                                lVarA = hf.i.a(activity, jCurrentTimeMillis);
                                boolean zH = hf.a.h(jCurrentTimeMillis, activity.getSharedPreferences("retention_signals", 0).getLong("friends_moment_at", 0L), lVarA, activity.getSharedPreferences("retention_signals", 0).getLong("problem_at", 0L));
                                if (lVarA.f23423a > 0) {
                                    long j14 = lVarA.f23424b;
                                    j12 = j;
                                    lValueOf = Long.valueOf(Math.floorDiv(j14 + ((long) TimeZone.getDefault().getOffset(j14)), j12));
                                } else {
                                    j12 = j;
                                    lValueOf = null;
                                }
                                jFloorDiv = Math.floorDiv(jCurrentTimeMillis + ((long) TimeZone.getDefault().getOffset(jCurrentTimeMillis)), j12);
                                return jFloorDiv <= Math.floorDiv(((long) TimeZone.getDefault().getOffset(j11)) + j11, j12) ? rVar : rVar;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z2 = true;
                        }
                        if (objI instanceof vf.h) {
                            objI = Long.MAX_VALUE;
                        }
                        long jLongValue2 = ((Number) objI).longValue();
                        w4 w4Var4 = w4.f31098a;
                        j10 = activity.getSharedPreferences("retention_signals", 0).getLong("problem_at", 0L);
                        xg.h1 h1Var3 = qf.b3.f30540a;
                        if (activity.getSharedPreferences("premium_nudge", 0).getLong("shown_day", -1L) == System.currentTimeMillis() / j) {
                            z8 = z2;
                        } else {
                            z8 = false;
                        }
                        if (hf.a.h(jCurrentTimeMillis, j13, lVarA2, j10) && !z8 && jCurrentTimeMillis - jLongValue2 >= j && SystemClock.elapsedRealtime() >= hf.i.f23413b) {
                            applicationContext = activity.getApplicationContext();
                            if (applicationContext != null) {
                                applicationContext = activity;
                            }
                            objI2 = new fa.d(new fa.g(applicationContext));
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            dVar = (fa.d) objI2;
                            if (dVar != null) {
                                hf.i.f23412a = z2;
                                objI3 = dVar.b().addOnCompleteListener(new cb.b(activity, lVarA2, jCurrentTimeMillis, dVar, 2));
                                if (vf.i.b(objI3) != null) {
                                    return rVar;
                                }
                                hf.i.f23412a = false;
                                hf.i.f23413b = SystemClock.elapsedRealtime() + 600000;
                                return rVar;
                            }
                        }
                    } else {
                        activity.getSharedPreferences("retention_signals", 0).edit().remove("friends_moment_at").apply();
                        a8.g gVar = ff.f.f21752a;
                        ff.f.h("rating_moment_expired");
                        j = 86400000;
                    }
                }
                if (!this.f19931c) {
                    return rVar;
                }
                w4 w4Var5 = w4.f31098a;
                j11 = activity.getSharedPreferences("retention_signals", 0).getLong("first_game_at", 0L);
                if (j11 > 0) {
                    return rVar;
                }
                xg.h1 h1Var4 = qf.b3.f30540a;
                if (activity.getSharedPreferences("premium_nudge", 0).getBoolean("first_game_done", false)) {
                    return rVar;
                }
                lVarA = hf.i.a(activity, jCurrentTimeMillis);
                boolean zH2 = hf.a.h(jCurrentTimeMillis, activity.getSharedPreferences("retention_signals", 0).getLong("friends_moment_at", 0L), lVarA, activity.getSharedPreferences("retention_signals", 0).getLong("problem_at", 0L));
                if (lVarA.f23423a > 0) {
                    long j15 = lVarA.f23424b;
                    j12 = j;
                    lValueOf = Long.valueOf(Math.floorDiv(j15 + ((long) TimeZone.getDefault().getOffset(j15)), j12));
                } else {
                    j12 = j;
                    lValueOf = null;
                }
                jFloorDiv = Math.floorDiv(jCurrentTimeMillis + ((long) TimeZone.getDefault().getOffset(jCurrentTimeMillis)), j12);
                if (jFloorDiv <= Math.floorDiv(((long) TimeZone.getDefault().getOffset(j11)) + j11, j12) && !zH2) {
                    if (lValueOf != null && lValueOf.longValue() == jFloorDiv) {
                        return rVar;
                    }
                    qf.b3.c(activity, qf.a3.f30506b);
                    qf.b3.f30541b.f36175a.getValue();
                    return rVar;
                }
                break;
            default:
                boolean z10 = this.f19931c;
                bg.a aVar3 = bg.a.f2840a;
                int i12 = this.f19930b;
                if (i12 == 0) {
                    n5.y(obj);
                    if (!z10) {
                        return rVar;
                    }
                    this.f19931c = z10;
                    this.f19930b = 1;
                    if (ug.e0.n(WebViewScreenCapture.CACHE_TTL_MS, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                h5 h5Var = ((MainActivity) baseContext).f18720f;
                if (h5Var != null) {
                    h5Var.e(new c5(h5Var, 2));
                    return rVar;
                }
                kotlin.jvm.internal.m.l("rewardedAdHelper");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(MainActivity mainActivity, ag.c cVar) {
        super(2, cVar);
        this.f19929a = 2;
        this.f19932d = mainActivity;
    }
}
