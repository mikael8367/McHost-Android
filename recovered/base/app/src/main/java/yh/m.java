package yh;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum m {
    /* JADX INFO: Fake field, exist only in values array */
    NONE(0),
    /* JADX INFO: Fake field, exist only in values array */
    CRC32(1),
    /* JADX INFO: Fake field, exist only in values array */
    MD5(32771),
    /* JADX INFO: Fake field, exist only in values array */
    SHA1(32772),
    /* JADX INFO: Fake field, exist only in values array */
    RIPEND160(32775),
    /* JADX INFO: Fake field, exist only in values array */
    SHA256(32780),
    /* JADX INFO: Fake field, exist only in values array */
    SHA384(32781),
    /* JADX INFO: Fake field, exist only in values array */
    SHA512(32782);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f36725b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36727a;

    static {
        HashMap map = new HashMap();
        for (m mVar : values()) {
            map.put(Integer.valueOf(mVar.f36727a), mVar);
        }
        f36725b = Collections.unmodifiableMap(map);
    }

    m(int i4) {
        this.f36727a = i4;
    }
}
