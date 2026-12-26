package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.i2 f24278a = new l0.i2(j1.f24247b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0.i2 f24279b = new l0.i2(j1.f24248c);

    public static final long a(i1 i1Var, long j) {
        long j10 = i1Var.f24201a;
        long j11 = i1Var.f24216q;
        if (d1.u.d(j, j10)) {
            return i1Var.f24202b;
        }
        if (d1.u.d(j, i1Var.f24206f)) {
            return i1Var.f24207g;
        }
        if (d1.u.d(j, i1Var.j)) {
            return i1Var.f24210k;
        }
        if (d1.u.d(j, i1Var.f24213n)) {
            return i1Var.f24214o;
        }
        if (d1.u.d(j, i1Var.f24222w)) {
            return i1Var.f24223x;
        }
        if (d1.u.d(j, i1Var.f24203c)) {
            return i1Var.f24204d;
        }
        if (d1.u.d(j, i1Var.f24208h)) {
            return i1Var.f24209i;
        }
        if (d1.u.d(j, i1Var.f24211l)) {
            return i1Var.f24212m;
        }
        if (d1.u.d(j, i1Var.f24224y)) {
            return i1Var.f24225z;
        }
        if (d1.u.d(j, i1Var.f24220u)) {
            return i1Var.f24221v;
        }
        if (d1.u.d(j, i1Var.f24215p)) {
            return j11;
        }
        if (d1.u.d(j, i1Var.f24217r)) {
            return i1Var.f24218s;
        }
        if (d1.u.d(j, i1Var.D) || d1.u.d(j, i1Var.F) || d1.u.d(j, i1Var.G) || d1.u.d(j, i1Var.H) || d1.u.d(j, i1Var.I) || d1.u.d(j, i1Var.J)) {
            return j11;
        }
        int i4 = d1.u.f19350h;
        return d1.u.f19349g;
    }

    public static final long b(long j, l0.o oVar) {
        long jA = a((i1) oVar.l(f24278a), j);
        return jA != d1.u.f19349g ? jA : ((d1.u) oVar.l(s1.f24544a)).f19351a;
    }

    public static final long c(i1 i1Var, int i4) {
        switch (t.f.d(i4)) {
            case 0:
                return i1Var.f24213n;
            case 1:
                return i1Var.f24222w;
            case 2:
                return i1Var.f24224y;
            case 3:
                return i1Var.f24221v;
            case 4:
                return i1Var.f24205e;
            case 5:
                return i1Var.f24220u;
            case 6:
                return i1Var.f24214o;
            case 7:
                return i1Var.f24223x;
            case 8:
                return i1Var.f24225z;
            case 9:
                return i1Var.f24202b;
            case 10:
                return i1Var.f24204d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return d1.u.f19349g;
            case 13:
                return i1Var.f24207g;
            case 14:
                return i1Var.f24209i;
            case 17:
                return i1Var.f24216q;
            case 18:
                return i1Var.f24218s;
            case 19:
                return i1Var.f24210k;
            case 20:
                return i1Var.f24212m;
            case 23:
                return i1Var.A;
            case 24:
                return i1Var.B;
            case 25:
                return i1Var.f24201a;
            case 26:
                return i1Var.f24203c;
            case 29:
                return i1Var.C;
            case 30:
                return i1Var.f24206f;
            case 31:
                return i1Var.f24208h;
            case 34:
                return i1Var.f24215p;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                return i1Var.D;
            case 36:
                return i1Var.F;
            case 37:
                return i1Var.G;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                return i1Var.H;
            case 39:
                return i1Var.I;
            case 40:
                return i1Var.J;
            case 41:
                return i1Var.E;
            case 42:
                return i1Var.f24219t;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                return i1Var.f24217r;
            case 44:
                return i1Var.j;
            case 45:
                return i1Var.f24211l;
        }
    }

    public static final long d(int i4, l0.o oVar) {
        return c((i1) oVar.l(f24278a), i4);
    }

    public static final long e(i1 i1Var, float f10) {
        return m2.e.a(f10, (float) 0) ? i1Var.f24215p : d1.h0.l(d1.u.c(((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, i1Var.f24219t), i1Var.f24215p);
    }
}
