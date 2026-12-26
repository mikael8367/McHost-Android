package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends v0.b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f26478h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.o f26481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f26482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26483g;

    public z() {
        q.o oVar = q.r.f30114a;
        kotlin.jvm.internal.m.d(oVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f26481e = oVar;
        this.f26482f = f26478h;
    }

    @Override // v0.b0
    public final void a(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        z zVar = (z) b0Var;
        this.f26481e = zVar.f26481e;
        this.f26482f = zVar.f26482f;
        this.f26483g = zVar.f26483g;
    }

    @Override // v0.b0
    public final v0.b0 b() {
        return new z();
    }

    public final boolean c(a0 a0Var, v0.g gVar) {
        boolean z2;
        boolean z8;
        Object obj = v0.m.f33947b;
        synchronized (obj) {
            z2 = true;
            z8 = (this.f26479c == gVar.d() && this.f26480d == gVar.h()) ? false : true;
        }
        if (this.f26482f == f26478h || (z8 && this.f26483g != d(a0Var, gVar))) {
            z2 = false;
        }
        if (!z2 || !z8) {
            return z2;
        }
        synchronized (obj) {
            this.f26479c = gVar.d();
            this.f26480d = gVar.h();
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    public final int d(a0 a0Var, v0.g gVar) throws Throwable {
        q.o oVar;
        int i4;
        int i10;
        int iIdentityHashCode;
        int i11;
        Object[] objArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        v0.b0 b0VarR;
        synchronized (v0.m.f33947b) {
            oVar = this.f26481e;
        }
        int i17 = 7;
        if (oVar.f30101e == 0) {
            return 7;
        }
        n0.f fVarC = p.C();
        int i18 = fVarC.f28283c;
        int i19 = 1;
        if (i18 > 0) {
            Object[] objArr2 = fVarC.f28281a;
            int i20 = 0;
            do {
                ((n) objArr2[i20]).b();
                i20++;
            } while (i20 < i18);
        }
        try {
            Object[] objArr3 = oVar.f30098b;
            int[] iArr = oVar.f30099c;
            long[] jArr = oVar.f30097a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i21 = 0;
                while (true) {
                    long j = jArr[i21];
                    if ((((~j) << i17) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i22 = 8;
                        int i23 = 8 - ((~(i21 - length)) >>> 31);
                        int i24 = 0;
                        while (i24 < i23) {
                            if ((j & 255) < 128) {
                                int i25 = (i21 << 3) + i24;
                                Object obj = objArr3[i25];
                                i15 = i17;
                                int i26 = iArr[i25];
                                i16 = i22;
                                v0.z zVar = (v0.z) obj;
                                if (i26 == i19) {
                                    if (zVar instanceof a0) {
                                        a0 a0Var2 = (a0) zVar;
                                        try {
                                            v0.b0 b0VarR2 = v0.m.r(a0Var2.f26227d, gVar.d(), gVar.e());
                                            if (b0VarR2 == null) {
                                                v0.m.q();
                                                throw null;
                                            }
                                            i4 = 0;
                                            try {
                                                b0VarR = a0Var2.h((z) b0VarR2, gVar, false, a0Var2.f26225b);
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i4 = 0;
                                        }
                                        int i27 = fVarC.f28283c;
                                        if (i27 > 0) {
                                            Object[] objArr4 = fVarC.f28281a;
                                            int i28 = i4;
                                            do {
                                                ((n) objArr4[i28]).a();
                                                i28++;
                                            } while (i28 < i27);
                                        }
                                        throw th;
                                    }
                                    b0VarR = v0.m.r(zVar.a(), gVar.d(), gVar.e());
                                    if (b0VarR == null) {
                                        v0.m.q();
                                        throw null;
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(b0VarR)) * 31) + b0VarR.f33898a;
                                }
                                j >>= i16;
                                i24++;
                                i17 = i15;
                                i22 = i16;
                                i19 = i19;
                            } else {
                                i15 = i17;
                                i16 = i22;
                            }
                            j >>= i16;
                            i24++;
                            i17 = i15;
                            i22 = i16;
                            i19 = i19;
                        }
                        i13 = i17;
                        i14 = i19;
                        i10 = 0;
                        if (i23 != i22) {
                            break;
                        }
                    } else {
                        i13 = i17;
                        i14 = i19;
                        i10 = 0;
                    }
                    if (i21 != length) {
                        i21++;
                        i17 = i13;
                        i19 = i14;
                    } else {
                        i17 = iIdentityHashCode;
                    }
                }
                i11 = fVarC.f28283c;
                if (i11 > 0) {
                    objArr = fVarC.f28281a;
                    i12 = i10;
                    do {
                        ((n) objArr[i12]).a();
                        i12++;
                    } while (i12 < i11);
                }
                return iIdentityHashCode;
            }
            i10 = 0;
            iIdentityHashCode = i17;
            i11 = fVarC.f28283c;
            if (i11 > 0) {
                objArr = fVarC.f28281a;
                i12 = i10;
                do {
                    ((n) objArr[i12]).a();
                    i12++;
                } while (i12 < i11);
            }
            return iIdentityHashCode;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
