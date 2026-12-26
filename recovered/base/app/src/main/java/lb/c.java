package lb;

import android.util.Base64;
import android.util.JsonReader;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kb.a0;
import kb.a1;
import kb.a2;
import kb.b0;
import kb.b1;
import kb.b2;
import kb.c0;
import kb.c1;
import kb.c2;
import kb.d0;
import kb.d1;
import kb.d2;
import kb.e;
import kb.e0;
import kb.e1;
import kb.e2;
import kb.f;
import kb.f0;
import kb.f1;
import kb.f2;
import kb.g;
import kb.g0;
import kb.g1;
import kb.g2;
import kb.h;
import kb.h0;
import kb.h1;
import kb.h2;
import kb.i;
import kb.i0;
import kb.i2;
import kb.j;
import kb.j0;
import kb.j1;
import kb.j2;
import kb.k;
import kb.k0;
import kb.k1;
import kb.k2;
import kb.l;
import kb.l0;
import kb.l1;
import kb.l2;
import kb.m;
import kb.m0;
import kb.m1;
import kb.m2;
import kb.n;
import kb.n0;
import kb.n1;
import kb.n2;
import kb.o;
import kb.o0;
import kb.o1;
import kb.o2;
import kb.p;
import kb.p0;
import kb.p2;
import kb.q;
import kb.q0;
import kb.q2;
import kb.r;
import kb.r0;
import kb.r2;
import kb.s;
import kb.s0;
import kb.s2;
import kb.t;
import kb.t0;
import kb.t1;
import kb.t2;
import kb.u;
import kb.u1;
import kb.u2;
import kb.v;
import kb.v0;
import kb.v1;
import kb.w;
import kb.w0;
import kb.w1;
import kb.x;
import kb.x0;
import kb.x1;
import kb.y;
import kb.y0;
import kb.y1;
import kb.z;
import kb.z0;
import kb.z1;
import wb.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oj.a f26604a;

    static {
        d dVar = new d();
        kb.d dVar2 = kb.d.f25584a;
        dVar.a(u2.class, dVar2);
        dVar.a(d0.class, dVar2);
        l lVar = l.f25697a;
        dVar.a(t2.class, lVar);
        dVar.a(n0.class, lVar);
        i iVar = i.f25663a;
        dVar.a(b2.class, iVar);
        dVar.a(o0.class, iVar);
        j jVar = j.f25678a;
        dVar.a(a2.class, jVar);
        dVar.a(p0.class, jVar);
        b0 b0Var = b0.f25556a;
        dVar.a(s2.class, b0Var);
        dVar.a(o1.class, b0Var);
        a0 a0Var = a0.f25534a;
        dVar.a(r2.class, a0Var);
        dVar.a(n1.class, a0Var);
        k kVar = k.f25685a;
        dVar.a(c2.class, kVar);
        dVar.a(r0.class, kVar);
        v vVar = v.f25858a;
        dVar.a(q2.class, vVar);
        dVar.a(t0.class, vVar);
        m mVar = m.f25711a;
        dVar.a(k2.class, mVar);
        dVar.a(v0.class, mVar);
        o oVar = o.f25756a;
        dVar.a(i2.class, oVar);
        dVar.a(w0.class, oVar);
        r rVar = r.f25798a;
        dVar.a(h2.class, rVar);
        dVar.a(a1.class, rVar);
        s sVar = s.f25817a;
        dVar.a(g2.class, sVar);
        dVar.a(c1.class, sVar);
        p pVar = p.f25770a;
        dVar.a(e2.class, pVar);
        dVar.a(y0.class, pVar);
        kb.b bVar = kb.b.f25547a;
        dVar.a(u1.class, bVar);
        dVar.a(f0.class, bVar);
        kb.a aVar = kb.a.f25530a;
        dVar.a(t1.class, aVar);
        dVar.a(g0.class, aVar);
        g gVar = g.f25647a;
        dVar.a(z1.class, gVar);
        dVar.a(k0.class, gVar);
        h hVar = h.f25658a;
        dVar.a(y1.class, hVar);
        dVar.a(l0.class, hVar);
        q qVar = q.f25779a;
        dVar.a(f2.class, qVar);
        dVar.a(z0.class, qVar);
        n nVar = n.f25736a;
        dVar.a(d2.class, nVar);
        dVar.a(x0.class, nVar);
        kb.c cVar = kb.c.f25564a;
        dVar.a(v1.class, cVar);
        dVar.a(h0.class, cVar);
        t tVar = t.f25831a;
        dVar.a(j2.class, tVar);
        dVar.a(e1.class, tVar);
        u uVar = u.f25842a;
        dVar.a(l2.class, uVar);
        dVar.a(g1.class, uVar);
        w wVar = w.f25872a;
        dVar.a(m2.class, wVar);
        dVar.a(h1.class, wVar);
        z zVar = z.f25897a;
        dVar.a(p2.class, zVar);
        dVar.a(l1.class, zVar);
        x xVar = x.f25880a;
        dVar.a(o2.class, xVar);
        dVar.a(j1.class, xVar);
        y yVar = y.f25889a;
        dVar.a(n2.class, yVar);
        dVar.a(k1.class, yVar);
        e eVar = e.f25612a;
        dVar.a(x1.class, eVar);
        dVar.a(i0.class, eVar);
        f fVar = f.f25628a;
        dVar.a(w1.class, fVar);
        dVar.a(j0.class, fVar);
        dVar.f34877d = true;
        f26604a = new oj.a(dVar, 15);
    }

    public static c1 a(JsonReader jsonReader) throws IOException {
        b1 b1Var = new b1();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    b1Var.f25561d = jsonReader.nextLong();
                    b1Var.f25563f = (byte) (b1Var.f25563f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    b1Var.f25559b = strNextString;
                    break;
                    break;
                case "pc":
                    b1Var.f25558a = jsonReader.nextLong();
                    b1Var.f25563f = (byte) (b1Var.f25563f | 1);
                    break;
                case "file":
                    b1Var.f25560c = jsonReader.nextString();
                    break;
                case "importance":
                    b1Var.f25562e = jsonReader.nextInt();
                    b1Var.f25563f = (byte) (b1Var.f25563f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b1Var.a();
    }

    public static h0 b(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null key");
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    throw new NullPointerException("Null value");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new h0(strNextString, strNextString2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" key");
        }
        if (strNextString2 == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    public static f0 c(JsonReader jsonReader) throws IOException {
        e0 e0Var = new e0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    e0Var.f25623i = d(jsonReader, new a6.o(27));
                    break;
                case "pid":
                    e0Var.f25615a = jsonReader.nextInt();
                    e0Var.j = (byte) (e0Var.j | 1);
                    break;
                case "pss":
                    e0Var.f25619e = jsonReader.nextLong();
                    e0Var.j = (byte) (e0Var.j | 8);
                    break;
                case "rss":
                    e0Var.f25620f = jsonReader.nextLong();
                    e0Var.j = (byte) (e0Var.j | 16);
                    break;
                case "timestamp":
                    e0Var.f25621g = jsonReader.nextLong();
                    e0Var.j = (byte) (e0Var.j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    e0Var.f25616b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    e0Var.f25617c = jsonReader.nextInt();
                    e0Var.j = (byte) (e0Var.j | 2);
                    break;
                case "traceFile":
                    e0Var.f25622h = jsonReader.nextString();
                    break;
                case "importance":
                    e0Var.f25618d = jsonReader.nextInt();
                    e0Var.j = (byte) (e0Var.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return e0Var.a();
    }

    public static List d(JsonReader jsonReader, b bVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(bVar.c(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01af  */
    /* JADX WARN: Code duplicated, block: B:161:0x0262  */
    /* JADX WARN: Code duplicated, block: B:245:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public static t0 e(JsonReader jsonReader) throws IOException {
        s0 s0Var = new s0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            int i4 = 0;
            int i10 = 1;
            switch (strNextName) {
                case "device":
                    f1 f1Var = new f1();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                f1Var.f25640a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                f1Var.f25641b = jsonReader.nextInt();
                                f1Var.f25646g = (byte) (f1Var.f25646g | 1);
                                break;
                            case "orientation":
                                f1Var.f25643d = jsonReader.nextInt();
                                f1Var.f25646g = (byte) (f1Var.f25646g | 4);
                                break;
                            case "diskUsed":
                                f1Var.f25645f = jsonReader.nextLong();
                                f1Var.f25646g = (byte) (f1Var.f25646g | 16);
                                break;
                            case "ramUsed":
                                f1Var.f25644e = jsonReader.nextLong();
                                f1Var.f25646g = (byte) (f1Var.f25646g | 8);
                                break;
                            case "proximityOn":
                                f1Var.f25642c = jsonReader.nextBoolean();
                                f1Var.f25646g = (byte) (f1Var.f25646g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    s0Var.f25826d = f1Var.a();
                    break;
                case "rollouts":
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            List listD = d(jsonReader, new a6.o(29));
                            if (listD == null) {
                                throw new NullPointerException("Null rolloutAssignments");
                            }
                            list = listD;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        throw new IllegalStateException("Missing required properties: rolloutAssignments");
                    }
                    s0Var.f25828f = new l1(list);
                    break;
                    break;
                case "app":
                    jsonReader.beginObject();
                    byte b10 = 0;
                    int iNextInt = 0;
                    w0 w0Var = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    e1 e1VarG = null;
                    List listUnmodifiableList3 = null;
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                break;
                            case "background":
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                List listD2 = null;
                                y0 y0VarF = null;
                                f0 f0VarC = null;
                                k0 k0VarH = null;
                                z0 z0Var = null;
                                List listD3 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            f0VarC = c(jsonReader);
                                            break;
                                        case "threads":
                                            listD2 = d(jsonReader, new a(i4));
                                            break;
                                        case "signal":
                                            jsonReader.beginObject();
                                            long jNextLong = 0;
                                            byte b11 = 0;
                                            String strNextString = null;
                                            String strNextString2 = null;
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                switch (strNextName6) {
                                                    case "address":
                                                        b11 = (byte) (b11 | 1);
                                                        jNextLong = jsonReader.nextLong();
                                                        break;
                                                    case "code":
                                                        strNextString2 = jsonReader.nextString();
                                                        if (strNextString2 == null) {
                                                            throw new NullPointerException("Null code");
                                                        }
                                                        break;
                                                        break;
                                                    case "name":
                                                        strNextString = jsonReader.nextString();
                                                        if (strNextString == null) {
                                                            throw new NullPointerException("Null name");
                                                        }
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            if (b11 == 1 && strNextString != null && strNextString2 != null) {
                                                z0Var = new z0(jNextLong, strNextString, strNextString2);
                                                break;
                                            } else {
                                                StringBuilder sb2 = new StringBuilder();
                                                if (strNextString == null) {
                                                    sb2.append(" name");
                                                }
                                                if (strNextString2 == null) {
                                                    sb2.append(" code");
                                                }
                                                if ((b11 & 1) == 0) {
                                                    sb2.append(" address");
                                                }
                                                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
                                            }
                                            break;
                                        case "binaries":
                                            listD3 = d(jsonReader, new a(i10));
                                            if (listD3 == null) {
                                                throw new NullPointerException("Null binaries");
                                            }
                                            break;
                                        case "profilingManagerInfo":
                                            k0VarH = h(jsonReader);
                                            break;
                                        case "exception":
                                            y0VarF = f(jsonReader);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (z0Var != null && listD3 != null) {
                                    w0Var = new w0(listD2, y0VarF, f0VarC, k0VarH, z0Var, listD3);
                                    break;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    if (z0Var == null) {
                                        sb3.append(" signal");
                                    }
                                    if (listD3 == null) {
                                        sb3.append(" binaries");
                                    }
                                    throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb3));
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                b10 = (byte) 1;
                                break;
                            case "currentProcessDetails":
                                e1VarG = g(jsonReader);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    if (b10 == 1 && w0Var != null) {
                        s0Var.f25825c = new v0(w0Var, listUnmodifiableList, listUnmodifiableList2, boolValueOf, e1VarG, listUnmodifiableList3, iNextInt);
                        break;
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        if (w0Var == null) {
                            sb4.append(" execution");
                        }
                        if (b10 == 0) {
                            sb4.append(" uiOrientation");
                        }
                        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb4));
                    }
                    break;
                case "log":
                    jsonReader.beginObject();
                    String str = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT)) {
                            String strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null content");
                            }
                            str = strNextString3;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str == null) {
                        throw new IllegalStateException("Missing required properties: content");
                    }
                    s0Var.f25827e = new h1(str);
                    break;
                    break;
                case "type":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null type");
                    }
                    s0Var.f25824b = strNextString4;
                    break;
                    break;
                case "timestamp":
                    s0Var.f25823a = jsonReader.nextLong();
                    s0Var.f25829g = (byte) (s0Var.f25829g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return s0Var.a();
    }

    public static y0 f(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = 0;
        String str = null;
        String strNextString = null;
        List list = null;
        y0 y0VarF = null;
        byte b10 = 0;
        while (true) {
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b10 == 1 && str != null && list != null) {
                    return new y0(str, strNextString, list, y0VarF, iNextInt);
                }
                StringBuilder sb2 = new StringBuilder();
                if (str == null) {
                    sb2.append(" type");
                }
                if (list == null) {
                    sb2.append(" frames");
                }
                if ((b10 & 1) == 0) {
                    sb2.append(" overflowCount");
                }
                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            int i4 = 2;
            switch (strNextName) {
                case "frames":
                    List listD = d(jsonReader, new a(i4));
                    if (listD == null) {
                        throw new NullPointerException("Null frames");
                    }
                    list = listD;
                    break;
                    break;
                case "reason":
                    strNextString = jsonReader.nextString();
                    break;
                case "type":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null type");
                    }
                    str = strNextString2;
                    break;
                    break;
                case "causedBy":
                    y0VarF = f(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b10 = (byte) (b10 | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }

    public static e1 g(JsonReader jsonReader) throws IOException {
        d1 d1Var = new d1();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    d1Var.f25608b = jsonReader.nextInt();
                    d1Var.f25611e = (byte) (d1Var.f25611e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    d1Var.f25607a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    d1Var.f25610d = jsonReader.nextBoolean();
                    d1Var.f25611e = (byte) (d1Var.f25611e | 4);
                    break;
                case "importance":
                    d1Var.f25609c = jsonReader.nextInt();
                    d1Var.f25611e = (byte) (d1Var.f25611e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return d1Var.a();
    }

    public static k0 h(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        l0 l0Var = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("profilingTrigger")) {
                jsonReader.beginObject();
                byte b10 = 0;
                int iNextInt = 0;
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("trigger")) {
                        iNextInt = jsonReader.nextInt();
                        b10 = (byte) 1;
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (b10 != 1) {
                    throw new IllegalStateException("Missing required properties: trigger");
                }
                l0Var = new l0(iNextInt);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (l0Var != null) {
            return new k0(l0Var);
        }
        throw new IllegalStateException("Missing required properties: profilingTrigger");
    }

    public static d0 i(JsonReader jsonReader) throws IOException {
        Charset charset = u2.f25857a;
        c0 c0Var = new c0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    jsonReader.beginObject();
                    List listD = null;
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            listD = d(jsonReader, new a6.o(28));
                            if (listD == null) {
                                throw new NullPointerException("Null files");
                            }
                        } else if (strNextName2.equals("orgId")) {
                            strNextString = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (listD == null) {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                    c0Var.f25576k = new i0(strNextString, listD);
                    continue;
                    break;
                    break;
                case "sdkVersion":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    c0Var.f25567a = strNextString2;
                    break;
                    break;
                case "appQualitySessionId":
                    c0Var.f25573g = jsonReader.nextString();
                    break;
                case "appExitInfo":
                    c0Var.f25577l = c(jsonReader);
                    break;
                case "buildVersion":
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    c0Var.f25574h = strNextString3;
                    break;
                    break;
                case "firebaseAuthenticationToken":
                    c0Var.f25572f = jsonReader.nextString();
                    break;
                case "gmpAppId":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    c0Var.f25568b = strNextString4;
                    break;
                    break;
                case "installationUuid":
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    c0Var.f25570d = strNextString5;
                    break;
                    break;
                case "firebaseInstallationId":
                    c0Var.f25571e = jsonReader.nextString();
                    break;
                case "platform":
                    c0Var.f25569c = jsonReader.nextInt();
                    c0Var.f25578m = (byte) (c0Var.f25578m | 1);
                    break;
                case "displayVersion":
                    String strNextString6 = jsonReader.nextString();
                    if (strNextString6 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    c0Var.f25575i = strNextString6;
                    break;
                    break;
                case "session":
                    m0 m0Var = new m0();
                    m0Var.f25724f = false;
                    m0Var.f25730m = (byte) (m0Var.f25730m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                m0Var.f25722d = jsonReader.nextLong();
                                m0Var.f25730m = (byte) (m0Var.f25730m | 1);
                                break;
                            case "appQualitySessionId":
                                m0Var.f25721c = jsonReader.nextString();
                                break;
                            case "identifier":
                                m0Var.f25720b = new String(Base64.decode(jsonReader.nextString(), 2), u2.f25857a);
                                break;
                            case "endedAt":
                                m0Var.f25723e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                q0 q0Var = new q0();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            q0Var.f25788f = jsonReader.nextBoolean();
                                            q0Var.j = (byte) (q0Var.j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            q0Var.f25790h = strNextString7;
                                            break;
                                            break;
                                        case "ram":
                                            q0Var.f25786d = jsonReader.nextLong();
                                            q0Var.j = (byte) (q0Var.j | 4);
                                            break;
                                        case "arch":
                                            q0Var.f25783a = jsonReader.nextInt();
                                            q0Var.j = (byte) (q0Var.j | 1);
                                            break;
                                        case "diskSpace":
                                            q0Var.f25787e = jsonReader.nextLong();
                                            q0Var.j = (byte) (q0Var.j | 8);
                                            break;
                                        case "cores":
                                            q0Var.f25785c = jsonReader.nextInt();
                                            q0Var.j = (byte) (q0Var.j | 2);
                                            break;
                                        case "model":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            q0Var.f25784b = strNextString8;
                                            break;
                                            break;
                                        case "state":
                                            q0Var.f25789g = jsonReader.nextInt();
                                            q0Var.j = (byte) (q0Var.j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            q0Var.f25791i = strNextString9;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                m0Var.j = q0Var.a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                m0Var.f25728k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                m1 m1Var = new m1();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                throw new NullPointerException("Null buildVersion");
                                            }
                                            m1Var.f25733c = strNextString10;
                                            break;
                                            break;
                                        case "jailbroken":
                                            m1Var.f25734d = jsonReader.nextBoolean();
                                            m1Var.f25735e = (byte) (m1Var.f25735e | 2);
                                            break;
                                        case "version":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            m1Var.f25732b = strNextString11;
                                            break;
                                            break;
                                        case "platform":
                                            m1Var.f25731a = jsonReader.nextInt();
                                            m1Var.f25735e = (byte) (m1Var.f25735e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                m0Var.f25727i = m1Var.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6) {
                                        case "identifier":
                                            strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                throw new NullPointerException("Null identifier");
                                            }
                                            break;
                                            break;
                                        case "developmentPlatform":
                                            strNextString16 = jsonReader.nextString();
                                            break;
                                        case "developmentPlatformVersion":
                                            strNextString17 = jsonReader.nextString();
                                            break;
                                        case "version":
                                            strNextString13 = jsonReader.nextString();
                                            if (strNextString13 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            break;
                                            break;
                                        case "installationUuid":
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case "displayVersion":
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString12 != null && strNextString13 != null) {
                                    m0Var.f25725g = new o0(strNextString12, strNextString13, strNextString14, strNextString15, strNextString16, strNextString17);
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (strNextString12 == null) {
                                        sb2.append(" identifier");
                                    }
                                    if (strNextString13 == null) {
                                        sb2.append(" version");
                                    }
                                    throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
                                }
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString18 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        strNextString18 = jsonReader.nextString();
                                        if (strNextString18 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString18 == null) {
                                    throw new IllegalStateException("Missing required properties: identifier");
                                }
                                m0Var.f25726h = new o1(strNextString18);
                                break;
                                break;
                            case "generator":
                                String strNextString19 = jsonReader.nextString();
                                if (strNextString19 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                m0Var.f25719a = strNextString19;
                                break;
                                break;
                            case "crashed":
                                m0Var.f25724f = jsonReader.nextBoolean();
                                m0Var.f25730m = (byte) (m0Var.f25730m | 2);
                                break;
                            case "generatorType":
                                m0Var.f25729l = jsonReader.nextInt();
                                m0Var.f25730m = (byte) (m0Var.f25730m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    c0Var.j = m0Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c0Var.a();
    }

    public static d0 j(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                d0 d0VarI = i(jsonReader);
                jsonReader.close();
                return d0VarI;
            } catch (Throwable th2) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }
}
