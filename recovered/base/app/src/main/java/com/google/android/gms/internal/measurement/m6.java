package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements a2, com.google.android.gms.common.api.internal.k, pa.y, OnCompleteListener, ka.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile m6 f17454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c1 f17455d = new c1(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ug f17456e = new ug();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17458b;

    public /* synthetic */ m6(Object obj, int i4) {
        this.f17457a = i4;
        this.f17458b = obj;
    }

    public static void b(String str, tg tgVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(tgVar.f17665b))));
        sb2.append(": logging error [");
        ah ahVar = tgVar.f17667d;
        if (ahVar == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        qg.e(1, ahVar, sb2);
        sb2.append("]: ");
        sb2.append(str);
        System.err.println(sb2);
        System.err.flush();
    }

    public wc a(String str, boolean z2) {
        return new wc(str, (v8.j) this.f17458b, z2);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        int i4 = this.f17457a;
        Object obj3 = this.f17458b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        xa xaVar = (xa) obj;
        switch (i4) {
            case 7:
                int i10 = va.H;
                ta taVar = new ta(taskCompletionSource);
                wa waVar = (wa) xaVar.m();
                byte[] bArrA = ((sb) obj3).a();
                Parcel parcelU0 = waVar.u0();
                i6.c(parcelU0, taVar);
                parcelU0.writeByteArray(bArrA);
                waVar.E0(parcelU0, 31);
                break;
            default:
                wa waVar2 = (wa) xaVar.m();
                ta taVar2 = new ta((va) obj3, taskCompletionSource);
                Parcel parcelU1 = waVar2.u0();
                i6.c(parcelU1, taVar2);
                waVar2.E0(parcelU1, 27);
                break;
        }
    }

    public void c(int i4, Object obj, k2 k2Var) {
        w0 w0Var = (w0) this.f17458b;
        l0 l0Var = (l0) obj;
        w0Var.r(i4, 2);
        w0Var.F(l0Var.c(k2Var));
        k2Var.f(l0Var, this);
    }

    @Override // pa.y
    public ListenableFuture call() {
        switch (this.f17457a) {
            case 9:
                pa.z0 z0Var = new pa.z0((Callable) this.f17458b);
                pa.d0.f29830a.execute(z0Var);
                return z0Var;
            default:
                return (pa.r) this.f17458b;
        }
    }

    @Override // ka.j
    public Object get() {
        int i4 = this.f17457a;
        Object obj = this.f17458b;
        switch (i4) {
            case 11:
                Object obj2 = ib.j;
                return new ne((ArrayList) obj);
            default:
                fe feVar = (fe) obj;
                pa.s0 s0Var = (pa.s0) feVar.f17184c.get();
                s0Var.getClass();
                zb zbVar = (zb) feVar.f17183b.get();
                zbVar.getClass();
                va vaVar = zbVar.f17861a;
                com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                mVarD.f6021d = new m6(vaVar, 8);
                mVarD.f6018a = new v8.d[]{h.f17263c};
                mVarD.f6019b = false;
                pa.a aVarB = zb.b(vaVar.c(0, mVarD.c()));
                a3 a3Var = a3.f17037e;
                int i10 = pa.c.H;
                pa.b bVar = new pa.b(aVarB, xb.class, a3Var);
                aVarB.a(bVar, cf.c1.n(s0Var, bVar));
                pa.t tVarF = pa.m0.f(bVar, new jd(feVar, 2), s0Var);
                tVarF.a(new rd(tVarF, 4), s0Var);
                return tVarF;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        ab abVar = (ab) this.f17458b;
        if (task.isCanceled()) {
            abVar.cancel(false);
            return;
        }
        if (task.isSuccessful()) {
            abVar.n(task.getResult());
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            throw new IllegalStateException();
        }
        abVar.o(exception);
    }

    @Override // com.google.android.gms.internal.measurement.a2
    public boolean zzb(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            if (((a2[]) this.f17458b)[i4].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.a2
    public j2 zzc(Class cls) {
        for (int i4 = 0; i4 < 2; i4++) {
            a2 a2Var = ((a2[]) this.f17458b)[i4];
            if (a2Var.zzb(cls)) {
                return a2Var.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public m6(int i4) {
        this.f17457a = i4;
        switch (i4) {
            case 1:
                int i10 = n0.f17470a;
                this.f17458b = new m6(new a2[]{c1.f17073b, f17455d}, 4);
                break;
            case 5:
                this.f17458b = new HashMap();
                break;
            case 14:
                this.f17458b = new ConcurrentHashMap();
                break;
            case 15:
                this.f17458b = new AtomicInteger();
                break;
            default:
                this.f17458b = new CopyOnWriteArrayList();
                break;
        }
    }

    public m6(w0 w0Var) {
        this.f17457a = 3;
        this.f17458b = w0Var;
        w0Var.f17744c = this;
    }

    public m6(ta taVar, byte[] bArr) {
        this.f17457a = 6;
        this.f17458b = bArr;
    }
}
