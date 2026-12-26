package gd;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import s5.r;
import w3.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f22253a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f22254b = new g(null, null, null, null, null);

    @Override // w3.t0
    public final /* bridge */ /* synthetic */ Object getDefaultValue() {
        return f22254b;
    }

    @Override // w3.t0
    public final Object readFrom(InputStream inputStream, ag.c cVar) throws w3.b {
        try {
            kh.b bVar = kh.b.f26079d;
            String str = new String(r.n(inputStream), sg.a.f32172a);
            bVar.getClass();
            return (g) bVar.a(g.Companion.serializer(), str);
        } catch (Exception e10) {
            throw new w3.b("Cannot parse session configs", e10);
        }
    }

    @Override // w3.t0
    public final Object writeTo(Object obj, OutputStream outputStream, ag.c cVar) throws IOException {
        byte[] bytes = kh.b.f26079d.b(g.Companion.serializer(), (g) obj).getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return vf.r.f34459a;
    }
}
