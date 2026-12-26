package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends u2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f17561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final vh f17562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f17563h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Level f17565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f17566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vh f17567e;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(wg.f17767a, mh.f17467a, nh.f17499a)));
        f17561f = setUnmodifiableSet;
        vh vhVar = new vh(qg.a(setUnmodifiableSet));
        f17562g = vhVar;
        f17563h = new o(Level.ALL, setUnmodifiableSet, vhVar);
    }

    public /* synthetic */ q(String str, Level level, Set set, vh vhVar) {
        super(str);
        this.f17564b = h.c(str);
        this.f17565c = level;
        this.f17566d = set;
        this.f17567e = vhVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x0240  */
    /* JADX WARN: Code duplicated, block: B:141:0x024c  */
    /* JADX WARN: Code duplicated, block: B:146:0x026b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x027a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0284  */
    /* JADX WARN: Code duplicated, block: B:157:0x0287  */
    /* JADX WARN: Code duplicated, block: B:163:0x0291  */
    /* JADX WARN: Code duplicated, block: B:168:0x029b  */
    /* JADX WARN: Code duplicated, block: B:170:0x029f  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:197:0x0301  */
    /* JADX WARN: Code duplicated, block: B:199:0x0313  */
    /* JADX WARN: Code duplicated, block: B:202:0x0320  */
    /* JADX WARN: Code duplicated, block: B:205:0x033f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0343  */
    /* JADX WARN: Code duplicated, block: B:208:0x0347  */
    /* JADX WARN: Code duplicated, block: B:209:0x034d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0377  */
    /* JADX WARN: Code duplicated, block: B:219:0x0382  */
    /* JADX WARN: Code duplicated, block: B:221:0x038a A[LOOP:4: B:138:0x0242->B:221:0x038a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x03a2 A[LOOP:2: B:99:0x019d->B:228:0x03a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:235:0x03da  */
    /* JADX WARN: Code duplicated, block: B:255:0x0434  */
    /* JADX WARN: Code duplicated, block: B:257:0x043b  */
    /* JADX WARN: Code duplicated, block: B:259:0x0442  */
    /* JADX WARN: Code duplicated, block: B:261:0x044c  */
    /* JADX WARN: Code duplicated, block: B:262:0x044f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0452  */
    /* JADX WARN: Code duplicated, block: B:266:0x0456  */
    /* JADX WARN: Code duplicated, block: B:269:0x0475  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:291:0x04be  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:295:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0396 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x01f7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121 A[LOOP:1: B:63:0x00fd->B:69:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0140  */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0175  */
    /* JADX WARN: Code duplicated, block: B:92:0x017b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0196  */
    public static void m(tg tgVar, String str, Level level, Set set, vh vhVar) {
        c yhVar;
        StringBuilder sb2;
        ah ahVar;
        g gVar;
        c cVar;
        Level level2;
        boolean z2;
        Object[] objArr;
        StringBuilder sb3;
        qh qhVar;
        b4.t tVar;
        boolean z8;
        String str2;
        Object[] objArr2;
        String str3;
        StringBuilder sb4;
        b0 b0Var;
        String str4;
        int iG;
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Level level3;
        int i16;
        char cCharAt;
        int i17;
        char c10;
        c cVar2;
        int i18;
        int i19;
        char cCharAt2;
        int i20;
        boolean z10;
        int i21;
        int i22;
        ph phVar;
        int i23;
        char cCharAt3;
        StringBuilder sb5;
        String str5;
        String str6;
        int i24;
        ph phVar2;
        int i25;
        char cCharAt4;
        char c11;
        int i26;
        oh ohVar;
        int i27;
        int i28;
        x xVar;
        androidx.datastore.preferences.protobuf.j yVar;
        int i29;
        Object[] objArr3;
        int i30;
        Object obj;
        int i31;
        int i32;
        boolean z11;
        int i33;
        int i34;
        String string;
        h hVarC = tgVar.c();
        Level level4 = tgVar.f17664a;
        Boolean bool = (Boolean) hVarC.j(nh.f17499a);
        if (bool == null || !bool.booleanValue()) {
            ((i) d.f17102a).getClass();
            h hVarC2 = n.f17468b.c();
            h hVarC3 = tgVar.c();
            int iA = hVarC3.a();
            if (iA == 0) {
                yhVar = c.f17071a;
            } else {
                yhVar = iA <= 28 ? new yh(hVarC2, hVarC3) : new zh(hVarC2, hVarC3);
            }
            boolean z12 = level4.intValue() < level.intValue();
            if (z12) {
                sb2 = new StringBuilder();
                ahVar = tgVar.f17667d;
                if (ahVar != null) {
                    throw new IllegalStateException("cannot request log site information prior to postProcess()");
                }
                if (qg.e(2, ahVar, sb2)) {
                    sb2.append(" ");
                }
                if (z12) {
                    gVar = tgVar.f17669f;
                    if (gVar != null) {
                        if (gVar != null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z8) {
                            throw new IllegalStateException("cannot get arguments unless a template context exists");
                        }
                        objArr2 = tgVar.f17670g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            throw new IllegalStateException("cannot get arguments before calling log()");
                        }
                        tVar = new b4.t(gVar, objArr2, sb2);
                        sb4 = (StringBuilder) tVar.f1990g;
                        g gVar2 = (g) tVar.f1988e;
                        b0Var = gVar2.f17202a;
                        str4 = gVar2.f17203b;
                        b0Var.getClass();
                        iG = c0.g(0, str4);
                        i4 = -1;
                        i10 = 0;
                        while (true) {
                            i11 = 3;
                            if (iG < 0) {
                                cVar = yhVar;
                                level2 = level4;
                                StringBuilder sb6 = sb2;
                                String str7 = str2;
                                String str8 = str3;
                                i12 = tVar.f1985b;
                                if (((i12 + 1) & i12) == 0) {
                                }
                                throw new bb.m(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i12))), 10);
                            }
                            i13 = iG + 1;
                            i14 = i13;
                            i15 = 0;
                            while (true) {
                                level3 = level4;
                                if (i14 >= str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                i16 = i14 + 1;
                                cCharAt = str4.charAt(i14);
                                i17 = i14;
                                c10 = (char) (cCharAt - '0');
                                cVar2 = yhVar;
                                if (c10 < '\n') {
                                    i34 = (i15 * 10) + c10;
                                    if (i34 >= 1000000) {
                                        throw bb.m.a("index too large", iG, i16, str4);
                                    }
                                    i15 = i34;
                                    i14 = i16;
                                    level4 = level3;
                                    yhVar = cVar2;
                                }
                            }
                            if (cCharAt != '$') {
                                i18 = -1;
                                if (cCharAt != '<') {
                                    i4 = i10;
                                    i10++;
                                } else {
                                    if (i4 == -1) {
                                        throw bb.m.a("invalid relative parameter", iG, i16, str4);
                                    }
                                    if (i16 == str4.length()) {
                                        throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                    }
                                    str4.charAt(i16);
                                    i13 = i16;
                                    i16 = i17 + 2;
                                }
                            } else {
                                if (i17 - i13 == 0) {
                                    throw bb.m.a("missing index", iG, i16, str4);
                                }
                                if (str4.charAt(i13) == '0') {
                                    throw bb.m.a("index has leading zero", iG, i16, str4);
                                }
                                i33 = i15 - 1;
                                if (i16 == str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                str4.charAt(i16);
                                i13 = i16;
                                i4 = i33;
                                i18 = -1;
                                i16 = i17 + 2;
                            }
                            i19 = i16 + i18;
                            while (true) {
                                if (i19 >= str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                if (((char) ((str4.charAt(i19) & (-33)) - 65)) < 26) {
                                    break;
                                }
                                i19++;
                                i11 = 3;
                            }
                            cCharAt2 = str4.charAt(i19);
                            i20 = cCharAt2 & ' ';
                            if (i20 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            ph phVar3 = ph.f17557e;
                            if (i13 == i19) {
                                if (true != z10) {
                                    i21 = 0;
                                } else {
                                    i21 = 128;
                                }
                                while (true) {
                                    if (i13 == i19) {
                                        i22 = i20;
                                        phVar = new ph(i21, -1, -1);
                                        sb5 = sb2;
                                        str5 = str2;
                                        str6 = str3;
                                        break;
                                    }
                                    i23 = i13 + 1;
                                    i22 = i20;
                                    cCharAt3 = str4.charAt(i13);
                                    sb5 = sb2;
                                    str5 = str2;
                                    if (cCharAt3 >= ' ') {
                                    }
                                    str6 = str3;
                                    if (cCharAt3 > '9') {
                                        throw bb.m.b("invalid flag", i13, str4);
                                    }
                                    i24 = cCharAt3 - '0';
                                    while (true) {
                                        if (i23 == i19) {
                                            phVar2 = new ph(i21, i24, -1);
                                            break;
                                        }
                                        i25 = i23 + 1;
                                        cCharAt4 = str4.charAt(i23);
                                        if (cCharAt4 == '.') {
                                            phVar2 = new ph(i21, i24, ph.e(i25, i19, str4));
                                            break;
                                        }
                                        c11 = (char) (cCharAt4 - '0');
                                        if (c11 >= '\n') {
                                            throw bb.m.b("invalid width character", i23, str4);
                                        }
                                        i24 = (i24 * 10) + c11;
                                        if (i24 > 999999) {
                                            throw bb.m.a("width too large", i13, i19, str4);
                                        }
                                        i23 = i25;
                                        i11 = 3;
                                    }
                                    phVar = phVar2;
                                    break;
                                    i21 |= i26;
                                    i13 = i23;
                                    str3 = str6;
                                    i20 = i22;
                                    sb2 = sb5;
                                    str2 = str5;
                                }
                            } else {
                                if (true != z10) {
                                    i21 = 0;
                                } else {
                                    i21 = 128;
                                }
                                while (true) {
                                    if (i13 == i19) {
                                        i22 = i20;
                                        phVar = new ph(i21, -1, -1);
                                        sb5 = sb2;
                                        str5 = str2;
                                        str6 = str3;
                                        break;
                                    }
                                    i23 = i13 + 1;
                                    i22 = i20;
                                    cCharAt3 = str4.charAt(i13);
                                    sb5 = sb2;
                                    str5 = str2;
                                    if (cCharAt3 >= ' ') {
                                    }
                                    str6 = str3;
                                    if (cCharAt3 > '9') {
                                        throw bb.m.b("invalid flag", i13, str4);
                                    }
                                    i24 = cCharAt3 - '0';
                                    while (true) {
                                        if (i23 == i19) {
                                            phVar2 = new ph(i21, i24, -1);
                                            break;
                                        }
                                        i25 = i23 + 1;
                                        cCharAt4 = str4.charAt(i23);
                                        if (cCharAt4 == '.') {
                                            phVar2 = new ph(i21, i24, ph.e(i25, i19, str4));
                                            break;
                                        }
                                        c11 = (char) (cCharAt4 - '0');
                                        if (c11 >= '\n') {
                                            throw bb.m.b("invalid width character", i23, str4);
                                        }
                                        i24 = (i24 * 10) + c11;
                                        if (i24 > 999999) {
                                            throw bb.m.a("width too large", i13, i19, str4);
                                        }
                                        i23 = i25;
                                        i11 = 3;
                                    }
                                    phVar = phVar2;
                                    break;
                                    i21 |= i26;
                                    i13 = i23;
                                    str3 = str6;
                                    i20 = i22;
                                    sb2 = sb5;
                                    str2 = str5;
                                }
                            }
                            ohVar = oh.f17528f[(cCharAt2 | ' ') - 97];
                            if (i22 == 0) {
                                ohVar = null;
                            }
                            i27 = i19 + 1;
                            if (ohVar != null) {
                                phVar.getClass();
                                i31 = ohVar.f17531c;
                                i32 = ohVar.f17530b;
                                if (i32 == 1) {
                                    z11 = true;
                                } else {
                                    if (i32 != 2) {
                                    }
                                    z11 = false;
                                }
                                if (phVar.b(i31, z11)) {
                                    throw bb.m.a("invalid format specifier", iG, i27, str4);
                                }
                                if (i4 < 10) {
                                    Map map = z.f17838d;
                                    if (phVar.a()) {
                                        androidx.datastore.preferences.protobuf.j[] jVarArr = (z[]) z.f17838d.get(ohVar);
                                        za.b(jVarArr, "default parameter");
                                        yVar = jVarArr[i4];
                                    } else {
                                        yVar = new z(i4, ohVar, phVar);
                                    }
                                } else {
                                    yVar = new z(i4, ohVar, phVar);
                                }
                            } else if (cCharAt2 != 't') {
                                if (!phVar.b(160, false)) {
                                    throw bb.m.a("invalid format specification", iG, i27, str4);
                                }
                                i28 = i19 + 2;
                                if (i28 > str4.length()) {
                                    throw bb.m.b("truncated format specifier", iG, str4);
                                }
                                xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                if (xVar == null) {
                                    throw bb.m.b("illegal date/time conversion", i27, str4);
                                }
                                yVar = new y(phVar, i4, xVar);
                                i27 = i28;
                            } else {
                                if (!phVar.b(160, false)) {
                                    throw bb.m.a("invalid format specification", iG, i27, str4);
                                }
                                i28 = i19 + 2;
                                if (i28 > str4.length()) {
                                    throw bb.m.b("truncated format specifier", iG, str4);
                                }
                                xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                if (xVar == null) {
                                    throw bb.m.b("illegal date/time conversion", i27, str4);
                                }
                                yVar = new y(phVar, i4, xVar);
                                i27 = i28;
                            }
                            i29 = yVar.f1317a;
                            if (i29 < 32) {
                                tVar.f1985b |= 1 << i29;
                            }
                            tVar.f1986c = Math.max(tVar.f1986c, i29);
                            b0Var.f(tVar.f1987d, iG, str4, sb4);
                            objArr3 = (Object[]) tVar.f1989f;
                            i30 = yVar.f1317a;
                            if (i30 < objArr3.length) {
                                obj = objArr3[i30];
                                if (obj != null) {
                                    yVar.z(tVar, obj);
                                } else {
                                    sb4.append("null");
                                }
                            } else {
                                sb4.append("[ERROR: MISSING LOG ARGUMENT]");
                            }
                            tVar.f1987d = i27;
                            iG = c0.g(i27, str4);
                            str3 = str6;
                            level4 = level3;
                            yhVar = cVar2;
                            sb2 = sb5;
                            str2 = str5;
                        }
                    } else {
                        cVar = yhVar;
                        level2 = level4;
                        if (gVar == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            throw new IllegalStateException("cannot get literal argument if a template context exists");
                        }
                        objArr = tgVar.f17670g;
                        if (objArr == null) {
                            throw new IllegalStateException("cannot get literal argument before calling log()");
                        }
                        sb3 = sb2;
                        sb3.append(rh.a(objArr[0]));
                    }
                    int i35 = f.f17163a;
                    qhVar = new qh(sb3);
                    cVar.a(vhVar, qhVar);
                    if (qhVar.f17592b) {
                        sb3.append(" ]");
                    }
                } else {
                    gVar = tgVar.f17669f;
                    if (gVar != null) {
                        if (gVar != null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z8) {
                            throw new IllegalStateException("cannot get arguments unless a template context exists");
                        }
                        objArr2 = tgVar.f17670g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            throw new IllegalStateException("cannot get arguments before calling log()");
                        }
                        tVar = new b4.t(gVar, objArr2, sb2);
                        sb4 = (StringBuilder) tVar.f1990g;
                        g gVar3 = (g) tVar.f1988e;
                        b0Var = gVar3.f17202a;
                        str4 = gVar3.f17203b;
                        b0Var.getClass();
                        iG = c0.g(0, str4);
                        i4 = -1;
                        i10 = 0;
                        while (true) {
                            i11 = 3;
                            if (iG < 0) {
                                cVar = yhVar;
                                level2 = level4;
                                StringBuilder sb7 = sb2;
                                String str9 = str2;
                                String str10 = str3;
                                i12 = tVar.f1985b;
                                if (((i12 + 1) & i12) == 0) {
                                }
                                throw new bb.m(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i12))), 10);
                            }
                            i13 = iG + 1;
                            i14 = i13;
                            i15 = 0;
                            while (true) {
                                level3 = level4;
                                if (i14 >= str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                i16 = i14 + 1;
                                cCharAt = str4.charAt(i14);
                                i17 = i14;
                                c10 = (char) (cCharAt - '0');
                                cVar2 = yhVar;
                                if (c10 < '\n') {
                                    i34 = (i15 * 10) + c10;
                                    if (i34 >= 1000000) {
                                        throw bb.m.a("index too large", iG, i16, str4);
                                    }
                                    i15 = i34;
                                    i14 = i16;
                                    level4 = level3;
                                    yhVar = cVar2;
                                }
                            }
                            if (cCharAt != '$') {
                                i18 = -1;
                                if (cCharAt != '<') {
                                    i4 = i10;
                                    i10++;
                                } else {
                                    if (i4 == -1) {
                                        throw bb.m.a("invalid relative parameter", iG, i16, str4);
                                    }
                                    if (i16 == str4.length()) {
                                        throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                    }
                                    str4.charAt(i16);
                                    i13 = i16;
                                    i16 = i17 + 2;
                                }
                            } else {
                                if (i17 - i13 == 0) {
                                    throw bb.m.a("missing index", iG, i16, str4);
                                }
                                if (str4.charAt(i13) == '0') {
                                    throw bb.m.a("index has leading zero", iG, i16, str4);
                                }
                                i33 = i15 - 1;
                                if (i16 == str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                str4.charAt(i16);
                                i13 = i16;
                                i4 = i33;
                                i18 = -1;
                                i16 = i17 + 2;
                            }
                            i19 = i16 + i18;
                            while (true) {
                                if (i19 >= str4.length()) {
                                    throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                }
                                if (((char) ((str4.charAt(i19) & (-33)) - 65)) < 26) {
                                    break;
                                }
                                i19++;
                                i11 = 3;
                            }
                            cCharAt2 = str4.charAt(i19);
                            i20 = cCharAt2 & ' ';
                            if (i20 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            ph phVar4 = ph.f17557e;
                            if (i13 == i19) {
                                if (true != z10) {
                                    i21 = 0;
                                } else {
                                    i21 = 128;
                                }
                                while (true) {
                                    if (i13 == i19) {
                                        i22 = i20;
                                        phVar = new ph(i21, -1, -1);
                                        sb5 = sb2;
                                        str5 = str2;
                                        str6 = str3;
                                        break;
                                    }
                                    i23 = i13 + 1;
                                    i22 = i20;
                                    cCharAt3 = str4.charAt(i13);
                                    sb5 = sb2;
                                    str5 = str2;
                                    if (cCharAt3 >= ' ') {
                                    }
                                    str6 = str3;
                                    if (cCharAt3 > '9') {
                                        throw bb.m.b("invalid flag", i13, str4);
                                    }
                                    i24 = cCharAt3 - '0';
                                    while (true) {
                                        if (i23 == i19) {
                                            phVar2 = new ph(i21, i24, -1);
                                            break;
                                        }
                                        i25 = i23 + 1;
                                        cCharAt4 = str4.charAt(i23);
                                        if (cCharAt4 == '.') {
                                            phVar2 = new ph(i21, i24, ph.e(i25, i19, str4));
                                            break;
                                        }
                                        c11 = (char) (cCharAt4 - '0');
                                        if (c11 >= '\n') {
                                            throw bb.m.b("invalid width character", i23, str4);
                                        }
                                        i24 = (i24 * 10) + c11;
                                        if (i24 > 999999) {
                                            throw bb.m.a("width too large", i13, i19, str4);
                                        }
                                        i23 = i25;
                                        i11 = 3;
                                    }
                                    phVar = phVar2;
                                    break;
                                    i21 |= i26;
                                    i13 = i23;
                                    str3 = str6;
                                    i20 = i22;
                                    sb2 = sb5;
                                    str2 = str5;
                                }
                            } else {
                                if (true != z10) {
                                    i21 = 0;
                                } else {
                                    i21 = 128;
                                }
                                while (true) {
                                    if (i13 == i19) {
                                        i22 = i20;
                                        phVar = new ph(i21, -1, -1);
                                        sb5 = sb2;
                                        str5 = str2;
                                        str6 = str3;
                                        break;
                                    }
                                    i23 = i13 + 1;
                                    i22 = i20;
                                    cCharAt3 = str4.charAt(i13);
                                    sb5 = sb2;
                                    str5 = str2;
                                    if (cCharAt3 >= ' ') {
                                    }
                                    str6 = str3;
                                    if (cCharAt3 > '9') {
                                        throw bb.m.b("invalid flag", i13, str4);
                                    }
                                    i24 = cCharAt3 - '0';
                                    while (true) {
                                        if (i23 == i19) {
                                            phVar2 = new ph(i21, i24, -1);
                                            break;
                                        }
                                        i25 = i23 + 1;
                                        cCharAt4 = str4.charAt(i23);
                                        if (cCharAt4 == '.') {
                                            phVar2 = new ph(i21, i24, ph.e(i25, i19, str4));
                                            break;
                                        }
                                        c11 = (char) (cCharAt4 - '0');
                                        if (c11 >= '\n') {
                                            throw bb.m.b("invalid width character", i23, str4);
                                        }
                                        i24 = (i24 * 10) + c11;
                                        if (i24 > 999999) {
                                            throw bb.m.a("width too large", i13, i19, str4);
                                        }
                                        i23 = i25;
                                        i11 = 3;
                                    }
                                    phVar = phVar2;
                                    break;
                                    i21 |= i26;
                                    i13 = i23;
                                    str3 = str6;
                                    i20 = i22;
                                    sb2 = sb5;
                                    str2 = str5;
                                }
                            }
                            ohVar = oh.f17528f[(cCharAt2 | ' ') - 97];
                            if (i22 == 0) {
                                ohVar = null;
                            }
                            i27 = i19 + 1;
                            if (ohVar != null) {
                                phVar.getClass();
                                i31 = ohVar.f17531c;
                                i32 = ohVar.f17530b;
                                if (i32 == 1) {
                                    z11 = true;
                                } else {
                                    if (i32 != 2) {
                                    }
                                    z11 = false;
                                }
                                if (phVar.b(i31, z11)) {
                                    throw bb.m.a("invalid format specifier", iG, i27, str4);
                                }
                                if (i4 < 10) {
                                    Map map2 = z.f17838d;
                                    if (phVar.a()) {
                                        androidx.datastore.preferences.protobuf.j[] jVarArr2 = (z[]) z.f17838d.get(ohVar);
                                        za.b(jVarArr2, "default parameter");
                                        yVar = jVarArr2[i4];
                                    } else {
                                        yVar = new z(i4, ohVar, phVar);
                                    }
                                } else {
                                    yVar = new z(i4, ohVar, phVar);
                                }
                            } else if (cCharAt2 != 't') {
                                if (!phVar.b(160, false)) {
                                    throw bb.m.a("invalid format specification", iG, i27, str4);
                                }
                                i28 = i19 + 2;
                                if (i28 > str4.length()) {
                                    throw bb.m.b("truncated format specifier", iG, str4);
                                }
                                xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                if (xVar == null) {
                                    throw bb.m.b("illegal date/time conversion", i27, str4);
                                }
                                yVar = new y(phVar, i4, xVar);
                                i27 = i28;
                            } else {
                                if (!phVar.b(160, false)) {
                                    throw bb.m.a("invalid format specification", iG, i27, str4);
                                }
                                i28 = i19 + 2;
                                if (i28 > str4.length()) {
                                    throw bb.m.b("truncated format specifier", iG, str4);
                                }
                                xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                if (xVar == null) {
                                    throw bb.m.b("illegal date/time conversion", i27, str4);
                                }
                                yVar = new y(phVar, i4, xVar);
                                i27 = i28;
                            }
                            i29 = yVar.f1317a;
                            if (i29 < 32) {
                                tVar.f1985b |= 1 << i29;
                            }
                            tVar.f1986c = Math.max(tVar.f1986c, i29);
                            b0Var.f(tVar.f1987d, iG, str4, sb4);
                            objArr3 = (Object[]) tVar.f1989f;
                            i30 = yVar.f1317a;
                            if (i30 < objArr3.length) {
                                obj = objArr3[i30];
                                if (obj != null) {
                                    yVar.z(tVar, obj);
                                } else {
                                    sb4.append("null");
                                }
                            } else {
                                sb4.append("[ERROR: MISSING LOG ARGUMENT]");
                            }
                            tVar.f1987d = i27;
                            iG = c0.g(i27, str4);
                            str3 = str6;
                            level4 = level3;
                            yhVar = cVar2;
                            sb2 = sb5;
                            str2 = str5;
                        }
                    } else {
                        cVar = yhVar;
                        level2 = level4;
                        if (gVar == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            throw new IllegalStateException("cannot get literal argument if a template context exists");
                        }
                        objArr = tgVar.f17670g;
                        if (objArr == null) {
                            throw new IllegalStateException("cannot get literal argument before calling log()");
                        }
                        sb3 = sb2;
                        sb3.append(rh.a(objArr[0]));
                    }
                    int i36 = f.f17163a;
                    qhVar = new qh(sb3);
                    cVar.a(vhVar, qhVar);
                    if (qhVar.f17592b) {
                        sb3.append(" ]");
                    }
                }
                string = sb3.toString();
            } else {
                int i37 = f.f17163a;
                if (tgVar.f17669f == null && yhVar.b() <= set.size() && set.containsAll(yhVar.c())) {
                    if (!(tgVar.f17669f == null)) {
                        throw new IllegalStateException("cannot get literal argument if a template context exists");
                    }
                    Object[] objArr4 = tgVar.f17670g;
                    if (objArr4 == null) {
                        throw new IllegalStateException("cannot get literal argument before calling log()");
                    }
                    string = rh.a(objArr4[0]);
                    level2 = level4;
                } else {
                    sb2 = new StringBuilder();
                    ahVar = tgVar.f17667d;
                    if (ahVar != null) {
                        throw new IllegalStateException("cannot request log site information prior to postProcess()");
                    }
                    if (qg.e(2, ahVar, sb2)) {
                        sb2.append(" ");
                    }
                    if (z12 || tgVar.f17669f == null) {
                        gVar = tgVar.f17669f;
                        if (gVar != null) {
                            if (gVar != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            str2 = "cannot get arguments unless a template context exists";
                            if (!z8) {
                                throw new IllegalStateException("cannot get arguments unless a template context exists");
                            }
                            objArr2 = tgVar.f17670g;
                            str3 = "cannot get arguments before calling log()";
                            if (objArr2 == null) {
                                throw new IllegalStateException("cannot get arguments before calling log()");
                            }
                            tVar = new b4.t(gVar, objArr2, sb2);
                            sb4 = (StringBuilder) tVar.f1990g;
                            g gVar4 = (g) tVar.f1988e;
                            b0Var = gVar4.f17202a;
                            str4 = gVar4.f17203b;
                            b0Var.getClass();
                            iG = c0.g(0, str4);
                            i4 = -1;
                            i10 = 0;
                            while (true) {
                                i11 = 3;
                                if (iG < 0) {
                                    cVar = yhVar;
                                    level2 = level4;
                                    StringBuilder sb8 = sb2;
                                    String str11 = str2;
                                    String str12 = str3;
                                    i12 = tVar.f1985b;
                                    if (((i12 + 1) & i12) == 0 || (tVar.f1986c > 31 && i12 != -1)) {
                                        throw new bb.m(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i12))), 10);
                                    }
                                    b0Var.f(tVar.f1987d, str4.length(), str4, sb4);
                                    if (!(tgVar.f17669f != null)) {
                                        throw new IllegalStateException(str11);
                                    }
                                    Object[] objArr5 = tgVar.f17670g;
                                    if (objArr5 == null) {
                                        throw new IllegalStateException(str12);
                                    }
                                    if (objArr5.length > tVar.f1986c + 1) {
                                        sb4.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                                    }
                                    sb3 = sb8;
                                    break;
                                }
                                i13 = iG + 1;
                                i14 = i13;
                                i15 = 0;
                                while (true) {
                                    level3 = level4;
                                    if (i14 >= str4.length()) {
                                        throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                    }
                                    i16 = i14 + 1;
                                    cCharAt = str4.charAt(i14);
                                    i17 = i14;
                                    c10 = (char) (cCharAt - '0');
                                    cVar2 = yhVar;
                                    if (c10 < '\n') {
                                        i34 = (i15 * 10) + c10;
                                        if (i34 >= 1000000) {
                                            throw bb.m.a("index too large", iG, i16, str4);
                                        }
                                        i15 = i34;
                                        i14 = i16;
                                        level4 = level3;
                                        yhVar = cVar2;
                                    }
                                }
                                if (cCharAt != '$') {
                                    i18 = -1;
                                    if (cCharAt != '<') {
                                        i4 = i10;
                                        i10++;
                                    } else {
                                        if (i4 == -1) {
                                            throw bb.m.a("invalid relative parameter", iG, i16, str4);
                                        }
                                        if (i16 == str4.length()) {
                                            throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                        }
                                        str4.charAt(i16);
                                        i13 = i16;
                                        i16 = i17 + 2;
                                    }
                                } else {
                                    if (i17 - i13 == 0) {
                                        throw bb.m.a("missing index", iG, i16, str4);
                                    }
                                    if (str4.charAt(i13) == '0') {
                                        throw bb.m.a("index has leading zero", iG, i16, str4);
                                    }
                                    i33 = i15 - 1;
                                    if (i16 == str4.length()) {
                                        throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                    }
                                    str4.charAt(i16);
                                    i13 = i16;
                                    i4 = i33;
                                    i18 = -1;
                                    i16 = i17 + 2;
                                }
                                i19 = i16 + i18;
                                while (true) {
                                    if (i19 >= str4.length()) {
                                        throw new bb.m(bb.m.c("unterminated parameter", iG, -1, str4), 10);
                                    }
                                    if (((char) ((str4.charAt(i19) & (-33)) - 65)) < 26) {
                                        break;
                                    }
                                    i19++;
                                    i11 = 3;
                                }
                                cCharAt2 = str4.charAt(i19);
                                i20 = cCharAt2 & ' ';
                                if (i20 == 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                ph phVar5 = ph.f17557e;
                                if (i13 == i19 || z10) {
                                    if (true != z10) {
                                        i21 = 0;
                                    } else {
                                        i21 = 128;
                                    }
                                    while (true) {
                                        if (i13 == i19) {
                                            i22 = i20;
                                            phVar = new ph(i21, -1, -1);
                                        } else {
                                            i23 = i13 + 1;
                                            i22 = i20;
                                            cCharAt3 = str4.charAt(i13);
                                            sb5 = sb2;
                                            str5 = str2;
                                            if (cCharAt3 >= ' ' || cCharAt3 > '0') {
                                                str6 = str3;
                                                if (cCharAt3 > '9') {
                                                    throw bb.m.b("invalid flag", i13, str4);
                                                }
                                                i24 = cCharAt3 - '0';
                                                while (true) {
                                                    if (i23 == i19) {
                                                        phVar2 = new ph(i21, i24, -1);
                                                        break;
                                                    }
                                                    i25 = i23 + 1;
                                                    cCharAt4 = str4.charAt(i23);
                                                    if (cCharAt4 == '.') {
                                                        phVar2 = new ph(i21, i24, ph.e(i25, i19, str4));
                                                        break;
                                                    }
                                                    c11 = (char) (cCharAt4 - '0');
                                                    if (c11 >= '\n') {
                                                        throw bb.m.b("invalid width character", i23, str4);
                                                    }
                                                    i24 = (i24 * 10) + c11;
                                                    if (i24 > 999999) {
                                                        throw bb.m.a("width too large", i13, i19, str4);
                                                    }
                                                    i23 = i25;
                                                    i11 = 3;
                                                }
                                                phVar = phVar2;
                                                break;
                                            }
                                            str6 = str3;
                                            int i38 = ((int) ((ph.f17556d >>> ((cCharAt3 - ' ') * 3)) & 7)) - 1;
                                            if (i38 < 0) {
                                                if (cCharAt3 != '.') {
                                                    throw bb.m.b("invalid flag", i13, str4);
                                                }
                                                phVar = new ph(i21, -1, ph.e(i23, i19, str4));
                                                break;
                                            }
                                            i26 = 1 << i38;
                                            if ((i21 & i26) != 0) {
                                                throw bb.m.b("repeated flag", i13, str4);
                                            }
                                            i21 |= i26;
                                            i13 = i23;
                                            str3 = str6;
                                            i20 = i22;
                                            sb2 = sb5;
                                            str2 = str5;
                                        }
                                    }
                                    ohVar = oh.f17528f[(cCharAt2 | ' ') - 97];
                                    if (i22 == 0 && (ohVar == null || (ohVar.f17531c & 128) == 0)) {
                                        ohVar = null;
                                    }
                                    i27 = i19 + 1;
                                    if (ohVar != null) {
                                        phVar.getClass();
                                        i31 = ohVar.f17531c;
                                        i32 = ohVar.f17530b;
                                        if (i32 == 1) {
                                            z11 = true;
                                        } else if (i32 != 2 || i32 == i11 || i32 == 4) {
                                            z11 = false;
                                        } else {
                                            if (i32 != 5) {
                                                throw null;
                                            }
                                            z11 = true;
                                        }
                                        if (phVar.b(i31, z11)) {
                                            throw bb.m.a("invalid format specifier", iG, i27, str4);
                                        }
                                        if (i4 < 10) {
                                            Map map3 = z.f17838d;
                                            if (phVar.a()) {
                                                androidx.datastore.preferences.protobuf.j[] jVarArr3 = (z[]) z.f17838d.get(ohVar);
                                                za.b(jVarArr3, "default parameter");
                                                yVar = jVarArr3[i4];
                                            } else {
                                                yVar = new z(i4, ohVar, phVar);
                                            }
                                        } else {
                                            yVar = new z(i4, ohVar, phVar);
                                        }
                                    } else if (cCharAt2 != 't' || cCharAt2 == 'T') {
                                        if (!phVar.b(160, false)) {
                                            throw bb.m.a("invalid format specification", iG, i27, str4);
                                        }
                                        i28 = i19 + 2;
                                        if (i28 > str4.length()) {
                                            throw bb.m.b("truncated format specifier", iG, str4);
                                        }
                                        xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                        if (xVar == null) {
                                            throw bb.m.b("illegal date/time conversion", i27, str4);
                                        }
                                        yVar = new y(phVar, i4, xVar);
                                        i27 = i28;
                                    } else {
                                        if (cCharAt2 != 'h' && cCharAt2 != 'H') {
                                            throw bb.m.a("invalid format specification", iG, i27, str4);
                                        }
                                        if (!phVar.b(160, false)) {
                                            throw bb.m.a("invalid format specification", iG, i27, str4);
                                        }
                                        yVar = new a0(phVar, i4);
                                    }
                                    i29 = yVar.f1317a;
                                    if (i29 < 32) {
                                        tVar.f1985b |= 1 << i29;
                                    }
                                    tVar.f1986c = Math.max(tVar.f1986c, i29);
                                    b0Var.f(tVar.f1987d, iG, str4, sb4);
                                    objArr3 = (Object[]) tVar.f1989f;
                                    i30 = yVar.f1317a;
                                    if (i30 < objArr3.length) {
                                        obj = objArr3[i30];
                                        if (obj != null) {
                                            yVar.z(tVar, obj);
                                        } else {
                                            sb4.append("null");
                                        }
                                    } else {
                                        sb4.append("[ERROR: MISSING LOG ARGUMENT]");
                                    }
                                    tVar.f1987d = i27;
                                    iG = c0.g(i27, str4);
                                    str3 = str6;
                                    level4 = level3;
                                    yhVar = cVar2;
                                    sb2 = sb5;
                                    str2 = str5;
                                } else {
                                    phVar = ph.f17557e;
                                    i22 = i20;
                                }
                                sb5 = sb2;
                                str5 = str2;
                                str6 = str3;
                                ohVar = oh.f17528f[(cCharAt2 | ' ') - 97];
                                if (i22 == 0) {
                                    ohVar = null;
                                }
                                i27 = i19 + 1;
                                if (ohVar != null) {
                                    phVar.getClass();
                                    i31 = ohVar.f17531c;
                                    i32 = ohVar.f17530b;
                                    if (i32 == 1) {
                                        z11 = true;
                                    } else {
                                        if (i32 != 2) {
                                        }
                                        z11 = false;
                                    }
                                    if (phVar.b(i31, z11)) {
                                        throw bb.m.a("invalid format specifier", iG, i27, str4);
                                    }
                                    if (i4 < 10) {
                                        Map map4 = z.f17838d;
                                        if (phVar.a()) {
                                            androidx.datastore.preferences.protobuf.j[] jVarArr4 = (z[]) z.f17838d.get(ohVar);
                                            za.b(jVarArr4, "default parameter");
                                            yVar = jVarArr4[i4];
                                        } else {
                                            yVar = new z(i4, ohVar, phVar);
                                        }
                                    } else {
                                        yVar = new z(i4, ohVar, phVar);
                                    }
                                } else if (cCharAt2 != 't') {
                                    if (!phVar.b(160, false)) {
                                        throw bb.m.a("invalid format specification", iG, i27, str4);
                                    }
                                    i28 = i19 + 2;
                                    if (i28 > str4.length()) {
                                        throw bb.m.b("truncated format specifier", iG, str4);
                                    }
                                    xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                    if (xVar == null) {
                                        throw bb.m.b("illegal date/time conversion", i27, str4);
                                    }
                                    yVar = new y(phVar, i4, xVar);
                                    i27 = i28;
                                } else {
                                    if (!phVar.b(160, false)) {
                                        throw bb.m.a("invalid format specification", iG, i27, str4);
                                    }
                                    i28 = i19 + 2;
                                    if (i28 > str4.length()) {
                                        throw bb.m.b("truncated format specifier", iG, str4);
                                    }
                                    xVar = (x) x.f17776b.get(Character.valueOf(str4.charAt(i27)));
                                    if (xVar == null) {
                                        throw bb.m.b("illegal date/time conversion", i27, str4);
                                    }
                                    yVar = new y(phVar, i4, xVar);
                                    i27 = i28;
                                }
                                i29 = yVar.f1317a;
                                if (i29 < 32) {
                                    tVar.f1985b |= 1 << i29;
                                }
                                tVar.f1986c = Math.max(tVar.f1986c, i29);
                                b0Var.f(tVar.f1987d, iG, str4, sb4);
                                objArr3 = (Object[]) tVar.f1989f;
                                i30 = yVar.f1317a;
                                if (i30 < objArr3.length) {
                                    obj = objArr3[i30];
                                    if (obj != null) {
                                        yVar.z(tVar, obj);
                                    } else {
                                        sb4.append("null");
                                    }
                                } else {
                                    sb4.append("[ERROR: MISSING LOG ARGUMENT]");
                                }
                                tVar.f1987d = i27;
                                iG = c0.g(i27, str4);
                                str3 = str6;
                                level4 = level3;
                                yhVar = cVar2;
                                sb2 = sb5;
                                str2 = str5;
                            }
                        } else {
                            cVar = yhVar;
                            level2 = level4;
                            if (gVar == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                throw new IllegalStateException("cannot get literal argument if a template context exists");
                            }
                            objArr = tgVar.f17670g;
                            if (objArr == null) {
                                throw new IllegalStateException("cannot get literal argument before calling log()");
                            }
                            sb3 = sb2;
                            sb3.append(rh.a(objArr[0]));
                        }
                        int i39 = f.f17163a;
                        qhVar = new qh(sb3);
                        cVar.a(vhVar, qhVar);
                        if (qhVar.f17592b) {
                            sb3.append(" ]");
                        }
                    } else {
                        sb2.append("(REDACTED) ");
                        sb2.append(tgVar.f17669f.f17203b);
                        level2 = level4;
                        sb3 = sb2;
                    }
                    string = sb3.toString();
                }
            }
            Throwable th2 = (Throwable) tgVar.c().j(wg.f17767a);
            int iF = h.f(level2);
            if (iF == 2) {
                Log.v(str, string, th2);
                return;
            }
            if (iF == 3) {
                Log.d(str, string, th2);
                return;
            }
            if (iF == 4) {
                Log.i(str, string, th2);
            } else if (iF != 5) {
                Log.e(str, string, th2);
            } else {
                Log.w(str, string, th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final boolean e(Level level) {
        int iF = h.f(level);
        return Log.isLoggable(this.f17564b, iF) || Log.isLoggable("all", iF);
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void f(tg tgVar) {
        m(tgVar, this.f17564b, this.f17565c, this.f17566d, this.f17567e);
    }
}
