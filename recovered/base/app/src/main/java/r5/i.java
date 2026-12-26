package r5;

import cf.hj;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f31461b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f31462a;

    static {
        i iVar = new i(new LinkedHashMap());
        hj.u(iVar);
        f31461b = iVar;
    }

    public i(i other) {
        kotlin.jvm.internal.m.f(other, "other");
        this.f31462a = new HashMap(other.f31462a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public static final i a(byte[] bytes) {
        boolean z2;
        kotlin.jvm.internal.m.f(bytes, "bytes");
        if (bytes.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        if (bytes.length == 0) {
            return f31461b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b10 = (byte) (-21267);
            int i4 = 0;
            if (bArr[0] == ((byte) 16777132)) {
                z2 = true;
                if (bArr[1] != b10) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            byteArrayInputStream.reset();
            if (z2) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    while (i4 < i10) {
                        String utf = objectInputStream.readUTF();
                        kotlin.jvm.internal.m.e(utf, "readUTF()");
                        linkedHashMap.put(utf, objectInputStream.readObject());
                        i4++;
                    }
                    objectInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(objectInputStream, th2);
                        throw th3;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short s3 = dataInputStream.readShort();
                    if (s3 != -21521) {
                        throw new IllegalStateException(l.c.e(s3, "Magic number doesn't match: ").toString());
                    }
                    short s10 = dataInputStream.readShort();
                    if (s10 != 1) {
                        throw new IllegalStateException(l.c.e(s10, "Unsupported version number: ").toString());
                    }
                    int i11 = dataInputStream.readInt();
                    while (i4 < i11) {
                        Serializable serializableH = hj.h(dataInputStream, dataInputStream.readByte());
                        String key = dataInputStream.readUTF();
                        kotlin.jvm.internal.m.e(key, "key");
                        linkedHashMap.put(key, serializableH);
                        i4++;
                    }
                    dataInputStream.close();
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(dataInputStream, th4);
                        throw th5;
                    }
                }
            }
        } catch (IOException e10) {
            v.e().d(j.f31466a, "Error in Data#fromByteArray: ", e10);
        } catch (ClassNotFoundException e11) {
            v.e().d(j.f31466a, "Error in Data#fromByteArray: ", e11);
        }
        return new i(linkedHashMap);
    }

    public final String b(String str) {
        Object obj = this.f31462a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean c(String str) {
        Object obj = this.f31462a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && i.class.equals(obj.getClass())) {
                HashMap map = ((i) obj).f31462a;
                HashMap map2 = this.f31462a;
                Set<String> setKeySet = map2.keySet();
                if (kotlin.jvm.internal.m.a(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = wf.l.v(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f31462a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        String str = "Data {" + wf.m.s0(this.f31462a.entrySet(), null, null, null, h.f31456a, 31) + "}";
        kotlin.jvm.internal.m.e(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public i(LinkedHashMap values) {
        kotlin.jvm.internal.m.f(values, "values");
        this.f31462a = new HashMap(values);
    }
}
