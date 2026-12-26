package mi;

import androidx.datastore.preferences.protobuf.l1;
import com.google.android.gms.internal.ads.f7;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.regex.Pattern;
import sh.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f28233a = Pattern.compile("^[A-Za-z0-9_-]+$");

    public static String a(List list) {
        Objects.requireNonNull(list);
        StringJoiner stringJoiner = new StringJoiner(".");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (f28233a.matcher(str).matches()) {
                stringJoiner.add(str);
            } else {
                stringJoiner.add("\"" + ((Object) c(str)) + '\"');
            }
        }
        return stringJoiner.toString();
    }

    public static q b(String str) {
        b0 b0Var = b0.f28192b;
        rh.b bVarE = l1.e(str);
        b0 b0Var2 = b0Var.f28195a;
        ni.k kVar = new ni.k(new com.google.android.gms.common.api.internal.m(new ni.a(bVarE)));
        kVar.f31673a.clear();
        a aVar = new a();
        kVar.f31673a.add(aVar);
        f7 f7Var = kVar.f31659d;
        ni.g gVar = new ni.g(kVar.f31662g, kVar.f31675c, 16);
        kVar.d(gVar, 0);
        try {
            try {
                kVar.c(gVar);
                kVar.f31675c = 119;
                f7Var.j(kVar);
                for (int iA = kVar.f31660e.a(1); iA == 16; iA = kVar.f31660e.a(1)) {
                    kVar.f31675c = 116;
                    kVar.h(16);
                    kVar.f31675c = 121;
                    f7Var.j(kVar);
                }
                kVar.f31675c = 140;
                f7Var.j(kVar);
                int iA2 = kVar.f31660e.a(1);
                if ((iA2 & (-64)) == 0 && ((1 << iA2) & 11136) != 0) {
                    kVar.f31675c = 122;
                    kVar.y();
                    kVar.f31675c = 131;
                    f7Var.j(kVar);
                    for (int iB = ((i0) kVar.f31674b).b(2, kVar.f31660e, kVar.f31662g); iB != 2 && iB != 0; iB = ((i0) kVar.f31674b).b(2, kVar.f31660e, kVar.f31662g)) {
                        if (iB == 1) {
                            kVar.f31675c = 124;
                            f7Var.j(kVar);
                            kVar.f31660e.a(1);
                            do {
                                kVar.f31675c = 123;
                                kVar.h(16);
                                kVar.f31675c = 126;
                                f7Var.j(kVar);
                            } while (kVar.f31660e.a(1) == 16);
                            kVar.f31675c = 128;
                            kVar.y();
                        }
                        kVar.f31675c = 133;
                        f7Var.j(kVar);
                    }
                    kVar.f31675c = 137;
                    f7Var.j(kVar);
                    for (int iA3 = kVar.f31660e.a(1); iA3 == 16; iA3 = kVar.f31660e.a(1)) {
                        kVar.f31675c = 134;
                        kVar.h(16);
                        kVar.f31675c = 139;
                        f7Var.j(kVar);
                    }
                }
                kVar.f31675c = 142;
                kVar.h(-1);
            } catch (rh.n e10) {
                f7Var.g(kVar, e10);
                f7Var.e(kVar);
            }
            return new q((y) new h(b0Var2, aVar).z(gVar), aVar);
        } finally {
            kVar.e();
        }
    }

    public static StringBuilder c(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i4 = 0;
        while (i4 < str.length()) {
            int iCodePointAt = str.codePointAt(i4);
            if (Character.charCount(iCodePointAt) > 1) {
                sb2.append("\\U");
                sb2.append(String.format("%08x", Integer.valueOf(iCodePointAt)));
                i4++;
            } else {
                char c10 = Character.toChars(iCodePointAt)[0];
                if (c10 == '\'') {
                    sb2.append("\\'");
                } else if (c10 == '\"') {
                    sb2.append("\\\"");
                } else if (c10 == '\\') {
                    sb2.append("\\\\");
                } else if (c10 < ' ' || c10 >= 127) {
                    switch (c10) {
                        case '\b':
                            sb2.append("\\b");
                            break;
                        case '\t':
                            sb2.append("\\t");
                            break;
                        case '\n':
                            sb2.append("\\n");
                            break;
                        case 11:
                        default:
                            sb2.append("\\u");
                            sb2.append(String.format("%04x", Integer.valueOf(iCodePointAt)));
                            break;
                        case '\f':
                            sb2.append("\\f");
                            break;
                        case '\r':
                            sb2.append("\\r");
                            break;
                    }
                } else {
                    sb2.append(c10);
                }
            }
            i4++;
        }
        return sb2;
    }
}
