package dg;

import java.io.Serializable;
import java.util.RandomAccess;
import kotlin.jvm.internal.m;
import wf.e;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e implements a, RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f20314a;

    public b(Enum[] entries) {
        m.f(entries, "entries");
        this.f20314a = entries;
    }

    @Override // wf.a
    public final int a() {
        return this.f20314a.length;
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r7 = (Enum) obj;
        return ((Enum) l.L(this.f20314a, r7.ordinal())) == r7;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Enum[] enumArr = this.f20314a;
        int length = enumArr.length;
        if (i4 < 0 || i4 >= length) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, length, ", size: "));
        }
        return enumArr[i4];
    }

    @Override // wf.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r7 = (Enum) obj;
        int iOrdinal = r7.ordinal();
        if (((Enum) l.L(this.f20314a, iOrdinal)) == r7) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // wf.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r7 = (Enum) obj;
        int iOrdinal = r7.ordinal();
        if (((Enum) l.L(this.f20314a, iOrdinal)) == r7) {
            return iOrdinal;
        }
        return -1;
    }
}
