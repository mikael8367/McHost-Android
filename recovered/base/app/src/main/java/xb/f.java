package xb;

import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ub.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f35890f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f35891g = new ub.c("key", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(e.class, new a(1))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ub.c f35892h = new ub.c("value", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(e.class, new a(2))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final wb.a f35893i = new wb.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f35894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f35895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f35896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ub.d f35897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f35898e = new h(this);

    public f(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, ub.d dVar) {
        this.f35894a = byteArrayOutputStream;
        this.f35895b = map;
        this.f35896c = map2;
        this.f35897d = dVar;
    }

    public static int j(ub.c cVar) {
        e eVar = (e) ((Annotation) cVar.f33389b.get(e.class));
        if (eVar != null) {
            return ((a) eVar).f35886b;
        }
        throw new ub.b("Field has no @Protobuf config");
    }

    @Override // ub.e
    public final ub.e a(ub.c cVar, boolean z2) {
        g(cVar, z2 ? 1 : 0, true);
        return this;
    }

    @Override // ub.e
    public final ub.e b(ub.c cVar, double d10) throws IOException {
        f(cVar, d10, true);
        return this;
    }

    @Override // ub.e
    public final ub.e c(ub.c cVar, long j) throws IOException {
        if (j == 0) {
            return this;
        }
        e eVar = (e) ((Annotation) cVar.f33389b.get(e.class));
        if (eVar == null) {
            throw new ub.b("Field has no @Protobuf config");
        }
        k(((a) eVar).f35886b << 3);
        l(j);
        return this;
    }

    @Override // ub.e
    public final ub.e d(ub.c cVar, int i4) {
        g(cVar, i4, true);
        return this;
    }

    @Override // ub.e
    public final ub.e e(ub.c cVar, Object obj) {
        h(cVar, obj, true);
        return this;
    }

    public final void f(ub.c cVar, double d10, boolean z2) throws IOException {
        if (z2 && d10 == 0.0d) {
            return;
        }
        k((j(cVar) << 3) | 1);
        this.f35894a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
    }

    public final void g(ub.c cVar, int i4, boolean z2) {
        if (z2 && i4 == 0) {
            return;
        }
        e eVar = (e) ((Annotation) cVar.f33389b.get(e.class));
        if (eVar == null) {
            throw new ub.b("Field has no @Protobuf config");
        }
        k(((a) eVar).f35886b << 3);
        k(i4);
    }

    public final void h(ub.c cVar, Object obj, boolean z2) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f35890f);
            k(bytes.length);
            this.f35894a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                h(cVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                i(f35893i, cVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            f(cVar, ((Double) obj).doubleValue(), z2);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z2 && fFloatValue == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return;
            }
            k((j(cVar) << 3) | 5);
            this.f35894a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z2 && jLongValue == 0) {
                return;
            }
            e eVar = (e) ((Annotation) cVar.f33389b.get(e.class));
            if (eVar == null) {
                throw new ub.b("Field has no @Protobuf config");
            }
            k(((a) eVar).f35886b << 3);
            l(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            g(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z2);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return;
            }
            k((j(cVar) << 3) | 2);
            k(bArr.length);
            this.f35894a.write(bArr);
            return;
        }
        ub.d dVar = (ub.d) this.f35895b.get(obj.getClass());
        if (dVar != null) {
            i(dVar, cVar, obj, z2);
            return;
        }
        ub.f fVar = (ub.f) this.f35896c.get(obj.getClass());
        if (fVar != null) {
            h hVar = this.f35898e;
            hVar.f35900a = false;
            hVar.f35902c = cVar;
            hVar.f35901b = z2;
            fVar.a(obj, hVar);
            return;
        }
        if (obj instanceof c) {
            g(cVar, ((c) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
        } else {
            i(this.f35897d, cVar, obj, z2);
        }
    }

    public final void i(ub.d dVar, ub.c cVar, Object obj, boolean z2) throws IOException {
        b bVar = new b();
        bVar.f35887a = 0L;
        try {
            OutputStream outputStream = this.f35894a;
            this.f35894a = bVar;
            try {
                dVar.a(obj, this);
                this.f35894a = outputStream;
                long j = bVar.f35887a;
                bVar.close();
                if (z2 && j == 0) {
                    return;
                }
                k((j(cVar) << 3) | 2);
                l(j);
                dVar.a(obj, this);
            } catch (Throwable th2) {
                this.f35894a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void k(int i4) throws IOException {
        while ((i4 & (-128)) != 0) {
            this.f35894a.write((i4 & 127) | 128);
            i4 >>>= 7;
        }
        this.f35894a.write(i4 & 127);
    }

    public final void l(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f35894a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f35894a.write(((int) j) & 127);
    }
}
