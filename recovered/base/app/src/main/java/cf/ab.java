package cf;

import java.util.Arrays;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ab implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3228a;

    public /* synthetic */ ab(int i4) {
        this.f3228a = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f3228a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return sg.k.V0(sg.k.P0(it, '#')).toString();
            case 1:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return Boolean.valueOf(it2.length() > 0);
            case 2:
                ZipEntry it3 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                return Boolean.valueOf(kotlin.jvm.internal.m.a(it3.getName(), "META-INF/mods.toml"));
            case 3:
                ZipEntry it4 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return Boolean.valueOf(kotlin.jvm.internal.m.a(it4.getName(), "META-INF/MANIFEST.MF"));
            case 4:
                ZipEntry it5 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return Boolean.valueOf(kotlin.jvm.internal.m.a(it5.getName(), "fabric.mod.json"));
            case 5:
                ZipEntry it6 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return Boolean.valueOf(kotlin.jvm.internal.m.a(it6.getName(), "quilt.mod.json"));
            case 6:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 7:
                String it7 = (String) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return sg.k.T0(100, it7);
            case 8:
                jb it8 = (jb) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return sg.k.T0(100, it8.f4056a);
            case 9:
                u4 it9 = (u4) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return it9.f4979c + ':' + it9.f4977a + ':' + it9.f4978b;
            case 10:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 11:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 12:
                ((Float) obj).getClass();
                return rVar;
            case 13:
                return rVar;
            case 14:
                String value = (String) obj;
                w8 w8Var = w8.f5168a;
                kotlin.jvm.internal.m.f(value, "value");
                return w8.b(value, hj.r("chickenbones.net"));
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 16:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 17:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 18:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 19:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 20:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 21:
                return Boolean.valueOf(((ZipEntry) obj).isDirectory());
            case 22:
                rd it10 = (rd) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                return it10.f4769a.f4704c + ' ' + it10.f4774f + ' ' + it10.f4771c;
            case 23:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                return sg.k.R0(' ', line, line);
            case 24:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 25:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 26:
                String it11 = (String) obj;
                kotlin.jvm.internal.m.f(it11, "it");
                return Boolean.valueOf(!sg.k.s0(it11));
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 28:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            default:
                return ((kf) obj).f4164b;
        }
    }
}
