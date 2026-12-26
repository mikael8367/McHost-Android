package mj;

import aj.d;
import bb.m;
import com.google.android.gms.internal.ads.cm;
import com.google.android.gms.internal.ads.hc;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import nj.e;
import nj.f;
import nj.g;
import nj.h;
import nj.i;
import nj.j;
import nj.k;
import r4.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f28247l = Pattern.compile("[^0-9A-Fa-f]");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f28248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f28249n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jj.b f28250a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f28253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f28254e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oj.a f28257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0 f28258i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f28259k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28251b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28252c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28255f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28256g = -1;
    public boolean j = true;

    static {
        HashMap map = new HashMap();
        f28248m = map;
        HashMap map2 = new HashMap();
        f28249n = map2;
        map.put('0', "\u0000");
        map.put('a', "\u0007");
        map.put('b', "\b");
        map.put('t', "\t");
        map.put('n', "\n");
        map.put('v', "\u000b");
        map.put('f', "\f");
        map.put('r', "\r");
        map.put('e', "\u001b");
        map.put(' ', " ");
        map.put('\"', "\"");
        map.put('\\', "\\");
        map.put('N', "\u0085");
        map.put('_', " ");
        map.put('L', "\u2028");
        map.put('P', "\u2029");
        map2.put('x', 2);
        map2.put('u', 4);
        map2.put('U', 8);
    }

    public b(jj.b bVar, c0 c0Var) {
        if (c0Var == null) {
            throw new NullPointerException("LoaderOptions must be provided.");
        }
        this.f28250a = bVar;
        this.f28253d = new ArrayList(100);
        this.f28257h = new oj.a(10);
        this.f28259k = new LinkedHashMap();
        this.f28258i = c0Var;
        bj.a aVarC = bVar.c();
        b(new i(aVarC, aVarC));
    }

    public final boolean a(int i4) {
        int i10 = this.f28256g;
        if (i10 >= i4) {
            return false;
        }
        this.f28257h.i(Integer.valueOf(i10));
        this.f28256g = i4;
        return true;
    }

    public final void b(k kVar) {
        this.f28254e = kVar;
        this.f28253d.add(kVar);
    }

    public final boolean c(int i4) {
        while (l()) {
            j();
        }
        ArrayList arrayList = this.f28253d;
        return !arrayList.isEmpty() && ((k) arrayList.get(0)).a() == i4;
    }

    public final boolean d(int... iArr) {
        while (l()) {
            j();
        }
        ArrayList arrayList = this.f28253d;
        if (!arrayList.isEmpty()) {
            if (iArr.length == 0) {
                return true;
            }
            int iA = ((k) arrayList.get(0)).a();
            for (int i4 : iArr) {
                if (iA == i4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(char c10) {
        Boolean bool;
        int i4;
        int i10;
        int iMax;
        String str;
        bj.a aVar;
        int i11;
        bj.a aVar2;
        int i12 = 1;
        this.j = true;
        n();
        boolean z2 = c10 == '>';
        StringBuilder sb2 = new StringBuilder();
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        bVar.b(1);
        int iD = bVar.d();
        if (iD == 45 || iD == 43) {
            Boolean bool2 = iD == 43 ? Boolean.TRUE : Boolean.FALSE;
            bVar.b(1);
            int iD2 = bVar.d();
            if (Character.isDigit(iD2)) {
                int i13 = Integer.parseInt(String.valueOf(Character.toChars(iD2)));
                if (i13 == 0) {
                    throw new d("while scanning a block scalar", aVarC, "expected indentation indicator in the range 1-9, but found 0", bVar.c(), null);
                }
                bVar.b(1);
                bool = bool2;
                i4 = i13;
            } else {
                bool = bool2;
                i4 = -1;
            }
        } else {
            if (Character.isDigit(iD)) {
                i4 = Integer.parseInt(String.valueOf(Character.toChars(iD)));
                if (i4 == 0) {
                    throw new d("while scanning a block scalar", aVarC, "expected indentation indicator in the range 1-9, but found 0", bVar.c(), null);
                }
                bVar.b(1);
                int iD3 = bVar.d();
                if (iD3 == 45 || iD3 == 43) {
                    bool = iD3 == 43 ? Boolean.TRUE : Boolean.FALSE;
                    bVar.b(1);
                }
            } else {
                i4 = -1;
            }
            bool = null;
        }
        int iD4 = bVar.d();
        if (a.f28240f.b(iD4)) {
            throw new d("while scanning a block scalar", aVarC, hc.t(iD4, "expected chomping or indentation indicators, but found ", String.valueOf(Character.toChars(iD4)), "(", ")"), bVar.c(), null);
        }
        while (bVar.d() == 32) {
            bVar.b(1);
        }
        e eVarR = bVar.d() == 35 ? r(3) : null;
        int iD5 = bVar.d();
        if (u().isEmpty() && iD5 != 0) {
            throw new d("while scanning a block scalar", aVarC, hc.t(iD5, "expected a comment or a line break, but found ", String.valueOf(Character.toChars(iD5)), "(", ")"), bVar.c(), null);
        }
        int i14 = this.f28256g + 1;
        if (i14 < 1) {
            i14 = 1;
        }
        if (i4 == -1) {
            StringBuilder sb3 = new StringBuilder();
            bj.a aVarC2 = bVar.c();
            int i15 = 0;
            while (true) {
                a aVar3 = a.f28238d;
                i10 = 2;
                int iD6 = bVar.d();
                if (!aVar3.a(iD6) && " \r".indexOf(iD6) == -1) {
                    break;
                }
                if (bVar.d() != 32) {
                    sb3.append(u());
                    aVarC2 = bVar.c();
                } else {
                    bVar.b(1);
                    int i16 = bVar.j;
                    if (i16 > i15) {
                        i15 = i16;
                    }
                }
            }
            Object[] objArr = {sb3.toString(), Integer.valueOf(i15), aVarC2};
            str = (String) objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            aVar = (bj.a) objArr[2];
            iMax = Math.max(i14, iIntValue);
        } else {
            i10 = 2;
            iMax = (i14 + i4) - 1;
            Object[] objArrQ = q(iMax);
            str = (String) objArrQ[0];
            aVar = (bj.a) objArrQ[1];
        }
        String strU = "";
        while (true) {
            if (bVar.j != iMax || bVar.d() == 0) {
                i11 = i12;
                aVar2 = aVar;
            } else {
                sb2.append(str);
                int i17 = " \t".indexOf(bVar.d()) == -1 ? i12 : 0;
                int i18 = 0;
                while (a.f28239e.b(bVar.e(i18))) {
                    i18++;
                }
                sb2.append(bVar.g(i18));
                strU = u();
                Object[] objArrQ2 = q(iMax);
                String str2 = (String) objArrQ2[0];
                bj.a aVar4 = (bj.a) objArrQ2[i12];
                i11 = i12;
                if (bVar.j != iMax || bVar.d() == 0) {
                    aVar2 = aVar4;
                    str = str2;
                } else {
                    if (!z2 || !"\n".equals(strU) || i17 == 0 || " \t".indexOf(bVar.d()) != -1) {
                        sb2.append(strU);
                    } else if (str2.isEmpty()) {
                        sb2.append(' ');
                    }
                    aVar = aVar4;
                    str = str2;
                    i12 = i11;
                }
            }
            if (bool == null || bool.booleanValue()) {
                sb2.append(strU);
            }
            if (bool != null && bool.booleanValue()) {
                sb2.append(str);
            }
            g gVar = new g(sb2.toString(), false, aVarC, aVar2, xi.b.a(Character.valueOf(c10)));
            int i19 = i10;
            k[] kVarArr = new k[i19];
            kVarArr[0] = eVarR;
            kVarArr[i11] = gVar;
            ArrayList arrayList = new ArrayList();
            for (int i20 = 0; i20 < i19; i20++) {
                k kVar = kVarArr[i20];
                if (kVar != null && !(kVar instanceof e)) {
                    arrayList.add(kVar);
                }
            }
            this.f28254e = (k) l.c.d(i11, arrayList);
            this.f28253d.addAll(arrayList);
            return;
        }
    }

    public final void f(boolean z2) {
        z(-1);
        n();
        this.j = false;
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        bVar.b(3);
        bj.a aVarC2 = bVar.c();
        b(z2 ? new nj.c(aVarC, aVarC2, 4) : new nj.c(aVarC, aVarC2, 3));
    }

    public final void g(boolean z2) {
        n();
        this.f28252c--;
        this.j = false;
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        bVar.b(1);
        bj.a aVarC2 = bVar.c();
        b(z2 ? new nj.c(aVarC, aVarC2, 6) : new nj.c(aVarC, aVarC2, 8));
    }

    public final void h(boolean z2) {
        o();
        this.f28252c++;
        this.j = true;
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        bVar.b(1);
        bj.a aVarC2 = bVar.c();
        b(z2 ? new nj.c(aVarC, aVarC2, 7) : new nj.c(aVarC, aVarC2, 9));
    }

    public final void i(char c10) {
        o();
        this.j = false;
        boolean z2 = c10 == '\"';
        StringBuilder sb2 = new StringBuilder();
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        int iD = bVar.d();
        bVar.b(1);
        t(z2, aVarC, sb2);
        while (bVar.d() != iD) {
            int i4 = 0;
            while (" \t".indexOf(bVar.e(i4)) != -1) {
                i4++;
            }
            String strG = bVar.g(i4);
            if (bVar.d() == 0) {
                throw new d("while scanning a quoted scalar", aVarC, "found unexpected end of stream", bVar.c(), null);
            }
            String strU = u();
            if (strU.isEmpty()) {
                sb2.append(strG);
            } else {
                String strS = s(aVarC);
                if (!"\n".equals(strU)) {
                    sb2.append(strU);
                } else if (strS.isEmpty()) {
                    sb2.append(' ');
                }
                sb2.append(strS);
            }
            t(z2, aVarC, sb2);
        }
        bVar.b(1);
        b(new g(sb2.toString(), false, aVarC, bVar.c(), xi.b.a(Character.valueOf(c10))));
    }

    /* JADX WARN: Code duplicated, block: B:311:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:377:0x0727  */
    public final void j() {
        int i4;
        String strW;
        int i10;
        bj.a aVarC;
        ArrayList arrayList;
        k kVar;
        jj.b bVar = this.f28250a;
        int i11 = bVar.f25128h;
        c0 c0Var = this.f28258i;
        if (i11 > c0Var.f31307d) {
            throw new m(l.c.f(c0Var.f31307d, " code points.", new StringBuilder("The incoming YAML document exceeds the limit: ")), 1);
        }
        if (bVar.f25127g == 0 && bVar.d() == 65279) {
            bVar.b(1);
        }
        int i12 = -1;
        boolean z2 = false;
        while (true) {
            int i13 = 2;
            i4 = 35;
            if (z2) {
                break;
            }
            int i14 = bVar.j;
            int i15 = 0;
            while (bVar.e(i15) == 32) {
                i15++;
            }
            if (i15 > 0) {
                bVar.b(i15);
            }
            if (bVar.d() == 35) {
                if (i14 == 0 || ((kVar = this.f28254e) != null && kVar.a() == 4)) {
                    if (i12 != bVar.j) {
                        i12 = -1;
                    }
                    r(i13);
                } else {
                    i12 = bVar.j;
                }
                i13 = 3;
                r(i13);
            }
            if (u().isEmpty()) {
                z2 = true;
            } else if (this.f28252c == 0) {
                this.j = true;
            }
        }
        y();
        z(bVar.j);
        int iD = bVar.d();
        LinkedHashMap linkedHashMap = this.f28259k;
        if (iD == 0) {
            z(-1);
            n();
            this.j = false;
            linkedHashMap.clear();
            bj.a aVarC2 = bVar.c();
            b(new h(aVarC2, aVarC2));
            this.f28251b = true;
            return;
        }
        if (iD == 42) {
            o();
            this.j = false;
            b(p(false));
            return;
        }
        ArrayList arrayList2 = this.f28253d;
        String strV = null;
        if (iD != 58) {
            if (iD == 91) {
                h(false);
                return;
            }
            if (iD == 93) {
                g(false);
                return;
            }
            if (iD == 33) {
                o();
                this.j = false;
                bj.a aVarC3 = bVar.c();
                int iE = bVar.e(1);
                if (iE == 60) {
                    bVar.b(2);
                    strW = w("tag", aVarC3);
                    int iD2 = bVar.d();
                    if (iD2 != 62) {
                        throw new d("while scanning a tag", aVarC3, hc.t(iD2, "expected '>', but found '", String.valueOf(Character.toChars(iD2)), "' (", ")"), bVar.c(), null);
                    }
                    bVar.b(1);
                } else if (a.f28241g.a(iE)) {
                    bVar.b(1);
                    strW = "!";
                } else {
                    int i16 = 1;
                    while (true) {
                        if (!a.f28240f.b(iE)) {
                            bVar.b(1);
                            strV = "!";
                            break;
                        } else if (iE == 33) {
                            strV = v("tag", aVarC3);
                            break;
                        } else {
                            i16++;
                            iE = bVar.e(i16);
                        }
                    }
                    strW = w("tag", aVarC3);
                }
                String str = strV;
                int iD3 = bVar.d();
                if (a.f28240f.b(iD3)) {
                    throw new d("while scanning a tag", aVarC3, hc.t(iD3, "expected ' ', but found '", String.valueOf(Character.toChars(iD3)), "' (", ")"), bVar.c(), null);
                }
                b(new j(new cm(str, strW), aVarC3, bVar.c()));
                return;
            }
            if (iD == 34) {
                i('\"');
                return;
            }
            if (iD != 62) {
                if (iD != 63) {
                    switch (iD) {
                        case 37:
                            if (bVar.j == 0) {
                                z(-1);
                                n();
                                this.j = false;
                                bj.a aVarC4 = bVar.c();
                                bVar.b(1);
                                int iE2 = bVar.e(0);
                                int i17 = 0;
                                while (a.f28243i.a(iE2)) {
                                    i17++;
                                    iE2 = bVar.e(i17);
                                }
                                if (i17 == 0) {
                                    throw new d("while scanning a directive", aVarC4, hc.t(iE2, "expected alphabetic or numeric character, but found ", String.valueOf(Character.toChars(iE2)), "(", ")"), bVar.c(), null);
                                }
                                String strG = bVar.g(i17);
                                int iD4 = bVar.d();
                                if (a.f28240f.b(iD4)) {
                                    throw new d("while scanning a directive", aVarC4, hc.t(iD4, "expected alphabetic or numeric character, but found ", String.valueOf(Character.toChars(iD4)), "(", ")"), bVar.c(), null);
                                }
                                if ("YAML".equals(strG)) {
                                    while (bVar.d() == 32) {
                                        bVar.b(1);
                                    }
                                    Integer numX = x(aVarC4);
                                    int iD5 = bVar.d();
                                    if (iD5 != 46) {
                                        throw new d("while scanning a directive", aVarC4, hc.t(iD5, "expected a digit or '.', but found ", String.valueOf(Character.toChars(iD5)), "(", ")"), bVar.c(), null);
                                    }
                                    bVar.b(1);
                                    Integer numX2 = x(aVarC4);
                                    int iD6 = bVar.d();
                                    i10 = 0;
                                    if (a.f28240f.b(iD6)) {
                                        throw new d("while scanning a directive", aVarC4, hc.t(iD6, "expected a digit or ' ', but found ", String.valueOf(Character.toChars(iD6)), "(", ")"), bVar.c(), null);
                                    }
                                    arrayList = new ArrayList(2);
                                    arrayList.add(numX);
                                    arrayList.add(numX2);
                                    aVarC = bVar.c();
                                } else {
                                    i10 = 0;
                                    if ("TAG".equals(strG)) {
                                        while (bVar.d() == 32) {
                                            bVar.b(1);
                                        }
                                        String strV2 = v("directive", aVarC4);
                                        int iD7 = bVar.d();
                                        if (iD7 != 32) {
                                            throw new d("while scanning a directive", aVarC4, hc.t(iD7, "expected ' ', but found ", String.valueOf(Character.toChars(iD7)), "(", ")"), bVar.c(), null);
                                        }
                                        while (bVar.d() == 32) {
                                            bVar.b(1);
                                        }
                                        String strW2 = w("directive", aVarC4);
                                        int iD8 = bVar.d();
                                        if (a.f28240f.b(iD8)) {
                                            throw new d("while scanning a directive", aVarC4, hc.t(iD8, "expected ' ', but found ", String.valueOf(Character.toChars(iD8)), "(", ")"), bVar.c(), null);
                                        }
                                        ArrayList arrayList3 = new ArrayList(2);
                                        arrayList3.add(strV2);
                                        arrayList3.add(strW2);
                                        aVarC = bVar.c();
                                        arrayList = arrayList3;
                                    } else {
                                        aVarC = bVar.c();
                                        int i18 = 0;
                                        while (a.f28239e.b(bVar.e(i18))) {
                                            i18++;
                                        }
                                        if (i18 > 0) {
                                            bVar.b(i18);
                                        }
                                        arrayList = null;
                                    }
                                }
                                while (bVar.d() == 32) {
                                    bVar.b(1);
                                }
                                if (bVar.d() == 35) {
                                    r(3);
                                }
                                int iD9 = bVar.d();
                                if (u().isEmpty() && iD9 != 0) {
                                    throw new d("while scanning a directive", aVarC4, hc.t(iD9, "expected a comment or a line break, but found ", String.valueOf(Character.toChars(iD9)), "(", ")"), bVar.c(), null);
                                }
                                f fVar = new f(strG, arrayList, aVarC4, aVarC);
                                k[] kVarArr = new k[2];
                                kVarArr[i10] = fVar;
                                kVarArr[1] = null;
                                ArrayList arrayList4 = new ArrayList();
                                for (int i19 = i10; i19 < 2; i19++) {
                                    k kVar2 = kVarArr[i19];
                                    if (kVar2 != null && !(kVar2 instanceof e)) {
                                        arrayList4.add(kVar2);
                                    }
                                }
                                this.f28254e = (k) l.c.d(1, arrayList4);
                                arrayList2.addAll(arrayList4);
                                return;
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                            o();
                            this.j = false;
                            b(p(true));
                            return;
                        case 39:
                            i('\'');
                            return;
                        default:
                            switch (iD) {
                                case 44:
                                    this.j = true;
                                    n();
                                    bj.a aVarC5 = bVar.c();
                                    bVar.b(1);
                                    b(new nj.c(aVarC5, bVar.c(), 5));
                                    return;
                                case 45:
                                    if (bVar.j == 0 && "---".equals(bVar.f(3)) && a.f28241g.a(bVar.e(3))) {
                                        f(true);
                                        return;
                                    }
                                    if (a.f28241g.a(bVar.e(1))) {
                                        if (this.f28252c == 0) {
                                            if (!this.j) {
                                                throw new d(null, null, "sequence entries are not allowed here", bVar.c(), null);
                                            }
                                            if (a(bVar.j)) {
                                                bj.a aVarC6 = bVar.c();
                                                b(new nj.c(aVarC6, aVarC6, 2));
                                            }
                                        }
                                        this.j = true;
                                        n();
                                        bj.a aVarC7 = bVar.c();
                                        bVar.b(1);
                                        b(new nj.d(aVarC7, bVar.c()));
                                        return;
                                    }
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                                    if (bVar.j == 0 && "...".equals(bVar.f(3)) && a.f28241g.a(bVar.e(3))) {
                                        f(false);
                                        return;
                                    }
                                    break;
                                default:
                                    switch (iD) {
                                        case 123:
                                            h(true);
                                            return;
                                        case 124:
                                            if (this.f28252c == 0) {
                                                e('|');
                                                return;
                                            }
                                            break;
                                        case 125:
                                            g(true);
                                            return;
                                    }
                                    break;
                            }
                            break;
                    }
                } else if (this.f28252c != 0 ? true : a.f28241g.a(bVar.e(1))) {
                    if (this.f28252c == 0) {
                        if (!this.j) {
                            throw new d(null, null, "mapping keys are not allowed here", bVar.c(), null);
                        }
                        if (a(bVar.j)) {
                            bj.a aVarC8 = bVar.c();
                            b(new nj.c(aVarC8, aVarC8, 1));
                        }
                    }
                    this.j = this.f28252c == 0;
                    n();
                    bj.a aVarC9 = bVar.c();
                    bVar.b(1);
                    b(new nj.c(aVarC9, bVar.c(), 10));
                    return;
                }
            } else if (this.f28252c == 0) {
                e('>');
                return;
            }
        } else if (this.f28252c != 0 ? true : a.f28241g.a(bVar.e(1))) {
            c cVar = (c) linkedHashMap.remove(Integer.valueOf(this.f28252c));
            if (cVar != null) {
                bj.a aVar = cVar.f28265f;
                int i20 = cVar.f28260a;
                int i21 = i20 - this.f28255f;
                nj.c cVar2 = new nj.c(aVar, aVar, 10);
                if (i21 == arrayList2.size()) {
                    this.f28254e = cVar2;
                }
                arrayList2.add(i21, cVar2);
                if (this.f28252c == 0 && a(cVar.f28264e)) {
                    int i22 = i20 - this.f28255f;
                    nj.c cVar3 = new nj.c(aVar, aVar, 1);
                    if (i22 == arrayList2.size()) {
                        this.f28254e = cVar3;
                    }
                    arrayList2.add(i22, cVar3);
                }
                this.j = false;
            } else {
                int i23 = this.f28252c;
                if (i23 == 0 && !this.j) {
                    throw new d(null, null, "mapping values are not allowed here", bVar.c(), null);
                }
                if (i23 == 0 && a(bVar.j)) {
                    bj.a aVarC10 = bVar.c();
                    b(new nj.c(aVarC10, aVarC10, 1));
                }
                this.j = this.f28252c == 0;
                n();
            }
            bj.a aVarC11 = bVar.c();
            bVar.b(1);
            b(new nj.c(aVarC11, bVar.c(), 11));
            return;
        }
        int iD10 = bVar.d();
        a aVar2 = a.f28241g;
        if (!(!(aVar2.a(iD10) || "-?:,[]{}#&*!|>'\"%@`".indexOf(iD10) != -1) || (aVar2.b(bVar.e(1)) && (iD10 == 45 || (this.f28252c == 0 && "?:".indexOf(iD10) != -1))))) {
            String strValueOf = String.valueOf(Character.toChars(iD));
            HashMap map = f28248m;
            for (Character ch2 : map.keySet()) {
                if (((String) map.get(ch2)).equals(strValueOf)) {
                    strValueOf = "\\" + ch2;
                    if (iD == 9) {
                        strValueOf = l.c.y(strValueOf, "(TAB)");
                    }
                    throw new d("while scanning for the next token", null, l.c.j("found character '", strValueOf, "' that cannot start any token. (Do not use ", strValueOf, " for indentation)"), bVar.c(), null);
                }
            }
            if (iD == 9) {
                strValueOf = l.c.y(strValueOf, "(TAB)");
            }
            throw new d("while scanning for the next token", null, l.c.j("found character '", strValueOf, "' that cannot start any token. (Do not use ", strValueOf, " for indentation)"), bVar.c(), null);
        }
        o();
        this.j = false;
        StringBuilder sb2 = new StringBuilder();
        bj.a aVarC12 = bVar.c();
        int i24 = this.f28256g + 1;
        String strG2 = "";
        bj.a aVarC13 = aVarC12;
        while (bVar.d() != i4) {
            int i25 = 0;
            while (true) {
                int iE3 = bVar.e(i25);
                a aVar3 = a.f28241g;
                if (!aVar3.a(iE3)) {
                    if (iE3 == 58) {
                        int iE4 = bVar.e(i25 + 1);
                        if (!(aVar3.a(iE4) || (this.f28252c != 0 ? ",[]{}" : "").indexOf(iE4) != -1)) {
                            if (this.f28252c != 0 || ",?[]{}".indexOf(iE3) == -1) {
                                i25++;
                            }
                        }
                    } else {
                        if (this.f28252c != 0) {
                        }
                        i25++;
                    }
                }
            }
            if (i25 != 0) {
                this.j = false;
                sb2.append(strG2);
                sb2.append(bVar.g(i25));
                aVarC13 = bVar.c();
                int i26 = 0;
                while (true) {
                    if (bVar.e(i26) == 32 || bVar.e(i26) == 9) {
                        i26++;
                    } else {
                        strG2 = bVar.g(i26);
                        String strU = u();
                        if (!strU.isEmpty()) {
                            this.j = true;
                            String strF = bVar.f(3);
                            if (!"---".equals(strF) && (!"...".equals(strF) || !a.f28241g.a(bVar.e(3)))) {
                                StringBuilder sb3 = new StringBuilder();
                                while (true) {
                                    if (bVar.d() == 32) {
                                        bVar.b(1);
                                    } else {
                                        String strU2 = u();
                                        if (!strU2.isEmpty()) {
                                            sb3.append(strU2);
                                            String strF2 = bVar.f(3);
                                            if ("---".equals(strF2) || ("...".equals(strF2) && a.f28241g.a(bVar.e(3)))) {
                                            }
                                        } else if ("\n".equals(strU)) {
                                            strG2 = sb3.length() == 0 ? " " : sb3.toString();
                                        } else {
                                            strG2 = strU + ((Object) sb3);
                                        }
                                    }
                                }
                            }
                            strG2 = "";
                        }
                        if (!strG2.isEmpty()) {
                            i4 = 35;
                            if (bVar.d() == 35 || (this.f28252c == 0 && bVar.j < i24)) {
                            }
                        }
                    }
                }
            }
            b(new g(sb2.toString(), true, aVarC12, aVarC13, xi.b.PLAIN));
        }
        b(new g(sb2.toString(), true, aVarC12, aVarC13, xi.b.PLAIN));
    }

    public final k k() {
        this.f28255f++;
        return (k) this.f28253d.remove(0);
    }

    public final boolean l() {
        if (this.f28251b) {
            return false;
        }
        if (this.f28253d.isEmpty()) {
            return true;
        }
        y();
        LinkedHashMap linkedHashMap = this.f28259k;
        return (!linkedHashMap.isEmpty() ? ((c) linkedHashMap.values().iterator().next()).f28260a : -1) == this.f28255f;
    }

    public final k m() {
        while (l()) {
            j();
        }
        return (k) this.f28253d.get(0);
    }

    public final void n() {
        c cVar = (c) this.f28259k.remove(Integer.valueOf(this.f28252c));
        if (cVar != null && cVar.f28261b) {
            throw new d("while scanning a simple key", cVar.f28265f, "could not find expected ':'", this.f28250a.c(), null);
        }
    }

    public final void o() {
        int i4 = this.f28252c;
        jj.b bVar = this.f28250a;
        boolean z2 = i4 == 0 && this.f28256g == bVar.j;
        boolean z8 = this.j;
        if (!z8 && z2) {
            throw new m("A simple key is required only if it is the first token in the current line", 1);
        }
        if (z8) {
            n();
            this.f28259k.put(Integer.valueOf(this.f28252c), new c(this.f28253d.size() + this.f28255f, z2, bVar.f25127g, bVar.f25129i, bVar.j, bVar.c()));
        }
    }

    public final k p(boolean z2) {
        a aVar;
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        String str = bVar.d() == 42 ? "alias" : "anchor";
        boolean z8 = true;
        bVar.b(1);
        int iE = bVar.e(0);
        int i4 = 0;
        while (true) {
            aVar = a.f28241g;
            if (aVar.a(iE) || ":,[]{}/.*&".indexOf(iE) != -1) {
                break;
            }
            i4++;
            iE = bVar.e(i4);
        }
        if (i4 == 0) {
            throw new d("while scanning an ".concat(str), aVarC, hc.t(iE, "unexpected character found ", String.valueOf(Character.toChars(iE)), "(", ")"), bVar.c(), null);
        }
        String strG = bVar.g(i4);
        int iD = bVar.d();
        if (!aVar.a(iD) && "?:,]}%@`".indexOf(iD) == -1) {
            z8 = false;
        }
        if (!z8) {
            throw new d("while scanning an ".concat(str), aVarC, hc.t(iD, "unexpected character found ", String.valueOf(Character.toChars(iD)), "(", ")"), bVar.c(), null);
        }
        bj.a aVarC2 = bVar.c();
        return z2 ? new nj.b(strG, aVarC, aVarC2) : new nj.a(strG, aVarC, aVarC2);
    }

    public final Object[] q(int i4) {
        StringBuilder sb2 = new StringBuilder();
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        for (int i10 = bVar.j; i10 < i4 && bVar.d() == 32; i10++) {
            bVar.b(1);
        }
        while (true) {
            String strU = u();
            if (strU.isEmpty()) {
                return new Object[]{sb2.toString(), aVarC};
            }
            sb2.append(strU);
            aVarC = bVar.c();
            for (int i11 = bVar.j; i11 < i4 && bVar.d() == 32; i11++) {
                bVar.b(1);
            }
        }
    }

    public final e r(int i4) {
        jj.b bVar = this.f28250a;
        bj.a aVarC = bVar.c();
        bVar.b(1);
        int i10 = 0;
        while (a.f28239e.b(bVar.e(i10))) {
            i10++;
        }
        return new e(i4, bVar.g(i10), aVarC, bVar.c());
    }

    public final String s(bj.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            jj.b bVar = this.f28250a;
            String strF = bVar.f(3);
            if (("---".equals(strF) || "...".equals(strF)) && a.f28241g.a(bVar.e(3))) {
                throw new d("while scanning a quoted scalar", aVar, "found unexpected document separator", bVar.c(), null);
            }
            while (" \t".indexOf(bVar.d()) != -1) {
                bVar.b(1);
            }
            String strU = u();
            if (strU.isEmpty()) {
                return sb2.toString();
            }
            sb2.append(strU);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x011d A[SYNTHETIC] */
    public final void t(boolean z2, bj.a aVar, StringBuilder sb2) {
        jj.b bVar;
        char c10;
        Character chValueOf;
        HashMap map;
        int iIntValue;
        String strF;
        while (true) {
            int i4 = 0;
            while (true) {
                a aVar2 = a.f28241g;
                bVar = this.f28250a;
                int iE = bVar.e(i4);
                if (aVar2.a(iE) || "'\"\\".indexOf(iE) != -1) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 != 0) {
                sb2.append(bVar.g(i4));
            }
            int iD = bVar.d();
            if (!z2 && iD == 39 && bVar.e(1) == 39) {
                sb2.append('\'');
                bVar.b(2);
            } else if ((z2 && iD == 39) || (!z2 && "\"\\".indexOf(iD) != -1)) {
                sb2.appendCodePoint(iD);
                bVar.b(1);
            } else {
                if (!z2 || iD != 92) {
                    return;
                }
                bVar.b(1);
                int iD2 = bVar.d();
                if (Character.isSupplementaryCodePoint(iD2)) {
                    if (!Character.isSupplementaryCodePoint(iD2)) {
                        c10 = (char) iD2;
                        chValueOf = Character.valueOf(c10);
                        map = f28249n;
                        if (map.containsKey(chValueOf)) {
                            iIntValue = ((Integer) map.get(Character.valueOf(c10))).intValue();
                            bVar.b(1);
                            strF = bVar.f(iIntValue);
                            if (!f28247l.matcher(strF).find()) {
                                throw new d("while scanning a double-quoted scalar", aVar, "expected escape sequence of " + iIntValue + " hexadecimal numbers, but found: " + strF, bVar.c(), null);
                            }
                            sb2.appendCodePoint(Integer.parseInt(strF, 16));
                            bVar.b(iIntValue);
                        }
                    }
                    if (!u().isEmpty()) {
                        throw new d("while scanning a double-quoted scalar", aVar, hc.t(iD2, "found unknown escape character ", String.valueOf(Character.toChars(iD2)), "(", ")"), bVar.c(), null);
                    }
                    sb2.append(s(aVar));
                } else {
                    char c11 = (char) iD2;
                    Character chValueOf2 = Character.valueOf(c11);
                    HashMap map2 = f28248m;
                    if (map2.containsKey(chValueOf2)) {
                        sb2.append((String) map2.get(Character.valueOf(c11)));
                        bVar.b(1);
                    } else {
                        if (!Character.isSupplementaryCodePoint(iD2)) {
                            c10 = (char) iD2;
                            chValueOf = Character.valueOf(c10);
                            map = f28249n;
                            if (map.containsKey(chValueOf)) {
                                iIntValue = ((Integer) map.get(Character.valueOf(c10))).intValue();
                                bVar.b(1);
                                strF = bVar.f(iIntValue);
                                if (!f28247l.matcher(strF).find()) {
                                    throw new d("while scanning a double-quoted scalar", aVar, "expected escape sequence of " + iIntValue + " hexadecimal numbers, but found: " + strF, bVar.c(), null);
                                }
                                try {
                                    sb2.appendCodePoint(Integer.parseInt(strF, 16));
                                    bVar.b(iIntValue);
                                } catch (IllegalArgumentException unused) {
                                    throw new d("while scanning a double-quoted scalar", aVar, "found unknown escape character ".concat(strF), bVar.c(), null);
                                }
                            }
                        }
                        if (!u().isEmpty()) {
                            throw new d("while scanning a double-quoted scalar", aVar, hc.t(iD2, "found unknown escape character ", String.valueOf(Character.toChars(iD2)), "(", ")"), bVar.c(), null);
                        }
                        sb2.append(s(aVar));
                    }
                }
            }
        }
    }

    public final String u() {
        jj.b bVar = this.f28250a;
        int iD = bVar.d();
        if (iD != 13 && iD != 10 && iD != 133) {
            if (iD != 8232 && iD != 8233) {
                return "";
            }
            bVar.b(1);
            return String.valueOf(Character.toChars(iD));
        }
        if (iD == 13 && 10 == bVar.e(1)) {
            bVar.b(2);
            return "\n";
        }
        bVar.b(1);
        return "\n";
    }

    public final String v(String str, bj.a aVar) {
        jj.b bVar = this.f28250a;
        int iD = bVar.d();
        if (iD != 33) {
            throw new d("while scanning a ".concat(str), aVar, hc.t(iD, "expected '!', but found ", String.valueOf(Character.toChars(iD)), "(", ")"), bVar.c(), null);
        }
        int i4 = 1;
        int iE = bVar.e(1);
        if (iE != 32) {
            int i10 = 1;
            while (a.f28243i.a(iE)) {
                i10++;
                iE = bVar.e(i10);
            }
            if (iE != 33) {
                bVar.b(i10);
                throw new d("while scanning a ".concat(str), aVar, hc.t(iE, "expected '!', but found ", String.valueOf(Character.toChars(iE)), "(", ")"), bVar.c(), null);
            }
            i4 = 1 + i10;
        }
        return bVar.g(i4);
    }

    public final String w(String str, bj.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        jj.b bVar = this.f28250a;
        int iE = bVar.e(0);
        int i4 = 0;
        while (a.f28242h.a(iE)) {
            if (iE == 37) {
                sb2.append(bVar.g(i4));
                int i10 = 1;
                while (bVar.e(i10 * 3) == 37) {
                    i10++;
                }
                bj.a aVarC = bVar.c();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
                while (bVar.d() == 37) {
                    bVar.b(1);
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(bVar.f(2), 16));
                        bVar.b(2);
                    } catch (NumberFormatException unused) {
                        int iD = bVar.d();
                        String strValueOf = String.valueOf(Character.toChars(iD));
                        int iE2 = bVar.e(1);
                        String strValueOf2 = String.valueOf(Character.toChars(iE2));
                        throw new d("while scanning a ".concat(str), aVar, "expected URI escape sequence of 2 hexadecimal numbers, but found " + strValueOf + "(" + iD + ") and " + strValueOf2 + "(" + iE2 + ")", bVar.c(), null);
                    }
                }
                byteBufferAllocate.flip();
                try {
                    sb2.append(oj.c.f28845a.decode(byteBufferAllocate).toString());
                    i4 = 0;
                } catch (CharacterCodingException e10) {
                    throw new d("while scanning a ".concat(str), aVar, "expected URI in UTF-8: " + e10.getMessage(), aVarC, null);
                }
            } else {
                i4++;
            }
            iE = bVar.e(i4);
        }
        if (i4 != 0) {
            sb2.append(bVar.g(i4));
        }
        if (sb2.length() != 0) {
            return sb2.toString();
        }
        throw new d("while scanning a ".concat(str), aVar, hc.t(iE, "expected URI, but found ", String.valueOf(Character.toChars(iE)), "(", ")"), bVar.c(), null);
    }

    public final Integer x(bj.a aVar) {
        jj.b bVar = this.f28250a;
        int iD = bVar.d();
        if (!Character.isDigit(iD)) {
            throw new d("while scanning a directive", aVar, hc.t(iD, "expected a digit, but found ", String.valueOf(Character.toChars(iD)), "(", ")"), bVar.c(), null);
        }
        int i4 = 0;
        while (Character.isDigit(bVar.e(i4))) {
            i4++;
        }
        String strG = bVar.g(i4);
        if (i4 <= 3) {
            return Integer.valueOf(Integer.parseInt(strG));
        }
        throw new d("while scanning a YAML directive", aVar, "found a number which cannot represent a valid version: ".concat(strG), bVar.c(), null);
    }

    public final void y() {
        LinkedHashMap linkedHashMap = this.f28259k;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i4 = cVar.f28263d;
            jj.b bVar = this.f28250a;
            if (i4 != bVar.f25129i || bVar.f25127g - cVar.f28262c > 1024) {
                if (cVar.f28261b) {
                    throw new d("while scanning a simple key", cVar.f28265f, "could not find expected ':'", bVar.c(), null);
                }
                it.remove();
            }
        }
    }

    public final void z(int i4) {
        if (this.f28252c != 0) {
            return;
        }
        while (this.f28256g > i4) {
            bj.a aVarC = this.f28250a.c();
            this.f28256g = ((Integer) this.f28257h.h()).intValue();
            b(new nj.c(aVarC, aVarC, 0));
        }
    }
}
