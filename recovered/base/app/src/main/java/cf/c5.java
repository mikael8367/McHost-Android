package cf;

import java.util.Arrays;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c5 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3366a;

    public /* synthetic */ c5(int i4) {
        this.f3366a = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y8 y8Var;
        switch (this.f3366a) {
            case 0:
                ZipEntry it = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return it.getName();
            case 1:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 2:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return sg.k.V0(it2).toString();
            case 3:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                boolean z2 = false;
                if (it3.length() > 0 && !sg.r.Y(it3, "at ", false) && !sg.r.Y(it3, "[McHost]", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 4:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 5:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 6:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 8:
                kotlin.jvm.internal.m.f((String) obj, "it");
                return vf.r.f34459a;
            case 9:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 10:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 11:
                k8 it4 = (k8) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return it4.f4128a;
            case 12:
                return ((JarEntry) obj).getName();
            case 13:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return sg.r.U(sg.r.U(it5, '\t', ' '), '\n', ' ');
            case 14:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 15:
                return ((u0) obj).f4958b;
            case 16:
                u0 u0Var = (u0) obj;
                return u0Var.f4957a + ": " + u0Var.f4958b;
            case 17:
                u0 u0Var2 = (u0) obj;
                return u0Var2.f4957a + ": " + u0Var2.f4958b;
            case 18:
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(entry, "<destruct>");
                x8 x8Var = (x8) entry.getValue();
                return Boolean.valueOf(x8Var.f5254b != null && ((y8Var = x8Var.f5253a) == y8.f5338a || y8Var == y8.f5339b));
            case 19:
                Map.Entry it6 = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                Integer num = ((x8) it6.getValue()).f5263l;
                if (num != null) {
                    return num;
                }
                return Integer.MAX_VALUE;
            case 20:
                Map.Entry it7 = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return (Comparable) it7.getKey();
            case 21:
                Map.Entry it8 = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return Long.valueOf(((Number) it8.getKey()).longValue());
            case 22:
                sg.g it9 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return (String) ((sg.f) it9.a()).get(1);
            case 23:
                k8 it10 = (k8) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                return it10.f4128a;
            case 24:
                kotlin.jvm.internal.m.f((String) obj, "it");
                return vf.r.f34459a;
            case 25:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 26:
                Byte b14 = (Byte) obj;
                b14.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b14}, 1));
            case 27:
                return ((we.b) obj).f34974d;
            case 28:
                Byte b15 = (Byte) obj;
                b15.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b15}, 1));
            default:
                return Boolean.valueOf(((yh.p0) obj).isDirectory());
        }
    }
}
