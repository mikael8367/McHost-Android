package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4724a;

    public /* synthetic */ r(int i4) {
        this.f4724a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0201  */
    @Override // kg.c
    public final Object invoke(Object obj) throws be {
        String str;
        Object objI;
        boolean z2 = false;
        switch (this.f4724a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return Boolean.valueOf(sg.r.Y(it, "#", false));
            case 1:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 3:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 4:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 5:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 6:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 8:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 9:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 10:
                h1 h1Var = w1.f5136d;
                String strA = h1.a((String) obj);
                if (strA != null) {
                    return strA;
                }
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.cf_e_bad_file);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "This CurseForge file cannot be installed automatically.";
                    }
                    break;
                } else {
                    str = "This CurseForge file cannot be installed automatically.";
                }
                throw new be(str, null);
            case 11:
                return ((he) obj).f3898a;
            case 12:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 13:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 14:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 15:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 16:
                ZipEntry it2 = (ZipEntry) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return it2.getName();
            case 17:
                Byte b14 = (Byte) obj;
                b14.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b14}, 1));
            case 18:
                File it3 = (File) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                if (it3.isFile()) {
                    String name = it3.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    if (p4.z(name)) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 19:
                Byte b15 = (Byte) obj;
                b15.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b15}, 1));
            case 20:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return sg.k.V0(it4).toString();
            case 21:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                if (!sg.k.s0(it5) && !sg.r.Y(it5, "#", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 22:
                String it6 = (String) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return sg.k.V0(it6).toString();
            case 23:
                String it7 = (String) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return Boolean.valueOf(!sg.k.s0(it7));
            case 24:
                Byte b16 = (Byte) obj;
                b16.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b16}, 1));
            case 25:
                sg.g it8 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return (String) ((sg.f) it8.a()).get(1);
            case 26:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                Locale locale = Locale.US;
                String strC = x8.b.c(locale, "US", line, locale, "toLowerCase(...)");
                return Boolean.valueOf(sg.k.e0(strC, ".jar", false) || sg.k.e0(strC, "minecraft", false) || sg.k.e0(strC, "server", false) || sg.k.e0(strC, "paper", false) || sg.k.e0(strC, "purpur", false) || sg.k.e0(strC, "forge", false) || sg.k.e0(strC, "fabric", false) || sg.k.e0(strC, "neoforge", false) || sg.k.e0(strC, "mohist", false) || sg.k.e0(strC, "arclight", false) || sg.k.e0(strC, "minestom", false));
            case 27:
                sg.g it9 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return (String) ((sg.f) it9.a()).get(1);
            case 28:
                String it10 = (String) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                String strValueOf = String.valueOf(sg.k.k0(it10));
                kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                return lowerCase;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
        }
    }

    public /* synthetic */ r(p4 p4Var) {
        this.f4724a = 18;
    }
}
