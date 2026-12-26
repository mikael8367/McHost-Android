package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.ads.dq1;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.ads.fp1;
import com.google.android.gms.internal.ads.gp1;
import com.google.android.gms.internal.ads.jq1;
import com.google.android.gms.internal.ads.ju0;
import com.google.android.gms.internal.ads.mp1;
import com.google.android.gms.internal.ads.pp1;
import com.google.android.gms.internal.ads.qo1;
import com.google.android.gms.internal.ads.qp1;
import com.google.android.gms.internal.ads.uo1;
import com.google.android.gms.internal.ads.vp1;
import com.google.android.gms.internal.ads.xp1;
import com.google.android.gms.internal.ads.xq1;
import com.google.android.gms.internal.ads.yo1;
import com.google.android.gms.internal.ads.zr0;
import com.google.android.gms.internal.measurement.h2;
import com.google.android.gms.internal.measurement.k2;
import com.google.android.gms.internal.measurement.v1;
import com.google.android.gms.internal.measurement.y2;
import com.google.android.gms.internal.p000firebaseauthapi.b2;
import com.google.android.gms.internal.p000firebaseauthapi.j2;
import com.google.android.gms.internal.p000firebaseauthapi.l2;
import com.google.android.gms.internal.p000firebaseauthapi.u1;
import com.google.android.gms.internal.p000firebaseauthapi.w1;
import com.google.android.gms.internal.p000firebaseauthapi.x1;
import com.google.android.gms.internal.p000firebaseauthapi.z1;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements com.google.android.gms.internal.ads.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1326e;

    public k(int i4) {
        this.f1322a = i4;
        switch (i4) {
            case 2:
                this.f1325d = 7;
                this.f1326e = new int[8];
                break;
            default:
                this.f1325d = 0;
                this.f1326e = new com.google.android.gms.internal.ads.v[100];
                break;
        }
    }

    public static final void r0(int i4) throws qp1 {
        if ((i4 & 3) != 0) {
            throw new qp1("Failed to parse the message.");
        }
    }

    public static final void s0(int i4) throws com.google.android.gms.internal.measurement.r1 {
        if ((i4 & 3) != 0) {
            throw new com.google.android.gms.internal.measurement.r1("Failed to parse the message.");
        }
    }

    public static final void t0(int i4) throws qp1 {
        if ((i4 & 7) != 0) {
            throw new qp1("Failed to parse the message.");
        }
    }

    public static final void u0(int i4) throws com.google.android.gms.internal.measurement.r1 {
        if ((i4 & 7) != 0) {
            throw new com.google.android.gms.internal.measurement.r1("Failed to parse the message.");
        }
    }

    public void A(int i4) throws a0 {
        if (((j) this.f1326e).b() != i4) {
            throw a0.e();
        }
    }

    public void A0(int i4) {
        if ((this.f1323b & 7) != i4) {
            throw z1.a();
        }
    }

    public void B(int i4) throws z {
        if ((this.f1323b & 7) != i4) {
            throw a0.b();
        }
    }

    public void B0(x1 x1Var) throws b2 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw z1.a();
        }
        do {
            ((j2) x1Var).add(U0());
            if (uo1Var.o0()) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == this.f1323b);
        this.f1325d = iM;
    }

    public boolean C() {
        int i4;
        j jVar = (j) this.f1326e;
        if (jVar.c() || (i4 = this.f1323b) == this.f1324c) {
            return false;
        }
        return jVar.x(i4);
    }

    public void C0(x1 x1Var, l2 l2Var, com.google.android.gms.internal.p000firebaseauthapi.p1 p1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b;
        if ((i4 & 7) != 2) {
            throw z1.a();
        }
        do {
            u1 u1VarZza = l2Var.zza();
            H0(u1VarZza, l2Var, p1Var);
            l2Var.a(u1VarZza);
            ((j2) x1Var).add(u1VarZza);
            if (uo1Var.o0() || this.f1325d != 0) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == i4);
        this.f1325d = iM;
    }

    public void D(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof vp1) {
            vp1 vp1Var = (vp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    vp1Var.d(uo1Var.K());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                vp1Var.d(uo1Var.K());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Long.valueOf(uo1Var.K()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Long.valueOf(uo1Var.K()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public int D0() {
        int i4 = this.f1325d;
        if (i4 != 0) {
            this.f1323b = i4;
            this.f1325d = 0;
        } else {
            this.f1323b = ((uo1) this.f1326e).M();
        }
        int i10 = this.f1323b;
        if (i10 == 0 || i10 == this.f1324c) {
            return Integer.MAX_VALUE;
        }
        return i10 >>> 3;
    }

    public void E(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof v1) {
            v1 v1Var = (v1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    v1Var.e(uo1Var.K());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                v1Var.e(uo1Var.K());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Long.valueOf(uo1Var.K()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Long.valueOf(uo1Var.K()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void E0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((j2) x1Var).add(Double.valueOf(uo1Var.s()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iO = uo1Var.O();
        if ((iO & 7) != 0) {
            throw z1.f();
        }
        int iZ = uo1Var.z() + iO;
        do {
            ((j2) x1Var).add(Double.valueOf(uo1Var.s()));
        } while (uo1Var.z() < iZ);
    }

    public void F(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    gp1Var.e(uo1Var.L());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                gp1Var.e(uo1Var.L());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.L()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.L()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void F0(Object obj, l2 l2Var, com.google.android.gms.internal.p000firebaseauthapi.p1 p1Var) throws z1 {
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = uo1Var.f13652a;
        int i10 = uo1Var.f13653b;
        if (i4 + i10 >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i11 = this.f1324c;
        this.f1324c = ((this.f1323b >>> 3) << 3) | 4;
        uo1Var.f13653b = i10 + 1;
        try {
            l2Var.f(obj, this, p1Var);
            if (this.f1323b != this.f1324c) {
                throw z1.f();
            }
            uo1Var.f13653b--;
            this.f1324c = i11;
        } catch (Throwable th2) {
            uo1Var.f13653b--;
            this.f1324c = i11;
            throw th2;
        }
    }

    public void G(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    g1Var.zzh(uo1Var.L());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                g1Var.zzh(uo1Var.L());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Integer.valueOf(uo1Var.L()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.L()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void G0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.D()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.D()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void H(mp1 mp1Var) throws qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof vp1) {
            vp1 vp1Var = (vp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iX = uo1Var.X();
                t0(iX);
                int iG = uo1Var.g() + iX;
                do {
                    vp1Var.d(uo1Var.N());
                } while (uo1Var.g() < iG);
                return;
            }
            do {
                vp1Var.d(uo1Var.N());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iX2 = uo1Var.X();
                t0(iX2);
                int iG2 = uo1Var.g() + iX2;
                do {
                    mp1Var.add(Long.valueOf(uo1Var.N()));
                } while (uo1Var.g() < iG2);
                return;
            }
            do {
                mp1Var.add(Long.valueOf(uo1Var.N()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void H0(Object obj, l2 l2Var, com.google.android.gms.internal.p000firebaseauthapi.p1 p1Var) throws z1 {
        uo1 uo1Var = (uo1) this.f1326e;
        int iO = uo1Var.O();
        if (uo1Var.f13652a + uo1Var.f13653b >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iX = uo1Var.x(iO);
        uo1Var.f13652a++;
        l2Var.f(obj, this, p1Var);
        uo1Var.A(0);
        uo1Var.f13652a--;
        uo1Var.E(iX);
    }

    public void I(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof v1) {
            v1 v1Var = (v1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int iA0 = uo1Var.a0();
                u0(iA0);
                int i10 = uo1Var.i() + iA0;
                do {
                    v1Var.e(uo1Var.N());
                } while (uo1Var.i() < i10);
                return;
            }
            do {
                v1Var.e(uo1Var.N());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int iA1 = uo1Var.a0();
                u0(iA1);
                int i12 = uo1Var.i() + iA1;
                do {
                    p1Var.add(Long.valueOf(uo1Var.N()));
                } while (uo1Var.i() < i12);
                return;
            }
            do {
                p1Var.add(Long.valueOf(uo1Var.N()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void I0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iO = uo1Var.O();
            if ((iO & 3) != 0) {
                throw z1.f();
            }
            int iZ = uo1Var.z() + iO;
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.G()));
            } while (uo1Var.z() < iZ);
            return;
        }
        if (i4 != 5) {
            throw z1.a();
        }
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.G()));
            if (uo1Var.o0()) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == this.f1323b);
        this.f1325d = iM;
    }

    public void J(mp1 mp1Var) throws qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 == 2) {
                int iX = uo1Var.X();
                r0(iX);
                int iG = uo1Var.g() + iX;
                do {
                    gp1Var.e(uo1Var.O());
                } while (uo1Var.g() < iG);
                return;
            }
            if (i4 != 5) {
                throw new pp1();
            }
            do {
                gp1Var.e(uo1Var.O());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 == 2) {
                int iX2 = uo1Var.X();
                r0(iX2);
                int iG2 = uo1Var.g() + iX2;
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.O()));
                } while (uo1Var.g() < iG2);
                return;
            }
            if (i10 != 5) {
                throw new pp1();
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.O()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public synchronized void J0(int i4) {
        int i10 = this.f1323b;
        this.f1323b = i4;
        if (i4 < i10) {
            zzd();
        }
    }

    public void K(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 == 2) {
                int iA0 = uo1Var.a0();
                s0(iA0);
                int i10 = uo1Var.i() + iA0;
                do {
                    g1Var.zzh(uo1Var.O());
                } while (uo1Var.i() < i10);
                return;
            }
            if (i4 != 5) {
                throw new com.google.android.gms.internal.measurement.q1();
            }
            do {
                g1Var.zzh(uo1Var.O());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 == 2) {
                int iA1 = uo1Var.a0();
                s0(iA1);
                int i12 = uo1Var.i() + iA1;
                do {
                    p1Var.add(Integer.valueOf(uo1Var.O()));
                } while (uo1Var.i() < i12);
                return;
            }
            if (i11 != 5) {
                throw new com.google.android.gms.internal.measurement.q1();
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.O()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void K0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((j2) x1Var).add(Long.valueOf(uo1Var.P()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iO = uo1Var.O();
        if ((iO & 7) != 0) {
            throw z1.f();
        }
        int iZ = uo1Var.z() + iO;
        do {
            ((j2) x1Var).add(Long.valueOf(uo1Var.P()));
        } while (uo1Var.z() < iZ);
    }

    public void L(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                mp1Var.add(Boolean.valueOf(uo1Var.Q()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            this.f1325d = iT;
            return;
        }
        if (i4 != 2) {
            throw new pp1();
        }
        int iG = uo1Var.g() + uo1Var.X();
        do {
            mp1Var.add(Boolean.valueOf(uo1Var.Q()));
        } while (uo1Var.g() < iG);
        q0(iG);
    }

    public void L0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iO = uo1Var.O();
            if ((iO & 3) != 0) {
                throw z1.f();
            }
            int iZ = uo1Var.z() + iO;
            do {
                ((j2) x1Var).add(Float.valueOf(uo1Var.w()));
            } while (uo1Var.z() < iZ);
            return;
        }
        if (i4 != 5) {
            throw z1.a();
        }
        do {
            ((j2) x1Var).add(Float.valueOf(uo1Var.w()));
            if (uo1Var.o0()) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == this.f1323b);
        this.f1325d = iM;
    }

    public void M(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                p1Var.add(Boolean.valueOf(uo1Var.Q()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            this.f1325d = iT;
            return;
        }
        if (i4 != 2) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        int i10 = uo1Var.i() + uo1Var.a0();
        do {
            p1Var.add(Boolean.valueOf(uo1Var.Q()));
        } while (uo1Var.i() < i10);
        q0(i10);
    }

    public void M0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.H()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.H()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void N(mp1 mp1Var, boolean z2) throws pp1 {
        String strS;
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw new pp1();
        }
        do {
            if (z2) {
                j0(2);
                strS = uo1Var.T();
            } else {
                j0(2);
                strS = uo1Var.S();
            }
            mp1Var.add(strS);
            if (uo1Var.f()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public void N0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Long.valueOf(uo1Var.R()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Long.valueOf(uo1Var.R()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void O(com.google.android.gms.internal.measurement.p1 p1Var, boolean z2) throws com.google.android.gms.internal.measurement.q1 {
        String strS;
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        do {
            if (z2) {
                j0(2);
                strS = uo1Var.T();
            } else {
                j0(2);
                strS = uo1Var.S();
            }
            p1Var.add(strS);
            if (uo1Var.h()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public void O0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iO = uo1Var.O();
            if ((iO & 3) != 0) {
                throw z1.f();
            }
            int iZ = uo1Var.z() + iO;
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.J()));
            } while (uo1Var.z() < iZ);
            return;
        }
        if (i4 != 5) {
            throw z1.a();
        }
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.J()));
            if (uo1Var.o0()) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == this.f1323b);
        this.f1325d = iM;
    }

    public void P(mp1 mp1Var, jq1 jq1Var, yo1 yo1Var) throws qp1 {
        int iT;
        int i4 = this.f1323b;
        if ((i4 & 7) != 2) {
            throw new pp1();
        }
        do {
            fp1 fp1VarZza = jq1Var.zza();
            k0(fp1VarZza, jq1Var, yo1Var);
            jq1Var.a(fp1VarZza);
            mp1Var.add(fp1VarZza);
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.f() || this.f1325d != 0) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == i4);
        this.f1325d = iT;
    }

    public void P0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((j2) x1Var).add(Long.valueOf(uo1Var.U()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iO = uo1Var.O();
        if ((iO & 7) != 0) {
            throw z1.f();
        }
        int iZ = uo1Var.z() + iO;
        do {
            ((j2) x1Var).add(Long.valueOf(uo1Var.U()));
        } while (uo1Var.z() < iZ);
    }

    public void Q(com.google.android.gms.internal.measurement.p1 p1Var, k2 k2Var, com.google.android.gms.internal.measurement.x0 x0Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        int i4 = this.f1323b;
        if ((i4 & 7) != 2) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        do {
            com.google.android.gms.internal.measurement.f1 f1VarZza = k2Var.zza();
            l0(f1VarZza, k2Var, x0Var);
            k2Var.a(f1VarZza);
            p1Var.add(f1VarZza);
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.h() || this.f1325d != 0) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == i4);
        this.f1325d = iT;
    }

    public void Q0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.L()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.L()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void R(mp1 mp1Var, jq1 jq1Var, yo1 yo1Var) throws qp1 {
        int iT;
        int i4 = this.f1323b;
        if ((i4 & 7) != 3) {
            throw new pp1();
        }
        do {
            fp1 fp1VarZza = jq1Var.zza();
            m0(fp1VarZza, jq1Var, yo1Var);
            jq1Var.a(fp1VarZza);
            mp1Var.add(fp1VarZza);
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.f() || this.f1325d != 0) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == i4);
        this.f1325d = iT;
    }

    public void R0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Long.valueOf(uo1Var.Y()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Long.valueOf(uo1Var.Y()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void S(com.google.android.gms.internal.measurement.p1 p1Var, k2 k2Var, com.google.android.gms.internal.measurement.x0 x0Var) throws com.google.android.gms.internal.measurement.q1 {
        int iT;
        int i4 = this.f1323b;
        if ((i4 & 7) != 3) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        do {
            com.google.android.gms.internal.measurement.f1 f1VarZza = k2Var.zza();
            n0(f1VarZza, k2Var, x0Var);
            k2Var.a(f1VarZza);
            p1Var.add(f1VarZza);
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.h() || this.f1325d != 0) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == i4);
        this.f1325d = iT;
    }

    public void S0(x1 x1Var) throws b2 {
        y0(x1Var, false);
    }

    public void T(mp1 mp1Var) throws pp1 {
        int iT;
        if ((this.f1323b & 7) != 2) {
            throw new pp1();
        }
        do {
            mp1Var.add(W0());
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.f()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public void T0(x1 x1Var) throws b2 {
        y0(x1Var, true);
    }

    public void U(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.q1 {
        int iT;
        if ((this.f1323b & 7) != 2) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        do {
            p1Var.add(X0());
            uo1 uo1Var = (uo1) this.f1326e;
            if (uo1Var.h()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public com.google.android.gms.internal.p000firebaseauthapi.f1 U0() {
        A0(2);
        return ((uo1) this.f1326e).d0();
    }

    public void V(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    gp1Var.e(uo1Var.X());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                gp1Var.e(uo1Var.X());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.X()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.X()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void V0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Integer.valueOf(uo1Var.O()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Integer.valueOf(uo1Var.O()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void W(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    g1Var.zzh(uo1Var.a0());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                g1Var.zzh(uo1Var.a0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Integer.valueOf(uo1Var.a0()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.a0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public qo1 W0() {
        j0(2);
        return ((uo1) this.f1326e).V();
    }

    public void X(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    gp1Var.e(uo1Var.a0());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                gp1Var.e(uo1Var.a0());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.a0()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.a0()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public com.google.android.gms.internal.measurement.r0 X0() {
        j0(2);
        return ((uo1) this.f1326e).W();
    }

    public void Y(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    g1Var.zzh(uo1Var.c0());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                g1Var.zzh(uo1Var.c0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Integer.valueOf(uo1Var.c0()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.c0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void Y0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Long.valueOf(uo1Var.b0()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Long.valueOf(uo1Var.b0()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void Z(mp1 mp1Var) throws qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 == 2) {
                int iX = uo1Var.X();
                r0(iX);
                int iG = uo1Var.g() + iX;
                do {
                    gp1Var.e(uo1Var.c0());
                } while (uo1Var.g() < iG);
                return;
            }
            if (i4 != 5) {
                throw new pp1();
            }
            do {
                gp1Var.e(uo1Var.c0());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 == 2) {
                int iX2 = uo1Var.X();
                r0(iX2);
                int iG2 = uo1Var.g() + iX2;
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.c0()));
                } while (uo1Var.g() < iG2);
                return;
            }
            if (i10 != 5) {
                throw new pp1();
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.c0()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void Z0(mp1 mp1Var) throws qp1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                mp1Var.add(Double.valueOf(uo1Var.C()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            this.f1325d = iT;
            return;
        }
        if (i4 != 2) {
            throw new pp1();
        }
        int iX = uo1Var.X();
        t0(iX);
        int iG = uo1Var.g() + iX;
        do {
            mp1Var.add(Double.valueOf(uo1Var.C()));
        } while (uo1Var.g() < iG);
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void a(com.google.android.gms.internal.ads.v vVar) {
        com.google.android.gms.internal.ads.v[] vVarArr = (com.google.android.gms.internal.ads.v[]) this.f1326e;
        int i4 = this.f1325d;
        this.f1325d = i4 + 1;
        vVarArr[i4] = vVar;
        this.f1324c--;
    }

    public void a0(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 == 2) {
                int iA0 = uo1Var.a0();
                s0(iA0);
                int i10 = uo1Var.i() + iA0;
                do {
                    g1Var.zzh(uo1Var.e0());
                } while (uo1Var.i() < i10);
                return;
            }
            if (i4 != 5) {
                throw new com.google.android.gms.internal.measurement.q1();
            }
            do {
                g1Var.zzh(uo1Var.e0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 == 2) {
                int iA1 = uo1Var.a0();
                s0(iA1);
                int i12 = uo1Var.i() + iA1;
                do {
                    p1Var.add(Integer.valueOf(uo1Var.e0()));
                } while (uo1Var.i() < i12);
                return;
            }
            if (i11 != 5) {
                throw new com.google.android.gms.internal.measurement.q1();
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.e0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void a1(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                p1Var.add(Double.valueOf(uo1Var.C()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            this.f1325d = iT;
            return;
        }
        if (i4 != 2) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        int iA0 = uo1Var.a0();
        u0(iA0);
        int i10 = uo1Var.i() + iA0;
        do {
            p1Var.add(Double.valueOf(uo1Var.C()));
        } while (uo1Var.i() < i10);
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void b(e6 e6Var) {
        while (e6Var != null) {
            com.google.android.gms.internal.ads.v[] vVarArr = (com.google.android.gms.internal.ads.v[]) this.f1326e;
            int i4 = this.f1325d;
            this.f1325d = i4 + 1;
            com.google.android.gms.internal.ads.v vVar = (com.google.android.gms.internal.ads.v) e6Var.f7565c;
            vVar.getClass();
            vVarArr[i4] = vVar;
            this.f1324c--;
            e6Var = (e6) e6Var.f7566d;
            if (e6Var == null || ((com.google.android.gms.internal.ads.v) e6Var.f7565c) == null) {
                e6Var = null;
            }
        }
    }

    public void b0(mp1 mp1Var) throws qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof vp1) {
            vp1 vp1Var = (vp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iX = uo1Var.X();
                t0(iX);
                int iG = uo1Var.g() + iX;
                do {
                    vp1Var.d(uo1Var.f0());
                } while (uo1Var.g() < iG);
                return;
            }
            do {
                vp1Var.d(uo1Var.f0());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iX2 = uo1Var.X();
                t0(iX2);
                int iG2 = uo1Var.g() + iX2;
                do {
                    mp1Var.add(Long.valueOf(uo1Var.f0()));
                } while (uo1Var.g() < iG2);
                return;
            }
            do {
                mp1Var.add(Long.valueOf(uo1Var.f0()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void b1(mp1 mp1Var) throws qp1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iX = uo1Var.X();
            r0(iX);
            int iG = uo1Var.g() + iX;
            do {
                mp1Var.add(Float.valueOf(uo1Var.F()));
            } while (uo1Var.g() < iG);
            return;
        }
        if (i4 != 5) {
            throw new pp1();
        }
        do {
            mp1Var.add(Float.valueOf(uo1Var.F()));
            if (uo1Var.f()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public int c() {
        return this.f1325d - this.f1324c;
    }

    public void c0(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof v1) {
            v1 v1Var = (v1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int iA0 = uo1Var.a0();
                u0(iA0);
                int i10 = uo1Var.i() + iA0;
                do {
                    v1Var.e(uo1Var.i0());
                } while (uo1Var.i() < i10);
                return;
            }
            do {
                v1Var.e(uo1Var.i0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int iA1 = uo1Var.a0();
                u0(iA1);
                int i12 = uo1Var.i() + iA1;
                do {
                    p1Var.add(Long.valueOf(uo1Var.i0()));
                } while (uo1Var.i() < i12);
                return;
            }
            do {
                p1Var.add(Long.valueOf(uo1Var.i0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void c1(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1 {
        int iT;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iA0 = uo1Var.a0();
            s0(iA0);
            int i10 = uo1Var.i() + iA0;
            do {
                p1Var.add(Float.valueOf(uo1Var.F()));
            } while (uo1Var.i() < i10);
            return;
        }
        if (i4 != 5) {
            throw new com.google.android.gms.internal.measurement.q1();
        }
        do {
            p1Var.add(Float.valueOf(uo1Var.F()));
            if (uo1Var.h()) {
                return;
            } else {
                iT = uo1Var.t();
            }
        } while (iT == this.f1323b);
        this.f1325d = iT;
    }

    public int d() {
        int i4 = this.f1325d;
        if (i4 != 0) {
            this.f1323b = i4;
            this.f1325d = 0;
        } else {
            this.f1323b = ((j) this.f1326e).u();
        }
        int i10 = this.f1323b;
        if (i10 == 0 || i10 == this.f1324c) {
            return Integer.MAX_VALUE;
        }
        return i10 >>> 3;
    }

    public void d0(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof gp1) {
            gp1 gp1Var = (gp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    gp1Var.e(uo1Var.h0());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                gp1Var.e(uo1Var.h0());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Integer.valueOf(uo1Var.h0()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Integer.valueOf(uo1Var.h0()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void d1(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof vp1) {
            vp1 vp1Var = (vp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    vp1Var.d(uo1Var.I());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                vp1Var.d(uo1Var.I());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Long.valueOf(uo1Var.I()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Long.valueOf(uo1Var.I()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public int e(int i4) {
        return ((m0.a0) this.f1326e).f28034c[this.f1324c + i4];
    }

    public void e0(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof com.google.android.gms.internal.measurement.g1) {
            com.google.android.gms.internal.measurement.g1 g1Var = (com.google.android.gms.internal.measurement.g1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    g1Var.zzh(uo1Var.k0());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                g1Var.zzh(uo1Var.k0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Integer.valueOf(uo1Var.k0()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Integer.valueOf(uo1Var.k0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void e1(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof v1) {
            v1 v1Var = (v1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    v1Var.e(uo1Var.I());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                v1Var.e(uo1Var.I());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Long.valueOf(uo1Var.I()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Long.valueOf(uo1Var.I()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public Object f(int i4) {
        return ((m0.a0) this.f1326e).f28036e[this.f1325d + i4];
    }

    public void f0(mp1 mp1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (mp1Var instanceof vp1) {
            vp1 vp1Var = (vp1) mp1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new pp1();
                }
                int iG = uo1Var.g() + uo1Var.X();
                do {
                    vp1Var.d(uo1Var.l0());
                } while (uo1Var.g() < iG);
                q0(iG);
                return;
            }
            do {
                vp1Var.d(uo1Var.l0());
                if (uo1Var.f()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i10 = this.f1323b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new pp1();
                }
                int iG2 = uo1Var.g() + uo1Var.X();
                do {
                    mp1Var.add(Long.valueOf(uo1Var.l0()));
                } while (uo1Var.g() < iG2);
                q0(iG2);
                return;
            }
            do {
                mp1Var.add(Long.valueOf(uo1Var.l0()));
                if (uo1Var.f()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void g(Object obj, x0 x0Var, o oVar) {
        int i4 = this.f1324c;
        this.f1324c = ((this.f1323b >>> 3) << 3) | 4;
        try {
            x0Var.i(obj, this, oVar);
            if (this.f1323b != this.f1324c) {
                throw new a0("Failed to parse the message.");
            }
            this.f1324c = i4;
        } catch (Throwable th2) {
            this.f1324c = i4;
            throw th2;
        }
    }

    public void g0(com.google.android.gms.internal.measurement.p1 p1Var) throws com.google.android.gms.internal.measurement.r1, qp1 {
        int iT;
        int iT2;
        uo1 uo1Var = (uo1) this.f1326e;
        if (p1Var instanceof v1) {
            v1 v1Var = (v1) p1Var;
            int i4 = this.f1323b & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i10 = uo1Var.i() + uo1Var.a0();
                do {
                    v1Var.e(uo1Var.m0());
                } while (uo1Var.i() < i10);
                q0(i10);
                return;
            }
            do {
                v1Var.e(uo1Var.m0());
                if (uo1Var.h()) {
                    return;
                } else {
                    iT2 = uo1Var.t();
                }
            } while (iT2 == this.f1323b);
        } else {
            int i11 = this.f1323b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                int i12 = uo1Var.i() + uo1Var.a0();
                do {
                    p1Var.add(Long.valueOf(uo1Var.m0()));
                } while (uo1Var.i() < i12);
                q0(i12);
                return;
            }
            do {
                p1Var.add(Long.valueOf(uo1Var.m0()));
                if (uo1Var.h()) {
                    return;
                } else {
                    iT = uo1Var.t();
                }
            } while (iT == this.f1323b);
            iT2 = iT;
        }
        this.f1325d = iT2;
    }

    public void h(Object obj, x0 x0Var, o oVar) throws a0 {
        j jVar = (j) this.f1326e;
        int iV = jVar.v();
        if (jVar.f1317a >= 100) {
            throw new a0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = jVar.e(iV);
        jVar.f1317a++;
        x0Var.i(obj, this, oVar);
        jVar.a(0);
        jVar.f1317a--;
        jVar.d(iE);
    }

    public void h0(xp1 xp1Var, ju0 ju0Var, yo1 yo1Var) {
        int i4;
        int i10;
        j0(2);
        uo1 uo1Var = (uo1) this.f1326e;
        int iA = uo1Var.a(uo1Var.X());
        ju0Var.getClass();
        Object obj = ju0Var.f9496d;
        Object objO0 = "";
        Object objO1 = obj;
        while (true) {
            try {
                int iZ0 = z0();
                if (iZ0 == Integer.MAX_VALUE || uo1Var.f()) {
                    break;
                }
                boolean zB = false;
                if (iZ0 == 1) {
                    objO0 = o0((xq1) ju0Var.f9494b, null, null);
                } else if (iZ0 != 2) {
                    try {
                        if (!((uo1Var.f() || (i10 = this.f1323b) == this.f1324c) ? false : uo1Var.B(i10))) {
                            throw new qp1("Unable to parse map entry.");
                        }
                    } catch (pp1 e10) {
                        if (!uo1Var.f() && (i4 = this.f1323b) != this.f1324c) {
                            zB = uo1Var.B(i4);
                        }
                        if (!zB) {
                            throw new qp1("Unable to parse map entry.", e10);
                        }
                    }
                } else {
                    objO1 = o0((xq1) ju0Var.f9495c, obj.getClass(), yo1Var);
                }
            } catch (Throwable th2) {
                uo1Var.b(iA);
                throw th2;
            }
        }
        xp1Var.put(objO0, objO1);
        if (uo1Var.c() != 0) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        uo1Var.b(iA);
    }

    public void i(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Boolean.valueOf(jVar.f()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Boolean.valueOf(jVar.f()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void i0(com.google.android.gms.internal.measurement.x1 x1Var, bf.x0 x0Var, com.google.android.gms.internal.measurement.x0 x0Var2) {
        int i4;
        int i10;
        j0(2);
        uo1 uo1Var = (uo1) this.f1326e;
        int iD = uo1Var.d(uo1Var.a0());
        Object obj = x0Var.f2797d;
        Object objP0 = "";
        Object objP1 = obj;
        while (true) {
            try {
                int iZ0 = z0();
                if (iZ0 == Integer.MAX_VALUE || uo1Var.h()) {
                    break;
                }
                boolean zB = false;
                if (iZ0 == 1) {
                    objP0 = p0((y2) x0Var.f2795b, null, null);
                } else if (iZ0 != 2) {
                    try {
                        if (!((uo1Var.h() || (i10 = this.f1323b) == this.f1324c) ? false : uo1Var.B(i10))) {
                            throw new com.google.android.gms.internal.measurement.r1("Unable to parse map entry.");
                        }
                    } catch (com.google.android.gms.internal.measurement.q1 e10) {
                        if (!uo1Var.h() && (i4 = this.f1323b) != this.f1324c) {
                            zB = uo1Var.B(i4);
                        }
                        if (!zB) {
                            throw new com.google.android.gms.internal.measurement.r1("Unable to parse map entry.", e10);
                        }
                    }
                } else {
                    objP1 = p0((y2) x0Var.f2796c, obj.getClass(), x0Var2);
                }
            } catch (Throwable th2) {
                uo1Var.e(iD);
                throw th2;
            }
        }
        x1Var.put(objP0, objP1);
        uo1Var.e(iD);
    }

    public g j() throws z {
        B(2);
        return ((j) this.f1326e).g();
    }

    public void j0(int i4) {
        switch (this.f1322a) {
            case 3:
                if ((this.f1323b & 7) != i4) {
                    throw new pp1();
                }
                return;
            default:
                if ((this.f1323b & 7) != i4) {
                    throw new com.google.android.gms.internal.measurement.q1();
                }
                return;
        }
    }

    public void k(x xVar) throws z {
        int iU;
        j jVar = (j) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw a0.b();
        }
        do {
            ((v0) xVar).add(j());
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.f1323b);
        this.f1325d = iU;
    }

    public void k0(Object obj, jq1 jq1Var, yo1 yo1Var) throws qp1 {
        uo1 uo1Var = (uo1) this.f1326e;
        int iN0 = uo1Var.n0();
        uo1Var.l();
        int iA = uo1Var.a(iN0);
        uo1Var.f13652a++;
        jq1Var.c(obj, this, yo1Var);
        uo1Var.y(0);
        uo1Var.f13652a--;
        if (uo1Var.c() != 0) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        uo1Var.b(iA);
    }

    public void l(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((v0) xVar).add(Double.valueOf(jVar.h()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iV = jVar.v();
        if ((iV & 7) != 0) {
            throw new a0("Failed to parse the message.");
        }
        int iB = jVar.b() + iV;
        do {
            ((v0) xVar).add(Double.valueOf(jVar.h()));
        } while (jVar.b() < iB);
    }

    public void l0(Object obj, k2 k2Var, com.google.android.gms.internal.measurement.x0 x0Var) throws com.google.android.gms.internal.measurement.r1 {
        uo1 uo1Var = (uo1) this.f1326e;
        int iA0 = uo1Var.a0();
        if (uo1Var.f13652a + uo1Var.f13653b >= 100) {
            throw new com.google.android.gms.internal.measurement.r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iD = uo1Var.d(iA0);
        uo1Var.f13652a++;
        k2Var.g(obj, this, x0Var);
        uo1Var.y(0);
        uo1Var.f13652a--;
        uo1Var.e(iD);
    }

    public void m(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.i()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.i()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void m0(Object obj, jq1 jq1Var, yo1 yo1Var) throws qp1 {
        uo1 uo1Var = (uo1) this.f1326e;
        uo1Var.l();
        int i4 = this.f1324c;
        this.f1324c = ((this.f1323b >>> 3) << 3) | 4;
        uo1Var.f13653b++;
        try {
            jq1Var.c(obj, this, yo1Var);
            if (this.f1323b != this.f1324c) {
                throw new qp1("Failed to parse the message.");
            }
            uo1Var.f13653b--;
            this.f1324c = i4;
        } catch (Throwable th2) {
            uo1Var.f13653b--;
            this.f1324c = i4;
            throw th2;
        }
    }

    public Object n(s1 s1Var, Class cls, o oVar) throws a0 {
        j jVar = (j) this.f1326e;
        switch (s1Var.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(jVar.h());
            case 1:
                B(5);
                return Float.valueOf(jVar.l());
            case 2:
                B(0);
                return Long.valueOf(jVar.n());
            case 3:
                B(0);
                return Long.valueOf(jVar.w());
            case 4:
                B(0);
                return Integer.valueOf(jVar.m());
            case 5:
                B(1);
                return Long.valueOf(jVar.k());
            case 6:
                B(5);
                return Integer.valueOf(jVar.j());
            case 7:
                B(0);
                return Boolean.valueOf(jVar.f());
            case 8:
                B(2);
                return jVar.t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                B(2);
                x0 x0VarA = u0.f1397c.a(cls);
                w wVarD = x0VarA.d();
                h(wVarD, x0VarA, oVar);
                x0VarA.b(wVarD);
                return wVarD;
            case 11:
                return j();
            case 12:
                B(0);
                return Integer.valueOf(jVar.v());
            case 13:
                B(0);
                return Integer.valueOf(jVar.i());
            case 14:
                B(5);
                return Integer.valueOf(jVar.o());
            case 15:
                B(1);
                return Long.valueOf(jVar.p());
            case 16:
                B(0);
                return Integer.valueOf(jVar.q());
            case 17:
                B(0);
                return Long.valueOf(jVar.r());
        }
    }

    public void n0(Object obj, k2 k2Var, com.google.android.gms.internal.measurement.x0 x0Var) {
        int i4 = this.f1324c;
        this.f1324c = ((this.f1323b >>> 3) << 3) | 4;
        try {
            k2Var.g(obj, this, x0Var);
            if (this.f1323b != this.f1324c) {
                throw new com.google.android.gms.internal.measurement.r1("Failed to parse the message.");
            }
            this.f1324c = i4;
        } catch (Throwable th2) {
            this.f1324c = i4;
            throw th2;
        }
    }

    public void o(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iV = jVar.v();
            if ((iV & 3) != 0) {
                throw new a0("Failed to parse the message.");
            }
            int iB = jVar.b() + iV;
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.j()));
            } while (jVar.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw a0.b();
        }
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.j()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.f1323b);
        this.f1325d = iU;
    }

    public Object o0(xq1 xq1Var, Class cls, yo1 yo1Var) throws qp1 {
        uo1 uo1Var = (uo1) this.f1326e;
        xq1 xq1Var2 = xq1.f14622c;
        switch (xq1Var.ordinal()) {
            case 0:
                j0(1);
                return Double.valueOf(uo1Var.C());
            case 1:
                j0(5);
                return Float.valueOf(uo1Var.F());
            case 2:
                j0(0);
                return Long.valueOf(uo1Var.K());
            case 3:
                j0(0);
                return Long.valueOf(uo1Var.I());
            case 4:
                j0(0);
                return Integer.valueOf(uo1Var.L());
            case 5:
                j0(1);
                return Long.valueOf(uo1Var.N());
            case 6:
                j0(5);
                return Integer.valueOf(uo1Var.O());
            case 7:
                j0(0);
                return Boolean.valueOf(uo1Var.Q());
            case 8:
                j0(2);
                return uo1Var.T();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                j0(2);
                jq1 jq1VarA = dq1.f7363b.a(cls);
                fp1 fp1VarZza = jq1VarA.zza();
                k0(fp1VarZza, jq1VarA, yo1Var);
                jq1VarA.a(fp1VarZza);
                return fp1VarZza;
            case 11:
                return W0();
            case 12:
                j0(0);
                return Integer.valueOf(uo1Var.X());
            case 13:
                j0(0);
                return Integer.valueOf(uo1Var.a0());
            case 14:
                j0(5);
                return Integer.valueOf(uo1Var.c0());
            case 15:
                j0(1);
                return Long.valueOf(uo1Var.f0());
            case 16:
                j0(0);
                return Integer.valueOf(uo1Var.h0());
            case 17:
                j0(0);
                return Long.valueOf(uo1Var.l0());
        }
    }

    public void p(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((v0) xVar).add(Long.valueOf(jVar.k()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iV = jVar.v();
        if ((iV & 7) != 0) {
            throw new a0("Failed to parse the message.");
        }
        int iB = jVar.b() + iV;
        do {
            ((v0) xVar).add(Long.valueOf(jVar.k()));
        } while (jVar.b() < iB);
    }

    public Object p0(y2 y2Var, Class cls, com.google.android.gms.internal.measurement.x0 x0Var) throws com.google.android.gms.internal.measurement.r1 {
        uo1 uo1Var = (uo1) this.f1326e;
        y2 y2Var2 = y2.f17812c;
        switch (y2Var.ordinal()) {
            case 0:
                j0(1);
                return Double.valueOf(uo1Var.C());
            case 1:
                j0(5);
                return Float.valueOf(uo1Var.F());
            case 2:
                j0(0);
                return Long.valueOf(uo1Var.K());
            case 3:
                j0(0);
                return Long.valueOf(uo1Var.I());
            case 4:
                j0(0);
                return Integer.valueOf(uo1Var.L());
            case 5:
                j0(1);
                return Long.valueOf(uo1Var.N());
            case 6:
                j0(5);
                return Integer.valueOf(uo1Var.O());
            case 7:
                j0(0);
                return Boolean.valueOf(uo1Var.Q());
            case 8:
                j0(2);
                return uo1Var.T();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                j0(2);
                k2 k2VarA = h2.f17271c.a(cls);
                com.google.android.gms.internal.measurement.f1 f1VarZza = k2VarA.zza();
                l0(f1VarZza, k2VarA, x0Var);
                k2VarA.a(f1VarZza);
                return f1VarZza;
            case 11:
                return X0();
            case 12:
                j0(0);
                return Integer.valueOf(uo1Var.a0());
            case 13:
                j0(0);
                return Integer.valueOf(uo1Var.c0());
            case 14:
                j0(5);
                return Integer.valueOf(uo1Var.e0());
            case 15:
                j0(1);
                return Long.valueOf(uo1Var.i0());
            case 16:
                j0(0);
                return Integer.valueOf(uo1Var.k0());
            case 17:
                j0(0);
                return Long.valueOf(uo1Var.m0());
        }
    }

    public void q(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iV = jVar.v();
            if ((iV & 3) != 0) {
                throw new a0("Failed to parse the message.");
            }
            int iB = jVar.b() + iV;
            do {
                ((v0) xVar).add(Float.valueOf(jVar.l()));
            } while (jVar.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw a0.b();
        }
        do {
            ((v0) xVar).add(Float.valueOf(jVar.l()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.f1323b);
        this.f1325d = iU;
    }

    public void q0(int i4) throws com.google.android.gms.internal.measurement.r1, qp1 {
        switch (this.f1322a) {
            case 3:
                if (((uo1) this.f1326e).g() != i4) {
                    throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                return;
            default:
                if (((uo1) this.f1326e).i() != i4) {
                    throw new com.google.android.gms.internal.measurement.r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                return;
        }
    }

    public void r(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.m()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.m()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void s(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Long.valueOf(jVar.n()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Long.valueOf(jVar.n()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void t(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 2) {
            int iV = jVar.v();
            if ((iV & 3) != 0) {
                throw new a0("Failed to parse the message.");
            }
            int iB = jVar.b() + iV;
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.o()));
            } while (jVar.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw a0.b();
        }
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.o()));
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.f1323b);
        this.f1325d = iU;
    }

    public String toString() {
        switch (this.f1322a) {
            case 6:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 1) {
            do {
                ((v0) xVar).add(Long.valueOf(jVar.p()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iV = jVar.v();
        if ((iV & 7) != 0) {
            throw new a0("Failed to parse the message.");
        }
        int iB = jVar.b() + iV;
        do {
            ((v0) xVar).add(Long.valueOf(jVar.p()));
        } while (jVar.b() < iB);
    }

    public void v(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.q()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.q()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void v0(int i4) throws z1 {
        switch (this.f1322a) {
            case 2:
                int[] iArr = (int[]) this.f1326e;
                int i10 = this.f1324c;
                iArr[i10] = i4;
                int i11 = this.f1325d & (i10 + 1);
                this.f1324c = i11;
                int i12 = this.f1323b;
                if (i11 == i12) {
                    int length = iArr.length;
                    int i13 = length - i12;
                    int i14 = length + length;
                    int[] iArr2 = new int[i14];
                    System.arraycopy(iArr, i12, iArr2, 0, i13);
                    System.arraycopy((int[]) this.f1326e, 0, iArr2, i13, this.f1323b);
                    this.f1326e = iArr2;
                    this.f1323b = 0;
                    this.f1324c = length;
                    this.f1325d = i14 - 1;
                    return;
                }
                return;
            default:
                if (((uo1) this.f1326e).z() != i4) {
                    throw z1.g();
                }
                return;
        }
    }

    public void w(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Long.valueOf(jVar.r()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Long.valueOf(jVar.r()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void w0(x1 x1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((j2) x1Var).add(Boolean.valueOf(uo1Var.q0()));
                if (uo1Var.o0()) {
                    return;
                } else {
                    iM = uo1Var.M();
                }
            } while (iM == this.f1323b);
            this.f1325d = iM;
            return;
        }
        if (i4 != 2) {
            throw z1.a();
        }
        int iZ = uo1Var.z() + uo1Var.O();
        do {
            ((j2) x1Var).add(Boolean.valueOf(uo1Var.q0()));
        } while (uo1Var.z() < iZ);
        v0(iZ);
    }

    public void x(x xVar, boolean z2) throws z {
        String strS;
        int iU;
        j jVar = (j) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw a0.b();
        }
        do {
            if (z2) {
                B(2);
                strS = jVar.t();
            } else {
                B(2);
                strS = jVar.s();
            }
            ((v0) xVar).add(strS);
            if (jVar.c()) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == this.f1323b);
        this.f1325d = iU;
    }

    public void x0(x1 x1Var, l2 l2Var, com.google.android.gms.internal.p000firebaseauthapi.p1 p1Var) throws z1 {
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        int i4 = this.f1323b;
        if ((i4 & 7) != 3) {
            throw z1.a();
        }
        do {
            u1 u1VarZza = l2Var.zza();
            F0(u1VarZza, l2Var, p1Var);
            l2Var.a(u1VarZza);
            ((j2) x1Var).add(u1VarZza);
            if (uo1Var.o0() || this.f1325d != 0) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == i4);
        this.f1325d = iM;
    }

    public void y(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Integer.valueOf(jVar.v()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Integer.valueOf(jVar.v()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public void y0(x1 x1Var, boolean z2) throws b2 {
        String strG0;
        int iM;
        uo1 uo1Var = (uo1) this.f1326e;
        if ((this.f1323b & 7) != 2) {
            throw z1.a();
        }
        do {
            if (z2) {
                A0(2);
                strG0 = uo1Var.j0();
            } else {
                A0(2);
                strG0 = uo1Var.g0();
            }
            ((j2) x1Var).add(strG0);
            if (uo1Var.o0()) {
                return;
            } else {
                iM = uo1Var.M();
            }
        } while (iM == this.f1323b);
        this.f1325d = iM;
    }

    public void z(x xVar) throws a0 {
        int iU;
        j jVar = (j) this.f1326e;
        int i4 = this.f1323b & 7;
        if (i4 == 0) {
            do {
                ((v0) xVar).add(Long.valueOf(jVar.w()));
                if (jVar.c()) {
                    return;
                } else {
                    iU = jVar.u();
                }
            } while (iU == this.f1323b);
            this.f1325d = iU;
            return;
        }
        if (i4 != 2) {
            throw a0.b();
        }
        int iB = jVar.b() + jVar.v();
        do {
            ((v0) xVar).add(Long.valueOf(jVar.w()));
        } while (jVar.b() < iB);
        A(iB);
    }

    public int z0() {
        switch (this.f1322a) {
            case 3:
                int iT = this.f1325d;
                if (iT != 0) {
                    this.f1323b = iT;
                    this.f1325d = 0;
                } else {
                    iT = ((uo1) this.f1326e).t();
                    this.f1323b = iT;
                }
                if (iT == 0 || iT == this.f1324c) {
                    return Integer.MAX_VALUE;
                }
                return iT >>> 3;
            default:
                int iT2 = this.f1325d;
                if (iT2 != 0) {
                    this.f1323b = iT2;
                    this.f1325d = 0;
                } else {
                    iT2 = ((uo1) this.f1326e).t();
                    this.f1323b = iT2;
                }
                if (iT2 == 0 || iT2 == this.f1324c) {
                    return Integer.MAX_VALUE;
                }
                return iT2 >>> 3;
        }
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized com.google.android.gms.internal.ads.v zza() {
        com.google.android.gms.internal.ads.v vVar;
        try {
            int i4 = this.f1324c + 1;
            this.f1324c = i4;
            int i10 = this.f1325d;
            if (i10 > 0) {
                com.google.android.gms.internal.ads.v[] vVarArr = (com.google.android.gms.internal.ads.v[]) this.f1326e;
                int i11 = i10 - 1;
                this.f1325d = i11;
                vVar = vVarArr[i11];
                if (vVar == null) {
                    throw null;
                }
                vVarArr[i11] = null;
            } else {
                vVar = new com.google.android.gms.internal.ads.v(new byte[65536]);
                com.google.android.gms.internal.ads.v[] vVarArr2 = (com.google.android.gms.internal.ads.v[]) this.f1326e;
                int length = vVarArr2.length;
                if (i4 > length) {
                    this.f1326e = (com.google.android.gms.internal.ads.v[]) Arrays.copyOf(vVarArr2, length + length);
                    return vVar;
                }
            }
            return vVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void zzd() {
        int i4 = this.f1323b;
        String str = zr0.f15760a;
        int iMax = Math.max(0, ((i4 + 65535) / 65536) - this.f1324c);
        int i10 = this.f1325d;
        if (iMax >= i10) {
            return;
        }
        Arrays.fill((com.google.android.gms.internal.ads.v[]) this.f1326e, iMax, i10, (Object) null);
        this.f1325d = iMax;
    }

    public /* synthetic */ k(int i4, boolean z2) {
        this.f1322a = i4;
    }

    public k(uo1 uo1Var) {
        this.f1322a = 3;
        this.f1325d = 0;
        uo1Var.getClass();
        this.f1326e = uo1Var;
        uo1Var.f13654c = this;
    }

    public k(uo1 uo1Var, char c10) {
        this.f1322a = 5;
        this.f1325d = 0;
        this.f1326e = uo1Var;
        uo1Var.f13654c = this;
    }

    public k(j jVar) {
        this.f1322a = 0;
        this.f1325d = 0;
        Charset charset = y.f1407a;
        this.f1326e = jVar;
        jVar.f1318b = this;
    }

    public k(uo1 uo1Var, byte b10) {
        this.f1322a = 4;
        this.f1325d = 0;
        byte[] bArr = w1.f16916a;
        if (uo1Var != null) {
            this.f1326e = uo1Var;
            uo1Var.f13654c = this;
            return;
        }
        throw new NullPointerException("input");
    }

    public k(m0.a0 a0Var) {
        this.f1322a = 7;
        this.f1326e = a0Var;
    }
}
