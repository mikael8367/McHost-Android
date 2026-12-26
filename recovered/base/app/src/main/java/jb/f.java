package jb;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oc.b f24927c = new oc.b(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f24929b;

    public f(nb.c cVar) {
        this.f24928a = cVar;
        this.f24929b = f24927c;
    }

    @Override // jb.k
    public void a(j jVar, int i4) throws IOException {
        int[] iArr = (int[]) this.f24929b;
        try {
            jVar.read((byte[]) this.f24928a, iArr[0], i4);
            iArr[0] = iArr[0] + i4;
        } finally {
            jVar.close();
        }
    }

    public f(byte[] bArr, int[] iArr) {
        this.f24928a = bArr;
        this.f24929b = iArr;
    }
}
