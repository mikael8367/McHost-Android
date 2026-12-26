package id;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f23863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o[] f23864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f23865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f23866e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(String str, byte[] bArr, o[] oVarArr, a aVar) {
        this(str, bArr, oVarArr, aVar, 0);
        System.currentTimeMillis();
    }

    public final void a(Map map) {
        if (map != null) {
            Map map2 = this.f23866e;
            if (map2 == null) {
                this.f23866e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public final void b(n nVar, Object obj) {
        if (this.f23866e == null) {
            this.f23866e = new EnumMap(n.class);
        }
        this.f23866e.put(nVar, obj);
    }

    public final String toString() {
        return this.f23862a;
    }

    public m(String str, byte[] bArr, o[] oVarArr, a aVar, int i4) {
        this.f23862a = str;
        this.f23863b = bArr;
        this.f23864c = oVarArr;
        this.f23865d = aVar;
        this.f23866e = null;
    }
}
