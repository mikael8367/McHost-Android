package aj;

import bb.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class d extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bj.a f1005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bj.a f1007f;

    public d(String str, bj.a aVar, String str2, bj.a aVar2, Exception exc) {
        super(1, str + "; " + str2 + "; " + aVar2, exc);
        this.f1004c = str;
        this.f1005d = aVar;
        this.f1006e = str2;
        this.f1007f = aVar2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return toString();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f1004c;
        if (str != null) {
            sb2.append(str);
            sb2.append("\n");
        }
        String str2 = this.f1006e;
        bj.a aVar = this.f1007f;
        bj.a aVar2 = this.f1005d;
        if (aVar2 != null && (str2 == null || aVar == null || aVar2.f2915a.equals(aVar.f2915a) || aVar2.f2916b != aVar.f2916b || aVar2.f2917c != aVar.f2917c)) {
            sb2.append(aVar2);
            sb2.append("\n");
        }
        if (str2 != null) {
            sb2.append(str2);
            sb2.append("\n");
        }
        if (aVar != null) {
            sb2.append(aVar);
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
