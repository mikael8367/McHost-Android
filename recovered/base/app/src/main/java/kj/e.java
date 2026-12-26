package kj;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.g6;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.measurement.c3;
import com.google.android.gms.internal.measurement.e3;
import com.google.android.gms.internal.measurement.l3;
import com.google.android.gms.internal.measurement.r3;
import com.google.android.gms.internal.measurement.u3;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.m;
import l.j;
import l.o;
import org.json.JSONObject;
import ph.h;
import ph.k;
import ph.y;
import r4.p;
import r4.v;
import sg.r;
import x9.e0;
import x9.f;
import x9.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements o, m7.a, pb.b, qb.a, Continuation, yb.a, w3.c, f, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ e f26114b = new e(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e f26115c = new e(17);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e f26116d = new e(18);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e f26117e = new e(22);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e f26118f = new e(23);
    public static final /* synthetic */ e C = new e(24);
    public static final /* synthetic */ e D = new e(25);
    public static final /* synthetic */ e E = new e(26);
    public static final /* synthetic */ e F = new e(27);
    public static final /* synthetic */ e G = new e(28);
    public static final /* synthetic */ e H = new e(29);

    public /* synthetic */ e(int i4) {
        this.f26119a = i4;
    }

    public static final void f(ph.e eVar, long j, boolean z2) {
        ph.e eVar2;
        ReentrantLock reentrantLock = ph.e.f29986h;
        if (ph.e.f29989l == null) {
            ph.e.f29989l = new ph.e();
            f9.e eVar3 = new f9.e("Okio Watchdog");
            eVar3.setDaemon(true);
            eVar3.start();
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z2) {
            eVar.f29992g = Math.min(j, eVar.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            eVar.f29992g = j + jNanoTime;
        } else {
            if (!z2) {
                throw new AssertionError();
            }
            eVar.f29992g = eVar.c();
        }
        long j10 = eVar.f29992g - jNanoTime;
        ph.e eVar4 = ph.e.f29989l;
        m.c(eVar4);
        while (true) {
            eVar2 = eVar4.f29991f;
            if (eVar2 == null || j10 < eVar2.f29992g - jNanoTime) {
                break;
            }
            m.c(eVar2);
            eVar4 = eVar2;
        }
        eVar.f29991f = eVar2;
        eVar4.f29991f = eVar;
        if (eVar4 == ph.e.f29989l) {
            ph.e.f29987i.signal();
        }
    }

    public static final boolean h(y yVar) {
        y yVar2 = qh.e.f31193e;
        k kVarO = yVar.f30043a;
        int iK = k.k(kVarO, qh.c.f31185a);
        if (iK == -1) {
            iK = k.k(yVar.f30043a, qh.c.f31186b);
        }
        if (iK != -1) {
            kVarO = k.o(kVarO, iK + 1, 0, 2);
        } else if (yVar.f() != null && kVarO.d() == 2) {
            kVarO = k.f30008d;
        }
        return !r.P(kVarO.q(), ".class", true);
    }

    public static final float i(float f10, float[] fArr, float[] fArr2) {
        float f11;
        float f12;
        float f13;
        float f14;
        float fAbs = Math.abs(f10);
        float fSignum = Math.signum(f10);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i4 = -(iBinarySearch + 1);
        int i10 = i4 - 1;
        if (i10 >= fArr.length - 1) {
            float f15 = fArr[fArr.length - 1];
            return f15 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (fArr2[fArr.length - 1] / f15) * f10;
        }
        if (i10 == -1) {
            float f16 = fArr[0];
            f13 = fArr2[0];
            f14 = f16;
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            float f17 = fArr[i10];
            float f18 = fArr[i4];
            f11 = fArr2[i10];
            f12 = f17;
            f13 = fArr2[i4];
            f14 = f18;
        }
        return (((f13 - f11) * Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f12 == f14 ? 0.0f : (fAbs - f12) / (f14 - f12)))) + f11) * fSignum;
    }

    public static ph.e j() throws InterruptedException {
        ph.e eVar = ph.e.f29989l;
        m.c(eVar);
        ph.e eVar2 = eVar.f29991f;
        if (eVar2 == null) {
            long jNanoTime = System.nanoTime();
            ph.e.f29987i.await(ph.e.j, TimeUnit.MILLISECONDS);
            ph.e eVar3 = ph.e.f29989l;
            m.c(eVar3);
            if (eVar3.f29991f != null || System.nanoTime() - jNanoTime < ph.e.f29988k) {
                return null;
            }
            return ph.e.f29989l;
        }
        long jNanoTime2 = eVar2.f29992g - System.nanoTime();
        if (jNanoTime2 > 0) {
            ph.e.f29987i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        ph.e eVar4 = ph.e.f29989l;
        m.c(eVar4);
        eVar4.f29991f = eVar2.f29991f;
        eVar2.f29991f = null;
        eVar2.f29990e = 2;
        return eVar2;
    }

    public static r4.k k(Context context, v destination, Bundle bundle, androidx.lifecycle.o hostLifecycleState, p pVar) {
        String string = UUID.randomUUID().toString();
        m.e(string, "randomUUID().toString()");
        m.f(destination, "destination");
        m.f(hostLifecycleState, "hostLifecycleState");
        return new r4.k(context, destination, bundle, hostLifecycleState, pVar, string, null);
    }

    public static pb.a l(oc.b bVar) {
        return new pb.a(System.currentTimeMillis() + ((long) 3600000), new r9(8, 16), new g6(true, false, false), 10.0d, 1.2d, 60);
    }

    public static y m(String str) {
        m.f(str, "<this>");
        k kVar = qh.c.f31185a;
        h hVar = new h();
        hVar.F0(str);
        return qh.c.d(hVar, false);
    }

    public static y n(File file) {
        String str = y.f30042b;
        String string = file.toString();
        m.e(string, "toString(...)");
        return m(string);
    }

    public static xe.k o(String value) {
        Object next;
        m.f(value, "value");
        dg.b bVar = xe.k.D;
        bVar.getClass();
        kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
        do {
            if (!bVar2.hasNext()) {
                next = null;
                break;
            }
            next = bVar2.next();
        } while (!m.a(((xe.k) next).name(), value));
        xe.k kVar = (xe.k) next;
        return kVar == null ? xe.k.f35995a : kVar;
    }

    @Override // x9.f
    public /* synthetic */ String I(String str, String str2) {
        return null;
    }

    @Override // m7.a
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // l.o
    public boolean c(j jVar) {
        return false;
    }

    @Override // qb.a
    public StackTraceElement[] d(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // pb.b
    public pb.a e(oc.b bVar, JSONObject jSONObject) {
        return l(bVar);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) throws IOException {
        switch (this.f26119a) {
            case 16:
                Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new u8.a(intent);
                }
                return null;
            default:
                if (task.isSuccessful()) {
                    return (Bundle) task.getResult();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
        }
    }

    @Override // x9.w
    public Object zza() {
        switch (this.f26119a) {
            case 23:
                return new Boolean(((Boolean) l3.f17403b.get()).booleanValue());
            case 24:
                return new Boolean(((Boolean) u3.f17680a.get()).booleanValue());
            case 25:
                List list = e0.f35449a;
                c3.f17090b.get();
                return (Long) e3.f17140a.f("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, 1).get();
            case 26:
                List list2 = e0.f35449a;
                c3.f17090b.get();
                return (String) e3.f17140a.h("measurement.edpb.events_cached_in_no_data_mode", 14, "_f,_v,_cmp").get();
            case 27:
                List list3 = e0.f35449a;
                return (String) r3.f17597b.get();
            case 28:
                List list4 = e0.f35449a;
                c3.f17090b.get();
                return Integer.valueOf((int) ((Long) e3.f17140a.f("measurement.upload.max_error_events_per_day", 1000L, 69).get()).longValue());
            default:
                List list5 = e0.f35449a;
                c3.f17090b.get();
                return Integer.valueOf((int) ((Long) e3.f17140a.f("measurement.upload.max_conversions_per_day", 10000L, 68).get()).longValue());
        }
    }

    @Override // w3.c
    public Object g(w3.b bVar) throws w3.b {
        throw bVar;
    }

    @Override // l.o
    public void a(j jVar, boolean z2) {
    }
}
