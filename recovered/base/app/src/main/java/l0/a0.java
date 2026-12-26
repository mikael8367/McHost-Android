package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends v0.a0 implements h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.a f26225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f26226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f26227d = new z();

    public a0(kg.a aVar, b2 b2Var) {
        this.f26225b = aVar;
        this.f26226c = b2Var;
    }

    @Override // v0.z
    public final v0.b0 a() {
        return this.f26227d;
    }

    @Override // v0.z
    public final void d(v0.b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f26227d = (z) b0Var;
    }

    @Override // l0.h2
    public final Object getValue() {
        kg.c cVarF = v0.m.j().f();
        if (cVarF != null) {
            cVarF.invoke(this);
        }
        return h((z) v0.m.i(this.f26227d), v0.m.j(), true, this.f26225b).f26482f;
    }

    public final z h(z zVar, v0.g gVar, boolean z2, kg.a aVar) throws Throwable {
        z zVar2;
        b2 b2Var;
        boolean z8;
        boolean z10;
        int i4;
        boolean z11 = true;
        if (!zVar.c(this, gVar)) {
            q.o oVar = new q.o();
            ze.f fVar = c2.f26244a;
            t0.b bVar = (t0.b) fVar.l();
            if (bVar == null) {
                bVar = new t0.b();
                fVar.w(bVar);
            }
            int i10 = bVar.f32499a;
            n0.f fVarC = p.C();
            int i11 = fVarC.f28283c;
            if (i11 > 0) {
                Object[] objArr = fVarC.f28281a;
                int i12 = 0;
                do {
                    ((n) objArr[i12]).b();
                    i12++;
                } while (i12 < i11);
            }
            try {
                bVar.f32499a = i10 + 1;
                Object objD = v0.s.d(aVar, new d0.u0(this, bVar, oVar, i10, 3));
                bVar.f32499a = i10;
                int i13 = fVarC.f28283c;
                if (i13 > 0) {
                    Object[] objArr2 = fVarC.f28281a;
                    int i14 = 0;
                    do {
                        ((n) objArr2[i14]).a();
                        i14++;
                    } while (i14 < i13);
                }
                Object obj = v0.m.f33947b;
                synchronized (obj) {
                    try {
                        v0.g gVarJ = v0.m.j();
                        Object obj2 = zVar.f26482f;
                        if (obj2 == z.f26478h || (b2Var = this.f26226c) == null || !b2Var.a(objD, obj2)) {
                            z zVar3 = this.f26227d;
                            synchronized (obj) {
                                v0.b0 b0VarL = v0.m.l(zVar3, this);
                                b0VarL.a(zVar3);
                                b0VarL.f33898a = gVarJ.d();
                                zVar2 = (z) b0VarL;
                                zVar2.f26481e = oVar;
                                zVar2.f26483g = zVar2.d(this, gVarJ);
                                zVar2.f26479c = gVar.d();
                                zVar2.f26480d = gVar.h();
                                zVar2.f26482f = objD;
                            }
                        } else {
                            zVar.f26481e = oVar;
                            zVar.f26483g = zVar.d(this, gVarJ);
                            zVar.f26479c = gVar.d();
                            zVar.f26480d = gVar.h();
                            zVar2 = zVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                t0.b bVar2 = (t0.b) c2.f26244a.l();
                if (bVar2 != null && bVar2.f32499a == 0) {
                    v0.m.j().m();
                }
                return zVar2;
            } catch (Throwable th3) {
                int i15 = fVarC.f28283c;
                if (i15 > 0) {
                    Object[] objArr3 = fVarC.f28281a;
                    int i16 = 0;
                    do {
                        ((n) objArr3[i16]).a();
                        i16++;
                    } while (i16 < i15);
                }
                throw th3;
            }
        }
        if (z2) {
            n0.f fVarC2 = p.C();
            int i17 = fVarC2.f28283c;
            if (i17 > 0) {
                Object[] objArr4 = fVarC2.f28281a;
                int i18 = 0;
                do {
                    ((n) objArr4[i18]).b();
                    i18++;
                } while (i18 < i17);
            }
            try {
                q.o oVar2 = zVar.f26481e;
                ze.f fVar2 = c2.f26244a;
                t0.b bVar3 = (t0.b) fVar2.l();
                if (bVar3 == null) {
                    bVar3 = new t0.b();
                    fVar2.w(bVar3);
                }
                int i19 = bVar3.f32499a;
                Object[] objArr5 = oVar2.f30098b;
                int[] iArr = oVar2.f30099c;
                long[] jArr = oVar2.f30097a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i20 = 0;
                    while (true) {
                        long j = jArr[i20];
                        int[] iArr2 = iArr;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8;
                            int i22 = 8 - ((~(i20 - length)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j & 255) < 128) {
                                    int i24 = (i20 << 3) + i23;
                                    z10 = z11;
                                    try {
                                        v0.z zVar4 = (v0.z) objArr5[i24];
                                        i4 = i21;
                                        bVar3.f32499a = i19 + iArr2[i24];
                                        kg.c cVarF = gVar.f();
                                        if (cVarF != null) {
                                            cVarF.invoke(zVar4);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        int i25 = fVarC2.f28283c;
                                        if (i25 > 0) {
                                            Object[] objArr6 = fVarC2.f28281a;
                                            int i26 = 0;
                                            do {
                                                ((n) objArr6[i26]).a();
                                                i26++;
                                            } while (i26 < i25);
                                        }
                                        throw th;
                                    }
                                } else {
                                    z10 = z11;
                                    i4 = i21;
                                }
                                j >>= i4;
                                i23++;
                                i21 = i4;
                                z11 = z10;
                            }
                            z8 = z11;
                            if (i22 != i21) {
                                break;
                            }
                        } else {
                            z8 = z11;
                        }
                        if (i20 == length) {
                            break;
                        }
                        i20++;
                        iArr = iArr2;
                        z11 = z8;
                    }
                }
                bVar3.f32499a = i19;
                int i27 = fVarC2.f28283c;
                if (i27 > 0) {
                    Object[] objArr7 = fVarC2.f28281a;
                    int i28 = 0;
                    do {
                        ((n) objArr7[i28]).a();
                        i28++;
                    } while (i28 < i27);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return zVar;
    }

    public final z i() {
        return h((z) v0.m.i(this.f26227d), v0.m.j(), false, this.f26225b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        z zVar = (z) v0.m.i(this.f26227d);
        sb2.append(zVar.c(this, v0.m.j()) ? String.valueOf(zVar.f26482f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
