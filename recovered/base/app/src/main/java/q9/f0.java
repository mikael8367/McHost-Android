package q9;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f30399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f0[] f30400b;

    static {
        f0 f0Var = new f0("INSTANCE", 0);
        f30399a = f0Var;
        f30400b = new f0[]{f0Var};
    }

    public static f0[] values() {
        return (f0[]) f30400b.clone();
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i4 = 0; i4 < iMin; i4++) {
            int i10 = (bArr[i4] & 255) - (bArr2[i4] & 255);
            if (i10 != 0) {
                return i10;
            }
        }
        return bArr.length - bArr2.length;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
