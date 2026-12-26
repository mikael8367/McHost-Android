package j0;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24663a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24664b = 12;

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:103:0x0121  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:108:0x012e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:112:0x0137  */
    /* JADX WARN: Code duplicated, block: B:114:0x013f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0142  */
    /* JADX WARN: Code duplicated, block: B:119:0x0154  */
    /* JADX WARN: Code duplicated, block: B:125:0x0176  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:151:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:154:0x0200  */
    /* JADX WARN: Code duplicated, block: B:155:0x0211  */
    /* JADX WARN: Code duplicated, block: B:157:0x0215  */
    /* JADX WARN: Code duplicated, block: B:158:0x0218  */
    /* JADX WARN: Code duplicated, block: B:163:0x0274  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110  */
    public static final void a(kg.a aVar, t0.a aVar2, x0.o oVar, kg.e eVar, kg.e eVar2, kg.e eVar3, kg.e eVar4, d1.m0 m0Var, long j, long j10, long j11, long j12, float f10, q2.p pVar, l0.o oVar2, int i4, int i10, int i11) {
        int i12;
        t0.a aVar3;
        int i13;
        int i14;
        int i15;
        kg.e eVar5;
        int i16;
        d1.m0 m0Var2;
        int i17;
        int i18;
        float f11;
        int i19;
        x0.o oVar3;
        kg.e eVar6;
        int i20;
        long jD;
        long jD2;
        float f12;
        q2.p pVar2;
        kg.e eVar7;
        long j13;
        long j14;
        d1.m0 m0Var3;
        long j15;
        float f13;
        kg.e eVar8;
        x0.o oVar4;
        d1.m0 m0Var4;
        float f14;
        long j16;
        long j17;
        kg.e eVar9;
        q2.p pVar3;
        kg.e eVar10;
        long j18;
        l0.i1 i1VarW;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        oVar2.X(-2081346864);
        if ((i4 & 6) == 0) {
            i12 = (oVar2.i(aVar) ? 4 : 2) | i4;
        } else {
            i12 = i4;
        }
        if ((i4 & 48) == 0) {
            aVar3 = aVar2;
            i12 |= oVar2.i(aVar3) ? 32 : 16;
        } else {
            aVar3 = aVar2;
        }
        int i26 = i11 & 4;
        if (i26 == 0) {
            if ((i4 & 384) == 0) {
                i12 |= oVar2.g(oVar) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i4 & 3072) == 0) {
                    if (oVar2.i(eVar)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i4 & 24576) == 0) {
                        eVar5 = eVar2;
                        if (oVar2.i(eVar5)) {
                            i16 = 16384;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    if ((i4 & 196608) == 0) {
                        if (oVar2.i(eVar3)) {
                            i25 = 131072;
                        } else {
                            i25 = 65536;
                        }
                        i12 |= i25;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (oVar2.i(eVar4)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i12 |= i24;
                    }
                    if ((i4 & 12582912) == 0) {
                        if ((i11 & 128) == 0) {
                            m0Var2 = m0Var;
                            int i27 = oVar2.g(m0Var2) ? 8388608 : 4194304;
                            i12 |= i27;
                        } else {
                            m0Var2 = m0Var;
                        }
                        i12 |= i27;
                    } else {
                        m0Var2 = m0Var;
                    }
                    if ((i4 & 100663296) == 0) {
                        if (oVar2.f(j)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i12 |= i23;
                    }
                    if ((i4 & 805306368) == 0) {
                        i12 |= 268435456;
                    }
                    if ((i10 & 6) == 0) {
                        if ((i11 & 1024) == 0 || !oVar2.f(j11)) {
                            i22 = 2;
                        } else {
                            i22 = 4;
                        }
                        i17 = i10 | i22;
                    } else {
                        i17 = i10;
                    }
                    if ((i10 & 48) == 0) {
                        int i28 = i17;
                        if ((i11 & 2048) == 0 || !oVar2.f(j12)) {
                            i21 = 16;
                        } else {
                            i21 = 32;
                        }
                        i17 = i28 | i21;
                    }
                    i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                    if (i18 != 0) {
                        if ((i10 & 384) == 0) {
                            f11 = f10;
                            if (oVar2.d(f11)) {
                                i19 = 256;
                            } else {
                                i19 = 128;
                            }
                            i17 |= i19;
                        }
                        int i29 = i17 | 3072;
                        if ((i12 & 306783379) != 306783378 && (i29 & 1171) == 1170 && oVar2.E()) {
                            oVar2.Q();
                            oVar4 = oVar;
                            eVar9 = eVar;
                            j16 = j11;
                            j17 = j12;
                            pVar3 = pVar;
                            f14 = f11;
                            eVar10 = eVar5;
                            m0Var4 = m0Var2;
                            j18 = j10;
                        } else {
                            oVar2.S();
                            if ((i4 & 1) != 0 || oVar2.C()) {
                                if (i26 != 0) {
                                    oVar3 = x0.l.f35300a;
                                } else {
                                    oVar3 = oVar;
                                }
                                if (i13 != 0) {
                                    eVar6 = null;
                                } else {
                                    eVar6 = eVar;
                                }
                                kg.e eVar11 = i15 == 0 ? eVar5 : null;
                                if ((i11 & 128) != 0) {
                                    float f15 = a.f23901a;
                                    oVar2.W(-331760525);
                                    d1.m0 m0VarA = b5.a(k0.d.f25256b, oVar2);
                                    oVar2.s(false);
                                    i12 &= -29360129;
                                    m0Var2 = m0VarA;
                                }
                                float f16 = a.f23901a;
                                oVar2.W(1074292351);
                                long jD3 = k1.d(k0.d.f25261g, oVar2);
                                oVar2.s(false);
                                i20 = i12 & (-1879048193);
                                if ((i11 & 1024) != 0) {
                                    oVar2.W(11981687);
                                    jD = k1.d(k0.d.f25257c, oVar2);
                                    oVar2.s(false);
                                } else {
                                    jD = j11;
                                }
                                if ((i11 & 2048) != 0) {
                                    oVar2.W(-1352479489);
                                    jD2 = k1.d(k0.d.f25259e, oVar2);
                                    oVar2.s(false);
                                } else {
                                    jD2 = j12;
                                }
                                if (i18 != 0) {
                                    f12 = a.f23901a;
                                } else {
                                    f12 = f11;
                                }
                                oVar = oVar3;
                                pVar2 = new q2.p(true, true);
                                eVar7 = eVar6;
                                j13 = jD2;
                                j14 = jD;
                                m0Var3 = m0Var2;
                                j15 = jD3;
                                f13 = f12;
                                eVar8 = eVar11;
                            } else {
                                oVar2.Q();
                                if ((i11 & 128) != 0) {
                                    i12 &= -29360129;
                                }
                                eVar7 = eVar;
                                j15 = j10;
                                j14 = j11;
                                j13 = j12;
                                i20 = i12 & (-1879048193);
                                f13 = f11;
                                m0Var3 = m0Var2;
                                pVar2 = pVar;
                                eVar8 = eVar5;
                            }
                            x0.o oVar5 = oVar;
                            oVar2.t();
                            b(aVar, oVar5, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                            oVar4 = oVar5;
                            m0Var4 = m0Var3;
                            f14 = f13;
                            j16 = j14;
                            j17 = j13;
                            eVar9 = eVar7;
                            pVar3 = pVar2;
                            eVar10 = eVar8;
                            j18 = j15;
                        }
                        i1VarW = oVar2.w();
                        if (i1VarW != null) {
                            i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                        }
                    }
                    i17 |= 384;
                    f11 = f10;
                    int i210 = i17 | 3072;
                    if ((i12 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f17 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA2 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA2;
                            }
                            float f18 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD4 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD4;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f19 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA3 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA3;
                            }
                            float f110 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD5 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD5;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar6 = oVar;
                        oVar2.t();
                        b(aVar, oVar6, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar6;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    } else {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f111 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA4 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA4;
                            }
                            float f112 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD6 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD6;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f113 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA5 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA5;
                            }
                            float f114 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD7 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD7;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar7 = oVar;
                        oVar2.t();
                        b(aVar, oVar7, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar7;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                    }
                }
                i12 |= 24576;
                eVar5 = eVar2;
                if ((i4 & 196608) == 0) {
                    if (oVar2.i(eVar3)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i12 |= i25;
                }
                if ((i4 & 1572864) == 0) {
                    if (oVar2.i(eVar4)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i12 |= i24;
                }
                if ((i4 & 12582912) == 0) {
                    if ((i11 & 128) == 0) {
                        m0Var2 = m0Var;
                        if (oVar2.g(m0Var2)) {
                        }
                        i12 |= i27;
                    } else {
                        m0Var2 = m0Var;
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                if ((i4 & 100663296) == 0) {
                    if (oVar2.f(j)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i12 |= i23;
                }
                if ((i4 & 805306368) == 0) {
                    i12 |= 268435456;
                }
                if ((i10 & 6) == 0) {
                    if ((i11 & 1024) == 0) {
                        i22 = 2;
                    } else {
                        i22 = 2;
                    }
                    i17 = i10 | i22;
                } else {
                    i17 = i10;
                }
                if ((i10 & 48) == 0) {
                    int i211 = i17;
                    if ((i11 & 2048) == 0) {
                        i21 = 16;
                    } else {
                        i21 = 16;
                    }
                    i17 = i211 | i21;
                }
                i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i18 != 0) {
                    if ((i10 & 384) == 0) {
                        f11 = f10;
                        if (oVar2.d(f11)) {
                            i19 = 256;
                        } else {
                            i19 = 128;
                        }
                        i17 |= i19;
                    }
                    int i212 = i17 | 3072;
                    if ((i12 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f115 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA6 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA6;
                            }
                            float f116 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD8 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD8;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f117 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA7 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA7;
                            }
                            float f118 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD9 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD9;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar8 = oVar;
                        oVar2.t();
                        b(aVar, oVar8, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar8;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    } else {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f119 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA8 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA8;
                            }
                            float f1110 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD10 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD10;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f1111 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA9 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA9;
                            }
                            float f1112 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD11 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD11;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar9 = oVar;
                        oVar2.t();
                        b(aVar, oVar9, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar9;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                    }
                }
                i17 |= 384;
                f11 = f10;
                int i213 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1113 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA10 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA10;
                        }
                        float f1114 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD12 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD12;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1115 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11;
                        }
                        float f1116 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD13 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD13;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar10 = oVar;
                    oVar2.t();
                    b(aVar, oVar10, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar10;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1117 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA12 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA12;
                        }
                        float f1118 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD14 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD14;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1119 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA13 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA13;
                        }
                        float f11110 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD15 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD15;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar11 = oVar;
                    oVar2.t();
                    b(aVar, oVar11, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar11;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i12 |= 3072;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i4 & 24576) == 0) {
                    eVar5 = eVar2;
                    if (oVar2.i(eVar5)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i4 & 196608) == 0) {
                    if (oVar2.i(eVar3)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i12 |= i25;
                }
                if ((i4 & 1572864) == 0) {
                    if (oVar2.i(eVar4)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i12 |= i24;
                }
                if ((i4 & 12582912) == 0) {
                    if ((i11 & 128) == 0) {
                        m0Var2 = m0Var;
                        if (oVar2.g(m0Var2)) {
                        }
                        i12 |= i27;
                    } else {
                        m0Var2 = m0Var;
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                if ((i4 & 100663296) == 0) {
                    if (oVar2.f(j)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i12 |= i23;
                }
                if ((i4 & 805306368) == 0) {
                    i12 |= 268435456;
                }
                if ((i10 & 6) == 0) {
                    if ((i11 & 1024) == 0) {
                        i22 = 2;
                    } else {
                        i22 = 2;
                    }
                    i17 = i10 | i22;
                } else {
                    i17 = i10;
                }
                if ((i10 & 48) == 0) {
                    int i214 = i17;
                    if ((i11 & 2048) == 0) {
                        i21 = 16;
                    } else {
                        i21 = 16;
                    }
                    i17 = i214 | i21;
                }
                i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i18 != 0) {
                    if ((i10 & 384) == 0) {
                        f11 = f10;
                        if (oVar2.d(f11)) {
                            i19 = 256;
                        } else {
                            i19 = 128;
                        }
                        i17 |= i19;
                    }
                    int i215 = i17 | 3072;
                    if ((i12 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11111 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA14 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA14;
                            }
                            float f11112 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD16 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD16;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11113 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA15 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA15;
                            }
                            float f11114 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD17 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD17;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar12 = oVar;
                        oVar2.t();
                        b(aVar, oVar12, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar12;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    } else {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11115 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA16 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA16;
                            }
                            float f11116 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD18 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD18;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11117 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA17 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA17;
                            }
                            float f11118 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD19 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD19;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar13 = oVar;
                        oVar2.t();
                        b(aVar, oVar13, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar13;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                    }
                }
                i17 |= 384;
                f11 = f10;
                int i216 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f11119 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA18 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA18;
                        }
                        float f111110 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD110 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD110;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA19 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA19;
                        }
                        float f111112 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD111 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD111;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar14 = oVar;
                    oVar2.t();
                    b(aVar, oVar14, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar14;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111113 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA110 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA110;
                        }
                        float f111114 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD112 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD112;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111115 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA111 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA111;
                        }
                        float f111116 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD113 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD113;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar15 = oVar;
                    oVar2.t();
                    b(aVar, oVar15, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar15;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i12 |= 24576;
            eVar5 = eVar2;
            if ((i4 & 196608) == 0) {
                if (oVar2.i(eVar3)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i12 |= i25;
            }
            if ((i4 & 1572864) == 0) {
                if (oVar2.i(eVar4)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i12 |= i24;
            }
            if ((i4 & 12582912) == 0) {
                if ((i11 & 128) == 0) {
                    m0Var2 = m0Var;
                    if (oVar2.g(m0Var2)) {
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                i12 |= i27;
            } else {
                m0Var2 = m0Var;
            }
            if ((i4 & 100663296) == 0) {
                if (oVar2.f(j)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i12 |= i23;
            }
            if ((i4 & 805306368) == 0) {
                i12 |= 268435456;
            }
            if ((i10 & 6) == 0) {
                if ((i11 & 1024) == 0) {
                    i22 = 2;
                } else {
                    i22 = 2;
                }
                i17 = i10 | i22;
            } else {
                i17 = i10;
            }
            if ((i10 & 48) == 0) {
                int i217 = i17;
                if ((i11 & 2048) == 0) {
                    i21 = 16;
                } else {
                    i21 = 16;
                }
                i17 = i217 | i21;
            }
            i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i18 != 0) {
                if ((i10 & 384) == 0) {
                    f11 = f10;
                    if (oVar2.d(f11)) {
                        i19 = 256;
                    } else {
                        i19 = 128;
                    }
                    i17 |= i19;
                }
                int i218 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111117 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA112 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA112;
                        }
                        float f111118 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD114 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD114;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111119 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA113 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA113;
                        }
                        float f1111110 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD115 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD115;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar16 = oVar;
                    oVar2.t();
                    b(aVar, oVar16, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar16;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1111111 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA114 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA114;
                        }
                        float f1111112 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD116 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD116;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1111113 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA115 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA115;
                        }
                        float f1111114 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD117 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD117;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar17 = oVar;
                    oVar2.t();
                    b(aVar, oVar17, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar17;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i17 |= 384;
            f11 = f10;
            int i219 = i17 | 3072;
            if ((i12 & 306783379) != 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111115 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA116 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA116;
                    }
                    float f1111116 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD118 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD118;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111117 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA117 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA117;
                    }
                    float f1111118 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD119 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD119;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar18 = oVar;
                oVar2.t();
                b(aVar, oVar18, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar18;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111119 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA118 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA118;
                    }
                    float f11111110 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD1110 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD1110;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f11111111 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA119 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA119;
                    }
                    float f11111112 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD1111 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD1111;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar19 = oVar;
                oVar2.t();
                b(aVar, oVar19, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar19;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
            }
        }
        i12 |= 384;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i4 & 3072) == 0) {
                if (oVar2.i(eVar)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i4 & 24576) == 0) {
                    eVar5 = eVar2;
                    if (oVar2.i(eVar5)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i4 & 196608) == 0) {
                    if (oVar2.i(eVar3)) {
                        i25 = 131072;
                    } else {
                        i25 = 65536;
                    }
                    i12 |= i25;
                }
                if ((i4 & 1572864) == 0) {
                    if (oVar2.i(eVar4)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i12 |= i24;
                }
                if ((i4 & 12582912) == 0) {
                    if ((i11 & 128) == 0) {
                        m0Var2 = m0Var;
                        if (oVar2.g(m0Var2)) {
                        }
                        i12 |= i27;
                    } else {
                        m0Var2 = m0Var;
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                if ((i4 & 100663296) == 0) {
                    if (oVar2.f(j)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i12 |= i23;
                }
                if ((i4 & 805306368) == 0) {
                    i12 |= 268435456;
                }
                if ((i10 & 6) == 0) {
                    if ((i11 & 1024) == 0) {
                        i22 = 2;
                    } else {
                        i22 = 2;
                    }
                    i17 = i10 | i22;
                } else {
                    i17 = i10;
                }
                if ((i10 & 48) == 0) {
                    int i2110 = i17;
                    if ((i11 & 2048) == 0) {
                        i21 = 16;
                    } else {
                        i21 = 16;
                    }
                    i17 = i2110 | i21;
                }
                i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i18 != 0) {
                    if ((i10 & 384) == 0) {
                        f11 = f10;
                        if (oVar2.d(f11)) {
                            i19 = 256;
                        } else {
                            i19 = 128;
                        }
                        i17 |= i19;
                    }
                    int i2111 = i17 | 3072;
                    if ((i12 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11111113 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA1110 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA1110;
                            }
                            float f11111114 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD1112 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD1112;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11111115 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA1111 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA1111;
                            }
                            float f11111116 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD1113 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD1113;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar110 = oVar;
                        oVar2.t();
                        b(aVar, oVar110, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar110;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    } else {
                        oVar2.S();
                        if ((i4 & 1) != 0) {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11111117 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA1112 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA1112;
                            }
                            float f11111118 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD1114 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD1114;
                            f13 = f12;
                            eVar8 = eVar11;
                        } else {
                            if (i26 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i13 != 0) {
                                eVar6 = null;
                            } else {
                                eVar6 = eVar;
                            }
                            if (i15 == 0) {
                            }
                            if ((i11 & 128) != 0) {
                                float f11111119 = a.f23901a;
                                oVar2.W(-331760525);
                                d1.m0 m0VarA1113 = b5.a(k0.d.f25256b, oVar2);
                                oVar2.s(false);
                                i12 &= -29360129;
                                m0Var2 = m0VarA1113;
                            }
                            float f111111110 = a.f23901a;
                            oVar2.W(1074292351);
                            long jD1115 = k1.d(k0.d.f25261g, oVar2);
                            oVar2.s(false);
                            i20 = i12 & (-1879048193);
                            if ((i11 & 1024) != 0) {
                                oVar2.W(11981687);
                                jD = k1.d(k0.d.f25257c, oVar2);
                                oVar2.s(false);
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 2048) != 0) {
                                oVar2.W(-1352479489);
                                jD2 = k1.d(k0.d.f25259e, oVar2);
                                oVar2.s(false);
                            } else {
                                jD2 = j12;
                            }
                            if (i18 != 0) {
                                f12 = a.f23901a;
                            } else {
                                f12 = f11;
                            }
                            oVar = oVar3;
                            pVar2 = new q2.p(true, true);
                            eVar7 = eVar6;
                            j13 = jD2;
                            j14 = jD;
                            m0Var3 = m0Var2;
                            j15 = jD1115;
                            f13 = f12;
                            eVar8 = eVar11;
                        }
                        x0.o oVar111 = oVar;
                        oVar2.t();
                        b(aVar, oVar111, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                        oVar4 = oVar111;
                        m0Var4 = m0Var3;
                        f14 = f13;
                        j16 = j14;
                        j17 = j13;
                        eVar9 = eVar7;
                        pVar3 = pVar2;
                        eVar10 = eVar8;
                        j18 = j15;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                    }
                }
                i17 |= 384;
                f11 = f10;
                int i2112 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111111 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1114 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1114;
                        }
                        float f111111112 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD1116 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD1116;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111113 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1115 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1115;
                        }
                        float f111111114 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD1117 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD1117;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar112 = oVar;
                    oVar2.t();
                    b(aVar, oVar112, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar112;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111115 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1116 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1116;
                        }
                        float f111111116 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD1118 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD1118;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111117 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1117 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1117;
                        }
                        float f111111118 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD1119 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD1119;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar113 = oVar;
                    oVar2.t();
                    b(aVar, oVar113, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar113;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i12 |= 24576;
            eVar5 = eVar2;
            if ((i4 & 196608) == 0) {
                if (oVar2.i(eVar3)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i12 |= i25;
            }
            if ((i4 & 1572864) == 0) {
                if (oVar2.i(eVar4)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i12 |= i24;
            }
            if ((i4 & 12582912) == 0) {
                if ((i11 & 128) == 0) {
                    m0Var2 = m0Var;
                    if (oVar2.g(m0Var2)) {
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                i12 |= i27;
            } else {
                m0Var2 = m0Var;
            }
            if ((i4 & 100663296) == 0) {
                if (oVar2.f(j)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i12 |= i23;
            }
            if ((i4 & 805306368) == 0) {
                i12 |= 268435456;
            }
            if ((i10 & 6) == 0) {
                if ((i11 & 1024) == 0) {
                    i22 = 2;
                } else {
                    i22 = 2;
                }
                i17 = i10 | i22;
            } else {
                i17 = i10;
            }
            if ((i10 & 48) == 0) {
                int i2113 = i17;
                if ((i11 & 2048) == 0) {
                    i21 = 16;
                } else {
                    i21 = 16;
                }
                i17 = i2113 | i21;
            }
            i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i18 != 0) {
                if ((i10 & 384) == 0) {
                    f11 = f10;
                    if (oVar2.d(f11)) {
                        i19 = 256;
                    } else {
                        i19 = 128;
                    }
                    i17 |= i19;
                }
                int i2114 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111119 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1118 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1118;
                        }
                        float f1111111110 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11110 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11110;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1111111111 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA1119 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA1119;
                        }
                        float f1111111112 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11111 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11111;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar114 = oVar;
                    oVar2.t();
                    b(aVar, oVar114, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar114;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1111111113 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11110 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11110;
                        }
                        float f1111111114 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11112 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11112;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f1111111115 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11111 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11111;
                        }
                        float f1111111116 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11113 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11113;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar115 = oVar;
                    oVar2.t();
                    b(aVar, oVar115, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar115;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i17 |= 384;
            f11 = f10;
            int i2115 = i17 | 3072;
            if ((i12 & 306783379) != 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111117 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA11112 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA11112;
                    }
                    float f1111111118 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD11114 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD11114;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111119 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA11113 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA11113;
                    }
                    float f11111111110 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD11115 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD11115;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar116 = oVar;
                oVar2.t();
                b(aVar, oVar116, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar116;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f11111111111 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA11114 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA11114;
                    }
                    float f11111111112 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD11116 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD11116;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f11111111113 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA11115 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA11115;
                    }
                    float f11111111114 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD11117 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD11117;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar117 = oVar;
                oVar2.t();
                b(aVar, oVar117, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar117;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
            }
        }
        i12 |= 3072;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i4 & 24576) == 0) {
                eVar5 = eVar2;
                if (oVar2.i(eVar5)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i12 |= i16;
            }
            if ((i4 & 196608) == 0) {
                if (oVar2.i(eVar3)) {
                    i25 = 131072;
                } else {
                    i25 = 65536;
                }
                i12 |= i25;
            }
            if ((i4 & 1572864) == 0) {
                if (oVar2.i(eVar4)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i12 |= i24;
            }
            if ((i4 & 12582912) == 0) {
                if ((i11 & 128) == 0) {
                    m0Var2 = m0Var;
                    if (oVar2.g(m0Var2)) {
                    }
                    i12 |= i27;
                } else {
                    m0Var2 = m0Var;
                }
                i12 |= i27;
            } else {
                m0Var2 = m0Var;
            }
            if ((i4 & 100663296) == 0) {
                if (oVar2.f(j)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i12 |= i23;
            }
            if ((i4 & 805306368) == 0) {
                i12 |= 268435456;
            }
            if ((i10 & 6) == 0) {
                if ((i11 & 1024) == 0) {
                    i22 = 2;
                } else {
                    i22 = 2;
                }
                i17 = i10 | i22;
            } else {
                i17 = i10;
            }
            if ((i10 & 48) == 0) {
                int i2116 = i17;
                if ((i11 & 2048) == 0) {
                    i21 = 16;
                } else {
                    i21 = 16;
                }
                i17 = i2116 | i21;
            }
            i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i18 != 0) {
                if ((i10 & 384) == 0) {
                    f11 = f10;
                    if (oVar2.d(f11)) {
                        i19 = 256;
                    } else {
                        i19 = 128;
                    }
                    i17 |= i19;
                }
                int i2117 = i17 | 3072;
                if ((i12 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f11111111115 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11116 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11116;
                        }
                        float f11111111116 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11118 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11118;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f11111111117 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11117 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11117;
                        }
                        float f11111111118 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD11119 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD11119;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar118 = oVar;
                    oVar2.t();
                    b(aVar, oVar118, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar118;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f11111111119 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11118 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11118;
                        }
                        float f111111111110 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD111110 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD111110;
                        f13 = f12;
                        eVar8 = eVar11;
                    } else {
                        if (i26 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i13 != 0) {
                            eVar6 = null;
                        } else {
                            eVar6 = eVar;
                        }
                        if (i15 == 0) {
                        }
                        if ((i11 & 128) != 0) {
                            float f111111111111 = a.f23901a;
                            oVar2.W(-331760525);
                            d1.m0 m0VarA11119 = b5.a(k0.d.f25256b, oVar2);
                            oVar2.s(false);
                            i12 &= -29360129;
                            m0Var2 = m0VarA11119;
                        }
                        float f111111111112 = a.f23901a;
                        oVar2.W(1074292351);
                        long jD111111 = k1.d(k0.d.f25261g, oVar2);
                        oVar2.s(false);
                        i20 = i12 & (-1879048193);
                        if ((i11 & 1024) != 0) {
                            oVar2.W(11981687);
                            jD = k1.d(k0.d.f25257c, oVar2);
                            oVar2.s(false);
                        } else {
                            jD = j11;
                        }
                        if ((i11 & 2048) != 0) {
                            oVar2.W(-1352479489);
                            jD2 = k1.d(k0.d.f25259e, oVar2);
                            oVar2.s(false);
                        } else {
                            jD2 = j12;
                        }
                        if (i18 != 0) {
                            f12 = a.f23901a;
                        } else {
                            f12 = f11;
                        }
                        oVar = oVar3;
                        pVar2 = new q2.p(true, true);
                        eVar7 = eVar6;
                        j13 = jD2;
                        j14 = jD;
                        m0Var3 = m0Var2;
                        j15 = jD111111;
                        f13 = f12;
                        eVar8 = eVar11;
                    }
                    x0.o oVar119 = oVar;
                    oVar2.t();
                    b(aVar, oVar119, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                    oVar4 = oVar119;
                    m0Var4 = m0Var3;
                    f14 = f13;
                    j16 = j14;
                    j17 = j13;
                    eVar9 = eVar7;
                    pVar3 = pVar2;
                    eVar10 = eVar8;
                    j18 = j15;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
                }
            }
            i17 |= 384;
            f11 = f10;
            int i2118 = i17 | 3072;
            if ((i12 & 306783379) != 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f111111111113 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111110 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111110;
                    }
                    float f111111111114 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111112 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111112;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f111111111115 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111111 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111111;
                    }
                    float f111111111116 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111113 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111113;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar1110 = oVar;
                oVar2.t();
                b(aVar, oVar1110, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar1110;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f111111111117 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111112 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111112;
                    }
                    float f111111111118 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111114 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111114;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f111111111119 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111113 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111113;
                    }
                    float f1111111111110 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111115 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111115;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar1111 = oVar;
                oVar2.t();
                b(aVar, oVar1111, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar1111;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
            }
        }
        i12 |= 24576;
        eVar5 = eVar2;
        if ((i4 & 196608) == 0) {
            if (oVar2.i(eVar3)) {
                i25 = 131072;
            } else {
                i25 = 65536;
            }
            i12 |= i25;
        }
        if ((i4 & 1572864) == 0) {
            if (oVar2.i(eVar4)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i12 |= i24;
        }
        if ((i4 & 12582912) == 0) {
            if ((i11 & 128) == 0) {
                m0Var2 = m0Var;
                if (oVar2.g(m0Var2)) {
                }
                i12 |= i27;
            } else {
                m0Var2 = m0Var;
            }
            i12 |= i27;
        } else {
            m0Var2 = m0Var;
        }
        if ((i4 & 100663296) == 0) {
            if (oVar2.f(j)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i12 |= i23;
        }
        if ((i4 & 805306368) == 0) {
            i12 |= 268435456;
        }
        if ((i10 & 6) == 0) {
            if ((i11 & 1024) == 0) {
                i22 = 2;
            } else {
                i22 = 2;
            }
            i17 = i10 | i22;
        } else {
            i17 = i10;
        }
        if ((i10 & 48) == 0) {
            int i2119 = i17;
            if ((i11 & 2048) == 0) {
                i21 = 16;
            } else {
                i21 = 16;
            }
            i17 = i2119 | i21;
        }
        i18 = i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
        if (i18 != 0) {
            if ((i10 & 384) == 0) {
                f11 = f10;
                if (oVar2.d(f11)) {
                    i19 = 256;
                } else {
                    i19 = 128;
                }
                i17 |= i19;
            }
            int i21110 = i17 | 3072;
            if ((i12 & 306783379) != 306783378) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111111111 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111114 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111114;
                    }
                    float f1111111111112 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111116 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111116;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111111113 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111115 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111115;
                    }
                    float f1111111111114 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111117 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111117;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar1112 = oVar;
                oVar2.t();
                b(aVar, oVar1112, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar1112;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111111115 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111116 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111116;
                    }
                    float f1111111111116 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111118 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111118;
                    f13 = f12;
                    eVar8 = eVar11;
                } else {
                    if (i26 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i13 != 0) {
                        eVar6 = null;
                    } else {
                        eVar6 = eVar;
                    }
                    if (i15 == 0) {
                    }
                    if ((i11 & 128) != 0) {
                        float f1111111111117 = a.f23901a;
                        oVar2.W(-331760525);
                        d1.m0 m0VarA111117 = b5.a(k0.d.f25256b, oVar2);
                        oVar2.s(false);
                        i12 &= -29360129;
                        m0Var2 = m0VarA111117;
                    }
                    float f1111111111118 = a.f23901a;
                    oVar2.W(1074292351);
                    long jD111119 = k1.d(k0.d.f25261g, oVar2);
                    oVar2.s(false);
                    i20 = i12 & (-1879048193);
                    if ((i11 & 1024) != 0) {
                        oVar2.W(11981687);
                        jD = k1.d(k0.d.f25257c, oVar2);
                        oVar2.s(false);
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 2048) != 0) {
                        oVar2.W(-1352479489);
                        jD2 = k1.d(k0.d.f25259e, oVar2);
                        oVar2.s(false);
                    } else {
                        jD2 = j12;
                    }
                    if (i18 != 0) {
                        f12 = a.f23901a;
                    } else {
                        f12 = f11;
                    }
                    oVar = oVar3;
                    pVar2 = new q2.p(true, true);
                    eVar7 = eVar6;
                    j13 = jD2;
                    j14 = jD;
                    m0Var3 = m0Var2;
                    j15 = jD111119;
                    f13 = f12;
                    eVar8 = eVar11;
                }
                x0.o oVar1113 = oVar;
                oVar2.t();
                b(aVar, oVar1113, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
                oVar4 = oVar1113;
                m0Var4 = m0Var3;
                f14 = f13;
                j16 = j14;
                j17 = j13;
                eVar9 = eVar7;
                pVar3 = pVar2;
                eVar10 = eVar8;
                j18 = j15;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
            }
        }
        i17 |= 384;
        f11 = f10;
        int i21111 = i17 | 3072;
        if ((i12 & 306783379) != 306783378) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i26 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i13 != 0) {
                    eVar6 = null;
                } else {
                    eVar6 = eVar;
                }
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                    float f1111111111119 = a.f23901a;
                    oVar2.W(-331760525);
                    d1.m0 m0VarA111118 = b5.a(k0.d.f25256b, oVar2);
                    oVar2.s(false);
                    i12 &= -29360129;
                    m0Var2 = m0VarA111118;
                }
                float f11111111111110 = a.f23901a;
                oVar2.W(1074292351);
                long jD1111110 = k1.d(k0.d.f25261g, oVar2);
                oVar2.s(false);
                i20 = i12 & (-1879048193);
                if ((i11 & 1024) != 0) {
                    oVar2.W(11981687);
                    jD = k1.d(k0.d.f25257c, oVar2);
                    oVar2.s(false);
                } else {
                    jD = j11;
                }
                if ((i11 & 2048) != 0) {
                    oVar2.W(-1352479489);
                    jD2 = k1.d(k0.d.f25259e, oVar2);
                    oVar2.s(false);
                } else {
                    jD2 = j12;
                }
                if (i18 != 0) {
                    f12 = a.f23901a;
                } else {
                    f12 = f11;
                }
                oVar = oVar3;
                pVar2 = new q2.p(true, true);
                eVar7 = eVar6;
                j13 = jD2;
                j14 = jD;
                m0Var3 = m0Var2;
                j15 = jD1111110;
                f13 = f12;
                eVar8 = eVar11;
            } else {
                if (i26 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i13 != 0) {
                    eVar6 = null;
                } else {
                    eVar6 = eVar;
                }
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                    float f11111111111111 = a.f23901a;
                    oVar2.W(-331760525);
                    d1.m0 m0VarA111119 = b5.a(k0.d.f25256b, oVar2);
                    oVar2.s(false);
                    i12 &= -29360129;
                    m0Var2 = m0VarA111119;
                }
                float f11111111111112 = a.f23901a;
                oVar2.W(1074292351);
                long jD1111111 = k1.d(k0.d.f25261g, oVar2);
                oVar2.s(false);
                i20 = i12 & (-1879048193);
                if ((i11 & 1024) != 0) {
                    oVar2.W(11981687);
                    jD = k1.d(k0.d.f25257c, oVar2);
                    oVar2.s(false);
                } else {
                    jD = j11;
                }
                if ((i11 & 2048) != 0) {
                    oVar2.W(-1352479489);
                    jD2 = k1.d(k0.d.f25259e, oVar2);
                    oVar2.s(false);
                } else {
                    jD2 = j12;
                }
                if (i18 != 0) {
                    f12 = a.f23901a;
                } else {
                    f12 = f11;
                }
                oVar = oVar3;
                pVar2 = new q2.p(true, true);
                eVar7 = eVar6;
                j13 = jD2;
                j14 = jD;
                m0Var3 = m0Var2;
                j15 = jD1111111;
                f13 = f12;
                eVar8 = eVar11;
            }
            x0.o oVar1114 = oVar;
            oVar2.t();
            b(aVar, oVar1114, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
            oVar4 = oVar1114;
            m0Var4 = m0Var3;
            f14 = f13;
            j16 = j14;
            j17 = j13;
            eVar9 = eVar7;
            pVar3 = pVar2;
            eVar10 = eVar8;
            j18 = j15;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i26 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i13 != 0) {
                    eVar6 = null;
                } else {
                    eVar6 = eVar;
                }
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                    float f11111111111113 = a.f23901a;
                    oVar2.W(-331760525);
                    d1.m0 m0VarA1111110 = b5.a(k0.d.f25256b, oVar2);
                    oVar2.s(false);
                    i12 &= -29360129;
                    m0Var2 = m0VarA1111110;
                }
                float f11111111111114 = a.f23901a;
                oVar2.W(1074292351);
                long jD1111112 = k1.d(k0.d.f25261g, oVar2);
                oVar2.s(false);
                i20 = i12 & (-1879048193);
                if ((i11 & 1024) != 0) {
                    oVar2.W(11981687);
                    jD = k1.d(k0.d.f25257c, oVar2);
                    oVar2.s(false);
                } else {
                    jD = j11;
                }
                if ((i11 & 2048) != 0) {
                    oVar2.W(-1352479489);
                    jD2 = k1.d(k0.d.f25259e, oVar2);
                    oVar2.s(false);
                } else {
                    jD2 = j12;
                }
                if (i18 != 0) {
                    f12 = a.f23901a;
                } else {
                    f12 = f11;
                }
                oVar = oVar3;
                pVar2 = new q2.p(true, true);
                eVar7 = eVar6;
                j13 = jD2;
                j14 = jD;
                m0Var3 = m0Var2;
                j15 = jD1111112;
                f13 = f12;
                eVar8 = eVar11;
            } else {
                if (i26 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i13 != 0) {
                    eVar6 = null;
                } else {
                    eVar6 = eVar;
                }
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                    float f11111111111115 = a.f23901a;
                    oVar2.W(-331760525);
                    d1.m0 m0VarA1111111 = b5.a(k0.d.f25256b, oVar2);
                    oVar2.s(false);
                    i12 &= -29360129;
                    m0Var2 = m0VarA1111111;
                }
                float f11111111111116 = a.f23901a;
                oVar2.W(1074292351);
                long jD1111113 = k1.d(k0.d.f25261g, oVar2);
                oVar2.s(false);
                i20 = i12 & (-1879048193);
                if ((i11 & 1024) != 0) {
                    oVar2.W(11981687);
                    jD = k1.d(k0.d.f25257c, oVar2);
                    oVar2.s(false);
                } else {
                    jD = j11;
                }
                if ((i11 & 2048) != 0) {
                    oVar2.W(-1352479489);
                    jD2 = k1.d(k0.d.f25259e, oVar2);
                    oVar2.s(false);
                } else {
                    jD2 = j12;
                }
                if (i18 != 0) {
                    f12 = a.f23901a;
                } else {
                    f12 = f11;
                }
                oVar = oVar3;
                pVar2 = new q2.p(true, true);
                eVar7 = eVar6;
                j13 = jD2;
                j14 = jD;
                m0Var3 = m0Var2;
                j15 = jD1111113;
                f13 = f12;
                eVar8 = eVar11;
            }
            x0.o oVar1115 = oVar;
            oVar2.t();
            b(aVar, oVar1115, pVar2, t0.f.b(oVar2, 461081686, new u(eVar8, eVar3, eVar4, m0Var3, j, f13, j15, j14, j13, eVar7, aVar3)), oVar2, ((i20 >> 3) & 112) | (i20 & 14) | 3072 | 384);
            oVar4 = oVar1115;
            m0Var4 = m0Var3;
            f14 = f13;
            j16 = j14;
            j17 = j13;
            eVar9 = eVar7;
            pVar3 = pVar2;
            eVar10 = eVar8;
            j18 = j15;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v(aVar, aVar2, oVar4, eVar9, eVar10, eVar3, eVar4, m0Var4, j, j18, j16, j17, f14, pVar3, i4, i10, i11);
        }
    }

    public static final void b(kg.a aVar, x0.o oVar, q2.p pVar, t0.a aVar2, l0.o oVar2, int i4) {
        int i10;
        oVar2.X(-543157267);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(pVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.i(aVar2) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            cf.j5.a(aVar, pVar, t0.f.b(oVar2, -777289724, new f0.g1(oVar, aVar2)), oVar2, ((i10 >> 3) & 112) | (i10 & 14) | 384);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.c0(aVar, oVar, pVar, aVar2, i4);
        }
    }
}
