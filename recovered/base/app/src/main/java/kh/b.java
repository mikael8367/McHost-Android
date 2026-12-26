package kh;

import com.google.android.gms.internal.ads.ba0;
import com.google.android.gms.internal.ads.ru0;
import d0.g1;
import d1.g;
import kotlin.jvm.internal.m;
import lh.f;
import r8.i;
import wf.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f26079d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ru0 f26080a = new ru0(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kj.d f26081b = mh.a.f28184a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f26082c = new i(26);

    public final Object a(fh.a deserializer, String str) {
        byte b10;
        m.f(deserializer, "deserializer");
        this.f26080a.getClass();
        g gVar = new g(str);
        Object objK = new ba0(this, lh.i.OBJ, gVar, deserializer.i()).k(deserializer);
        String str2 = (String) gVar.f19309f;
        int i4 = gVar.f19305b;
        while (true) {
            b10 = 10;
            if (i4 != -1 && i4 < str2.length()) {
                int i10 = i4 + 1;
                char cCharAt = str2.charAt(i4);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    gVar.f19305b = i10;
                    b10 = f.b(cCharAt);
                    break;
                }
                i4 = i10;
            } else {
                gVar.f19305b = str2.length();
                break;
            }
        }
        if (b10 == 10) {
            return objK;
        }
        g.k(gVar, "Expected EOF after parsing, but had " + str.charAt(gVar.f19305b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(fh.a serializer, Object obj) {
        char[] cArr;
        m.f(serializer, "serializer");
        a8.g gVar = new a8.g((char) 0, 15);
        lh.b bVar = lh.b.f27834c;
        synchronized (bVar) {
            k kVar = (k) bVar.f1318b;
            cArr = null;
            char[] cArr2 = (char[]) (kVar.isEmpty() ? null : kVar.removeLast());
            if (cArr2 != null) {
                bVar.f1317a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        gVar.f296c = cArr;
        try {
            lh.i iVar = lh.i.OBJ;
            g1[] g1VarArr = new g1[lh.i.D.a()];
            this.f26080a.getClass();
            new g1(new ab.g(gVar, 7), this, iVar, g1VarArr).i(serializer, obj);
            return gVar.toString();
        } finally {
            gVar.h();
        }
    }
}
