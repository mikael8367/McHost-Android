package yh;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum l {
    /* JADX INFO: Fake field, exist only in values array */
    DES(26113),
    /* JADX INFO: Fake field, exist only in values array */
    RC2pre52(26114),
    /* JADX INFO: Fake field, exist only in values array */
    TripleDES168(26115),
    /* JADX INFO: Fake field, exist only in values array */
    TripleDES192(26121),
    /* JADX INFO: Fake field, exist only in values array */
    AES128(26126),
    /* JADX INFO: Fake field, exist only in values array */
    AES192(26127),
    /* JADX INFO: Fake field, exist only in values array */
    AES256(26128),
    /* JADX INFO: Fake field, exist only in values array */
    RC2(26370),
    /* JADX INFO: Fake field, exist only in values array */
    RC4(26625),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(65535);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f36718b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36720a;

    static {
        HashMap map = new HashMap();
        for (l lVar : values()) {
            map.put(Integer.valueOf(lVar.f36720a), lVar);
        }
        f36718b = Collections.unmodifiableMap(map);
    }

    l(int i4) {
        this.f36720a = i4;
    }
}
