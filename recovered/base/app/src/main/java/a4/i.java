package a4;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.y;
import cf.n5;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.jvm.internal.m;
import vf.r;
import w3.a1;
import w3.t0;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f178a = new i();

    @Override // w3.t0
    public final Object getDefaultValue() {
        return new c(true);
    }

    @Override // w3.t0
    public final Object readFrom(InputStream inputStream, ag.c cVar) throws w3.b {
        byte[] bArr;
        try {
            z3.d dVarO = z3.d.o((FileInputStream) inputStream);
            c cVar2 = new c(false);
            g[] pairs = (g[]) Arrays.copyOf(new g[0], 0);
            m.f(pairs, "pairs");
            cVar2.b();
            if (pairs.length > 0) {
                g gVar = pairs[0];
                throw null;
            }
            Map mapM = dVarO.m();
            m.e(mapM, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapM.entrySet()) {
                String name = (String) entry.getKey();
                z3.h value = (z3.h) entry.getValue();
                m.e(name, "name");
                m.e(value, "value");
                int iC = value.C();
                switch (iC == 0 ? -1 : h.f177a[t.f.d(iC)]) {
                    case -1:
                        throw new w3.b("Value case is null.", null);
                    case 0:
                    default:
                        throw new bb.m(false);
                    case 1:
                        cVar2.f(new f(name), Boolean.valueOf(value.t()));
                        break;
                    case 2:
                        cVar2.f(new f(name), Float.valueOf(value.x()));
                        break;
                    case 3:
                        cVar2.f(new f(name), Double.valueOf(value.w()));
                        break;
                    case 4:
                        cVar2.f(new f(name), Integer.valueOf(value.y()));
                        break;
                    case 5:
                        cVar2.f(n5.v(name), Long.valueOf(value.z()));
                        break;
                    case 6:
                        f fVarW = n5.w(name);
                        String strA = value.A();
                        m.e(strA, "value.string");
                        cVar2.f(fVarW, strA);
                        break;
                    case 7:
                        f fVarX = n5.x(name);
                        x xVarN = value.B().n();
                        m.e(xVarN, "value.stringSet.stringsList");
                        cVar2.f(fVarX, wf.m.S0(xVarN));
                        break;
                    case 8:
                        f fVar = new f(name);
                        androidx.datastore.preferences.protobuf.g gVarU = value.u();
                        int size = gVarU.size();
                        if (size == 0) {
                            bArr = y.f1408b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            gVarU.e(size, bArr2);
                            bArr = bArr2;
                        }
                        m.e(bArr, "value.bytes.toByteArray()");
                        cVar2.f(fVar, bArr);
                        break;
                    case 9:
                        throw new w3.b("Value not set.", null);
                }
            }
            return new c(z.z0(cVar2.a()), true);
        } catch (a0 e10) {
            throw new w3.b("Unable to parse preferences proto.", e10);
        }
    }

    @Override // w3.t0
    public final Object writeTo(Object obj, OutputStream outputStream, ag.c cVar) throws IOException {
        w wVarB;
        Map mapA = ((c) obj).a();
        z3.b bVarN = z3.d.n();
        for (Map.Entry entry : mapA.entrySet()) {
            f fVar = (f) entry.getKey();
            Object value = entry.getValue();
            String str = fVar.f176a;
            if (value instanceof Boolean) {
                z3.g gVarD = z3.h.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                gVarD.d();
                z3.h.q((z3.h) gVarD.f1396b, zBooleanValue);
                wVarB = gVarD.b();
            } else if (value instanceof Float) {
                z3.g gVarD2 = z3.h.D();
                float fFloatValue = ((Number) value).floatValue();
                gVarD2.d();
                z3.h.r((z3.h) gVarD2.f1396b, fFloatValue);
                wVarB = gVarD2.b();
            } else if (value instanceof Double) {
                z3.g gVarD3 = z3.h.D();
                double dDoubleValue = ((Number) value).doubleValue();
                gVarD3.d();
                z3.h.o((z3.h) gVarD3.f1396b, dDoubleValue);
                wVarB = gVarD3.b();
            } else if (value instanceof Integer) {
                z3.g gVarD4 = z3.h.D();
                int iIntValue = ((Number) value).intValue();
                gVarD4.d();
                z3.h.s((z3.h) gVarD4.f1396b, iIntValue);
                wVarB = gVarD4.b();
            } else if (value instanceof Long) {
                z3.g gVarD5 = z3.h.D();
                long jLongValue = ((Number) value).longValue();
                gVarD5.d();
                z3.h.l((z3.h) gVarD5.f1396b, jLongValue);
                wVarB = gVarD5.b();
            } else if (value instanceof String) {
                z3.g gVarD6 = z3.h.D();
                gVarD6.d();
                z3.h.m((z3.h) gVarD6.f1396b, (String) value);
                wVarB = gVarD6.b();
            } else if (value instanceof Set) {
                z3.g gVarD7 = z3.h.D();
                z3.e eVarO = z3.f.o();
                eVarO.d();
                z3.f.l((z3.f) eVarO.f1396b, (Set) value);
                gVarD7.d();
                z3.h.n((z3.h) gVarD7.f1396b, (z3.f) eVarO.b());
                wVarB = gVarD7.b();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                z3.g gVarD8 = z3.h.D();
                byte[] bArr = (byte[]) value;
                androidx.datastore.preferences.protobuf.g gVarD9 = androidx.datastore.preferences.protobuf.g.d(bArr, 0, bArr.length);
                gVarD8.d();
                z3.h.p((z3.h) gVarD8.f1396b, gVarD9);
                wVarB = gVarD8.b();
            }
            bVarN.getClass();
            str.getClass();
            bVarN.d();
            z3.d.l((z3.d) bVarN.f1396b).put(str, (z3.h) wVarB);
        }
        z3.d dVar = (z3.d) bVarN.b();
        int iA = dVar.a(null);
        Logger logger = androidx.datastore.preferences.protobuf.m.f1341k;
        if (iA > 4096) {
            iA = 4096;
        }
        androidx.datastore.preferences.protobuf.m mVar = new androidx.datastore.preferences.protobuf.m((a1) outputStream, iA);
        dVar.b(mVar);
        if (mVar.f1346i > 0) {
            mVar.D();
        }
        return r.f34459a;
    }
}
