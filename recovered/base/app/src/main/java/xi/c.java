package xi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum c {
    V1_0(new Integer[]{1, 0}),
    V1_1(new Integer[]{1, 1});


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer[] f36260a;

    c(Integer[] numArr) {
        this.f36260a = numArr;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Version: ");
        StringBuilder sb3 = new StringBuilder();
        Integer[] numArr = this.f36260a;
        sb3.append(numArr[0]);
        sb3.append(".");
        sb3.append(numArr[1]);
        sb2.append(sb3.toString());
        return sb2.toString();
    }
}
