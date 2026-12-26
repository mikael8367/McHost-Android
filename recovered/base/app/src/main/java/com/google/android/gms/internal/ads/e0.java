package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends Handler implements Runnable {
    public volatile boolean C;
    public final /* synthetic */ zq0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h02 f7483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m02 f7484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f7485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f7487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(zq0 zq0Var, Looper looper, h02 h02Var, m02 m02Var, long j) {
        super(looper);
        Objects.requireNonNull(zq0Var);
        this.D = zq0Var;
        this.f7483a = h02Var;
        this.f7484b = m02Var;
    }

    public final void a(boolean z2) {
        this.C = z2;
        this.f7485c = null;
        if (hasMessages(1)) {
            this.f7488f = true;
            removeMessages(1);
            if (!z2) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f7488f = true;
                    this.f7483a.f8482g = true;
                    Thread thread = this.f7487e;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (z2) {
            this.D.f15753c = null;
            SystemClock.elapsedRealtime();
            m02 m02Var = this.f7484b;
            m02Var.getClass();
            m02Var.f(this.f7483a, true);
            this.f7484b = null;
        }
    }

    public final void b() {
        SystemClock.elapsedRealtime();
        m02 m02Var = this.f7484b;
        m02Var.getClass();
        int i4 = this.f7486d;
        h02 h02Var = this.f7483a;
        h02Var.getClass();
        Uri uri = h02Var.j.f6921a;
        if (i4 == 0) {
            i4 = 0;
        }
        u50 u50Var = m02Var.f10421d;
        u50Var.D(new wc(u50Var, new nz1(), new sz1(-1, null, zr0.t(h02Var.f8484i), zr0.t(m02Var.Y)), i4));
        this.f7485c = null;
        zq0 zq0Var = this.D;
        e0 e0Var = (e0) zq0Var.f15753c;
        e0Var.getClass();
        ((j0) zq0Var.f15752b).execute(e0Var);
    }

    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x013e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0143  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:86:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
    /* JADX WARN: Code duplicated, block: B:93:0x0167  */
    /* JADX WARN: Code duplicated, block: B:94:0x0169  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    /* JADX WARN: Code duplicated, block: B:99:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long jMin;
        int i4;
        int i10;
        d0 d0Var;
        c3 c3Var;
        int i11;
        int i12;
        int i13;
        long jMin2;
        zq0 zq0Var;
        boolean z2;
        if (this.C) {
            return;
        }
        int i14 = message.what;
        if (i14 == 1) {
            b();
            return;
        }
        if (i14 == 4) {
            throw ((Error) message.obj);
        }
        zq0 zq0Var2 = this.D;
        zq0Var2.f15753c = null;
        SystemClock.elapsedRealtime();
        m02 m02Var = this.f7484b;
        m02Var.getClass();
        if (this.f7488f) {
            m02Var.f(this.f7483a, false);
            return;
        }
        int i15 = message.what;
        if (i15 == 2) {
            try {
                m02Var.j(this.f7483a);
                return;
            } catch (RuntimeException e10) {
                yv0.I("LoadTask", "Unexpected exception handling load completed", e10);
                this.D.f15754d = new g0(e10);
                return;
            }
        }
        if (i15 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f7485c = iOException;
        int i16 = this.f7486d;
        this.f7486d = i16 + 1;
        h02 h02Var = this.f7483a;
        i02 i02Var = m02Var.M;
        h02Var.getClass();
        Uri uri = h02Var.j.f6921a;
        nz1 nz1Var = new nz1();
        String str = zr0.f15760a;
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min(i16 * 1000, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                break;
            }
            if ((cause instanceof ra) || (cause instanceof FileNotFoundException) || (cause instanceof zq1) || (cause instanceof g0) || ((cause instanceof yk1) && ((yk1) cause).f14887a == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        m02 m02Var2 = m02Var;
        if (jMin != -9223372036854775807L) {
            int iP = m02Var2.p();
            int i17 = iP > i02Var.f8865d ? 1 : 0;
            boolean z8 = m02Var2.f10420c0 || !((c3Var = m02Var2.X) == null || c3Var.zza() == -9223372036854775807L);
            boolean z10 = m02Var2.T;
            if (z8) {
                i02Var.f8865d = iP;
                i02Var.f8862a = 2;
            } else if (!z10 || i02Var.c()) {
                i02Var.f8866e = z10;
                i02Var.f8863b = 0L;
                iP = 0;
                i02Var.f8865d = iP;
                i02Var.f8862a = 2;
            } else {
                i02Var.f8862a = 5;
            }
            if (i02Var.f8862a == 5) {
                d0Var = zq0.f15750f;
            } else {
                if (z8) {
                    i4 = 1;
                    i10 = 0;
                } else {
                    for (r02 r02Var : m02Var2.Q) {
                        r02Var.m(false);
                    }
                    i10 = 0;
                    h02Var.f8481f.f3573a = 0L;
                    h02Var.f8484i = 0L;
                    i4 = 1;
                    h02Var.f8483h = true;
                    h02Var.f8486l = false;
                }
                d0Var = new d0(i17, jMin);
            }
            i11 = d0Var.f7068a;
            if (i11 != 0 || i11 == i4) {
                i12 = i4;
            } else {
                i12 = i10;
            }
            u50 u50Var = m02Var2.f10421d;
            u50Var.D(new hx0(u50Var, nz1Var, new sz1(-1, null, zr0.t(h02Var.f8484i), zr0.t(m02Var2.Y)), iOException, i12 ^ 1));
            i13 = d0Var.f7068a;
            if (i13 == 3) {
                zq0Var2.f15754d = this.f7485c;
                return;
            }
            if (i13 != 2) {
                if (i13 == 1) {
                    this.f7486d = 1;
                }
                jMin2 = d0Var.f7069b;
                if (jMin2 == -9223372036854775807L) {
                    jMin2 = Math.min((this.f7486d - 1) * 1000, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                }
                zq0Var = this.D;
                if (((e0) zq0Var.f15753c) == null) {
                    z2 = 1;
                } else {
                    z2 = i10;
                }
                iz.N(z2);
                zq0Var.f15753c = this;
                if (jMin2 > 0) {
                    sendEmptyMessageDelayed(1, jMin2);
                } else {
                    b();
                }
            }
        }
        d0 d0Var2 = zq0.C;
        i02Var.f8862a = 6;
        d0Var = d0Var2;
        m02Var2 = m02Var2;
        i4 = 1;
        i10 = 0;
        i11 = d0Var.f7068a;
        if (i11 != 0) {
            i12 = i4;
        } else {
            i12 = i4;
        }
        u50 u50Var2 = m02Var2.f10421d;
        u50Var2.D(new hx0(u50Var2, nz1Var, new sz1(-1, null, zr0.t(h02Var.f8484i), zr0.t(m02Var2.Y)), iOException, i12 ^ 1));
        i13 = d0Var.f7068a;
        if (i13 == 3) {
            zq0Var2.f15754d = this.f7485c;
            return;
        }
        if (i13 != 2) {
            if (i13 == 1) {
                this.f7486d = 1;
            }
            jMin2 = d0Var.f7069b;
            if (jMin2 == -9223372036854775807L) {
                jMin2 = Math.min((this.f7486d - 1) * 1000, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
            }
            zq0Var = this.D;
            if (((e0) zq0Var.f15753c) == null) {
                z2 = 1;
            } else {
                z2 = i10;
            }
            iz.N(z2);
            zq0Var.f15753c = this;
            if (jMin2 > 0) {
                sendEmptyMessageDelayed(1, jMin2);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        try {
            synchronized (this) {
                z2 = this.f7488f;
                this.f7487e = Thread.currentThread();
            }
            if (!z2) {
                h02 h02Var = this.f7483a;
                String simpleName = h02Var.getClass().getSimpleName();
                StringBuilder sb2 = new StringBuilder(simpleName.length() + 5);
                sb2.append("load:");
                sb2.append(simpleName);
                Trace.beginSection(sb2.toString());
                try {
                    h02Var.a();
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            synchronized (this) {
                this.f7487e = null;
                Thread.interrupted();
            }
            if (this.C) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e10) {
            if (this.C) {
                return;
            }
            obtainMessage(3, e10).sendToTarget();
        } catch (Exception e11) {
            if (this.C) {
                return;
            }
            yv0.I("LoadTask", "Unexpected exception loading stream", e11);
            obtainMessage(3, new g0(e11)).sendToTarget();
        } catch (OutOfMemoryError e12) {
            if (this.C) {
                return;
            }
            yv0.I("LoadTask", "OutOfMemory error loading stream", e12);
            obtainMessage(3, new g0(e12)).sendToTarget();
        } catch (Error e13) {
            if (!this.C) {
                yv0.I("LoadTask", "Unexpected error loading stream", e13);
                obtainMessage(4, e13).sendToTarget();
            }
            throw e13;
        }
    }
}
