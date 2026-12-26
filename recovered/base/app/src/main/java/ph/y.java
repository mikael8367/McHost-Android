package ph;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f30042b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f30043a;

    static {
        String separator = File.separator;
        kotlin.jvm.internal.m.e(separator, "separator");
        f30042b = separator;
    }

    public y(k bytes) {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        this.f30043a = bytes;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = qh.c.a(this);
        k kVar = this.f30043a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < kVar.d() && kVar.i(iA) == 92) {
            iA++;
        }
        int iD = kVar.d();
        int i4 = iA;
        while (iA < iD) {
            if (kVar.i(iA) == 47 || kVar.i(iA) == 92) {
                arrayList.add(kVar.n(i4, iA));
                i4 = iA + 1;
            }
            iA++;
        }
        if (i4 < kVar.d()) {
            arrayList.add(kVar.n(i4, kVar.d()));
        }
        return arrayList;
    }

    public final y b() {
        k kVar = qh.c.f31188d;
        k kVar2 = this.f30043a;
        if (kotlin.jvm.internal.m.a(kVar2, kVar)) {
            return null;
        }
        k kVar3 = qh.c.f31185a;
        if (kotlin.jvm.internal.m.a(kVar2, kVar3)) {
            return null;
        }
        k prefix = qh.c.f31186b;
        if (kotlin.jvm.internal.m.a(kVar2, prefix)) {
            return null;
        }
        k suffix = qh.c.f31189e;
        kVar2.getClass();
        kotlin.jvm.internal.m.f(suffix, "suffix");
        int iD = kVar2.d();
        byte[] bArr = suffix.f30009a;
        if (kVar2.l(iD - bArr.length, suffix, bArr.length) && (kVar2.d() == 2 || kVar2.l(kVar2.d() - 3, kVar3, 1) || kVar2.l(kVar2.d() - 3, prefix, 1))) {
            return null;
        }
        int iK = k.k(kVar2, kVar3);
        if (iK == -1) {
            iK = k.k(kVar2, prefix);
        }
        if (iK == 2 && f() != null) {
            if (kVar2.d() == 3) {
                return null;
            }
            return new y(k.o(kVar2, 0, 3, 1));
        }
        if (iK == 1) {
            kotlin.jvm.internal.m.f(prefix, "prefix");
            if (kVar2.l(0, prefix, prefix.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new y(kVar);
            }
            return iK == 0 ? new y(k.o(kVar2, 0, 1, 1)) : new y(k.o(kVar2, 0, iK, 1));
        }
        if (kVar2.d() == 2) {
            return null;
        }
        return new y(k.o(kVar2, 0, 2, 1));
    }

    public final y c(y other) {
        kotlin.jvm.internal.m.f(other, "other");
        k kVar = other.f30043a;
        int iA = qh.c.a(this);
        k kVar2 = this.f30043a;
        y yVar = iA == -1 ? null : new y(kVar2.n(0, iA));
        int iA2 = qh.c.a(other);
        if (!kotlin.jvm.internal.m.a(yVar, iA2 != -1 ? new y(kVar.n(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = other.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i4 = 0;
        while (i4 < iMin && kotlin.jvm.internal.m.a(arrayListA.get(i4), arrayListA2.get(i4))) {
            i4++;
        }
        if (i4 == iMin && kVar2.d() == kVar.d()) {
            return kj.e.m(".");
        }
        if (arrayListA2.subList(i4, arrayListA2.size()).indexOf(qh.c.f31189e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        h hVar = new h();
        k kVarC = qh.c.c(other);
        if (kVarC == null && (kVarC = qh.c.c(this)) == null) {
            kVarC = qh.c.f(f30042b);
        }
        int size = arrayListA2.size();
        for (int i10 = i4; i10 < size; i10++) {
            hVar.y0(qh.c.f31189e);
            hVar.y0(kVarC);
        }
        int size2 = arrayListA.size();
        while (i4 < size2) {
            hVar.y0((k) arrayListA.get(i4));
            hVar.y0(kVarC);
            i4++;
        }
        return qh.c.d(hVar, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y other = (y) obj;
        kotlin.jvm.internal.m.f(other, "other");
        return this.f30043a.compareTo(other.f30043a);
    }

    public final y d(String child) {
        kotlin.jvm.internal.m.f(child, "child");
        h hVar = new h();
        hVar.F0(child);
        return qh.c.b(this, qh.c.d(hVar, false), false);
    }

    public final Path e() {
        Path path = Paths.get(this.f30043a.q(), new String[0]);
        kotlin.jvm.internal.m.e(path, "get(...)");
        return path;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y) && kotlin.jvm.internal.m.a(((y) obj).f30043a, this.f30043a);
    }

    public final Character f() {
        k kVar = qh.c.f31185a;
        k kVar2 = this.f30043a;
        if (k.g(kVar2, kVar) != -1 || kVar2.d() < 2 || kVar2.i(1) != 58) {
            return null;
        }
        char cI = (char) kVar2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.f30043a.hashCode();
    }

    public final File toFile() {
        return new File(this.f30043a.q());
    }

    public final String toString() {
        return this.f30043a.q();
    }
}
