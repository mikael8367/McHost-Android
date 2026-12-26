package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f1405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1406d;

    public w0(w wVar, String str, Object[] objArr) {
        this.f1403a = wVar;
        this.f1404b = str;
        this.f1405c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f1406d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f1406d = i4 | (cCharAt2 << i10);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    public final int a() {
        int i4 = this.f1406d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}
