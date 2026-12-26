package mi;

import cf.oh;
import java.util.Arrays;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum a0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF9("STRING", "string"),
    /* JADX INFO: Fake field, exist only in values array */
    EF21("INTEGER", "integer"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("FLOAT", "float"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("BOOLEAN", "boolean"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("OFFSET_DATE_TIME", "offset date-time"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("LOCAL_DATE_TIME", "local date-time"),
    /* JADX INFO: Fake field, exist only in values array */
    EF81("LOCAL_DATE", "local date"),
    /* JADX INFO: Fake field, exist only in values array */
    EF93("LOCAL_TIME", "local time"),
    /* JADX INFO: Fake field, exist only in values array */
    EF106("ARRAY", "array"),
    /* JADX INFO: Fake field, exist only in values array */
    EF119("TABLE", "table");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f28188b;

    a0(String str, String str2) {
        this.f28187a = str2;
        this.f28188b = cls;
    }

    public static String a(Object obj) {
        final Class<?> cls = obj.getClass();
        return (String) Arrays.stream(values()).filter(new oh(cls, 1)).findAny().map(new hb.j(7)).orElseGet(new Supplier() { // from class: mi.z
            @Override // java.util.function.Supplier
            public final Object get() {
                return cls.getSimpleName();
            }
        });
    }
}
