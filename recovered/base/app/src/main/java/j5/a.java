package j5;

import cf.sj;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.m;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h5.a f24822a;

    public a(h5.a db2) {
        m.f(db2, "db");
        this.f24822a = db2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f24822a.close();
    }

    @Override // g5.a
    public final boolean g() {
        return this.f24822a.g();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // g5.a
    public final g5.c j0(String sql) {
        String strSubstring;
        c cVar;
        int i4;
        m.f(sql, "sql");
        h5.a aVar = this.f24822a;
        b bVar = null;
        if (!aVar.isOpen()) {
            sj.u(21, "connection is closed");
            throw null;
        }
        String upperCase = k.V0(sql).toString().toUpperCase(Locale.ROOT);
        m.e(upperCase, "toUpperCase(...)");
        int length = upperCase.length() - 2;
        int i10 = -1;
        if (length >= 0) {
            int iP0 = 0;
            loop0: while (iP0 < length) {
                char cCharAt = upperCase.charAt(iP0);
                if (m.g(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iP1 = iP0 + 1;
                            if (upperCase.charAt(iP1) == '*') {
                                do {
                                    iP1 = k.p0(upperCase, '*', iP1 + 1, 4);
                                    if (iP1 < 0) {
                                        break loop0;
                                    }
                                    i4 = iP1 + 1;
                                    if (i4 >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i4) != '/');
                                iP0 = iP1 + 2;
                            }
                        }
                        i10 = iP0;
                        break;
                    }
                    if (upperCase.charAt(iP0 + 1) != '-') {
                        i10 = iP0;
                        break;
                    }
                    iP0 = k.p0(upperCase, '\n', iP0 + 2, 4);
                    if (iP0 < 0) {
                        break;
                    }
                }
                iP0++;
            }
        }
        if (i10 < 0 || i10 > upperCase.length()) {
            strSubstring = null;
        } else {
            strSubstring = upperCase.substring(i10, Math.min(i10 + 3, upperCase.length()));
            m.e(strSubstring, "substring(...)");
        }
        if (strSubstring == null) {
            return new d(aVar, sql);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    cVar = null;
                } else if (!k.e0(upperCase, "EXCLUSIVE", false)) {
                    cVar = !k.e0(upperCase, "IMMEDIATE", false) ? c.f24828e : c.f24827d;
                } else {
                    cVar = c.f24826c;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    cVar = null;
                } else {
                    cVar = c.f24824a;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    cVar = null;
                } else {
                    cVar = c.f24824a;
                }
                break;
            case 81327:
                cVar = (!strSubstring.equals("ROL") || k.e0(upperCase, " TO ", false)) ? null : c.f24825b;
                break;
            default:
                cVar = null;
                break;
        }
        if (cVar != null) {
            return new d(aVar, sql, cVar);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            if (k.e0(k.L0(lowerCase, "journal_mode", ""), "=", false)) {
                bVar = b.f24823a;
            }
        }
        if (bVar != null) {
            return new d(aVar, sql, new e(aVar, sql));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new d(aVar, sql) : new e(aVar, sql);
    }
}
