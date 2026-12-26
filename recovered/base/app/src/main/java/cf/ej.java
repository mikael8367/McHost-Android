package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ej {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ej);
    }

    public final int hashCode() {
        return Long.hashCode(1000L) + s.f0.g(s.f0.g(s.f0.g(Integer.hashCode(40000) * 31, 4294967296L, 31), 1073741824L, 31), 67108864L, 31);
    }

    public final String toString() {
        return "Limits(entries=40000, totalBytes=4294967296, fileBytes=1073741824, margin=67108864, compressionRatio=1000)";
    }
}
