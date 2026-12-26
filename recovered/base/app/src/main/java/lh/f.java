package lh;

import cf.f0;
import cf.v;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f27839a = new g();

    public static final hh.d a(hh.d dVar, kj.d module) {
        m.f(dVar, "<this>");
        m.f(module, "module");
        if (!m.a(dVar.getKind(), hh.e.f23468f)) {
            return dVar.isInline() ? a(dVar.h(0), module) : dVar;
        }
        v.C(dVar);
        return dVar;
    }

    public static final byte b(char c10) {
        if (c10 < '~') {
            return c.f27836b[c10];
        }
        return (byte) 0;
    }

    public static final void c(d1.g gVar, String str) {
        gVar.j("Trailing comma before the end of JSON ".concat(str), gVar.f19305b - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final CharSequence d(CharSequence charSequence, int i4) {
        m.f(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i4 != -1) {
                int i10 = i4 - 30;
                int i11 = i4 + 30;
                String str = i10 <= 0 ? "" : ".....";
                String str2 = i11 >= charSequence.length() ? "" : ".....";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                if (i10 < 0) {
                    i10 = 0;
                }
                int length = charSequence.length();
                if (i11 > length) {
                    i11 = length;
                }
                sb2.append(charSequence.subSequence(i10, i11).toString());
                sb2.append(str2);
                return sb2.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final void e(hh.d dVar, kh.b json) {
        m.f(dVar, "<this>");
        m.f(json, "json");
        if (m.a(dVar.getKind(), hh.f.f23470f)) {
            json.f26080a.getClass();
        }
    }

    public static final i f(hh.d desc, kh.b bVar) {
        m.f(desc, "desc");
        f0 kind = desc.getKind();
        if (kind instanceof hh.a) {
            return i.POLY_OBJ;
        }
        if (m.a(kind, hh.f.f23471g)) {
            return i.LIST;
        }
        if (!m.a(kind, hh.f.f23472h)) {
            return i.OBJ;
        }
        hh.d dVarA = a(desc.h(0), bVar.f26081b);
        f0 kind2 = dVarA.getKind();
        if ((kind2 instanceof hh.c) || m.a(kind2, hh.e.f23469g)) {
            return i.MAP;
        }
        bVar.f26080a.getClass();
        throw new d("Value of type '" + dVarA.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + dVarA.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
