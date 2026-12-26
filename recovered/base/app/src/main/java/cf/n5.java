package cf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f4395e;

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0169  */
    public static final void a(x0.o oVar, y.v vVar, x.t0 t0Var, boolean z2, x.g gVar, x0.c cVar, v.n nVar, boolean z8, kg.c cVar2, l0.o oVar2, int i4, int i10) throws Throwable {
        x0.o oVar3;
        int i11;
        y.v vVarA;
        int i12;
        int i13;
        x.t0 u0Var;
        int i14;
        int i15;
        boolean z10;
        int i16;
        x.g gVar2;
        int i17;
        x0.o oVar4;
        v.n nVarK;
        x0.c cVar3;
        x.t0 t0Var2;
        boolean z11;
        int i18;
        boolean z12;
        x.g gVar3;
        x.b bVar;
        v.n nVar2;
        x.g gVar4;
        boolean z13;
        x0.c cVar4;
        boolean z14;
        x.t0 t0Var3;
        y.v vVar2;
        x0.o oVar5;
        l0.i1 i1VarW;
        int i19;
        oVar2.X(-740714857);
        int i20 = i10 & 1;
        if (i20 != 0) {
            i11 = i4 | 6;
            oVar3 = oVar;
        } else if ((i4 & 14) == 0) {
            oVar3 = oVar;
            i11 = (oVar2.g(oVar3) ? 4 : 2) | i4;
        } else {
            oVar3 = oVar;
            i11 = i4;
        }
        if ((i10 & 2) == 0) {
            vVarA = vVar;
            int i21 = oVar2.g(vVarA) ? 32 : 16;
            i12 = i11 | i21;
            i13 = i10 & 4;
            if (i13 != 0) {
                if ((i4 & 896) == 0) {
                    u0Var = t0Var;
                    if (oVar2.g(u0Var)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i10 & 8;
                if (i15 != 0) {
                    if ((i4 & 7168) == 0) {
                        z10 = z2;
                        if (oVar2.h(z10)) {
                            i16 = 2048;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    if ((57344 & i4) == 0) {
                        if ((i10 & 16) == 0) {
                            gVar2 = gVar;
                            int i22 = oVar2.g(gVar2) ? 16384 : 8192;
                            i12 |= i22;
                        } else {
                            gVar2 = gVar;
                        }
                        i12 |= i22;
                    } else {
                        gVar2 = gVar;
                    }
                    i17 = i12 | 13303808;
                    if ((234881024 & i4) == 0) {
                        if (oVar2.i(cVar2)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i17 |= i19;
                    }
                    if ((191739611 & i17) == 38347922 || !oVar2.E()) {
                        oVar2.S();
                        if ((i4 & 1) != 0 || oVar2.C()) {
                            if (i20 != 0) {
                                oVar4 = x0.l.f35300a;
                            } else {
                                oVar4 = oVar3;
                            }
                            if ((i10 & 2) != 0) {
                                i17 &= -113;
                                vVarA = y.y.a(oVar2);
                            }
                            if (i13 != 0) {
                                float f10 = 0;
                                u0Var = new x.u0(f10, f10, f10, f10);
                            }
                            if (i15 != 0) {
                                z10 = false;
                            }
                            if ((i10 & 16) != 0) {
                                if (z10) {
                                    bVar = x.i.f35177d;
                                } else {
                                    bVar = x.i.f35176c;
                                }
                                i17 &= -57345;
                                gVar2 = bVar;
                            }
                            x0.e eVar = x0.b.H;
                            nVarK = v.i0.k(oVar2);
                            cVar3 = eVar;
                            t0Var2 = u0Var;
                            z11 = true;
                            x.g gVar5 = gVar2;
                            i18 = i17 & (-3670017);
                            z12 = z10;
                            gVar3 = gVar5;
                        } else {
                            oVar2.Q();
                            if ((i10 & 2) != 0) {
                                i17 &= -113;
                            }
                            if ((i10 & 16) != 0) {
                                i17 &= -57345;
                            }
                            int i23 = i17 & (-3670017);
                            cVar3 = cVar;
                            nVarK = nVar;
                            z12 = z10;
                            gVar3 = gVar2;
                            i18 = i23;
                            oVar4 = oVar3;
                            t0Var2 = u0Var;
                            z11 = z8;
                        }
                        oVar2.t();
                        x0.o oVar6 = oVar4;
                        y.v vVar3 = vVarA;
                        t5.a(oVar6, vVar3, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                        x0.c cVar5 = cVar3;
                        nVar2 = nVarK;
                        gVar4 = gVar3;
                        z13 = z11;
                        cVar4 = cVar5;
                        z14 = z12;
                        t0Var3 = t0Var2;
                        vVar2 = vVar3;
                        oVar5 = oVar6;
                    } else {
                        oVar2.Q();
                        nVar2 = nVar;
                        oVar5 = oVar3;
                        vVar2 = vVarA;
                        t0Var3 = u0Var;
                        z14 = z10;
                        gVar4 = gVar2;
                        cVar4 = cVar;
                        z13 = z8;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
                    }
                }
                i12 |= 3072;
                z10 = z2;
                if ((57344 & i4) == 0) {
                    if ((i10 & 16) == 0) {
                        gVar2 = gVar;
                        if (oVar2.g(gVar2)) {
                        }
                        i12 |= i22;
                    } else {
                        gVar2 = gVar;
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i17 = i12 | 13303808;
                if ((234881024 & i4) == 0) {
                    if (oVar2.i(cVar2)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                }
                if ((191739611 & i17) == 38347922) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f11 = 0;
                            u0Var = new x.u0(f11, f11, f11, f11);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar2 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar2;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar6 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar6;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f12 = 0;
                            u0Var = new x.u0(f12, f12, f12, f12);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar3 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar3;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar7 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar7;
                    }
                    oVar2.t();
                    x0.o oVar7 = oVar4;
                    y.v vVar4 = vVarA;
                    t5.a(oVar7, vVar4, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar6 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar6;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar4;
                    oVar5 = oVar7;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f13 = 0;
                            u0Var = new x.u0(f13, f13, f13, f13);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar4 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar4;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar8 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar8;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f14 = 0;
                            u0Var = new x.u0(f14, f14, f14, f14);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar5 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar5;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar9 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar9;
                    }
                    oVar2.t();
                    x0.o oVar8 = oVar4;
                    y.v vVar5 = vVarA;
                    t5.a(oVar8, vVar5, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar7 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar7;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar5;
                    oVar5 = oVar8;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
                }
            }
            i12 |= 384;
            u0Var = t0Var;
            i15 = i10 & 8;
            if (i15 != 0) {
                if ((i4 & 7168) == 0) {
                    z10 = z2;
                    if (oVar2.h(z10)) {
                        i16 = 2048;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((57344 & i4) == 0) {
                    if ((i10 & 16) == 0) {
                        gVar2 = gVar;
                        if (oVar2.g(gVar2)) {
                        }
                        i12 |= i22;
                    } else {
                        gVar2 = gVar;
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i17 = i12 | 13303808;
                if ((234881024 & i4) == 0) {
                    if (oVar2.i(cVar2)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                }
                if ((191739611 & i17) == 38347922) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f15 = 0;
                            u0Var = new x.u0(f15, f15, f15, f15);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar6 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar6;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar10 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar10;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f16 = 0;
                            u0Var = new x.u0(f16, f16, f16, f16);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar7 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar7;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar11 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar11;
                    }
                    oVar2.t();
                    x0.o oVar9 = oVar4;
                    y.v vVar6 = vVarA;
                    t5.a(oVar9, vVar6, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar8 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar8;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar6;
                    oVar5 = oVar9;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f17 = 0;
                            u0Var = new x.u0(f17, f17, f17, f17);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar8 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar8;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar12 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar12;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f18 = 0;
                            u0Var = new x.u0(f18, f18, f18, f18);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar9 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar9;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar13 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar13;
                    }
                    oVar2.t();
                    x0.o oVar10 = oVar4;
                    y.v vVar7 = vVarA;
                    t5.a(oVar10, vVar7, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar9 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar9;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar7;
                    oVar5 = oVar10;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
                }
            }
            i12 |= 3072;
            z10 = z2;
            if ((57344 & i4) == 0) {
                if ((i10 & 16) == 0) {
                    gVar2 = gVar;
                    if (oVar2.g(gVar2)) {
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i12 |= i22;
            } else {
                gVar2 = gVar;
            }
            i17 = i12 | 13303808;
            if ((234881024 & i4) == 0) {
                if (oVar2.i(cVar2)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            }
            if ((191739611 & i17) == 38347922) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f19 = 0;
                        u0Var = new x.u0(f19, f19, f19, f19);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar10 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar10;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar14 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar14;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f110 = 0;
                        u0Var = new x.u0(f110, f110, f110, f110);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar11 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar11;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar15 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar15;
                }
                oVar2.t();
                x0.o oVar11 = oVar4;
                y.v vVar8 = vVarA;
                t5.a(oVar11, vVar8, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar10 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar10;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar8;
                oVar5 = oVar11;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f111 = 0;
                        u0Var = new x.u0(f111, f111, f111, f111);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar12 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar12;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar16 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar16;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f112 = 0;
                        u0Var = new x.u0(f112, f112, f112, f112);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar13 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar13;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar17 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar17;
                }
                oVar2.t();
                x0.o oVar12 = oVar4;
                y.v vVar9 = vVarA;
                t5.a(oVar12, vVar9, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar11 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar11;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar9;
                oVar5 = oVar12;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
            }
        }
        vVarA = vVar;
        i12 = i11 | i21;
        i13 = i10 & 4;
        if (i13 != 0) {
            if ((i4 & 896) == 0) {
                u0Var = t0Var;
                if (oVar2.g(u0Var)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i10 & 8;
            if (i15 != 0) {
                if ((i4 & 7168) == 0) {
                    z10 = z2;
                    if (oVar2.h(z10)) {
                        i16 = 2048;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((57344 & i4) == 0) {
                    if ((i10 & 16) == 0) {
                        gVar2 = gVar;
                        if (oVar2.g(gVar2)) {
                        }
                        i12 |= i22;
                    } else {
                        gVar2 = gVar;
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i17 = i12 | 13303808;
                if ((234881024 & i4) == 0) {
                    if (oVar2.i(cVar2)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                }
                if ((191739611 & i17) == 38347922) {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f113 = 0;
                            u0Var = new x.u0(f113, f113, f113, f113);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar14 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar14;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar18 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar18;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f114 = 0;
                            u0Var = new x.u0(f114, f114, f114, f114);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar15 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar15;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar19 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar19;
                    }
                    oVar2.t();
                    x0.o oVar13 = oVar4;
                    y.v vVar10 = vVarA;
                    t5.a(oVar13, vVar10, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar12 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar12;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar10;
                    oVar5 = oVar13;
                } else {
                    oVar2.S();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f115 = 0;
                            u0Var = new x.u0(f115, f115, f115, f115);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar16 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar16;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar110 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar110;
                    } else {
                        if (i20 != 0) {
                            oVar4 = x0.l.f35300a;
                        } else {
                            oVar4 = oVar3;
                        }
                        if ((i10 & 2) != 0) {
                            i17 &= -113;
                            vVarA = y.y.a(oVar2);
                        }
                        if (i13 != 0) {
                            float f116 = 0;
                            u0Var = new x.u0(f116, f116, f116, f116);
                        }
                        if (i15 != 0) {
                            z10 = false;
                        }
                        if ((i10 & 16) != 0) {
                            if (z10) {
                                bVar = x.i.f35176c;
                            } else {
                                bVar = x.i.f35177d;
                            }
                            i17 &= -57345;
                            gVar2 = bVar;
                        }
                        x0.e eVar17 = x0.b.H;
                        nVarK = v.i0.k(oVar2);
                        cVar3 = eVar17;
                        t0Var2 = u0Var;
                        z11 = true;
                        x.g gVar111 = gVar2;
                        i18 = i17 & (-3670017);
                        z12 = z10;
                        gVar3 = gVar111;
                    }
                    oVar2.t();
                    x0.o oVar14 = oVar4;
                    y.v vVar11 = vVarA;
                    t5.a(oVar14, vVar11, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                    x0.c cVar13 = cVar3;
                    nVar2 = nVarK;
                    gVar4 = gVar3;
                    z13 = z11;
                    cVar4 = cVar13;
                    z14 = z12;
                    t0Var3 = t0Var2;
                    vVar2 = vVar11;
                    oVar5 = oVar14;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
                }
            }
            i12 |= 3072;
            z10 = z2;
            if ((57344 & i4) == 0) {
                if ((i10 & 16) == 0) {
                    gVar2 = gVar;
                    if (oVar2.g(gVar2)) {
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i12 |= i22;
            } else {
                gVar2 = gVar;
            }
            i17 = i12 | 13303808;
            if ((234881024 & i4) == 0) {
                if (oVar2.i(cVar2)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            }
            if ((191739611 & i17) == 38347922) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f117 = 0;
                        u0Var = new x.u0(f117, f117, f117, f117);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar18 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar18;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar112 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar112;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f118 = 0;
                        u0Var = new x.u0(f118, f118, f118, f118);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar19 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar19;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar113 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar113;
                }
                oVar2.t();
                x0.o oVar15 = oVar4;
                y.v vVar12 = vVarA;
                t5.a(oVar15, vVar12, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar14 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar14;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar12;
                oVar5 = oVar15;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f119 = 0;
                        u0Var = new x.u0(f119, f119, f119, f119);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar110 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar110;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar114 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar114;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f1110 = 0;
                        u0Var = new x.u0(f1110, f1110, f1110, f1110);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar111 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar111;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar115 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar115;
                }
                oVar2.t();
                x0.o oVar16 = oVar4;
                y.v vVar13 = vVarA;
                t5.a(oVar16, vVar13, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar15 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar15;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar13;
                oVar5 = oVar16;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
            }
        }
        i12 |= 384;
        u0Var = t0Var;
        i15 = i10 & 8;
        if (i15 != 0) {
            if ((i4 & 7168) == 0) {
                z10 = z2;
                if (oVar2.h(z10)) {
                    i16 = 2048;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((57344 & i4) == 0) {
                if ((i10 & 16) == 0) {
                    gVar2 = gVar;
                    if (oVar2.g(gVar2)) {
                    }
                    i12 |= i22;
                } else {
                    gVar2 = gVar;
                }
                i12 |= i22;
            } else {
                gVar2 = gVar;
            }
            i17 = i12 | 13303808;
            if ((234881024 & i4) == 0) {
                if (oVar2.i(cVar2)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            }
            if ((191739611 & i17) == 38347922) {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f1111 = 0;
                        u0Var = new x.u0(f1111, f1111, f1111, f1111);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar112 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar112;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar116 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar116;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f1112 = 0;
                        u0Var = new x.u0(f1112, f1112, f1112, f1112);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar113 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar113;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar117 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar117;
                }
                oVar2.t();
                x0.o oVar17 = oVar4;
                y.v vVar14 = vVarA;
                t5.a(oVar17, vVar14, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar16 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar16;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar14;
                oVar5 = oVar17;
            } else {
                oVar2.S();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f1113 = 0;
                        u0Var = new x.u0(f1113, f1113, f1113, f1113);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar114 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar114;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar118 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar118;
                } else {
                    if (i20 != 0) {
                        oVar4 = x0.l.f35300a;
                    } else {
                        oVar4 = oVar3;
                    }
                    if ((i10 & 2) != 0) {
                        i17 &= -113;
                        vVarA = y.y.a(oVar2);
                    }
                    if (i13 != 0) {
                        float f1114 = 0;
                        u0Var = new x.u0(f1114, f1114, f1114, f1114);
                    }
                    if (i15 != 0) {
                        z10 = false;
                    }
                    if ((i10 & 16) != 0) {
                        if (z10) {
                            bVar = x.i.f35176c;
                        } else {
                            bVar = x.i.f35177d;
                        }
                        i17 &= -57345;
                        gVar2 = bVar;
                    }
                    x0.e eVar115 = x0.b.H;
                    nVarK = v.i0.k(oVar2);
                    cVar3 = eVar115;
                    t0Var2 = u0Var;
                    z11 = true;
                    x.g gVar119 = gVar2;
                    i18 = i17 & (-3670017);
                    z12 = z10;
                    gVar3 = gVar119;
                }
                oVar2.t();
                x0.o oVar18 = oVar4;
                y.v vVar15 = vVarA;
                t5.a(oVar18, vVar15, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
                x0.c cVar17 = cVar3;
                nVar2 = nVarK;
                gVar4 = gVar3;
                z13 = z11;
                cVar4 = cVar17;
                z14 = z12;
                t0Var3 = t0Var2;
                vVar2 = vVar15;
                oVar5 = oVar18;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
            }
        }
        i12 |= 3072;
        z10 = z2;
        if ((57344 & i4) == 0) {
            if ((i10 & 16) == 0) {
                gVar2 = gVar;
                if (oVar2.g(gVar2)) {
                }
                i12 |= i22;
            } else {
                gVar2 = gVar;
            }
            i12 |= i22;
        } else {
            gVar2 = gVar;
        }
        i17 = i12 | 13303808;
        if ((234881024 & i4) == 0) {
            if (oVar2.i(cVar2)) {
                i19 = 67108864;
            } else {
                i19 = 33554432;
            }
            i17 |= i19;
        }
        if ((191739611 & i17) == 38347922) {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 2) != 0) {
                    i17 &= -113;
                    vVarA = y.y.a(oVar2);
                }
                if (i13 != 0) {
                    float f1115 = 0;
                    u0Var = new x.u0(f1115, f1115, f1115, f1115);
                }
                if (i15 != 0) {
                    z10 = false;
                }
                if ((i10 & 16) != 0) {
                    if (z10) {
                        bVar = x.i.f35176c;
                    } else {
                        bVar = x.i.f35177d;
                    }
                    i17 &= -57345;
                    gVar2 = bVar;
                }
                x0.e eVar116 = x0.b.H;
                nVarK = v.i0.k(oVar2);
                cVar3 = eVar116;
                t0Var2 = u0Var;
                z11 = true;
                x.g gVar1110 = gVar2;
                i18 = i17 & (-3670017);
                z12 = z10;
                gVar3 = gVar1110;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 2) != 0) {
                    i17 &= -113;
                    vVarA = y.y.a(oVar2);
                }
                if (i13 != 0) {
                    float f1116 = 0;
                    u0Var = new x.u0(f1116, f1116, f1116, f1116);
                }
                if (i15 != 0) {
                    z10 = false;
                }
                if ((i10 & 16) != 0) {
                    if (z10) {
                        bVar = x.i.f35176c;
                    } else {
                        bVar = x.i.f35177d;
                    }
                    i17 &= -57345;
                    gVar2 = bVar;
                }
                x0.e eVar117 = x0.b.H;
                nVarK = v.i0.k(oVar2);
                cVar3 = eVar117;
                t0Var2 = u0Var;
                z11 = true;
                x.g gVar1111 = gVar2;
                i18 = i17 & (-3670017);
                z12 = z10;
                gVar3 = gVar1111;
            }
            oVar2.t();
            x0.o oVar19 = oVar4;
            y.v vVar16 = vVarA;
            t5.a(oVar19, vVar16, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
            x0.c cVar18 = cVar3;
            nVar2 = nVarK;
            gVar4 = gVar3;
            z13 = z11;
            cVar4 = cVar18;
            z14 = z12;
            t0Var3 = t0Var2;
            vVar2 = vVar16;
            oVar5 = oVar19;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 2) != 0) {
                    i17 &= -113;
                    vVarA = y.y.a(oVar2);
                }
                if (i13 != 0) {
                    float f1117 = 0;
                    u0Var = new x.u0(f1117, f1117, f1117, f1117);
                }
                if (i15 != 0) {
                    z10 = false;
                }
                if ((i10 & 16) != 0) {
                    if (z10) {
                        bVar = x.i.f35176c;
                    } else {
                        bVar = x.i.f35177d;
                    }
                    i17 &= -57345;
                    gVar2 = bVar;
                }
                x0.e eVar118 = x0.b.H;
                nVarK = v.i0.k(oVar2);
                cVar3 = eVar118;
                t0Var2 = u0Var;
                z11 = true;
                x.g gVar1112 = gVar2;
                i18 = i17 & (-3670017);
                z12 = z10;
                gVar3 = gVar1112;
            } else {
                if (i20 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                if ((i10 & 2) != 0) {
                    i17 &= -113;
                    vVarA = y.y.a(oVar2);
                }
                if (i13 != 0) {
                    float f1118 = 0;
                    u0Var = new x.u0(f1118, f1118, f1118, f1118);
                }
                if (i15 != 0) {
                    z10 = false;
                }
                if ((i10 & 16) != 0) {
                    if (z10) {
                        bVar = x.i.f35176c;
                    } else {
                        bVar = x.i.f35177d;
                    }
                    i17 &= -57345;
                    gVar2 = bVar;
                }
                x0.e eVar119 = x0.b.H;
                nVarK = v.i0.k(oVar2);
                cVar3 = eVar119;
                t0Var2 = u0Var;
                z11 = true;
                x.g gVar1113 = gVar2;
                i18 = i17 & (-3670017);
                z12 = z10;
                gVar3 = gVar1113;
            }
            oVar2.t();
            x0.o oVar110 = oVar4;
            y.v vVar17 = vVarA;
            t5.a(oVar110, vVar17, t0Var2, z12, true, nVarK, z11, cVar3, gVar3, null, null, cVar2, oVar2, ((i18 << 15) & 1879048192) | (i18 & 14) | 24576 | (i18 & 112) | (i18 & 896) | (i18 & 7168) | 102236160, (i18 >> 18) & 896, 3200);
            x0.c cVar19 = cVar3;
            nVar2 = nVarK;
            gVar4 = gVar3;
            z13 = z11;
            cVar4 = cVar19;
            z14 = z12;
            t0Var3 = t0Var2;
            vVar2 = vVar17;
            oVar5 = oVar110;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y.a(oVar5, vVar2, t0Var3, z14, gVar4, cVar4, nVar2, z13, cVar2, i4, i10);
        }
    }

    public static final void b(x0.o oVar, y.v vVar, x.t0 t0Var, x.e eVar, x0.f fVar, v.n nVar, boolean z2, kg.c cVar, l0.o oVar2, int i4) throws Throwable {
        y.v vVarA;
        v.n nVarK;
        int i10;
        boolean z8;
        x.e eVar2;
        x.t0 t0Var2;
        y.v vVar2;
        x.t0 t0Var3;
        v.n nVar2;
        boolean z10;
        x.e eVar3;
        oVar2.X(-1724297413);
        int i11 = i4 | 13118864 | (oVar2.i(cVar) ? 67108864 : 33554432);
        if ((191739611 & i11) == 38347922 && oVar2.E()) {
            oVar2.Q();
            vVar2 = vVar;
            t0Var3 = t0Var;
            eVar3 = eVar;
            nVar2 = nVar;
            z10 = z2;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                vVarA = y.y.a(oVar2);
                float f10 = 0;
                x.u0 u0Var = new x.u0(f10, f10, f10, f10);
                x.d dVar = x.i.f35174a;
                nVarK = v.i0.k(oVar2);
                i10 = i11 & (-3727473);
                z8 = true;
                eVar2 = dVar;
                t0Var2 = u0Var;
            } else {
                oVar2.Q();
                i10 = i11 & (-3727473);
                vVarA = vVar;
                t0Var2 = t0Var;
                eVar2 = eVar;
                nVarK = nVar;
                z8 = z2;
            }
            oVar2.t();
            t5.a(oVar, vVarA, t0Var2, false, false, nVarK, z8, null, null, fVar, eVar2, cVar, oVar2, 1600902, 6 | ((i10 >> 18) & 896), 896);
            vVar2 = vVarA;
            t0Var3 = t0Var2;
            nVar2 = nVarK;
            z10 = z8;
            eVar3 = eVar2;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y.b(oVar, vVar2, t0Var3, eVar3, fVar, nVar2, z10, cVar, i4);
        }
    }

    public static m5 c(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.20.1") || i4 != 17 || !wf.l.W(new String[]{"0.18.2", "0.19.2"}).contains(str)) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(82266L, "3cf8a4f6c75db8c13c59af3652d6bb1cfb7a8198ef808e498c59c147b1a337e9a82fde77cacb845a2311b12aedb5f8e8cd8725e764c1da27981abb5e008fe924"));
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            if (mapK0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
                arrayList2.add(obj2);
            }
        }
        int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size4 = arrayList2.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj3 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj3;
            a4.a.p(file5, file5, "SHA-512", linkedHashMap, obj3);
        }
        if (mapK0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapK0.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            String str2 = (String) entry.getValue();
            if (linkedHashMap.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    File file6 = (File) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    if (file6.length() == jLongValue && kotlin.jvm.internal.m.a(str3, str2)) {
                        i10++;
                    }
                }
            }
            if (i10 != 1) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        File file7 = new File(file2, "McHostLanClientMethods.jar");
        if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
            return null;
        }
        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 >= 16 ? iJ1 : 16);
        int size5 = arrayList.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj4 = arrayList.get(i15);
            i15++;
            File file8 = (File) obj4;
            a4.a.p(file8, file8, "SHA-256", linkedHashMap2, obj4);
        }
        InputStream resourceAsStream = n5.class.getResourceAsStream("/mchost-compat/lan-client-methods-176.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[65537];
            int i16 = 0;
            while (i16 < 65537 && (i11 = resourceAsStream.read(bArr, i16, 65537 - i16)) >= 0) {
                if (!(i11 > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                i16 += i11;
            }
            if (!(1 <= i16 && i16 < 65537)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new c5(5), 30), "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa")) {
                    throw new IllegalStateException("Check failed.");
                }
                if (linkedHashMap2.isEmpty()) {
                    z8 = true;
                    break;
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    File file9 = (File) entry3.getKey();
                    if (!a4.a.x(file9, file9, "SHA-256", (String) entry3.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (!z8) {
                    throw new IllegalStateException("Check failed.");
                }
                File[] fileArrListFiles2 = file2.listFiles();
                kotlin.jvm.internal.m.c(fileArrListFiles2);
                int i17 = 0;
                for (File file10 : fileArrListFiles2) {
                    if (a4.a.w(file10, file10, "jar")) {
                        i17++;
                    }
                }
                if (i17 == arrayList.size() + 1) {
                    return new m5(arrayList.size());
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(resourceAsStream, th4);
                throw th5;
            }
        }
    }

    public static final void d(File root, xe.g config) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(config, "config");
        zk zkVarValueOf = zk.valueOf(config.J);
        if (zkVarValueOf.a()) {
            File file = new File(root, l.c.n(new StringBuilder("plugins/BentoBox/addons/"), zkVarValueOf.f5464c, "/config.yml"));
            if (!file.isFile() || file.length() >= 2097152) {
                throw new IllegalStateException("World preset configuration is missing.");
            }
            Object objA = hg.l.A(file);
            String gamemode = config.f35963k;
            String difficulty = config.f35964l;
            kotlin.jvm.internal.m.f(gamemode, "gamemode");
            kotlin.jvm.internal.m.f(difficulty, "difficulty");
            if (!wf.l.W(new String[]{"survival", "creative", "adventure", "spectator"}).contains(gamemode)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!wf.l.W(new String[]{"peaceful", "easy", "normal", "hard"}).contains(difficulty)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strF = objA;
            for (Map.Entry entry : wf.z.p0(new vf.g("difficulty", difficulty), new vf.g("default-game-mode", gamemode)).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                sg.i iVar = new sg.i(s.f0.o("(?m)^  ", str, ": [A-Z]+\\r?$"));
                r0.c cVar = new r0.c(sg.i.c(iVar, strF), (byte) 0);
                int i4 = 0;
                while (cVar.hasNext()) {
                    cVar.next();
                    i4++;
                    if (i4 < 0) {
                        th.M();
                        throw null;
                    }
                }
                if (i4 != 1) {
                    throw new IllegalStateException("Unknown world preset game rule format.");
                }
                StringBuilder sbO = com.google.android.recaptcha.internal.a.o("  ", str, ": ");
                Locale ROOT = Locale.ROOT;
                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                String upperCase = str2.toUpperCase(ROOT);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                sbO.append(upperCase);
                strF = iVar.f(strF, sbO.toString());
            }
            if (strF.equals(objA)) {
                return;
            }
            e(file, strF);
        }
    }

    public static final void e(File file, String str) {
        File file2 = new File(file.getParentFile(), file.getName() + ".part");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bytes = str.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                file2.delete();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            file2.delete();
            throw th4;
        }
    }

    public static final String f(String str, String world) throws be {
        kotlin.jvm.internal.m.f(world, "world");
        StringBuilder sb2 = new StringBuilder("(?m)^  world-name: ");
        String strQuote = Pattern.quote(world);
        kotlin.jvm.internal.m.e(strQuote, "quote(...)");
        sb2.append(strQuote);
        sb2.append("\r?$");
        String pattern = sb2.toString();
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(str).find()) {
            throw new IllegalStateException("Unexpected preset world configuration.");
        }
        Pattern patternCompile2 = Pattern.compile("(?ms)^  create-island-on-first-login:\r?\n(.*?)(?=^  [^ #]|\\z)");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(str);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, str);
        if (gVarB == null) {
            throw new be("Automatic island creation is unavailable in this release.", null);
        }
        String strC = gVarB.c();
        Pattern patternCompile3 = Pattern.compile("(?m)^    enable: false\r?$");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        if (!patternCompile3.matcher(strC).find()) {
            throw new IllegalStateException("Check failed.");
        }
        Pattern patternCompile4 = Pattern.compile("(?m)^    enable: false\r?$");
        kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
        String strReplaceAll = patternCompile4.matcher(strC).replaceAll("    enable: true");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile5 = Pattern.compile("(?m)^    delay: [0-9]+\r?$");
        kotlin.jvm.internal.m.e(patternCompile5, "compile(...)");
        String strReplaceAll2 = patternCompile5.matcher(strReplaceAll).replaceAll("    delay: 0");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        pg.g range = gVarB.b();
        kotlin.jvm.internal.m.f(range, "range");
        return sg.k.D0(str, range.f29947a, range.f29948b + 1, strReplaceAll2).toString();
    }

    public static File g(File file, w version) {
        kotlin.jvm.internal.m.f(version, "version");
        return new File(file, version == w.JRE8 ? "lib/rt.jar" : "lib/modules");
    }

    public static b4.v h(Context context) {
        ProviderInfo providerInfo;
        b3.d dVar;
        ApplicationInfo applicationInfo;
        zb.d cVar = Build.VERSION.SDK_INT >= 28 ? new b4.c(4) : new zb.d(4);
        PackageManager packageManager = context.getPackageManager();
        s5.r.e(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            dVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrI = cVar.i(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrI) {
                    arrayList.add(signature.toByteArray());
                }
                dVar = new b3.d(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                dVar = null;
            }
        }
        if (dVar == null) {
            return null;
        }
        return new b4.v(new b4.u(context, dVar));
    }

    public static final vf.h i(Throwable exception) {
        kotlin.jvm.internal.m.f(exception, "exception");
        return new vf.h(exception);
    }

    public static InvocationHandler j() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static e0.b k(e0.b bVar, m2.l lVar, a2.b0 b0Var, m2.b bVar2, f2.h hVar) {
        if (bVar != null && lVar == bVar.f20362a && kotlin.jvm.internal.m.a(b0Var, bVar.f20363b) && bVar2.b() == bVar.f20364c.b() && hVar == bVar.f20365d) {
            return bVar;
        }
        e0.b bVar3 = e0.b.f20361h;
        if (bVar3 != null && lVar == bVar3.f20362a && kotlin.jvm.internal.m.a(b0Var, bVar3.f20363b) && bVar2.b() == bVar3.f20364c.b() && hVar == bVar3.f20365d) {
            return bVar3;
        }
        e0.b bVar4 = new e0.b(lVar, g1.p(b0Var, lVar), bVar2, hVar);
        e0.b.f20361h = bVar4;
        return bVar4;
    }

    public static final h1.f l() {
        h1.f fVar = f4392b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.ChevronRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(10.0f, 6.0f));
        arrayList.add(new h1.n(8.59f, 7.41f));
        arrayList.add(new h1.n(13.17f, 12.0f));
        arrayList.add(new h1.v(-4.58f, 4.59f));
        arrayList.add(new h1.n(10.0f, 18.0f));
        arrayList.add(new h1.v(6.0f, -6.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f4392b = fVarF;
        return fVarF;
    }

    public static final h1.f m() {
        h1.f fVar = f4393c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Groups", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 12.75f);
        gVarG.e(1.63f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.07f, 0.39f, 4.24f, 0.9f);
        gVarG.e(1.08f, 0.48f, 1.76f, 1.56f, 1.76f, 2.73f);
        gVarG.h(18.0f, 18.0f);
        gVarG.f(6.0f);
        gVarG.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.61f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.18f, 0.68f, -2.26f, 1.76f, -2.73f);
        gVarG.d(8.93f, 13.14f, 10.37f, 12.75f, 12.0f, 12.75f);
        gVarG.c();
        gVarG.j(4.0f, 13.0f);
        gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVarG.l(-2.0f, 0.9f, -2.0f, 2.0f);
        gVarG.d(2.0f, 12.1f, 2.9f, 13.0f, 4.0f, 13.0f);
        gVarG.c();
        gVarG.j(5.13f, 14.1f);
        gVarG.d(4.76f, 14.04f, 4.39f, 14.0f, 4.0f, 14.0f);
        gVarG.e(-0.99f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.93f, 0.21f, -2.78f, 0.58f);
        gVarG.d(0.48f, 14.9f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.62f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 16.43f);
        gVarG.n(18.0f);
        gVarG.i(4.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVarG.o(-1.61f);
        gVarG.d(4.5f, 15.56f, 4.73f, 14.78f, 5.13f, 14.1f);
        gVarG.c();
        gVarG.j(20.0f, 13.0f);
        gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVarG.l(-2.0f, 0.9f, -2.0f, 2.0f);
        gVarG.d(18.0f, 12.1f, 18.9f, 13.0f, 20.0f, 13.0f);
        gVarG.c();
        gVarG.j(24.0f, 16.43f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
        gVarG.d(21.93f, 14.21f, 20.99f, 14.0f, 20.0f, 14.0f);
        gVarG.e(-0.39f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.76f, 0.04f, -1.13f, 0.1f);
        gVarG.e(0.4f, 0.68f, 0.63f, 1.46f, 0.63f, 2.29f);
        gVarG.n(18.0f);
        gVarG.i(4.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVarG.n(16.43f);
        gVarG.c();
        gVarG.j(12.0f, 6.0f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f, 1.34f, 3.0f, 3.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        gVarG.l(-3.0f, -1.34f, -3.0f, -3.0f);
        gVarG.d(9.0f, 7.34f, 10.34f, 6.0f, 12.0f, 6.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4393c = fVarB;
        return fVarB;
    }

    public static final h1.f n() {
        h1.f fVar = f4391a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(8.59f, 16.59f));
        arrayList.add(new h1.n(13.17f, 12.0f));
        arrayList.add(new h1.n(8.59f, 7.41f));
        arrayList.add(new h1.n(10.0f, 6.0f));
        arrayList.add(new h1.v(6.0f, 6.0f));
        arrayList.add(new h1.v(-6.0f, 6.0f));
        arrayList.add(new h1.v(-1.41f, -1.41f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f4391a = fVarF;
        return fVarF;
    }

    public static Intent o(Context context, ComponentName componentName) {
        String strP = p(context, componentName);
        if (strP == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strP);
        return p(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String p(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final h1.f q() {
        h1.f fVar = f4394d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.People", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(16.0f, 11.0f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.99f, -1.34f, 2.99f, -3.0f);
        gVarG.k(17.66f, 5.0f, 16.0f, 5.0f);
        gVarG.e(-1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.0f, 1.34f, -3.0f, 3.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.c();
        gVarG.j(8.0f, 11.0f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.99f, -1.34f, 2.99f, -3.0f);
        gVarG.k(9.66f, 5.0f, 8.0f, 5.0f);
        gVarG.d(6.34f, 5.0f, 5.0f, 6.34f, 5.0f, 8.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.c();
        gVarG.j(8.0f, 13.0f);
        gVarG.e(-2.33f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -7.0f, 1.17f, -7.0f, 3.5f);
        gVarG.h(1.0f, 19.0f);
        gVarG.g(14.0f);
        gVarG.o(-2.5f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        gVarG.c();
        gVarG.j(16.0f, 13.0f);
        gVarG.e(-0.29f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.62f, 0.02f, -0.97f, 0.05f);
        gVarG.e(1.16f, 0.84f, 1.97f, 1.97f, 1.97f, 3.45f);
        gVarG.h(17.0f, 19.0f);
        gVarG.g(6.0f);
        gVarG.o(-2.5f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4394d = fVarB;
        return fVarB;
    }

    public static SharedPreferences r(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final h1.f s() {
        h1.f fVar = f4395e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(6.0f, 6.0f));
        arrayList.add(new h1.u(12.0f));
        arrayList.add(new h1.a0(12.0f));
        arrayList.add(new h1.m(6.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f4395e = fVarF;
        return fVarF;
    }

    public static final JSONObject t(JSONArray jSONArray) throws be {
        Object next;
        za zaVar = za.f5422a;
        ArrayList arrayListJ = za.j(jSONArray);
        ArrayList arrayList = new ArrayList();
        int size = arrayListJ.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListJ.get(i4);
            i4++;
            JSONObject jSONObject = (JSONObject) obj;
            if (kotlin.jvm.internal.m.a(jSONObject.optString("version_type"), BuildConfig.BUILD_TYPE) && wf.l.W(new String[]{"listed", "unlisted"}).contains(jSONObject.optString("status", "listed"))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Instant instant = Instant.parse(((JSONObject) next).getString("date_published"));
                do {
                    Object next2 = it.next();
                    Instant instant2 = Instant.parse(((JSONObject) next2).getString("date_published"));
                    if (instant.compareTo(instant2) < 0) {
                        next = next2;
                        instant = instant2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        JSONObject jSONObject2 = (JSONObject) next;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        throw new be("No stable world preset release is available.", null);
    }

    public static List u(File jreHome, w version) {
        kotlin.jvm.internal.m.f(jreHome, "jreHome");
        kotlin.jvm.internal.m.f(version, "version");
        if (version != w.JRE8) {
            return th.F(new File(jreHome, "lib/server"), new File(jreHome, "lib"));
        }
        List listF = th.F("lib/aarch64/jli", "lib/aarch64/server", "lib/aarch64");
        ArrayList arrayList = new ArrayList(wf.n.T(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(new File(jreHome, (String) it.next()));
        }
        return arrayList;
    }

    public static final a4.f v(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return new a4.f(name);
    }

    public static final a4.f w(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return new a4.f(name);
    }

    public static final a4.f x(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return new a4.f(name);
    }

    public static final void y(Object obj) {
        if (obj instanceof vf.h) {
            throw ((vf.h) obj).f34447a;
        }
    }

    public static final void z(File file, ne neVar, String name) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(name, "name");
        if (!file.isFile() || file.length() != neVar.f4441h) {
            throw new IllegalStateException("Incomplete world preset download.");
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    break;
                } else {
                    messageDigest.update(bArr, 0, i4);
                }
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
            if (!sg.r.R(wf.l.N(bArrDigest, "", new oj(2), 30), neVar.f4442i)) {
                throw new IllegalStateException("World preset checksum mismatch.");
            }
            ZipFile zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                rg.g gVar = new rg.g(new rg.h(rg.l.B(new h1.g0(enumerationEntries)), false, new oj(3)));
                long j = 0;
                while (gVar.hasNext()) {
                    ZipEntry zipEntry = (ZipEntry) gVar.next();
                    CRC32 crc32 = new CRC32();
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    try {
                        byte[] bArr2 = new byte[65536];
                        while (true) {
                            int i10 = inputStream.read(bArr2);
                            if (i10 >= 0) {
                                j += (long) i10;
                                if (j > 1073741824) {
                                    throw new IllegalStateException("World addon archive is too large.");
                                }
                                crc32.update(bArr2, 0, i10);
                            }
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                v6.a.e(zipFile, th);
                                throw th2;
                            }
                        }
                        inputStream.close();
                        if (crc32.getValue() != zipEntry.getCrc()) {
                            throw new IllegalStateException("Corrupt world addon archive.");
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(inputStream, th3);
                            throw th4;
                        }
                    }
                }
                ZipEntry entry = zipFile.getEntry("addon.yml");
                if (entry == null) {
                    throw new be("Not a BentoBox world addon.", null);
                }
                long size = entry.getSize();
                if (1 > size || size >= 1048577) {
                    throw new IllegalStateException("Check failed.");
                }
                InputStream inputStream2 = zipFile.getInputStream(entry);
                kotlin.jvm.internal.m.e(inputStream2, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, sg.a.f32172a), 8192);
                try {
                    String strN = androidx.room.p0.n(bufferedReader);
                    bufferedReader.close();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(?m)^name: ");
                    String strQuote = Pattern.quote(name);
                    kotlin.jvm.internal.m.e(strQuote, "quote(...)");
                    sb2.append(strQuote);
                    sb2.append("\r?$");
                    String pattern = sb2.toString();
                    kotlin.jvm.internal.m.f(pattern, "pattern");
                    Pattern patternCompile = Pattern.compile(pattern);
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(strN).find()) {
                        throw new IllegalStateException("Unexpected world addon.");
                    }
                    zipFile.close();
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        v6.a.e(bufferedReader, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                v6.a.e(fileInputStream, th8);
                throw th9;
            }
        }
    }
}
