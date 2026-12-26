package j0;

import com.google.protobuf.CodedOutputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.e0 f23934a = new l0.e0(j1.F);

    public static final void a(a2.b0 b0Var, t0.a aVar, l0.o oVar, int i4) {
        oVar.X(-460300127);
        int i10 = (oVar.g(b0Var) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(aVar) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            l0.e0 e0Var = f23934a;
            l0.p.a(e0Var.a(((a2.b0) oVar.l(e0Var)).d(b0Var)), aVar, oVar, i10 & 112);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(b0Var, i4, 1, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:103:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0148  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:115:0x015c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0173  */
    /* JADX WARN: Code duplicated, block: B:124:0x017b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0190  */
    /* JADX WARN: Code duplicated, block: B:135:0x019b  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01db  */
    /* JADX WARN: Code duplicated, block: B:153:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0200  */
    /* JADX WARN: Code duplicated, block: B:155:0x0203  */
    /* JADX WARN: Code duplicated, block: B:157:0x0207  */
    /* JADX WARN: Code duplicated, block: B:158:0x020a  */
    /* JADX WARN: Code duplicated, block: B:160:0x020e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:165:0x0216  */
    /* JADX WARN: Code duplicated, block: B:167:0x0219  */
    /* JADX WARN: Code duplicated, block: B:168:0x021c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0221  */
    /* JADX WARN: Code duplicated, block: B:173:0x0224  */
    /* JADX WARN: Code duplicated, block: B:174:0x0227  */
    /* JADX WARN: Code duplicated, block: B:177:0x022c  */
    /* JADX WARN: Code duplicated, block: B:178:0x022e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0232  */
    /* JADX WARN: Code duplicated, block: B:182:0x0235  */
    /* JADX WARN: Code duplicated, block: B:183:0x0239  */
    /* JADX WARN: Code duplicated, block: B:186:0x023f  */
    /* JADX WARN: Code duplicated, block: B:187:0x024c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0261  */
    /* JADX WARN: Code duplicated, block: B:191:0x0267  */
    /* JADX WARN: Code duplicated, block: B:193:0x0275  */
    /* JADX WARN: Code duplicated, block: B:195:0x0279  */
    /* JADX WARN: Code duplicated, block: B:199:0x0290  */
    /* JADX WARN: Code duplicated, block: B:200:0x0293  */
    /* JADX WARN: Code duplicated, block: B:204:0x0302  */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    public static final void b(String str, x0.o oVar, long j, long j10, f2.s sVar, f2.i iVar, long j11, l2.i iVar2, long j12, int i4, boolean z2, int i10, int i11, a2.b0 b0Var, l0.o oVar2, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        long j13;
        int i19;
        int i20;
        int i21;
        f2.s sVar2;
        int i22;
        int i23;
        int i24;
        f2.i iVar3;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        l2.i iVar4;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean z8;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        x0.o oVar3;
        long j14;
        long j15;
        l2.i iVar5;
        long j16;
        int i43;
        int i44;
        int i45;
        a2.b0 b0Var2;
        long j17;
        long jB;
        boolean z10;
        int i46;
        a2.b0 b0Var3;
        int i47;
        int i48;
        long j18;
        x0.o oVar4;
        boolean z11;
        long j19;
        int i49;
        long j20;
        l2.i iVar6;
        f2.i iVar7;
        long j21;
        l0.i1 i1VarW;
        oVar2.X(-2055108902);
        if ((i12 & 6) == 0) {
            i15 = (oVar2.g(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i50 = i14 & 2;
        if (i50 == 0) {
            if ((i12 & 48) == 0) {
                i15 |= oVar2.g(oVar) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 != 0) {
                i15 |= 384;
            } else if ((i12 & 384) == 0) {
                if (oVar2.f(j)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i15 |= i17;
            }
            i18 = i14 & 8;
            if (i18 != 0) {
                i15 |= 3072;
                j13 = j10;
            } else {
                j13 = j10;
                if ((i12 & 3072) == 0) {
                    if (oVar2.f(j13)) {
                        i19 = 2048;
                    } else {
                        i19 = 1024;
                    }
                    i15 |= i19;
                }
            }
            i20 = i15 | 24576;
            i21 = i14 & 32;
            if (i21 != 0) {
                if ((196608 & i12) == 0) {
                    sVar2 = sVar;
                    if (oVar2.g(sVar2)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i20 |= i22;
                }
                i23 = i14 & 64;
                i24 = 524288;
                if (i23 != 0) {
                    i20 |= 1572864;
                    iVar3 = iVar;
                } else {
                    iVar3 = iVar;
                    if ((i12 & 1572864) == 0) {
                        if (oVar2.g(iVar3)) {
                            i25 = 1048576;
                        } else {
                            i25 = 524288;
                        }
                        i20 |= i25;
                    }
                }
                i26 = i14 & 128;
                if (i26 != 0) {
                    i20 |= 12582912;
                } else if ((i12 & 12582912) == 0) {
                    if (oVar2.f(j11)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i20 |= i27;
                }
                i28 = 100663296 | i20;
                i29 = i14 & 512;
                if (i29 != 0) {
                    if ((805306368 & i12) == 0) {
                        iVar4 = iVar2;
                        if (oVar2.g(iVar4)) {
                            i30 = 536870912;
                        } else {
                            i30 = 268435456;
                        }
                        i28 |= i30;
                    }
                    i31 = i14 & 1024;
                    if (i31 != 0) {
                        i32 = i13 | 6;
                    } else if ((i13 & 6) == 0) {
                        if (oVar2.f(j12)) {
                            i33 = 4;
                        } else {
                            i33 = 2;
                        }
                        i32 = i13 | i33;
                    } else {
                        i32 = i13;
                    }
                    i34 = i14 & 2048;
                    if (i34 != 0) {
                        i32 |= 48;
                    } else if ((i13 & 48) != 0) {
                        if (oVar2.e(i4)) {
                            i35 = 32;
                        } else {
                            i35 = 16;
                        }
                        i32 |= i35;
                    }
                    i36 = i32;
                    i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                    if (i37 != 0) {
                        if ((i13 & 384) == 0) {
                            z8 = z2;
                            if (oVar2.h(z8)) {
                                i38 = 256;
                            } else {
                                i38 = 128;
                            }
                            i36 |= i38;
                        }
                        i39 = i14 & 8192;
                        if (i39 != 0) {
                            i41 = i36 | 3072;
                        } else {
                            i40 = i36;
                            if ((i13 & 3072) == 0) {
                                i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                            } else {
                                i41 = i40;
                            }
                        }
                        i42 = i41 | 221184;
                        if ((i13 & 1572864) != 0) {
                            if ((i14 & 65536) == 0 && oVar2.g(b0Var)) {
                                i24 = 1048576;
                            }
                            i42 |= i24;
                        }
                        if ((i28 & 306783379) != 306783378 && (i42 & 599187) == 599186 && oVar2.E()) {
                            oVar2.Q();
                            oVar4 = oVar;
                            j18 = j;
                            i49 = i4;
                            i47 = i10;
                            i48 = i11;
                            b0Var3 = b0Var;
                            z11 = z8;
                            j19 = j13;
                            iVar7 = iVar3;
                            j21 = j12;
                            iVar6 = iVar4;
                            j20 = j11;
                        } else {
                            oVar2.S();
                            if ((i12 & 1) != 0 || oVar2.C()) {
                                if (i50 != 0) {
                                    oVar3 = x0.l.f35300a;
                                } else {
                                    oVar3 = oVar;
                                }
                                if (i16 != 0) {
                                    j14 = d1.u.f19349g;
                                } else {
                                    j14 = j;
                                }
                                if (i18 != 0) {
                                    j13 = m2.n.f28123c;
                                }
                                if (i21 != 0) {
                                    sVar2 = null;
                                }
                                if (i23 != 0) {
                                    iVar3 = null;
                                }
                                if (i26 != 0) {
                                    j15 = m2.n.f28123c;
                                } else {
                                    j15 = j11;
                                }
                                iVar5 = i29 == 0 ? iVar4 : null;
                                if (i31 != 0) {
                                    j16 = m2.n.f28123c;
                                } else {
                                    j16 = j12;
                                }
                                i43 = 1;
                                if (i34 != 0) {
                                    i44 = 1;
                                } else {
                                    i44 = i4;
                                }
                                if (i37 != 0) {
                                    z8 = true;
                                }
                                if (i39 != 0) {
                                    i45 = Integer.MAX_VALUE;
                                } else {
                                    i45 = i10;
                                }
                                if ((i14 & 65536) != 0) {
                                    b0Var2 = (a2.b0) oVar2.l(f23934a);
                                    i42 &= -3670017;
                                } else {
                                    b0Var2 = b0Var;
                                }
                            } else {
                                oVar2.Q();
                                if ((i14 & 65536) != 0) {
                                    i42 &= -3670017;
                                }
                                oVar3 = oVar;
                                j14 = j;
                                j15 = j11;
                                j16 = j12;
                                i44 = i4;
                                i45 = i10;
                                b0Var2 = b0Var;
                                iVar5 = iVar4;
                                i43 = i11;
                            }
                            oVar2.t();
                            x0.o oVar5 = oVar3;
                            oVar2.W(79582827);
                            j17 = d1.u.f19349g;
                            if (j14 != j17) {
                                b0Var2 = b0Var2;
                                jB = j14;
                                z10 = false;
                            } else {
                                oVar2.W(79582860);
                                jB = b0Var2.b();
                                if (jB == j17) {
                                    jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                                }
                                z10 = false;
                                oVar2.s(false);
                            }
                            oVar2.s(z10);
                            if (iVar5 != null) {
                                i46 = iVar5.f26515a;
                            } else {
                                i46 = Integer.MIN_VALUE;
                            }
                            a2.b0 b0Var4 = b0Var2;
                            int i51 = ((i42 >> 6) & 7168) | (i28 & 126);
                            int i52 = i42 << 9;
                            boolean z12 = z8;
                            int i53 = i44;
                            d0.z0.b(str, oVar5, a2.b0.e(b0Var4, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i53, z12, i45, i43, oVar2, i51 | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128));
                            b0Var3 = b0Var4;
                            i47 = i45;
                            i48 = i43;
                            j18 = j14;
                            oVar4 = oVar5;
                            long j22 = j16;
                            z11 = z8;
                            j19 = j13;
                            i49 = i44;
                            j20 = j15;
                            iVar6 = iVar5;
                            iVar7 = iVar3;
                            j21 = j22;
                        }
                        i1VarW = oVar2.w();
                        if (i1VarW != null) {
                            i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                        }
                    }
                    i36 |= 384;
                    z8 = z2;
                    i39 = i14 & 8192;
                    if (i39 != 0) {
                        i41 = i36 | 3072;
                    } else {
                        i40 = i36;
                        if ((i13 & 3072) == 0) {
                            i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                        } else {
                            i41 = i40;
                        }
                    }
                    i42 = i41 | 221184;
                    if ((i13 & 1572864) != 0) {
                        if ((i14 & 65536) == 0) {
                            i24 = 1048576;
                        }
                        i42 |= i24;
                    }
                    if ((i28 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar6 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var5 = b0Var2;
                        int i54 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i55 = i42 << 9;
                        boolean z13 = z8;
                        int i56 = i44;
                        d0.z0.b(str, oVar6, a2.b0.e(b0Var5, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i56, z13, i45, i43, oVar2, i54 | (i55 & 57344) | (i55 & 458752) | (i55 & 3670016) | (i55 & 29360128));
                        b0Var3 = b0Var5;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar6;
                        long j23 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j23;
                    } else {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar7 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var6 = b0Var2;
                        int i57 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i58 = i42 << 9;
                        boolean z14 = z8;
                        int i59 = i44;
                        d0.z0.b(str, oVar7, a2.b0.e(b0Var6, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i59, z14, i45, i43, oVar2, i57 | (i58 & 57344) | (i58 & 458752) | (i58 & 3670016) | (i58 & 29360128));
                        b0Var3 = b0Var6;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar7;
                        long j24 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j24;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                    }
                }
                i28 = 905969664 | i20;
                iVar4 = iVar2;
                i31 = i14 & 1024;
                if (i31 != 0) {
                    i32 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVar2.f(j12)) {
                        i33 = 4;
                    } else {
                        i33 = 2;
                    }
                    i32 = i13 | i33;
                } else {
                    i32 = i13;
                }
                i34 = i14 & 2048;
                if (i34 != 0) {
                    i32 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVar2.e(i4)) {
                        i35 = 32;
                    } else {
                        i35 = 16;
                    }
                    i32 |= i35;
                }
                i36 = i32;
                i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i37 != 0) {
                    if ((i13 & 384) == 0) {
                        z8 = z2;
                        if (oVar2.h(z8)) {
                            i38 = 256;
                        } else {
                            i38 = 128;
                        }
                        i36 |= i38;
                    }
                    i39 = i14 & 8192;
                    if (i39 != 0) {
                        i41 = i36 | 3072;
                    } else {
                        i40 = i36;
                        if ((i13 & 3072) == 0) {
                            i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                        } else {
                            i41 = i40;
                        }
                    }
                    i42 = i41 | 221184;
                    if ((i13 & 1572864) != 0) {
                        if ((i14 & 65536) == 0) {
                            i24 = 1048576;
                        }
                        i42 |= i24;
                    }
                    if ((i28 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar8 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var7 = b0Var2;
                        int i510 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i511 = i42 << 9;
                        boolean z15 = z8;
                        int i512 = i44;
                        d0.z0.b(str, oVar8, a2.b0.e(b0Var7, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i512, z15, i45, i43, oVar2, i510 | (i511 & 57344) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128));
                        b0Var3 = b0Var7;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar8;
                        long j25 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j25;
                    } else {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar9 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var8 = b0Var2;
                        int i513 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i514 = i42 << 9;
                        boolean z16 = z8;
                        int i515 = i44;
                        d0.z0.b(str, oVar9, a2.b0.e(b0Var8, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i515, z16, i45, i43, oVar2, i513 | (i514 & 57344) | (i514 & 458752) | (i514 & 3670016) | (i514 & 29360128));
                        b0Var3 = b0Var8;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar9;
                        long j26 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j26;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                    }
                }
                i36 |= 384;
                z8 = z2;
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar10 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var9 = b0Var2;
                    int i516 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i517 = i42 << 9;
                    boolean z17 = z8;
                    int i518 = i44;
                    d0.z0.b(str, oVar10, a2.b0.e(b0Var9, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i518, z17, i45, i43, oVar2, i516 | (i517 & 57344) | (i517 & 458752) | (i517 & 3670016) | (i517 & 29360128));
                    b0Var3 = b0Var9;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar10;
                    long j27 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j27;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar11 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var10 = b0Var2;
                    int i519 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i5110 = i42 << 9;
                    boolean z18 = z8;
                    int i5111 = i44;
                    d0.z0.b(str, oVar11, a2.b0.e(b0Var10, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111, z18, i45, i43, oVar2, i519 | (i5110 & 57344) | (i5110 & 458752) | (i5110 & 3670016) | (i5110 & 29360128));
                    b0Var3 = b0Var10;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar11;
                    long j28 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j28;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i20 = i15 | 221184;
            sVar2 = sVar;
            i23 = i14 & 64;
            i24 = 524288;
            if (i23 != 0) {
                i20 |= 1572864;
                iVar3 = iVar;
            } else {
                iVar3 = iVar;
                if ((i12 & 1572864) == 0) {
                    if (oVar2.g(iVar3)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i20 |= i25;
                }
            }
            i26 = i14 & 128;
            if (i26 != 0) {
                i20 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (oVar2.f(j11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i20 |= i27;
            }
            i28 = 100663296 | i20;
            i29 = i14 & 512;
            if (i29 != 0) {
                if ((805306368 & i12) == 0) {
                    iVar4 = iVar2;
                    if (oVar2.g(iVar4)) {
                        i30 = 536870912;
                    } else {
                        i30 = 268435456;
                    }
                    i28 |= i30;
                }
                i31 = i14 & 1024;
                if (i31 != 0) {
                    i32 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVar2.f(j12)) {
                        i33 = 4;
                    } else {
                        i33 = 2;
                    }
                    i32 = i13 | i33;
                } else {
                    i32 = i13;
                }
                i34 = i14 & 2048;
                if (i34 != 0) {
                    i32 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVar2.e(i4)) {
                        i35 = 32;
                    } else {
                        i35 = 16;
                    }
                    i32 |= i35;
                }
                i36 = i32;
                i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i37 != 0) {
                    if ((i13 & 384) == 0) {
                        z8 = z2;
                        if (oVar2.h(z8)) {
                            i38 = 256;
                        } else {
                            i38 = 128;
                        }
                        i36 |= i38;
                    }
                    i39 = i14 & 8192;
                    if (i39 != 0) {
                        i41 = i36 | 3072;
                    } else {
                        i40 = i36;
                        if ((i13 & 3072) == 0) {
                            i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                        } else {
                            i41 = i40;
                        }
                    }
                    i42 = i41 | 221184;
                    if ((i13 & 1572864) != 0) {
                        if ((i14 & 65536) == 0) {
                            i24 = 1048576;
                        }
                        i42 |= i24;
                    }
                    if ((i28 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar12 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var11 = b0Var2;
                        int i5112 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i5113 = i42 << 9;
                        boolean z19 = z8;
                        int i5114 = i44;
                        d0.z0.b(str, oVar12, a2.b0.e(b0Var11, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5114, z19, i45, i43, oVar2, i5112 | (i5113 & 57344) | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128));
                        b0Var3 = b0Var11;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar12;
                        long j29 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j29;
                    } else {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar13 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var12 = b0Var2;
                        int i5115 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i5116 = i42 << 9;
                        boolean z110 = z8;
                        int i5117 = i44;
                        d0.z0.b(str, oVar13, a2.b0.e(b0Var12, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5117, z110, i45, i43, oVar2, i5115 | (i5116 & 57344) | (i5116 & 458752) | (i5116 & 3670016) | (i5116 & 29360128));
                        b0Var3 = b0Var12;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar13;
                        long j210 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j210;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                    }
                }
                i36 |= 384;
                z8 = z2;
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar14 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var13 = b0Var2;
                    int i5118 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i5119 = i42 << 9;
                    boolean z111 = z8;
                    int i51110 = i44;
                    d0.z0.b(str, oVar14, a2.b0.e(b0Var13, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51110, z111, i45, i43, oVar2, i5118 | (i5119 & 57344) | (i5119 & 458752) | (i5119 & 3670016) | (i5119 & 29360128));
                    b0Var3 = b0Var13;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar14;
                    long j211 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j211;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar15 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var14 = b0Var2;
                    int i51111 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i51112 = i42 << 9;
                    boolean z112 = z8;
                    int i51113 = i44;
                    d0.z0.b(str, oVar15, a2.b0.e(b0Var14, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51113, z112, i45, i43, oVar2, i51111 | (i51112 & 57344) | (i51112 & 458752) | (i51112 & 3670016) | (i51112 & 29360128));
                    b0Var3 = b0Var14;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar15;
                    long j212 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j212;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i28 = 905969664 | i20;
            iVar4 = iVar2;
            i31 = i14 & 1024;
            if (i31 != 0) {
                i32 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVar2.f(j12)) {
                    i33 = 4;
                } else {
                    i33 = 2;
                }
                i32 = i13 | i33;
            } else {
                i32 = i13;
            }
            i34 = i14 & 2048;
            if (i34 != 0) {
                i32 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVar2.e(i4)) {
                    i35 = 32;
                } else {
                    i35 = 16;
                }
                i32 |= i35;
            }
            i36 = i32;
            i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i37 != 0) {
                if ((i13 & 384) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i38 = 256;
                    } else {
                        i38 = 128;
                    }
                    i36 |= i38;
                }
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar16 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var15 = b0Var2;
                    int i51114 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i51115 = i42 << 9;
                    boolean z113 = z8;
                    int i51116 = i44;
                    d0.z0.b(str, oVar16, a2.b0.e(b0Var15, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51116, z113, i45, i43, oVar2, i51114 | (i51115 & 57344) | (i51115 & 458752) | (i51115 & 3670016) | (i51115 & 29360128));
                    b0Var3 = b0Var15;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar16;
                    long j213 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j213;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar17 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var16 = b0Var2;
                    int i51117 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i51118 = i42 << 9;
                    boolean z114 = z8;
                    int i51119 = i44;
                    d0.z0.b(str, oVar17, a2.b0.e(b0Var16, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51119, z114, i45, i43, oVar2, i51117 | (i51118 & 57344) | (i51118 & 458752) | (i51118 & 3670016) | (i51118 & 29360128));
                    b0Var3 = b0Var16;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar17;
                    long j214 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j214;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i36 |= 384;
            z8 = z2;
            i39 = i14 & 8192;
            if (i39 != 0) {
                i41 = i36 | 3072;
            } else {
                i40 = i36;
                if ((i13 & 3072) == 0) {
                    i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                } else {
                    i41 = i40;
                }
            }
            i42 = i41 | 221184;
            if ((i13 & 1572864) != 0) {
                if ((i14 & 65536) == 0) {
                    i24 = 1048576;
                }
                i42 |= i24;
            }
            if ((i28 & 306783379) != 306783378) {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar18 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var17 = b0Var2;
                int i511110 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i511111 = i42 << 9;
                boolean z115 = z8;
                int i511112 = i44;
                d0.z0.b(str, oVar18, a2.b0.e(b0Var17, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511112, z115, i45, i43, oVar2, i511110 | (i511111 & 57344) | (i511111 & 458752) | (i511111 & 3670016) | (i511111 & 29360128));
                b0Var3 = b0Var17;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar18;
                long j215 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j215;
            } else {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar19 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var18 = b0Var2;
                int i511113 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i511114 = i42 << 9;
                boolean z116 = z8;
                int i511115 = i44;
                d0.z0.b(str, oVar19, a2.b0.e(b0Var18, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511115, z116, i45, i43, oVar2, i511113 | (i511114 & 57344) | (i511114 & 458752) | (i511114 & 3670016) | (i511114 & 29360128));
                b0Var3 = b0Var18;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar19;
                long j216 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j216;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
            }
        }
        i15 |= 48;
        i16 = i14 & 4;
        if (i16 != 0) {
            i15 |= 384;
        } else if ((i12 & 384) == 0) {
            if (oVar2.f(j)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i15 |= i17;
        }
        i18 = i14 & 8;
        if (i18 != 0) {
            i15 |= 3072;
            j13 = j10;
        } else {
            j13 = j10;
            if ((i12 & 3072) == 0) {
                if (oVar2.f(j13)) {
                    i19 = 2048;
                } else {
                    i19 = 1024;
                }
                i15 |= i19;
            }
        }
        i20 = i15 | 24576;
        i21 = i14 & 32;
        if (i21 != 0) {
            if ((196608 & i12) == 0) {
                sVar2 = sVar;
                if (oVar2.g(sVar2)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i20 |= i22;
            }
            i23 = i14 & 64;
            i24 = 524288;
            if (i23 != 0) {
                i20 |= 1572864;
                iVar3 = iVar;
            } else {
                iVar3 = iVar;
                if ((i12 & 1572864) == 0) {
                    if (oVar2.g(iVar3)) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                    i20 |= i25;
                }
            }
            i26 = i14 & 128;
            if (i26 != 0) {
                i20 |= 12582912;
            } else if ((i12 & 12582912) == 0) {
                if (oVar2.f(j11)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i20 |= i27;
            }
            i28 = 100663296 | i20;
            i29 = i14 & 512;
            if (i29 != 0) {
                if ((805306368 & i12) == 0) {
                    iVar4 = iVar2;
                    if (oVar2.g(iVar4)) {
                        i30 = 536870912;
                    } else {
                        i30 = 268435456;
                    }
                    i28 |= i30;
                }
                i31 = i14 & 1024;
                if (i31 != 0) {
                    i32 = i13 | 6;
                } else if ((i13 & 6) == 0) {
                    if (oVar2.f(j12)) {
                        i33 = 4;
                    } else {
                        i33 = 2;
                    }
                    i32 = i13 | i33;
                } else {
                    i32 = i13;
                }
                i34 = i14 & 2048;
                if (i34 != 0) {
                    i32 |= 48;
                } else if ((i13 & 48) != 0) {
                    if (oVar2.e(i4)) {
                        i35 = 32;
                    } else {
                        i35 = 16;
                    }
                    i32 |= i35;
                }
                i36 = i32;
                i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
                if (i37 != 0) {
                    if ((i13 & 384) == 0) {
                        z8 = z2;
                        if (oVar2.h(z8)) {
                            i38 = 256;
                        } else {
                            i38 = 128;
                        }
                        i36 |= i38;
                    }
                    i39 = i14 & 8192;
                    if (i39 != 0) {
                        i41 = i36 | 3072;
                    } else {
                        i40 = i36;
                        if ((i13 & 3072) == 0) {
                            i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                        } else {
                            i41 = i40;
                        }
                    }
                    i42 = i41 | 221184;
                    if ((i13 & 1572864) != 0) {
                        if ((i14 & 65536) == 0) {
                            i24 = 1048576;
                        }
                        i42 |= i24;
                    }
                    if ((i28 & 306783379) != 306783378) {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar110 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var19 = b0Var2;
                        int i511116 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i511117 = i42 << 9;
                        boolean z117 = z8;
                        int i511118 = i44;
                        d0.z0.b(str, oVar110, a2.b0.e(b0Var19, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511118, z117, i45, i43, oVar2, i511116 | (i511117 & 57344) | (i511117 & 458752) | (i511117 & 3670016) | (i511117 & 29360128));
                        b0Var3 = b0Var19;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar110;
                        long j217 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j217;
                    } else {
                        oVar2.S();
                        if ((i12 & 1) != 0) {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        } else {
                            if (i50 != 0) {
                                oVar3 = x0.l.f35300a;
                            } else {
                                oVar3 = oVar;
                            }
                            if (i16 != 0) {
                                j14 = d1.u.f19349g;
                            } else {
                                j14 = j;
                            }
                            if (i18 != 0) {
                                j13 = m2.n.f28123c;
                            }
                            if (i21 != 0) {
                                sVar2 = null;
                            }
                            if (i23 != 0) {
                                iVar3 = null;
                            }
                            if (i26 != 0) {
                                j15 = m2.n.f28123c;
                            } else {
                                j15 = j11;
                            }
                            if (i29 == 0) {
                            }
                            if (i31 != 0) {
                                j16 = m2.n.f28123c;
                            } else {
                                j16 = j12;
                            }
                            i43 = 1;
                            if (i34 != 0) {
                                i44 = 1;
                            } else {
                                i44 = i4;
                            }
                            if (i37 != 0) {
                                z8 = true;
                            }
                            if (i39 != 0) {
                                i45 = Integer.MAX_VALUE;
                            } else {
                                i45 = i10;
                            }
                            if ((i14 & 65536) != 0) {
                                b0Var2 = (a2.b0) oVar2.l(f23934a);
                                i42 &= -3670017;
                            } else {
                                b0Var2 = b0Var;
                            }
                        }
                        oVar2.t();
                        x0.o oVar111 = oVar3;
                        oVar2.W(79582827);
                        j17 = d1.u.f19349g;
                        if (j14 != j17) {
                            b0Var2 = b0Var2;
                            jB = j14;
                            z10 = false;
                        } else {
                            oVar2.W(79582860);
                            jB = b0Var2.b();
                            if (jB == j17) {
                                jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                            }
                            z10 = false;
                            oVar2.s(false);
                        }
                        oVar2.s(z10);
                        if (iVar5 != null) {
                            i46 = iVar5.f26515a;
                        } else {
                            i46 = Integer.MIN_VALUE;
                        }
                        a2.b0 b0Var110 = b0Var2;
                        int i511119 = ((i42 >> 6) & 7168) | (i28 & 126);
                        int i5111110 = i42 << 9;
                        boolean z118 = z8;
                        int i5111111 = i44;
                        d0.z0.b(str, oVar111, a2.b0.e(b0Var110, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111111, z118, i45, i43, oVar2, i511119 | (i5111110 & 57344) | (i5111110 & 458752) | (i5111110 & 3670016) | (i5111110 & 29360128));
                        b0Var3 = b0Var110;
                        i47 = i45;
                        i48 = i43;
                        j18 = j14;
                        oVar4 = oVar111;
                        long j218 = j16;
                        z11 = z8;
                        j19 = j13;
                        i49 = i44;
                        j20 = j15;
                        iVar6 = iVar5;
                        iVar7 = iVar3;
                        j21 = j218;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                    }
                }
                i36 |= 384;
                z8 = z2;
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar112 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var111 = b0Var2;
                    int i5111112 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i5111113 = i42 << 9;
                    boolean z119 = z8;
                    int i5111114 = i44;
                    d0.z0.b(str, oVar112, a2.b0.e(b0Var111, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111114, z119, i45, i43, oVar2, i5111112 | (i5111113 & 57344) | (i5111113 & 458752) | (i5111113 & 3670016) | (i5111113 & 29360128));
                    b0Var3 = b0Var111;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar112;
                    long j219 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j219;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar113 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var112 = b0Var2;
                    int i5111115 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i5111116 = i42 << 9;
                    boolean z1110 = z8;
                    int i5111117 = i44;
                    d0.z0.b(str, oVar113, a2.b0.e(b0Var112, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111117, z1110, i45, i43, oVar2, i5111115 | (i5111116 & 57344) | (i5111116 & 458752) | (i5111116 & 3670016) | (i5111116 & 29360128));
                    b0Var3 = b0Var112;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar113;
                    long j2110 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j2110;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i28 = 905969664 | i20;
            iVar4 = iVar2;
            i31 = i14 & 1024;
            if (i31 != 0) {
                i32 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVar2.f(j12)) {
                    i33 = 4;
                } else {
                    i33 = 2;
                }
                i32 = i13 | i33;
            } else {
                i32 = i13;
            }
            i34 = i14 & 2048;
            if (i34 != 0) {
                i32 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVar2.e(i4)) {
                    i35 = 32;
                } else {
                    i35 = 16;
                }
                i32 |= i35;
            }
            i36 = i32;
            i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i37 != 0) {
                if ((i13 & 384) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i38 = 256;
                    } else {
                        i38 = 128;
                    }
                    i36 |= i38;
                }
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar114 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var113 = b0Var2;
                    int i5111118 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i5111119 = i42 << 9;
                    boolean z1111 = z8;
                    int i51111110 = i44;
                    d0.z0.b(str, oVar114, a2.b0.e(b0Var113, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111110, z1111, i45, i43, oVar2, i5111118 | (i5111119 & 57344) | (i5111119 & 458752) | (i5111119 & 3670016) | (i5111119 & 29360128));
                    b0Var3 = b0Var113;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar114;
                    long j2111 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j2111;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar115 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var114 = b0Var2;
                    int i51111111 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i51111112 = i42 << 9;
                    boolean z1112 = z8;
                    int i51111113 = i44;
                    d0.z0.b(str, oVar115, a2.b0.e(b0Var114, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111113, z1112, i45, i43, oVar2, i51111111 | (i51111112 & 57344) | (i51111112 & 458752) | (i51111112 & 3670016) | (i51111112 & 29360128));
                    b0Var3 = b0Var114;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar115;
                    long j2112 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j2112;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i36 |= 384;
            z8 = z2;
            i39 = i14 & 8192;
            if (i39 != 0) {
                i41 = i36 | 3072;
            } else {
                i40 = i36;
                if ((i13 & 3072) == 0) {
                    i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                } else {
                    i41 = i40;
                }
            }
            i42 = i41 | 221184;
            if ((i13 & 1572864) != 0) {
                if ((i14 & 65536) == 0) {
                    i24 = 1048576;
                }
                i42 |= i24;
            }
            if ((i28 & 306783379) != 306783378) {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar116 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var115 = b0Var2;
                int i51111114 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i51111115 = i42 << 9;
                boolean z1113 = z8;
                int i51111116 = i44;
                d0.z0.b(str, oVar116, a2.b0.e(b0Var115, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111116, z1113, i45, i43, oVar2, i51111114 | (i51111115 & 57344) | (i51111115 & 458752) | (i51111115 & 3670016) | (i51111115 & 29360128));
                b0Var3 = b0Var115;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar116;
                long j2113 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j2113;
            } else {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar117 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var116 = b0Var2;
                int i51111117 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i51111118 = i42 << 9;
                boolean z1114 = z8;
                int i51111119 = i44;
                d0.z0.b(str, oVar117, a2.b0.e(b0Var116, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111119, z1114, i45, i43, oVar2, i51111117 | (i51111118 & 57344) | (i51111118 & 458752) | (i51111118 & 3670016) | (i51111118 & 29360128));
                b0Var3 = b0Var116;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar117;
                long j2114 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j2114;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
            }
        }
        i20 = i15 | 221184;
        sVar2 = sVar;
        i23 = i14 & 64;
        i24 = 524288;
        if (i23 != 0) {
            i20 |= 1572864;
            iVar3 = iVar;
        } else {
            iVar3 = iVar;
            if ((i12 & 1572864) == 0) {
                if (oVar2.g(iVar3)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i20 |= i25;
            }
        }
        i26 = i14 & 128;
        if (i26 != 0) {
            i20 |= 12582912;
        } else if ((i12 & 12582912) == 0) {
            if (oVar2.f(j11)) {
                i27 = 8388608;
            } else {
                i27 = 4194304;
            }
            i20 |= i27;
        }
        i28 = 100663296 | i20;
        i29 = i14 & 512;
        if (i29 != 0) {
            if ((805306368 & i12) == 0) {
                iVar4 = iVar2;
                if (oVar2.g(iVar4)) {
                    i30 = 536870912;
                } else {
                    i30 = 268435456;
                }
                i28 |= i30;
            }
            i31 = i14 & 1024;
            if (i31 != 0) {
                i32 = i13 | 6;
            } else if ((i13 & 6) == 0) {
                if (oVar2.f(j12)) {
                    i33 = 4;
                } else {
                    i33 = 2;
                }
                i32 = i13 | i33;
            } else {
                i32 = i13;
            }
            i34 = i14 & 2048;
            if (i34 != 0) {
                i32 |= 48;
            } else if ((i13 & 48) != 0) {
                if (oVar2.e(i4)) {
                    i35 = 32;
                } else {
                    i35 = 16;
                }
                i32 |= i35;
            }
            i36 = i32;
            i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (i37 != 0) {
                if ((i13 & 384) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i38 = 256;
                    } else {
                        i38 = 128;
                    }
                    i36 |= i38;
                }
                i39 = i14 & 8192;
                if (i39 != 0) {
                    i41 = i36 | 3072;
                } else {
                    i40 = i36;
                    if ((i13 & 3072) == 0) {
                        i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                    } else {
                        i41 = i40;
                    }
                }
                i42 = i41 | 221184;
                if ((i13 & 1572864) != 0) {
                    if ((i14 & 65536) == 0) {
                        i24 = 1048576;
                    }
                    i42 |= i24;
                }
                if ((i28 & 306783379) != 306783378) {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar118 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var117 = b0Var2;
                    int i511111110 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i511111111 = i42 << 9;
                    boolean z1115 = z8;
                    int i511111112 = i44;
                    d0.z0.b(str, oVar118, a2.b0.e(b0Var117, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511111112, z1115, i45, i43, oVar2, i511111110 | (i511111111 & 57344) | (i511111111 & 458752) | (i511111111 & 3670016) | (i511111111 & 29360128));
                    b0Var3 = b0Var117;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar118;
                    long j2115 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j2115;
                } else {
                    oVar2.S();
                    if ((i12 & 1) != 0) {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    } else {
                        if (i50 != 0) {
                            oVar3 = x0.l.f35300a;
                        } else {
                            oVar3 = oVar;
                        }
                        if (i16 != 0) {
                            j14 = d1.u.f19349g;
                        } else {
                            j14 = j;
                        }
                        if (i18 != 0) {
                            j13 = m2.n.f28123c;
                        }
                        if (i21 != 0) {
                            sVar2 = null;
                        }
                        if (i23 != 0) {
                            iVar3 = null;
                        }
                        if (i26 != 0) {
                            j15 = m2.n.f28123c;
                        } else {
                            j15 = j11;
                        }
                        if (i29 == 0) {
                        }
                        if (i31 != 0) {
                            j16 = m2.n.f28123c;
                        } else {
                            j16 = j12;
                        }
                        i43 = 1;
                        if (i34 != 0) {
                            i44 = 1;
                        } else {
                            i44 = i4;
                        }
                        if (i37 != 0) {
                            z8 = true;
                        }
                        if (i39 != 0) {
                            i45 = Integer.MAX_VALUE;
                        } else {
                            i45 = i10;
                        }
                        if ((i14 & 65536) != 0) {
                            b0Var2 = (a2.b0) oVar2.l(f23934a);
                            i42 &= -3670017;
                        } else {
                            b0Var2 = b0Var;
                        }
                    }
                    oVar2.t();
                    x0.o oVar119 = oVar3;
                    oVar2.W(79582827);
                    j17 = d1.u.f19349g;
                    if (j14 != j17) {
                        b0Var2 = b0Var2;
                        jB = j14;
                        z10 = false;
                    } else {
                        oVar2.W(79582860);
                        jB = b0Var2.b();
                        if (jB == j17) {
                            jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                        }
                        z10 = false;
                        oVar2.s(false);
                    }
                    oVar2.s(z10);
                    if (iVar5 != null) {
                        i46 = iVar5.f26515a;
                    } else {
                        i46 = Integer.MIN_VALUE;
                    }
                    a2.b0 b0Var118 = b0Var2;
                    int i511111113 = ((i42 >> 6) & 7168) | (i28 & 126);
                    int i511111114 = i42 << 9;
                    boolean z1116 = z8;
                    int i511111115 = i44;
                    d0.z0.b(str, oVar119, a2.b0.e(b0Var118, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511111115, z1116, i45, i43, oVar2, i511111113 | (i511111114 & 57344) | (i511111114 & 458752) | (i511111114 & 3670016) | (i511111114 & 29360128));
                    b0Var3 = b0Var118;
                    i47 = i45;
                    i48 = i43;
                    j18 = j14;
                    oVar4 = oVar119;
                    long j2116 = j16;
                    z11 = z8;
                    j19 = j13;
                    i49 = i44;
                    j20 = j15;
                    iVar6 = iVar5;
                    iVar7 = iVar3;
                    j21 = j2116;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
                }
            }
            i36 |= 384;
            z8 = z2;
            i39 = i14 & 8192;
            if (i39 != 0) {
                i41 = i36 | 3072;
            } else {
                i40 = i36;
                if ((i13 & 3072) == 0) {
                    i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                } else {
                    i41 = i40;
                }
            }
            i42 = i41 | 221184;
            if ((i13 & 1572864) != 0) {
                if ((i14 & 65536) == 0) {
                    i24 = 1048576;
                }
                i42 |= i24;
            }
            if ((i28 & 306783379) != 306783378) {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar1110 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var119 = b0Var2;
                int i511111116 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i511111117 = i42 << 9;
                boolean z1117 = z8;
                int i511111118 = i44;
                d0.z0.b(str, oVar1110, a2.b0.e(b0Var119, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i511111118, z1117, i45, i43, oVar2, i511111116 | (i511111117 & 57344) | (i511111117 & 458752) | (i511111117 & 3670016) | (i511111117 & 29360128));
                b0Var3 = b0Var119;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar1110;
                long j2117 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j2117;
            } else {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar1111 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var1110 = b0Var2;
                int i511111119 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i5111111110 = i42 << 9;
                boolean z1118 = z8;
                int i5111111111 = i44;
                d0.z0.b(str, oVar1111, a2.b0.e(b0Var1110, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111111111, z1118, i45, i43, oVar2, i511111119 | (i5111111110 & 57344) | (i5111111110 & 458752) | (i5111111110 & 3670016) | (i5111111110 & 29360128));
                b0Var3 = b0Var1110;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar1111;
                long j2118 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j2118;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
            }
        }
        i28 = 905969664 | i20;
        iVar4 = iVar2;
        i31 = i14 & 1024;
        if (i31 != 0) {
            i32 = i13 | 6;
        } else if ((i13 & 6) == 0) {
            if (oVar2.f(j12)) {
                i33 = 4;
            } else {
                i33 = 2;
            }
            i32 = i13 | i33;
        } else {
            i32 = i13;
        }
        i34 = i14 & 2048;
        if (i34 != 0) {
            i32 |= 48;
        } else if ((i13 & 48) != 0) {
            if (oVar2.e(i4)) {
                i35 = 32;
            } else {
                i35 = 16;
            }
            i32 |= i35;
        }
        i36 = i32;
        i37 = i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
        if (i37 != 0) {
            if ((i13 & 384) == 0) {
                z8 = z2;
                if (oVar2.h(z8)) {
                    i38 = 256;
                } else {
                    i38 = 128;
                }
                i36 |= i38;
            }
            i39 = i14 & 8192;
            if (i39 != 0) {
                i41 = i36 | 3072;
            } else {
                i40 = i36;
                if ((i13 & 3072) == 0) {
                    i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
                } else {
                    i41 = i40;
                }
            }
            i42 = i41 | 221184;
            if ((i13 & 1572864) != 0) {
                if ((i14 & 65536) == 0) {
                    i24 = 1048576;
                }
                i42 |= i24;
            }
            if ((i28 & 306783379) != 306783378) {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar1112 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var1111 = b0Var2;
                int i5111111112 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i5111111113 = i42 << 9;
                boolean z1119 = z8;
                int i5111111114 = i44;
                d0.z0.b(str, oVar1112, a2.b0.e(b0Var1111, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111111114, z1119, i45, i43, oVar2, i5111111112 | (i5111111113 & 57344) | (i5111111113 & 458752) | (i5111111113 & 3670016) | (i5111111113 & 29360128));
                b0Var3 = b0Var1111;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar1112;
                long j2119 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j2119;
            } else {
                oVar2.S();
                if ((i12 & 1) != 0) {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                } else {
                    if (i50 != 0) {
                        oVar3 = x0.l.f35300a;
                    } else {
                        oVar3 = oVar;
                    }
                    if (i16 != 0) {
                        j14 = d1.u.f19349g;
                    } else {
                        j14 = j;
                    }
                    if (i18 != 0) {
                        j13 = m2.n.f28123c;
                    }
                    if (i21 != 0) {
                        sVar2 = null;
                    }
                    if (i23 != 0) {
                        iVar3 = null;
                    }
                    if (i26 != 0) {
                        j15 = m2.n.f28123c;
                    } else {
                        j15 = j11;
                    }
                    if (i29 == 0) {
                    }
                    if (i31 != 0) {
                        j16 = m2.n.f28123c;
                    } else {
                        j16 = j12;
                    }
                    i43 = 1;
                    if (i34 != 0) {
                        i44 = 1;
                    } else {
                        i44 = i4;
                    }
                    if (i37 != 0) {
                        z8 = true;
                    }
                    if (i39 != 0) {
                        i45 = Integer.MAX_VALUE;
                    } else {
                        i45 = i10;
                    }
                    if ((i14 & 65536) != 0) {
                        b0Var2 = (a2.b0) oVar2.l(f23934a);
                        i42 &= -3670017;
                    } else {
                        b0Var2 = b0Var;
                    }
                }
                oVar2.t();
                x0.o oVar1113 = oVar3;
                oVar2.W(79582827);
                j17 = d1.u.f19349g;
                if (j14 != j17) {
                    b0Var2 = b0Var2;
                    jB = j14;
                    z10 = false;
                } else {
                    oVar2.W(79582860);
                    jB = b0Var2.b();
                    if (jB == j17) {
                        jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                    }
                    z10 = false;
                    oVar2.s(false);
                }
                oVar2.s(z10);
                if (iVar5 != null) {
                    i46 = iVar5.f26515a;
                } else {
                    i46 = Integer.MIN_VALUE;
                }
                a2.b0 b0Var1112 = b0Var2;
                int i5111111115 = ((i42 >> 6) & 7168) | (i28 & 126);
                int i5111111116 = i42 << 9;
                boolean z11110 = z8;
                int i5111111117 = i44;
                d0.z0.b(str, oVar1113, a2.b0.e(b0Var1112, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i5111111117, z11110, i45, i43, oVar2, i5111111115 | (i5111111116 & 57344) | (i5111111116 & 458752) | (i5111111116 & 3670016) | (i5111111116 & 29360128));
                b0Var3 = b0Var1112;
                i47 = i45;
                i48 = i43;
                j18 = j14;
                oVar4 = oVar1113;
                long j21110 = j16;
                z11 = z8;
                j19 = j13;
                i49 = i44;
                j20 = j15;
                iVar6 = iVar5;
                iVar7 = iVar3;
                j21 = j21110;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
            }
        }
        i36 |= 384;
        z8 = z2;
        i39 = i14 & 8192;
        if (i39 != 0) {
            i41 = i36 | 3072;
        } else {
            i40 = i36;
            if ((i13 & 3072) == 0) {
                i41 = i40 | (oVar2.e(i10) ? 2048 : 1024);
            } else {
                i41 = i40;
            }
        }
        i42 = i41 | 221184;
        if ((i13 & 1572864) != 0) {
            if ((i14 & 65536) == 0) {
                i24 = 1048576;
            }
            i42 |= i24;
        }
        if ((i28 & 306783379) != 306783378) {
            oVar2.S();
            if ((i12 & 1) != 0) {
                if (i50 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i16 != 0) {
                    j14 = d1.u.f19349g;
                } else {
                    j14 = j;
                }
                if (i18 != 0) {
                    j13 = m2.n.f28123c;
                }
                if (i21 != 0) {
                    sVar2 = null;
                }
                if (i23 != 0) {
                    iVar3 = null;
                }
                if (i26 != 0) {
                    j15 = m2.n.f28123c;
                } else {
                    j15 = j11;
                }
                if (i29 == 0) {
                }
                if (i31 != 0) {
                    j16 = m2.n.f28123c;
                } else {
                    j16 = j12;
                }
                i43 = 1;
                if (i34 != 0) {
                    i44 = 1;
                } else {
                    i44 = i4;
                }
                if (i37 != 0) {
                    z8 = true;
                }
                if (i39 != 0) {
                    i45 = Integer.MAX_VALUE;
                } else {
                    i45 = i10;
                }
                if ((i14 & 65536) != 0) {
                    b0Var2 = (a2.b0) oVar2.l(f23934a);
                    i42 &= -3670017;
                } else {
                    b0Var2 = b0Var;
                }
            } else {
                if (i50 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i16 != 0) {
                    j14 = d1.u.f19349g;
                } else {
                    j14 = j;
                }
                if (i18 != 0) {
                    j13 = m2.n.f28123c;
                }
                if (i21 != 0) {
                    sVar2 = null;
                }
                if (i23 != 0) {
                    iVar3 = null;
                }
                if (i26 != 0) {
                    j15 = m2.n.f28123c;
                } else {
                    j15 = j11;
                }
                if (i29 == 0) {
                }
                if (i31 != 0) {
                    j16 = m2.n.f28123c;
                } else {
                    j16 = j12;
                }
                i43 = 1;
                if (i34 != 0) {
                    i44 = 1;
                } else {
                    i44 = i4;
                }
                if (i37 != 0) {
                    z8 = true;
                }
                if (i39 != 0) {
                    i45 = Integer.MAX_VALUE;
                } else {
                    i45 = i10;
                }
                if ((i14 & 65536) != 0) {
                    b0Var2 = (a2.b0) oVar2.l(f23934a);
                    i42 &= -3670017;
                } else {
                    b0Var2 = b0Var;
                }
            }
            oVar2.t();
            x0.o oVar1114 = oVar3;
            oVar2.W(79582827);
            j17 = d1.u.f19349g;
            if (j14 != j17) {
                b0Var2 = b0Var2;
                jB = j14;
                z10 = false;
            } else {
                oVar2.W(79582860);
                jB = b0Var2.b();
                if (jB == j17) {
                    jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                }
                z10 = false;
                oVar2.s(false);
            }
            oVar2.s(z10);
            if (iVar5 != null) {
                i46 = iVar5.f26515a;
            } else {
                i46 = Integer.MIN_VALUE;
            }
            a2.b0 b0Var1113 = b0Var2;
            int i5111111118 = ((i42 >> 6) & 7168) | (i28 & 126);
            int i5111111119 = i42 << 9;
            boolean z11111 = z8;
            int i51111111110 = i44;
            d0.z0.b(str, oVar1114, a2.b0.e(b0Var1113, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111111110, z11111, i45, i43, oVar2, i5111111118 | (i5111111119 & 57344) | (i5111111119 & 458752) | (i5111111119 & 3670016) | (i5111111119 & 29360128));
            b0Var3 = b0Var1113;
            i47 = i45;
            i48 = i43;
            j18 = j14;
            oVar4 = oVar1114;
            long j21111 = j16;
            z11 = z8;
            j19 = j13;
            i49 = i44;
            j20 = j15;
            iVar6 = iVar5;
            iVar7 = iVar3;
            j21 = j21111;
        } else {
            oVar2.S();
            if ((i12 & 1) != 0) {
                if (i50 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i16 != 0) {
                    j14 = d1.u.f19349g;
                } else {
                    j14 = j;
                }
                if (i18 != 0) {
                    j13 = m2.n.f28123c;
                }
                if (i21 != 0) {
                    sVar2 = null;
                }
                if (i23 != 0) {
                    iVar3 = null;
                }
                if (i26 != 0) {
                    j15 = m2.n.f28123c;
                } else {
                    j15 = j11;
                }
                if (i29 == 0) {
                }
                if (i31 != 0) {
                    j16 = m2.n.f28123c;
                } else {
                    j16 = j12;
                }
                i43 = 1;
                if (i34 != 0) {
                    i44 = 1;
                } else {
                    i44 = i4;
                }
                if (i37 != 0) {
                    z8 = true;
                }
                if (i39 != 0) {
                    i45 = Integer.MAX_VALUE;
                } else {
                    i45 = i10;
                }
                if ((i14 & 65536) != 0) {
                    b0Var2 = (a2.b0) oVar2.l(f23934a);
                    i42 &= -3670017;
                } else {
                    b0Var2 = b0Var;
                }
            } else {
                if (i50 != 0) {
                    oVar3 = x0.l.f35300a;
                } else {
                    oVar3 = oVar;
                }
                if (i16 != 0) {
                    j14 = d1.u.f19349g;
                } else {
                    j14 = j;
                }
                if (i18 != 0) {
                    j13 = m2.n.f28123c;
                }
                if (i21 != 0) {
                    sVar2 = null;
                }
                if (i23 != 0) {
                    iVar3 = null;
                }
                if (i26 != 0) {
                    j15 = m2.n.f28123c;
                } else {
                    j15 = j11;
                }
                if (i29 == 0) {
                }
                if (i31 != 0) {
                    j16 = m2.n.f28123c;
                } else {
                    j16 = j12;
                }
                i43 = 1;
                if (i34 != 0) {
                    i44 = 1;
                } else {
                    i44 = i4;
                }
                if (i37 != 0) {
                    z8 = true;
                }
                if (i39 != 0) {
                    i45 = Integer.MAX_VALUE;
                } else {
                    i45 = i10;
                }
                if ((i14 & 65536) != 0) {
                    b0Var2 = (a2.b0) oVar2.l(f23934a);
                    i42 &= -3670017;
                } else {
                    b0Var2 = b0Var;
                }
            }
            oVar2.t();
            x0.o oVar1115 = oVar3;
            oVar2.W(79582827);
            j17 = d1.u.f19349g;
            if (j14 != j17) {
                b0Var2 = b0Var2;
                jB = j14;
                z10 = false;
            } else {
                oVar2.W(79582860);
                jB = b0Var2.b();
                if (jB == j17) {
                    jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                }
                z10 = false;
                oVar2.s(false);
            }
            oVar2.s(z10);
            if (iVar5 != null) {
                i46 = iVar5.f26515a;
            } else {
                i46 = Integer.MIN_VALUE;
            }
            a2.b0 b0Var1114 = b0Var2;
            int i51111111111 = ((i42 >> 6) & 7168) | (i28 & 126);
            int i51111111112 = i42 << 9;
            boolean z11112 = z8;
            int i51111111113 = i44;
            d0.z0.b(str, oVar1115, a2.b0.e(b0Var1114, jB, j13, sVar2, iVar3, j15, i46, j16, 16609104), i51111111113, z11112, i45, i43, oVar2, i51111111111 | (i51111111112 & 57344) | (i51111111112 & 458752) | (i51111111112 & 3670016) | (i51111111112 & 29360128));
            b0Var3 = b0Var1114;
            i47 = i45;
            i48 = i43;
            j18 = j14;
            oVar4 = oVar1115;
            long j21112 = j16;
            z11 = z8;
            j19 = j13;
            i49 = i44;
            j20 = j15;
            iVar6 = iVar5;
            iVar7 = iVar3;
            j21 = j21112;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y6(str, oVar4, j18, j19, sVar2, iVar7, j20, iVar6, j21, i49, z11, i47, i48, b0Var3, i12, i13, i14);
        }
    }

    public static final void c(a2.g gVar, x0.o oVar, long j, long j10, long j11, long j12, int i4, boolean z2, int i10, int i11, Map map, kg.c cVar, a2.b0 b0Var, l0.o oVar2, int i12) throws Throwable {
        kg.c cVar2;
        long j13;
        long j14;
        int i13;
        boolean z8;
        int i14;
        int i15;
        Map map2;
        long j15;
        long j16;
        int i16;
        int i17;
        kg.c cVar3;
        Map map3;
        long j17;
        long j18;
        boolean z10;
        int i18;
        oVar2.X(2027001676);
        int i19 = i12 | (oVar2.g(gVar) ? 4 : 2) | 920349696;
        int i20 = (oVar2.g(b0Var) ? (char) 0 : (char) 0) | 28086;
        if ((306783379 & i19) == 306783378 && (i20 & 4793491) == 4793490 && oVar2.E()) {
            oVar2.Q();
            j15 = j10;
            j17 = j11;
            j18 = j12;
            i16 = i4;
            z10 = z2;
            i18 = i10;
            i17 = i11;
            map3 = map;
            cVar3 = cVar;
        } else {
            oVar2.S();
            if ((i12 & 1) == 0 || oVar2.C()) {
                long j19 = m2.n.f28123c;
                cVar2 = r0.H;
                j13 = j19;
                j14 = j13;
                i13 = 1;
                z8 = true;
                i14 = 1;
                i15 = Integer.MAX_VALUE;
                map2 = wf.u.f35061a;
                j15 = j14;
            } else {
                oVar2.Q();
                j15 = j10;
                j13 = j11;
                j14 = j12;
                i13 = i4;
                z8 = z2;
                i15 = i10;
                i14 = i11;
                map2 = map;
                cVar2 = cVar;
            }
            oVar2.t();
            oVar2.W(79588770);
            long j20 = d1.u.f19349g;
            if (j != j20) {
                j16 = j;
            } else {
                oVar2.W(79588803);
                long jB = b0Var.b();
                if (jB == j20) {
                    jB = ((d1.u) oVar2.l(s1.f24544a)).f19351a;
                }
                oVar2.s(false);
                j16 = jB;
            }
            oVar2.s(false);
            int i21 = i13;
            boolean z11 = z8;
            int i22 = i15;
            int i23 = i14;
            Map map4 = map2;
            kg.c cVar4 = cVar2;
            d0.z0.a(gVar, oVar, a2.b0.e(b0Var, j16, j15, null, null, j13, Integer.MIN_VALUE, j14, 16609104), cVar4, i21, z11, i22, i23, map4, oVar2, (i19 & 126) | 115043328, 512);
            i16 = i21;
            i17 = i23;
            cVar3 = cVar4;
            map3 = map4;
            j17 = j13;
            j18 = j14;
            z10 = z11;
            i18 = i22;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z6(gVar, oVar, j, j15, j17, j18, i16, z10, i18, i17, map3, cVar3, b0Var, i12);
        }
    }
}
