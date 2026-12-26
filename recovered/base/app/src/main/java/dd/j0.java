package dd;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements w3.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f19636a;

    public j0(v0 sessionGenerator) {
        kotlin.jvm.internal.m.f(sessionGenerator, "sessionGenerator");
        this.f19636a = sessionGenerator;
    }

    @Override // w3.t0
    public final Object getDefaultValue() {
        return new i0(this.f19636a.a(null), null, null);
    }

    @Override // w3.t0
    public final Object readFrom(InputStream inputStream, ag.c cVar) throws w3.b {
        try {
            kh.b bVar = kh.b.f26079d;
            String str = new String(s5.r.n(inputStream), sg.a.f32172a);
            bVar.getClass();
            return (i0) bVar.a(i0.Companion.serializer(), str);
        } catch (Exception e10) {
            throw new w3.b("Cannot parse session data", e10);
        }
    }

    @Override // w3.t0
    public final Object writeTo(Object obj, OutputStream outputStream, ag.c cVar) throws IOException {
        byte[] bytes = kh.b.f26079d.b(i0.Companion.serializer(), (i0) obj).getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return vf.r.f34459a;
    }
}
